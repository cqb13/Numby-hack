package cqb13.NumbyHack.mixins.meteor;

import meteordevelopment.meteorclient.gui.GuiTheme;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

import cqb13.NumbyHack.gui.GuiThemeAccessor;

@Mixin(GuiTheme.class)
public abstract class GuiThemeMixin implements GuiThemeAccessor {
    @Shadow
    @Mutable
    public String name;

    @Override
    public void guiplus$setName(String name) {
        this.name = name;
    }
}
