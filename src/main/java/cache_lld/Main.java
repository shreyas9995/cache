package cache_lld;

import cache_lld.cache.Cache;
import cache_lld.factory.CacheEvictionPolicies;
import cache_lld.factory.CacheFactory;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Cache<String, String> cache = CacheFactory.getCache(3, CacheEvictionPolicies.LRU);

        cache.put("k1", "v1", 5000);
        cache.put("k2", "v2", 5000);
        cache.put("k3", "v3", 1000);

        // LRU Key is K1 but K3 is already expired so it will be evicted instead of K1
        Thread.sleep(2000);
        cache.put("k4", "v4", 5000);

        System.out.println(cache.get("k1")); // v1
        System.out.println(cache.get("k2")); // v2
        System.out.println(cache.get("k3")); // null
        System.out.println(cache.get("k4")); // v4

//        System.out.println(cache.get("k1"));
//        System.out.println(cache.get("k2"));
//        System.out.println(cache.get("k3"));
//        System.out.println(cache.get("k4"));

//        Thread.sleep(2000);

//        System.out.println(cache.get("k1"));
//        System.out.println(cache.get("k2"));
//        System.out.println(cache.get("k3"));
    }
}