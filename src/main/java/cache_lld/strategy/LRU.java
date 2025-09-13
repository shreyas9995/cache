package cache_lld.strategy;

import java.util.Deque;
import java.util.LinkedList;

public class LRU<K> implements EvictionStrategy<K> {

    private final Deque<K> dll;

    public LRU() {
        dll = new LinkedList<>();
    }

    @Override
    public synchronized void keyAccessed(K k) {
        dll.remove(k);
        dll.addFirst(k);
    }

    @Override
    public synchronized void keyRemove(K k) {
        dll.remove(k);
    }

    @Override
    public synchronized K evict() {
        return dll.removeLast();
    }

    @Override
    public synchronized void clear() {
        dll.clear();
    }
}
