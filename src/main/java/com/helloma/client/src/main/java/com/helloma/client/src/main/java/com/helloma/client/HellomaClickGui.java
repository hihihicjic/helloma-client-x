package com.helloma.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class HellomaClickGui extends Screen {

    public HellomaClickGui() {
        super(Text.literal("HELLOMA CLIENT X"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);

        context.fill(40, 40, 260, 180, 0xE0101010);
        context.drawCenteredTextWithShadow(
            this.textRenderer,
            "HELLOMA CLIENT X",
            150,
            55,
            0xFF00FFFF
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
