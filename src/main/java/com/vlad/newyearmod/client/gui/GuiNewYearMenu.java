package com.vlad.newyearmod.client.gui;

import com.vlad.newyearmod.network.PacketFestiveAction;
import com.vlad.newyearmod.network.PacketHandler;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;

public class GuiNewYearMenu extends GuiScreen {
    private int tab = 0; // 0: Жители, 1: Новый год, 2: Постройки, 3: Игры
    private int fireworkCount = 10;

    @Override
    public void initGui() {
        this.buttonList.clear();
        int cx = this.width / 2;
        int top = 36;

        // Category Tabs
        this.buttonList.add(new GuiButton(100, cx - 180, top, 85, 20, "Жители"));
        this.buttonList.add(new GuiButton(101, cx - 90, top, 85, 20, "Новый год"));
        this.buttonList.add(new GuiButton(102, cx, top, 85, 20, "Постройки"));
        this.buttonList.add(new GuiButton(103, cx + 90, top, 85, 20, "Игры"));

        int y = top + 34;
        if (tab == 0) {
            this.buttonList.add(new GuiButton(1, cx - 100, y, 200, 20, "Созвать всех жителей"));
            this.buttonList.add(new GuiButton(2, cx - 100, y + 24, 200, 20, "Дискотека (танцы)"));
            this.buttonList.add(new GuiButton(3, cx - 100, y + 48, 200, 20, "Отпустить жителей"));
            this.buttonList.add(new GuiButton(6, cx - 100, y + 72, 130, 20, "Слушать меня"));
            this.buttonList.add(new GuiButton(61, cx + 34, y + 72, 66, 20, "Отмена"));
            this.buttonList.add(new GuiButton(21, cx - 100, y + 96, 200, 20, "Стоп песня"));
        } else if (tab == 1) {
            this.buttonList.add(new GuiButton(9, cx - 100, y, 200, 24, "§c§lОТСЧЁТ ДО НОВОГО ГОДА"));
            this.buttonList.add(new GuiButton(7, cx - 100, y + 32, 200, 20, "Снегопад вкл / выкл"));
            this.buttonList.add(new GuiButton(8, cx - 100, y + 56, 200, 20, "Салют (" + fireworkCount + " шт.)"));
            this.buttonList.add(new GuiButton(81, cx - 100, y + 80, 95, 20, "-1 салют"));
            this.buttonList.add(new GuiButton(82, cx + 5, y + 80, 95, 20, "+1 салют"));
        } else if (tab == 2) {
            this.buttonList.add(new GuiButton(10, cx - 100, y, 200, 20, "Построить Ёлку (12 м)"));
            this.buttonList.add(new GuiButton(11, cx - 100, y + 24, 200, 20, "Большой Снеговик"));
            this.buttonList.add(new GuiButton(12, cx - 100, y + 48, 200, 20, "Пряничный Домик"));
            this.buttonList.add(new GuiButton(13, cx - 100, y + 72, 200, 20, "Дом Щелкунчика (2 эт.)"));
            this.buttonList.add(new GuiButton(14, cx - 100, y + 96, 200, 20, "Каток с коньками"));
            this.buttonList.add(new GuiButton(15, cx - 100, y + 120, 200, 20, "Новогодний Стол"));
        } else if (tab == 3) {
            this.buttonList.add(new GuiButton(16, cx - 100, y, 98, 20, "Снежки: Старт"));
            this.buttonList.add(new GuiButton(17, cx + 2, y, 98, 20, "Снежки: Стоп"));
            this.buttonList.add(new GuiButton(18, cx - 100, y + 24, 200, 20, "Прятки с жителями"));
            this.buttonList.add(new GuiButton(191, cx - 100, y + 48, 64, 20, "Лёгкий"));
            this.buttonList.add(new GuiButton(192, cx - 32, y + 48, 64, 20, "Средний"));
            this.buttonList.add(new GuiButton(193, cx + 36, y + 48, 64, 20, "Хард"));
            this.buttonList.add(new GuiButton(20, cx - 100, y + 72, 200, 20, "§6Only Up (Новогодний)"));
        }
    }

    @Override
    protected void actionPerformed(GuiButton btn) throws IOException {
        if (btn.id >= 100 && btn.id <= 103) {
            this.tab = btn.id - 100;
            this.initGui();
            return;
        }
        switch (btn.id) {
            case 1: send(PacketFestiveAction.ACTION_GATHER_VILLAGERS, 0); break;
            case 2: send(PacketFestiveAction.ACTION_DANCE, 0); break;
            case 3: send(PacketFestiveAction.ACTION_RELEASE_VILLAGERS, 0); break;
            case 6: send(PacketFestiveAction.ACTION_VILLAGERS_LISTEN, 1); break;
            case 61: send(PacketFestiveAction.ACTION_VILLAGERS_LISTEN, 0); break;
            case 7: send(PacketFestiveAction.ACTION_TOGGLE_SNOW, 0); break;
            case 8: send(PacketFestiveAction.ACTION_FIREWORKS, fireworkCount); break;
            case 81: fireworkCount = Math.max(1, fireworkCount - 1); initGui(); break;
            case 82: fireworkCount = Math.min(30, fireworkCount + 1); initGui(); break;
            case 9: send(PacketFestiveAction.ACTION_NEW_YEAR_COUNTDOWN, 0); break;
            case 10: send(PacketFestiveAction.ACTION_BUILD_TREE, 0); break;
            case 11: send(PacketFestiveAction.ACTION_BUILD_SNOWMAN, 0); break;
            case 12: send(PacketFestiveAction.ACTION_BUILD_GINGERBREAD, 0); break;
            case 13: send(PacketFestiveAction.ACTION_BUILD_NUTCRACKER, 0); break;
            case 14: send(PacketFestiveAction.ACTION_BUILD_RINK, 0); break;
            case 15: send(PacketFestiveAction.ACTION_BUILD_TABLE, 0); break;
            case 16: send(PacketFestiveAction.ACTION_START_SNOWBALLS, 0); break;
            case 17: send(PacketFestiveAction.ACTION_STOP_SNOWBALLS, 0); break;
            case 18: send(PacketFestiveAction.ACTION_START_HIDE_SEEK, 0); break;
            case 191: send(PacketFestiveAction.ACTION_BUILD_PARKOUR, 1); break;
            case 192: send(PacketFestiveAction.ACTION_BUILD_PARKOUR, 2); break;
            case 193: send(PacketFestiveAction.ACTION_BUILD_PARKOUR, 3); break;
            case 20: send(PacketFestiveAction.ACTION_BUILD_ONLY_UP, 0); break;
            case 21: send(PacketFestiveAction.ACTION_STOP_SINGING, 0); break;
        }
    }

    private void send(int action, int param) {
        PacketHandler.INSTANCE.sendToServer(new PacketFestiveAction(action, param));
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawGradientRect(0, 0, this.width, this.height, 0xCC0D1B2A, 0xCC1B4332);
        this.drawCenteredString(this.fontRenderer, "§c❄ §f§lНОВОГОДНЕЕ МЕНЮ §c❄", this.width / 2, 16, 0xFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
