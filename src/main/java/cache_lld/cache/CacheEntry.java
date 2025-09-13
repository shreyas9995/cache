package cache_lld.cache;

public class CacheEntry<V> {
    private final V value;
    private final long expiryTime;

    public CacheEntry(V value, long ttlMs) {
        this.value = value;
        this.expiryTime = System.currentTimeMillis() + ttlMs;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > expiryTime;
    }

    public V getValue() {
        return value;
    }
}
