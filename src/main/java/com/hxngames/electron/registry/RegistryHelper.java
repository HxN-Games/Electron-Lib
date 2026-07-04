package com.hxngames.electron.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class RegistryHelper {

    /**
     * Registers an Item.
     *
     * @param modId The Mod ID.
     * @param name  The name of the item.
     * @param item  The item instance to register.
     * @return The registered item.
     */
    public static <T extends Item> T registerItem(String modId, String name, T item) {
        return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(modId, name), item);
    }

    /**
     * Registers a Block.
     *
     * @param modId The Mod ID.
     * @param name  The name of the block.
     * @param block The block instance to register.
     * @return The registered block.
     */
    public static <T extends Block> T registerBlock(String modId, String name, T block) {
        return Registry.register(BuiltInRegistries.BLOCK, ResourceLocation.fromNamespaceAndPath(modId, name), block);
    }

    /**
     * Registers a Block and its corresponding BlockItem.
     *
     * @param modId      The Mod ID.
     * @param name       The name of the block.
     * @param block      The block instance to register.
     * @param properties The properties for the BlockItem.
     * @return The registered block.
     */
    public static <T extends Block> T registerBlockWithItem(String modId, String name, T block, Item.Properties properties) {
        T registeredBlock = registerBlock(modId, name, block);
        registerItem(modId, name, new BlockItem(registeredBlock, properties));
        return registeredBlock;
    }

    /**
     * Registers a Block Entity Type.
     *
     * @param modId           The Mod ID.
     * @param name            The name of the block entity.
     * @param blockEntityType The BlockEntityType instance to register.
     * @return The registered BlockEntityType.
     */
    public static <T extends BlockEntityType<?>> T registerBlockEntityType(String modId, String name, T blockEntityType) {
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(modId, name), blockEntityType);
    }

    /**
     * Registers an Entity Type.
     *
     * @param modId      The Mod ID.
     * @param name       The name of the entity type.
     * @param entityType The EntityType instance to register.
     * @return The registered EntityType.
     */
    public static <T extends EntityType<?>> T registerEntityType(String modId, String name, T entityType) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(modId, name), entityType);
    }

    /**
     * Registers a Sound Event.
     *
     * @param modId      The Mod ID.
     * @param name       The name of the sound event.
     * @param soundEvent The SoundEvent instance to register.
     * @return The registered SoundEvent.
     */
    public static <T extends SoundEvent> T registerSoundEvent(String modId, String name, T soundEvent) {
        return Registry.register(BuiltInRegistries.SOUND_EVENT, ResourceLocation.fromNamespaceAndPath(modId, name), soundEvent);
    }
}
