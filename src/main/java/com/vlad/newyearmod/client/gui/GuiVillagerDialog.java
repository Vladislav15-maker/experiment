package com.vlad.newyearmod.client.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.passive.EntityVillager;

import java.io.IOException;
import java.util.Random;

public class GuiVillagerDialog extends GuiScreen {
    private final EntityVillager villager;
    private String answer = "С наступающим Новым годом! О чём хочешь поговорить?";
    private final Random rand = new Random();

    private static final String[] ANSWERS_GREET = {
        "Привет! Уже нарядил ёлку?",
        "С праздником! Снега сегодня просто завались!",
        "Ого, какой классный новогодний костюм!"
    };
    private static final String[] ANSWERS_GIFT = {
        "Я мечтаю о новом тёплом свитере и мандаринах!",
        "Подари мне бенгальский огонь, и мы устроим праздник!",
        "Лучший подарок — это наш общий танец у ёлки!"
    };
    private static final String[] ANSWERS_GAME = {
        "Давай в снежки! Только без урона!",
        "Я лучший в прятках — попробуй найди меня!",
        "Пошли на каток, я уже взял коньки!"
    };

    public GuiVillagerDialog(EntityVillager villager) {
        this.villager = villager;
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        int cx = this.width / 2;
        int y = this.height / 2 + 10;
        this.buttonList.add(new GuiButton(1, cx - 110, y, 220, 20, "Поздравить с Новым годом"));
        this.buttonList.add(new GuiButton(2, cx - 110, y + 24, 220, 20, "Что ты хочешь в подарок?"));
        this.buttonList.add(new GuiButton(3, cx - 110, y + 48, 220, 20, "Во что поиграем?"));
        this.buttonList.add(new GuiButton(4, cx - 110, y + 76, 220, 20, "Закрыть"));
    }

    @Override
    protected void actionPerformed(GuiButton btn) throws IOException {
        if (btn.id == 1) answer = ANSWERS_GREET[rand.nextInt(ANSWERS_GREET.length)];
        else if (btn.id == 2) answer = ANSWERS_GIFT[rand.nextInt(ANSWERS_GIFT.length)];
        else if (btn.id == 3) answer = ANSWERS_GAME[rand.nextInt(ANSWERS_GAME.length)];
        else if (btn.id == 4) this.mc.displayGuiScreen(null);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawGradientRect(0, 0, this.width, this.height, 0xBB102030, 0xBB201018);
        this.drawCenteredString(this.fontRenderer, "§eДиалог с жителем (" + villager.getName() + ")", this.width / 2, this.height / 2 - 42, 0xFFFFFF);
        this.drawCenteredString(this.fontRenderer, "§f" + answer, this.width / 2, this.height / 2 - 18, 0xFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
