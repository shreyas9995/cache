package cache_lld.factory;

import cache_lld.cache.AbstractCache;
import cache_lld.cache.Cache;
import cache_lld.strategy.EvictionStrategy;
import cache_lld.strategy.FIFO;
import cache_lld.strategy.LRU;

public class CacheFactory {

    public static <K, V> Cache<K, V> getCache(int capacity, CacheEvictionPolicies policyType) {
        EvictionStrategy<K> policy = switch (policyType) {
            case LRU -> new LRU<>();
            case FIFO -> new FIFO<>();
            default -> throw new IllegalArgumentException("Unsupported policy type");
        };
        return new AbstractCache<>(policy, capacity) {};
    }
}
