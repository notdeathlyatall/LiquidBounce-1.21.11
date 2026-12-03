/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015 - 2026 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
package net.ccbluex.liquidbounce.injection.mixins.minecraft.gui;

import net.ccbluex.liquidbounce.features.global.GlobalManager;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds a way back to the client's custom title screen while the vanilla title screen is used.
 */
@Mixin(TitleScreen.class)
public abstract class MixinTitleScreen extends MixinScreen {

    @Inject(method = "init", at = @At("TAIL"))
    private void addRestoreCustomTitleScreenButton(CallbackInfo ci) {
        if (!GlobalManager.isVanillaTitleScreen()) {
            return;
        }

        addRenderableWidget(Button.builder(Component.literal("LiquidBounce UI"), button -> {
            GlobalManager.setVanillaTitleScreenEnabled(false);
            minecraft.setScreen(new TitleScreen());
        }).bounds(this.width - 110, this.height - 32, 100, 20).build());
    }

}
