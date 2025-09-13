package cache_lld.strategy;

import java.util.Deque;
import java.util.LinkedList;

public class FIFO<K> implements EvictionStrategy<K> {

    private final Deque<K> queue;

    public FIFO() {
        this.queue = new LinkedList<>();
    }

    @Override
    public void keyAccessed(K k) {
    }

    @Override
    public void keyRemove(K k) {
        queue.remove(k);
    }

    @Override
    public K evict() {
        return queue.poll();
    }

    @Override
    public void clear() {
        queue.clear();
    }
}
