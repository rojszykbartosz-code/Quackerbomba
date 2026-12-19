```java
package com.example.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class LicenseScreen extends Screen {

    public static boolean licensed = false;
    public static String activeKey = null;
    public static long licenseExpiration = 0;
    public static int licenseUsage = 0;
    public static int licenseAttacks = 0;
    public static int licenseConcurrents = 0;
    public static long sessionStartTime = 0;

    private static final String ACCEPTED_KEY = "quacker_terms_accepted";

    public LicenseScreen() {
        super(Text.literal("Warunki użytkowania"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("TAK - Akceptuję"),
                button -> {
                    licensed = true;
                    MinecraftClient.getInstance().setScreen(null);
                }
        ).dimensions(centerX - 105, centerY + 35, 100, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("NIE - Odrzucam"),
                button -> {
                    licensed = false;
                    MinecraftClient.getInstance().scheduleStop();
                }
        ).dimensions(centerX + 5, centerY + 35, 100, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);

        context.drawCenteredTextWithShadow(
                this.textRenderer,
                "QuackerMod - Warunki użytkowania",
                this.width / 2,
                this.height / 2 - 55,
                0xFFFFFF
        );

        context.drawCenteredTextWithShadow(
                this.textRenderer,
                "Czy akceptujesz warunki korzystania z moda?",
                this.width / 2,
                this.height / 2 - 20,
                0xAAAAAA
        );

        context.drawCenteredTextWithShadow(
                this.textRenderer,
                "Akceptacja pozwala uruchomić moda.",
                this.width / 2,
                this.height / 2,
                0xAAAAAA
        );

        super.render(context, mouseX, mouseY, delta);
    }

    public static void deleteSavedKey() {
        licensed = false;
        activeKey = null;
    }

    public static void loadSavedKey() {
        licensed = false;
    }

    public static String generateHwid() {
        return "";
    }

    public static String getHwidHardwareDetails() {
        return "";
    }

    public static void updateLicenseInfo() {
        licensed = true;
    }
}
```
