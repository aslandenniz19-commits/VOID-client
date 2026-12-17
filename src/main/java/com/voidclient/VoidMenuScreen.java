package com.voidclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class VoidMenuScreen extends Screen {
    public VoidMenuScreen() {
        super(Component.literal("VOID CLIENT"));
    }

    @Override
    protected void init() {
        int panelWidth = 270;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - 190) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("Kapat"), b -> this.onClose())
                .bounds(left + 20, top + 137, 230, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        int panelWidth = 270;
        int panelHeight = 190;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2;

        graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xEE101014);
        graphics.fill(left, top, left + panelWidth, top + 3, 0xFFFF3030);
        graphics.drawCenteredString(this.font, "VOID CLIENT", this.width / 2, top + 14, 0xFFFF4444);
        graphics.drawCenteredString(this.font, "Fabric 1.21.11  |  Red / Black", this.width / 2, top + 30, 0xFFDDDDDD);
        graphics.drawString(this.font, "Utility menu starter", left + 20, top + 62, 0xFFFFFFFF);
        graphics.drawString(this.font, "Combat automation is not included.", left + 20, top + 80, 0xFFBBBBBB);
        graphics.drawString(this.font, "Server OP status is not exposed to clients.", left + 20, top + 96, 0xFFBBBBBB);
        graphics.drawCenteredString(this.font, "Right Shift: open / close", this.width / 2, top + 169, 0xFFAAAAAA);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
