package io.zershyan.customattributes.registry;

import io.zershyan.customattributes.CustomAttributes;
import io.zershyan.customattributes.registry.attachment.AttributeTargets;
import io.zershyan.forgeattachment.attachment.AttachmentType;
import io.zershyan.forgeattachment.registry.ForgeAttachmentRegistries;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/**
 * 附件注册入口。
 *
 * <p>Forge 1.20.1 没有原生的 AttachmentType，由其依赖 forgeattachment 提供等价能力。</p>
 */
public final class CustomAttributesAttachments {
    private static final DeferredRegister<AttachmentType<?>> REGISTER =
            DeferredRegister.create(ForgeAttachmentRegistries.ATTACHMENT_TYPES_KEY, CustomAttributes.MODID);

    /** 玩家自己设定的目标最终值。死亡重生后保留。 */
    public static final RegistryObject<AttachmentType<AttributeTargets>> TARGETS =
            REGISTER.register("targets", CustomAttributesAttachments::createTargets);

    private CustomAttributesAttachments() {
    }

    private static AttachmentType<AttributeTargets> createTargets() {
        return AttachmentType.builder(AttributeTargets::new)
                .serialize(AttributeTargets.CODEC)
                .copyOnDeath()
                .build();
    }

    public static void doRegister(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }
}
