package net.yuyu.FleshFactoryMod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.entity.custom.FleshBombEntity;
import net.yuyu.FleshFactoryMod.entity.custom.LivingFlesh;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, FleshFactoryMod.MOD_ID);

    public static final RegistryObject<EntityType<FleshBombEntity>> FLESH_BOMB =
            ENTITY_TYPES.register("flesh_bomb", () -> EntityType.Builder.<FleshBombEntity>of(FleshBombEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f).build("flesh_bomb"));
    public static final RegistryObject<EntityType<LivingFlesh>> LIVING_FLESH =
            ENTITY_TYPES.register("living_flesh", () -> EntityType.Builder.<LivingFlesh>of(LivingFlesh::new, MobCategory.MONSTER)
                    .sized(0.8f, 0.8f).build("living_flesh"));

    public static void register(IEventBus eventBus){ENTITY_TYPES.register(eventBus);}
}
