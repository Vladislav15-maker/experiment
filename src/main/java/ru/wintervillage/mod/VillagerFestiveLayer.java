package ru.wintervillage.mod;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber(modid=WinterVillage.MODID, value=Side.CLIENT)
public final class VillagerFestiveLayer {
    private VillagerFestiveLayer() {}
    @SubscribeEvent public static void render(RenderLivingEvent.Post event) {
        if (!(event.getEntity() instanceof EntityVillager)) return;
        EntityVillager villager = (EntityVillager) event.getEntity();
        net.minecraft.client.entity.EntityPlayerSP localPlayer = net.minecraft.client.Minecraft.getMinecraft().player;
        if (villager.isInvisible() || (localPlayer != null && villager.isInvisibleToPlayer(localPlayer))) return;
        int style = Math.floorMod(villager.getUniqueID().hashCode(), 3);
        float[][] colors = {{0.78F,0.10F,0.12F},{0.10F,0.48F,0.20F},{0.14F,0.30F,0.78F}};
        float[] c = colors[style];
        GlStateManager.pushMatrix();
        GlStateManager.disableLighting();
        GlStateManager.translate(event.getX(), event.getY(), event.getZ());
        String fabric = style == 0 ? "red" : (style == 1 ? "green" : "blue");
        int previousTexture = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);
        net.minecraft.client.Minecraft.getMinecraft().getTextureManager().bindTexture(new net.minecraft.util.ResourceLocation("textures/blocks/wool_colored_" + fabric + ".png"));
        GlStateManager.enableTexture2D();
        GlStateManager.color(1F,1F,1F,1F);
        texturedBox(-0.27D,0.91D,-0.16D,0.27D,1.34D,0.16D);
        GlStateManager.bindTexture(previousTexture);
        GlStateManager.disableTexture2D();
        box(-0.22D,1.27D,-0.17D,0.22D,1.34D,0.17D,0.96F,0.94F,0.84F);
        GlStateManager.pushMatrix();
        GlStateManager.rotate(180F-villager.rotationYawHead,0F,1F,0F);
        GlStateManager.disableCull();
        double brim = style == 1 ? 0.28D : 0.23D;
        double hatX = style == 2 ? 0.08D : 0D;
        double hatHeight = style == 1 ? 0.24D : (style == 2 ? 0.40D : 0.34D);
        double hatRadius = style == 1 ? 0.22D : 0.18D;
        box(-brim,1.53D,-brim,brim,1.59D,brim,c[0],c[1],c[2]);
        cone(hatX,1.58D,0D,hatRadius,hatHeight,c[0],c[1],c[2]);
        double pomY=1.58D+hatHeight;
        box(hatX-0.055D,pomY-0.04D,-0.055D,hatX+0.055D,pomY+0.07D,0.055D,0.96F,0.94F,0.84F);
        GlStateManager.enableCull();
        GlStateManager.popMatrix();
        GlStateManager.enableLighting();
        GlStateManager.enableTexture2D();
        GlStateManager.popMatrix();
        GlStateManager.color(1F,1F,1F,1F);
    }
    private static void texturedBox(double x1,double y1,double z1,double x2,double y2,double z2) {
        GL11.glBegin(GL11.GL_QUADS);
        GL11.glTexCoord2d(0,0); GL11.glVertex3d(x1,y1,z1); GL11.glTexCoord2d(0,1); GL11.glVertex3d(x1,y1,z2); GL11.glTexCoord2d(1,1); GL11.glVertex3d(x2,y1,z2); GL11.glTexCoord2d(1,0); GL11.glVertex3d(x2,y1,z1);
        GL11.glTexCoord2d(0,0); GL11.glVertex3d(x1,y2,z1); GL11.glTexCoord2d(1,0); GL11.glVertex3d(x2,y2,z1); GL11.glTexCoord2d(1,1); GL11.glVertex3d(x2,y2,z2); GL11.glTexCoord2d(0,1); GL11.glVertex3d(x1,y2,z2);
        GL11.glTexCoord2d(0,0); GL11.glVertex3d(x1,y1,z1); GL11.glTexCoord2d(1,0); GL11.glVertex3d(x2,y1,z1); GL11.glTexCoord2d(1,1); GL11.glVertex3d(x2,y2,z1); GL11.glTexCoord2d(0,1); GL11.glVertex3d(x1,y2,z1);
        GL11.glTexCoord2d(0,0); GL11.glVertex3d(x2,y1,z2); GL11.glTexCoord2d(1,0); GL11.glVertex3d(x1,y1,z2); GL11.glTexCoord2d(1,1); GL11.glVertex3d(x1,y2,z2); GL11.glTexCoord2d(0,1); GL11.glVertex3d(x2,y2,z2);
        GL11.glTexCoord2d(0,0); GL11.glVertex3d(x1,y1,z2); GL11.glTexCoord2d(1,0); GL11.glVertex3d(x1,y1,z1); GL11.glTexCoord2d(1,1); GL11.glVertex3d(x1,y2,z1); GL11.glTexCoord2d(0,1); GL11.glVertex3d(x1,y2,z2);
        GL11.glTexCoord2d(0,0); GL11.glVertex3d(x2,y1,z1); GL11.glTexCoord2d(1,0); GL11.glVertex3d(x2,y1,z2); GL11.glTexCoord2d(1,1); GL11.glVertex3d(x2,y2,z2); GL11.glTexCoord2d(0,1); GL11.glVertex3d(x2,y2,z1);
        GL11.glEnd();
    }
    private static void box(double x1,double y1,double z1,double x2,double y2,double z2,float r,float g,float b) {
        GlStateManager.color(r,g,b,1F);
        GL11.glBegin(GL11.GL_QUADS);
        GL11.glVertex3d(x1,y1,z1); GL11.glVertex3d(x1,y1,z2); GL11.glVertex3d(x2,y1,z2); GL11.glVertex3d(x2,y1,z1);
        GL11.glVertex3d(x1,y2,z1); GL11.glVertex3d(x2,y2,z1); GL11.glVertex3d(x2,y2,z2); GL11.glVertex3d(x1,y2,z2);
        GL11.glVertex3d(x1,y1,z1); GL11.glVertex3d(x2,y1,z1); GL11.glVertex3d(x2,y2,z1); GL11.glVertex3d(x1,y2,z1);
        GL11.glVertex3d(x2,y1,z2); GL11.glVertex3d(x1,y1,z2); GL11.glVertex3d(x1,y2,z2); GL11.glVertex3d(x2,y2,z2);
        GL11.glVertex3d(x1,y1,z2); GL11.glVertex3d(x1,y1,z1); GL11.glVertex3d(x1,y2,z1); GL11.glVertex3d(x1,y2,z2);
        GL11.glVertex3d(x2,y1,z1); GL11.glVertex3d(x2,y1,z2); GL11.glVertex3d(x2,y2,z2); GL11.glVertex3d(x2,y2,z1);
        GL11.glEnd();
    }
    private static void cone(double x,double y,double z,double radius,double height,float r,float g,float b) {
        GlStateManager.color(r,g,b,1F);
        GL11.glBegin(GL11.GL_TRIANGLES);
        for (int i=0;i<10;i++) {
            double a=i*Math.PI*2D/10D, n=(i+1)*Math.PI*2D/10D;
            GL11.glVertex3d(x,y+height,z);
            GL11.glVertex3d(x+Math.cos(a)*radius,y,z+Math.sin(a)*radius);
            GL11.glVertex3d(x+Math.cos(n)*radius,y,z+Math.sin(n)*radius);
        }
        GL11.glEnd();
    }
}
