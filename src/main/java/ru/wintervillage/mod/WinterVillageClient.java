package ru.wintervillage.mod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;
import java.io.IOException;

@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber(modid=WinterVillage.MODID, value=Side.CLIENT)
public final class WinterVillageClient {
    private static KeyBinding open;
    public static void setup() {
        open = new KeyBinding("key.wintervillage.open", Keyboard.KEY_ADD, "key.categories.wintervillage");
        ClientRegistry.registerKeyBinding(open);
    }
    @SubscribeEvent public static void registerModels(ModelRegistryEvent event) {
        register(WinterVillage.ornament, "ornament");
        register(WinterVillage.gift, "gift");
        register(WinterVillage.sparkle, "sparkler");
        register(WinterVillage.firKit, "fir_kit");
        register(WinterVillage.spruceKit, "spruce_kit");
        register(Item.getItemFromBlock(net.minecraftforge.fml.common.registry.ForgeRegistries.BLOCKS.getValue(new net.minecraft.util.ResourceLocation(WinterVillage.MODID, "ornament_block"))), "ornament_block");
    }
    private static void register(Item item, String id) {
        if (item != null) ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(WinterVillage.MODID + ":" + id, "inventory"));
    }
    @SubscribeEvent public static void key(InputEvent.KeyInputEvent event) {
        if(open != null && open.isPressed()) Minecraft.getMinecraft().displayGuiScreen(new PartyScreen());
    }
    public static class PartyScreen extends GuiScreen {
        private net.minecraft.client.gui.GuiTextField fireworksCount;
        public void initGui() {
            int x=width/2-95, y=height/2-88, w=190, h=20;
            buttonList.clear();
            buttonList.add(new GuiButton(0,x,y,w,h,"Позвать жителей"));
            buttonList.add(new GuiButton(1,x,y+23,w,h,"Танцевать"));
            buttonList.add(new GuiButton(2,x,y+46,w,h,"Рассредоточить жителей"));
            fireworksCount = new net.minecraft.client.gui.GuiTextField(9,fontRenderer,x,y+70,w,20);
            fireworksCount.setText("10"); fireworksCount.setMaxStringLength(2);
            buttonList.add(new GuiButton(3,x,y+94,w,h,"Запустить разноцветный салют"));
            buttonList.add(new GuiButton(4,x,y+117,w,h,"Отпустить жителей"));
            buttonList.add(new GuiButton(5,x,y+140,w,h,"Поговорить с жителем"));
        }
        protected void actionPerformed(GuiButton b) throws IOException {
            if(b.id==0) send("gather",0);
            if(b.id==1) send("dance",0);
            if(b.id==2) send("spread",0);
            if(b.id==3) {
                int amount;
                try { amount=Integer.parseInt(fireworksCount.getText()); } catch (NumberFormatException ex) { amount=1; }
                amount=Math.max(1,Math.min(32,amount));
                send("fireworks",amount);
            }
            if(b.id==4) send("release",0);
            if(b.id==5) send("talk",0);
            if(b.id!=3) mc.displayGuiScreen(null);
        }
        private void send(String a,int c) { WinterVillage.NETWORK.sendToServer(new WinterVillage.ActionMessage(a,c)); }
        @Override protected void keyTyped(char typedChar, int keyCode) throws IOException {
            if (!fireworksCount.textboxKeyTyped(typedChar,keyCode)) super.keyTyped(typedChar,keyCode);
        }
        @Override protected void mouseClicked(int x,int y,int button) throws IOException {
            super.mouseClicked(x,y,button); fireworksCount.mouseClicked(x,y,button);
        }
        public void drawScreen(int mouseX,int mouseY,float partialTicks) {
            drawDefaultBackground(); drawCenteredString(fontRenderer,"Зимний праздник",width/2,height/2-110,0xFFFFFF);
            drawString(fontRenderer,"Количество запусков (1–32):",width/2-95,height/2-35,0xDDDDDD);
            fireworksCount.drawTextBox();
            drawCenteredString(fontRenderer,"Откройте меню снова клавишей + на NumPad",width/2,height/2+164,0xBBBBBB);
            super.drawScreen(mouseX,mouseY,partialTicks);
        }
        @Override public boolean doesGuiPauseGame() { return false; }
    }
}
