package cache_lld.cache;

public interface Cache<K, V> {
    V get(K k);
    void put(K k, V v, long ttlMs);
    void remove(K k);
}
