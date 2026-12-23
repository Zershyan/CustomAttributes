package io.zershyan.customattributes.registry;

import io.zershyan.customattributes.CustomAttributes;
import io.zershyan.customattributes.registry.attachment.AttributeTargets;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public final class CustomAttributesAttachments {
    private static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, CustomAttributes.MODID);

    /** 玩家自己设定的目标最终值。死亡重生后保留。 */
    public static final Supplier<AttachmentType<AttributeTargets>> TARGETS =
            ATTACHMENT_TYPES.register("targets", () -> AttachmentType
                    .builder(AttributeTargets::new)
                    .serialize(AttributeTargets.CODEC)
                    .copyOnDeath()
                    .build());

    private CustomAttributesAttachments() {
    }

    public static void doRegister(IEventBus modEventBus) {
        ATTACHMENT_TYPES.register(modEventBus);
    }
}
