package com.fovistudios.grimbral.registry;
import com.fovistudios.grimbral.entity.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.*;
import net.minecraft.item.*;
import net.minecraft.registry.*;
import net.minecraft.util.Identifier;
public final class GrimbralEntities {
  public static EntityType<DevoradorEntity> DEVORADOR;
  public static EntityType<DesolladoEntity> DESOLLADO;
  public static EntityType<VigiaEntity> VIGIA;
  public static EntityType<CampaneroCiegoEntity> CAMPANERO_CIEGO;
  public static EntityType<FermentadoEntity> FERMENTADO;
  public static EntityType<ReyRataEntity> REY_RATA;
  public static EntityType<AdosadoEntity> ADOSADO;
  public static void register(){
    DEVORADOR=Registry.register(Registries.ENTITY_TYPE,Identifier.of("devorador","devorador"),EntityType.Builder.create(DevoradorEntity::new,SpawnGroup.MONSTER).dimensions(1.1f,2.2f).build());
    DESOLLADO=Registry.register(Registries.ENTITY_TYPE,Identifier.of("desollado","desollado"),EntityType.Builder.create(DesolladoEntity::new,SpawnGroup.MONSTER).dimensions(0.8f,2.0f).build());
    VIGIA=Registry.register(Registries.ENTITY_TYPE,Identifier.of("vigia","vigia"),EntityType.Builder.create(VigiaEntity::new,SpawnGroup.MONSTER).dimensions(0.85f,2.1f).build());
    CAMPANERO_CIEGO=Registry.register(Registries.ENTITY_TYPE,Identifier.of("campanero_ciego","campanero_ciego"),EntityType.Builder.create(CampaneroCiegoEntity::new,SpawnGroup.MONSTER).dimensions(0.9f,2.2f).build());
    FERMENTADO=Registry.register(Registries.ENTITY_TYPE,Identifier.of("fermentado","fermentado"),EntityType.Builder.create(FermentadoEntity::new,SpawnGroup.MONSTER).dimensions(1.2f,2.4f).build());
    REY_RATA=Registry.register(Registries.ENTITY_TYPE,Identifier.of("rey_rata","rey_rata"),EntityType.Builder.create(ReyRataEntity::new,SpawnGroup.MONSTER).dimensions(2.5f,3.5f).build());
    ADOSADO=Registry.register(Registries.ENTITY_TYPE,Identifier.of("rey_rata","adosado"),EntityType.Builder.create(AdosadoEntity::new,SpawnGroup.MONSTER).dimensions(0.7f,1.2f).build());
    FabricDefaultAttributeRegistry.register(DEVORADOR,DevoradorEntity.createAttributes());
    FabricDefaultAttributeRegistry.register(DESOLLADO,DesolladoEntity.createAttributes());
    FabricDefaultAttributeRegistry.register(VIGIA,VigiaEntity.createAttributes());
    FabricDefaultAttributeRegistry.register(CAMPANERO_CIEGO,CampaneroCiegoEntity.createAttributes());
    FabricDefaultAttributeRegistry.register(FERMENTADO,FermentadoEntity.createAttributes());
    FabricDefaultAttributeRegistry.register(REY_RATA,ReyRataEntity.createAttributes());
    FabricDefaultAttributeRegistry.register(ADOSADO,AdosadoEntity.createAttributes());
    Registry.register(Registries.ITEM,Identifier.of("devorador","devorador_spawn_egg"),new SpawnEggItem(DEVORADOR,0x2F2323,0x8A3B3B,new Item.Settings()));
    Registry.register(Registries.ITEM,Identifier.of("desollado","desollado_spawn_egg"),new SpawnEggItem(DESOLLADO,0x5C2E2E,0xD98273,new Item.Settings()));
    Registry.register(Registries.ITEM,Identifier.of("vigia","vigia_spawn_egg"),new SpawnEggItem(VIGIA,0x1E252B,0x76C7D0,new Item.Settings()));
    Registry.register(Registries.ITEM,Identifier.of("campanero_ciego","campanero_ciego_spawn_egg"),new SpawnEggItem(CAMPANERO_CIEGO,0x6E7378,0xE2B857,new Item.Settings()));
    Registry.register(Registries.ITEM,Identifier.of("fermentado","fermentado_spawn_egg"),new SpawnEggItem(FERMENTADO,0x3A3F2B,0x9BC53D,new Item.Settings()));
    Registry.register(Registries.ITEM,Identifier.of("rey_rata","rey_rata_spawn_egg"),new SpawnEggItem(REY_RATA,0x2B2420,0xC8F04B,new Item.Settings()));
    Registry.register(Registries.ITEM,Identifier.of("rey_rata","adosado_spawn_egg"),new SpawnEggItem(ADOSADO,0x4A3A35,0xE06D53,new Item.Settings()));
  }
}
