package com.mrerenk.berrymuch.mixin;

import com.mrerenk.berrymuch.Berrymuch;
import com.mrerenk.berrymuch.config.ModConfig;
import com.mrerenk.berrymuch.util.FoodCacheManager;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class ItemFoodComponentMixin {

    @Inject(method = "getFoodComponent", at = @At("HEAD"), cancellable = true)
    private void modifyFoodComponent(
        CallbackInfoReturnable<FoodComponent> cir
    ) {
        Item thisItem = (Item) (Object) this;
        Identifier itemId = Registries.ITEM.getId(thisItem);

        if (itemId == null) return;

        String itemIdString = itemId.toString();

        // Check cache first
        FoodComponent cachedFood = FoodCacheManager.getCachedFood(itemIdString);
        if (cachedFood != null) {
            cir.setReturnValue(cachedFood);
            return;
        }

        // Check if this item is in our config
        ModConfig config = Berrymuch.getConfig();
        if (config == null) return;

        ModConfig.ItemConfig itemConfig = config.getItemConfig(itemIdString);
        if (itemConfig == null) return;

        try {
            // Create new food component with modified values
            FoodComponent newFoodComponent = new FoodComponent.Builder()
                .hunger(itemConfig.nutrition)
                .saturationModifier(itemConfig.saturation)
                .build();

            // Cache the result
            FoodCacheManager.cacheFood(itemIdString, newFoodComponent);
            cir.setReturnValue(newFoodComponent);
        } catch (Exception e) {
            Berrymuch.LOGGER.error(
                "Error modifying food component for " + itemIdString,
                e
            );
        }
    }
}
