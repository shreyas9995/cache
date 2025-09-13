package cache_lld.cache;

import cache_lld.strategy.EvictionStrategy;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public abstract class AbstractCache<K, V> implements Cache<K, V> {

    private final Map<K, CacheEntry<V>> storage;
    private final EvictionStrategy<K> evictionStrategy;
    private final int capacity;
    protected final ScheduledExecutorService cleanupScheduler =
            Executors.newSingleThreadScheduledExecutor();

    public AbstractCache(EvictionStrategy<K> evictionStrategy, int capacity) {
        this.evictionStrategy = evictionStrategy;
        this.capacity = capacity;
        this.storage = new ConcurrentHashMap<>();
        this.cleanupScheduler.scheduleWithFixedDelay(this::cleanupExpired, 1000, 1000, TimeUnit.MILLISECONDS);
    }

    @Override
    public V get(K k) {
        CacheEntry<V> entry = storage.get(k);
        if(entry == null) return null;
        if(entry.isExpired()) {
            remove(k);
            return null;
        }

        evictionStrategy.keyAccessed(k);
        return entry.getValue();
    }

    @Override
    public synchronized void put(K k, V v, long ttlMs) {
        if(!storage.containsKey(k)) {
            if (storage.size() >= this.capacity) {
                if (!evictExpiredKeyIfPresent()) {
                    K evictKey = evictionStrategy.evict();
                    if(evictKey != null) {
                        storage.remove(evictKey);
                    }
                }
            }
        }

        storage.put(k, new CacheEntry<V>(v, ttlMs));
        evictionStrategy.keyAccessed(k);
    }

    private boolean evictExpiredKeyIfPresent() {
        for(Map.Entry<K, CacheEntry<V>> entry : storage.entrySet()) {
            if(entry.getValue().isExpired()) {
                remove(entry.getKey());
                return true;
            }
        }
        return false;
    }

    @Override
    public void remove(K k) {
        if(storage.remove(k) != null) {
            evictionStrategy.keyRemove(k);
        };
    }

    private void cleanupExpired() {
        storage.entrySet().removeIf(entry -> {
            if (entry.getValue().isExpired()) {
                evictionStrategy.keyRemove(entry.getKey());
                return true;
            }
            return false;
        });
    }
}
