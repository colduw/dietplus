package com.illusivesoulworks.diet.common.integration;

import com.illusivesoulworks.diet.DietConstants;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Tuple;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.InterModComms;
import net.neoforged.fml.event.lifecycle.InterModEnqueueEvent;
import org.apache.commons.lang3.tuple.ImmutableTriple;
import org.apache.commons.lang3.tuple.Triple;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

public class SomeAssemblyRequiredIntegration {
    public static void InterModEnqueue(InterModEnqueueEvent event) {
        if (IntegrationManager.isSomeAssemblyRequiredLoaded()) {
            DataComponentType<List<ItemStack>> sandwich = (DataComponentType<List<ItemStack>>) BuiltInRegistries.DATA_COMPONENT_TYPE.get(ResourceLocation.fromNamespaceAndPath("someassemblyrequired", "sandwich_contents"));

            InterModComms.sendTo(DietConstants.MOD_ID, "item",
                    () -> new Tuple<Item, BiFunction<Player, ItemStack, Triple<List<ItemStack>, Integer, Float>>>(
                            BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("someassemblyrequired", "sandwich")),
                            (player, itemStack) -> {
                                FoodProperties foodProperties = itemStack.getFoodProperties(player);
                                if (foodProperties != null) {
                                    return new ImmutableTriple<>(itemStack.get(sandwich), foodProperties.nutrition(), foodProperties.saturation());
                                }

                                return new ImmutableTriple<>(new ArrayList<>(), 0, 0F);
                            }
                    ));
        }
    }
}
