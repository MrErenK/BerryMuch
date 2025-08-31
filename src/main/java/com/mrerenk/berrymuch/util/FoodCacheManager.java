package com.mrerenk.berrymuch.util;

import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.item.FoodComponent;

public class FoodCacheManager {

    private static final ConcurrentHashMap<String, FoodComponent> foodCache =
        new ConcurrentHashMap<>();

    /**
     * Get cached food component for an item
     */
    public static FoodComponent getCachedFood(String itemId) {
        return foodCache.get(itemId);
    }

    /**
     * Cache a food component for an item
     */
    public static void cacheFood(String itemId, FoodComponent foodComponent) {
        foodCache.put(itemId, foodComponent);
    }

    /**
     * Clear all cached food components
     */
    public static void clearCache() {
        foodCache.clear();
    }

    /**
     * Remove cached food component for a specific item
     */
    public static void invalidateItem(String itemId) {
        foodCache.remove(itemId);
    }

    /**
     * Get the size of the cache (useful for debugging)
     */
    public static int getCacheSize() {
        return foodCache.size();
    }

    /**
     * Check if an item is cached
     */
    public static boolean isCached(String itemId) {
        return foodCache.containsKey(itemId);
    }
}
