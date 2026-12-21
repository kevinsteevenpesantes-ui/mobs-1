package com.fovistudios.grimbral.registry;

import com.fovistudios.grimbral.entity.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class GrimbralEntities {
    public static EntityType<DevoradorEntity> DEVORADOR;
    public static EntityType<DesolladoEntity> DESOLLADO;
    public static EntityType<VigiaEntity> VIGIA;
    public static EntityType<CampaneroCiegoEntity> CAMPANERO_CIEGO;
    public static EntityType<FermentadoEntity> FERMENTADO;
    public static EntityType<ReyRataEntity> REY_RATA;
    public static EntityType<AdosadoEntity> ADOSADO;

    public static void registerAll() {
        DEVORADOR = registerEntity("devorador", EntityType.Builder.of(DevoradorEntity::new, MobCategory.MONSTER).sized(1.1f, 2.4f));
        DESOLLADO = registerEntity("desollado", EntityType.Builder.of(DesolladoEntity::new, MobCategory.MONSTER).sized(0.8f, 2.1f));
        VIGIA = registerEntity("vigia", EntityType.Builder.of(VigiaEntity::new, MobCategory.MONSTER).sized(0.75f, 2.5f));
        CAMPANERO_CIEGO = registerEntity("campanero_ciego", EntityType.Builder.of(CampaneroCiegoEntity::new, MobCategory.MONSTER).sized(0.95f, 2.35f));
        FERMENTADO = registerEntity("fermentado", EntityType.Builder.of(FermentadoEntity::new, MobCategory.MONSTER).sized(1.05f, 2.0f));
        REY_RATA = registerEntity("rey_rata", EntityType.Builder.of(ReyRataEntity::new, MobCategory.MONSTER).sized(1.6f, 2.2f));
        ADOSADO = registerEntity("adosado", EntityType.Builder.of(AdosadoEntity::new, MobCategory.MONSTER).sized(0.7f, 1.4f));

        FabricDefaultAttributeRegistry.register(DEVORADOR, DevoradorEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(DESOLLADO, DesolladoEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(VIGIA, VigiaEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CAMPANERO_CIEGO, CampaneroCiegoEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FERMENTADO, FermentadoEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(REY_RATA, ReyRataEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ADOSADO, AdosadoEntity.createAttributes());

        registerSpawnEgg("devorador_spawn_egg", DEVORADOR, 0x2b1d1d, 0x8a1c1c);
        registerSpawnEgg("desollado_spawn_egg", DESOLLADO, 0x6e2a2a, 0xd8b4b4);
        registerSpawnEgg("vigia_spawn_egg", VIGIA, 0x1c222b, 0xc9d6df);
        registerSpawnEgg("campanero_ciego_spawn_egg", CAMPANERO_CIEGO, 0x3b332b, 0xd4a338);
        registerSpawnEgg("fermentado_spawn_egg", FERMENTADO, 0x3a4a2a, 0x99b85c);
        registerSpawnEgg("rey_rata_spawn_egg", REY_RATA, 0x2e2a27, 0x5c8a3c);
        registerSpawnEgg("adosado_spawn_egg", ADOSADO, 0x453b35, 0x9e8c7f);
    }

    private static <T extends Entity> EntityType<T> registerEntity(String name, EntityType.Builder<T> builder) {
        Identifier id = Identifier.fromNamespaceAndPath("grimbralmob", name);
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id);
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    private static void registerSpawnEgg(String name, EntityType<?> type, int primaryColor, int secondaryColor) {
        Identifier id = Identifier.fromNamespaceAndPath("grimbralmob", name);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        Item.Properties props = new Item.Properties().setId(key);
        Registry.register(BuiltInRegistries.ITEM, key, new SpawnEggItem(type, primaryColor, secondaryColor, props));
    }
}
