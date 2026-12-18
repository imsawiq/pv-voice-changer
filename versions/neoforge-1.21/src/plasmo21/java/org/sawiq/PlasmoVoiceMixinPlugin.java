package org.sawiq;

import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/**
 * Lets one jar run on both Plasmo Voice 2.1 and 2.2, whose settings tabs are
 * built in incompatible ways. Each version gets its own activation tab mixin,
 * and only the one matching the installed Plasmo Voice is applied.
 *
 * <p>The check looks for a class file instead of reading the mod version so it
 * works the same under Fabric and NeoForge, and it must not load the class:
 * that would happen before mixins are ready to transform it.</p>
 */
public class PlasmoVoiceMixinPlugin implements IMixinConfigPlugin {
    // Part of the 2.2 tab layout, absent from every 2.1 build.
    private static final String PLASMO_22_MARKER = "su/plo/lib/mod/client/gui/components/CompositeColumnWidget.class";
    private static final String MODERN_MIXIN = "org.sawiq.mixin.client.ActivationTabWidgetMixin";
    private static final String LEGACY_MIXIN = "org.sawiq.mixin.client.LegacyActivationTabWidgetMixin";

    private boolean plasmo22;

    @Override
    public void onLoad(String mixinPackage) {
        plasmo22 = PlasmoVoiceMixinPlugin.class.getClassLoader().getResource(PLASMO_22_MARKER) != null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return switch (mixinClassName) {
            case MODERN_MIXIN -> plasmo22;
            case LEGACY_MIXIN -> !plasmo22;
            default -> true;
        };
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
