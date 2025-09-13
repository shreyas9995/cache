package cache_lld.strategy;

public interface EvictionStrategy<K> {
    void keyAccessed(K k);
    void keyRemove(K k);
    K evict();
    void clear();
}
