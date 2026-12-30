package dev.bwt.coffeetycoon.client;

import dev.bwt.coffeetycoon.MachinePayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public final class CoffeeMachineScreen extends Screen {
    private final BlockPos machinePos;
    private int tab = 0;
    private String status = "Выбери напиток";
    private int panelX, panelY;

    public CoffeeMachineScreen(BlockPos pos) {
        super(Text.literal("BWT COFFEE"));
        this.machinePos = pos;
    }

    @Override
    protected void init() {
        clearChildren();
        panelX = (width - 300) / 2;
        panelY = (height - 210) / 2;
        addDrawableChild(ButtonWidget.builder(Text.literal("КОФЕ"), b -> { tab = 0; status = "Выбери напиток"; init(); })
                .dimensions(panelX + 18, panelY + 38, 126, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("МОЛОЧНЫЕ"), b -> { tab = 1; status = "Настрой молочный напиток"; init(); })
                .dimensions(panelX + 156, panelY + 38, 126, 20).build());

        if (tab == 0) {
            addAction("Эспрессо", 0, 18, 72);
            addAction("Двойной эспрессо", 1, 156, 72);
            addAction("Американо", 2, 18, 102);
            addAction("Ледяной эспрессо", 3, 156, 102);
            addAction("Добавить лёд", 4, 18, 132);
        } else {
            addAction("Латте", 5, 18, 72);
            addAction("Капучино", 6, 156, 72);
            addAction("Флэт уайт", 7, 18, 102);
            addAction("Мокка", 8, 156, 102);
            addAction("Ванильный сироп", 9, 18, 132);
            addAction("Карамельный сироп", 10, 156, 132);
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("Закрыть"), b -> close())
                .dimensions(panelX + 105, panelY + 178, 90, 20).build());
    }

    private void addAction(String label, int action, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> {
            ClientPlayNetworking.send(new MachinePayloads.MachineActionC2S(machinePos, action));
            status = "Готовим: " + label;
        }).dimensions(panelX + x, panelY + y, 126, 22).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int x = panelX, y = panelY;
        context.fill(x, y, x + 300, y + 210, 0xF0181715);
        context.fill(x + 2, y + 2, x + 298, y + 30, 0xFF28231E);
        context.drawCenteredTextWithShadow(textRenderer, "BWT  /  COFFEE LAB", x + 150, y + 11, 0xFFE2BD79);
        // Large cup illustration gives the menu a close-up product-preview feel.
        context.fill(x + 128, y + 165, x + 172, y + 170, 0xFFB88B54);
        context.fill(x + 134, y + 145, x + 166, y + 165, tab == 0 ? 0xFF4A2516 : 0xFFB98A55);
        context.fill(x + 138, y + 140, x + 162, y + 146, 0xFFF0D7AE);
        context.drawCenteredTextWithShadow(textRenderer, status, x + 150, y + 157, 0xFFFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
