package ru.wintervillage.mod;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Mod(modid = WinterVillage.MODID, name = "Winter Village", version = "1.0.0", acceptedMinecraftVersions = "[1.12.2]")
@Mod.EventBusSubscriber(modid = WinterVillage.MODID)
public class WinterVillage {
    public static final String MODID = "wintervillage";
    @Mod.Instance(MODID) public static WinterVillage INSTANCE;
    @net.minecraftforge.fml.common.SidedProxy(clientSide="ru.wintervillage.mod.ClientProxy", serverSide="ru.wintervillage.mod.CommonProxy") public static CommonProxy proxy;
    public static final SimpleNetworkWrapper NETWORK = NetworkRegistry.INSTANCE.newSimpleChannel(MODID);
    public static Item ornament, gift, sparkle, firKit, spruceKit;
    private static final Map<UUID, String> VILLAGER_MODE = new HashMap<>();
    private static final Map<UUID, Integer> FIREWORKS = new HashMap<>();

    @Mod.EventHandler public void preInit(FMLPreInitializationEvent event) {
        NETWORK.registerMessage(ActionHandler.class, ActionMessage.class, 0, Side.SERVER);
        MinecraftForge.EVENT_BUS.register(this);
    }
    @SubscribeEvent public static void registerItems(RegistryEvent.Register<Item> e) {
        ornament = new Item().setRegistryName(MODID, "ornament").setUnlocalizedName(MODID + ".ornament").setCreativeTab(CreativeTabs.DECORATIONS);
        gift = new Item().setRegistryName(MODID, "gift").setUnlocalizedName(MODID + ".gift").setCreativeTab(CreativeTabs.MISC);
        sparkle = new Item().setRegistryName(MODID, "sparkler").setUnlocalizedName(MODID + ".sparkler").setCreativeTab(CreativeTabs.MISC).setMaxStackSize(16);
        firKit = new ItemTreeKit("fir_kit", true);
        spruceKit = new ItemTreeKit("spruce_kit", false);
        e.getRegistry().registerAll(ornament, gift, sparkle, firKit, spruceKit);
    }
    @SubscribeEvent public static void registerBlocks(RegistryEvent.Register<Block> e) {
        e.getRegistry().register(new Block(Material.CLOTH).setHardness(0.4F).setCreativeTab(CreativeTabs.DECORATIONS).setRegistryName(MODID, "ornament_block").setUnlocalizedName(MODID + ".ornament_block"));
    }
    @SubscribeEvent public static void registerItemBlocks(RegistryEvent.Register<Item> e) {
        Block b = ForgeRegistries.BLOCKS.getValue(new ResourceLocation(MODID, "ornament_block"));
        if (b != null) e.getRegistry().register(new ItemBlock(b).setRegistryName(b.getRegistryName()).setCreativeTab(CreativeTabs.DECORATIONS));
    }
    @Mod.EventHandler public void init(FMLInitializationEvent e) {
        proxy.init();
        GameRegistry.addShapedRecipe(new ResourceLocation(MODID, "ornament_recipe"), null, new ItemStack(ornament, 4), new Object[]{" G ","GRG"," G ",'G', Blocks.GLASS_PANE,'R', Blocks.REDSTONE_BLOCK});
        GameRegistry.addShapedRecipe(new ResourceLocation(MODID, "ornament_block_recipe"), null, new ItemStack(ForgeRegistries.BLOCKS.getValue(new ResourceLocation(MODID, "ornament_block"))), new Object[]{"WWW","WWW","WWW",'W', new ItemStack(Blocks.WOOL,1,14)});
        GameRegistry.addShapedRecipe(new ResourceLocation(MODID, "sparkler_recipe"), null, new ItemStack(sparkle, 4), new Object[]{"G","S","P",'G', net.minecraft.init.Items.GLOWSTONE_DUST,'S', net.minecraft.init.Items.STICK,'P', net.minecraft.init.Items.PAPER});
        GameRegistry.addShapedRecipe(new ResourceLocation(MODID, "gift_recipe"), null, new ItemStack(gift), new Object[]{"PPP","PWP","PPP",'P', net.minecraft.init.Items.PAPER,'W', Blocks.WOOL});
        GameRegistry.addShapedRecipe(new ResourceLocation(MODID, "fir_kit_recipe"), null, new ItemStack(firKit), new Object[]{"SGS","SRS","SWS",'S', new ItemStack(Blocks.SAPLING,1,1),'G', net.minecraft.init.Items.GLOWSTONE_DUST,'R', new ItemStack(Blocks.WOOL,1,14),'W', new ItemStack(Blocks.LOG,1,1)});
        GameRegistry.addShapedRecipe(new ResourceLocation(MODID, "spruce_kit_recipe"), null, new ItemStack(spruceKit), new Object[]{" S ","SGS","SRS",'S', new ItemStack(Blocks.SAPLING,1,1),'G', net.minecraft.init.Items.GLOWSTONE_DUST,'R', new ItemStack(Blocks.WOOL,1,14)});
    }

    public static class ActionMessage implements IMessage {
        String action; int count;
        public ActionMessage() {}
        public ActionMessage(String a, int c) { action=a; count=c; }
        public void toBytes(io.netty.buffer.ByteBuf b) { ByteBufUtils.writeUTF8String(b, action); b.writeInt(count); }
        public void fromBytes(io.netty.buffer.ByteBuf b) { action=ByteBufUtils.readUTF8String(b); count=b.readInt(); }
    }
    public static class ActionHandler implements IMessageHandler<ActionMessage, IMessage> {
        public IMessage onMessage(ActionMessage m, MessageContext c) {
            EntityPlayerMP p=c.getServerHandler().player;
            p.getServerWorld().addScheduledTask(() -> runAction(p,m.action,m.count));
            return null;
        }
    }
    private static void runAction(EntityPlayer p, String action, int count) {
        World w=p.world; BlockPos center=p.getPosition();
        if ("gather".equals(action)) {
            int n=0;
            for (EntityVillager v : w.getEntitiesWithinAABB(EntityVillager.class,p.getEntityBoundingBox().grow(48))) {
                v.setRevengeTarget(null); v.getNavigator().tryMoveToEntityLiving(p,0.9D); VILLAGER_MODE.put(v.getUniqueID(), "follow"); n++;
            }
            p.sendMessage(new TextComponentString("§aЖители идут к вам: " + n));
        } else if ("dance".equals(action) || "spread".equals(action)) {
            int i=0;
            for (EntityVillager v : w.getEntitiesWithinAABB(EntityVillager.class,p.getEntityBoundingBox().grow(48))) {
                double angle=(i++ * 2.39996D); double radius=2.0D + w.rand.nextDouble()*2.0D;
                BlockPos target=center.add(Math.cos(angle)*radius,0,Math.sin(angle)*radius);
                v.getNavigator().tryMoveToXYZ(target.getX(),target.getY(),target.getZ(),0.75D);
                VILLAGER_MODE.put(v.getUniqueID(), "spread".equals(action) ? "party" : "dance");
            }
            p.sendMessage(new TextComponentString("§eПраздник начинается!"));
        } else if ("release".equals(action)) {
            for (EntityVillager v : w.getEntitiesWithinAABB(EntityVillager.class,p.getEntityBoundingBox().grow(48))) {
                VILLAGER_MODE.remove(v.getUniqueID()); v.getNavigator().clearPath();
            }
            p.sendMessage(new TextComponentString("§7Жители вернулись к своим делам."));
        } else if ("fireworks".equals(action)) {
            FIREWORKS.put(p.getUniqueID(), Math.max(1, Math.min(32,count)));
            p.sendMessage(new TextComponentString("§dЗапущена серия фейерверков: " + FIREWORKS.get(p.getUniqueID())));
        } else if ("talk".equals(action)) {
            String[] lines={"Скоро Новый год!", "Пусть в доме будет тепло и уютно.", "Я украсил площадь гирляндами!", "Слышал? Санта уже в пути!", "С праздником! Возьми подарок."};
            List<EntityVillager> villagers=w.getEntitiesWithinAABB(EntityVillager.class,p.getEntityBoundingBox().grow(6));
            if(villagers.isEmpty()) p.sendMessage(new TextComponentString("§7Поблизости нет жителей."));
            else { EntityVillager v=villagers.get(0); p.sendMessage(new TextComponentString("§fЖитель: §e"+lines[w.rand.nextInt(lines.length)])); }
        }
    }
    @SubscribeEvent public void villagerTick(LivingEvent.LivingUpdateEvent e) {
        if (!(e.getEntityLiving() instanceof EntityVillager) || e.getEntityLiving().world.isRemote) return;
        EntityVillager v=(EntityVillager)e.getEntityLiving();
        if ("dance".equals(VILLAGER_MODE.get(v.getUniqueID()))) {
            int rhythm=9+Math.floorMod(v.getUniqueID().hashCode(),15);
            int phase=Math.floorMod(v.getUniqueID().hashCode(),rhythm);
            if ((v.ticksExisted+phase)%rhythm==0) {
                if(v.world.rand.nextInt(3)==0) v.getJumpHelper().setJumping();
                v.rotationYawHead += v.world.rand.nextBoolean()?35F:-35F;
                if(v.world instanceof WorldServer) ((WorldServer)v.world).spawnParticle(EnumParticleTypes.FIREWORKS_SPARK,v.posX,v.posY+1,v.posZ,2,0.15,0.2,0.15,0.01);
            }
        }
    }
    @SubscribeEvent public void fireworksTick(net.minecraftforge.fml.common.gameevent.TickEvent.PlayerTickEvent event) {
        EntityPlayer player = event.player;
        if (event.phase != net.minecraftforge.fml.common.gameevent.TickEvent.Phase.END || player.world.isRemote) return;
        Integer remaining = FIREWORKS.get(player.getUniqueID());
        if (remaining == null || remaining <= 0 || player.ticksExisted % 12 != 0) return;
        spawnFirework(player, remaining);
        if (remaining == 1) FIREWORKS.remove(player.getUniqueID());
        else FIREWORKS.put(player.getUniqueID(), remaining - 1);
    }
    private static void spawnFirework(EntityPlayer player, int sequence) {
        net.minecraft.item.ItemStack rocket = new net.minecraft.item.ItemStack(net.minecraft.init.Items.FIREWORKS);
        net.minecraft.nbt.NBTTagCompound firework = new net.minecraft.nbt.NBTTagCompound();
        firework.setByte("Flight", (byte)(1 + player.world.rand.nextInt(3)));
        net.minecraft.nbt.NBTTagCompound explosion = new net.minecraft.nbt.NBTTagCompound();
        explosion.setByte("Type", (byte)(sequence % 5));
        explosion.setBoolean("Trail", true);
        explosion.setBoolean("Flicker", sequence % 2 == 0);
        int[] palette = {0xD92828,0xF2C230,0x249B55,0x3C78D8,0xB94ED1,0xFFFFFF};
        explosion.setIntArray("Colors", new int[]{palette[player.world.rand.nextInt(palette.length)], palette[player.world.rand.nextInt(palette.length)]});
        explosion.setIntArray("FadeColors", new int[]{0xFFFFFF,0xF2C230});
        net.minecraft.nbt.NBTTagList explosions = new net.minecraft.nbt.NBTTagList();
        explosions.appendTag(explosion);
        firework.setTag("Explosions", explosions);
        net.minecraft.nbt.NBTTagCompound root = new net.minecraft.nbt.NBTTagCompound();
        root.setTag("Fireworks", firework);
        rocket.setTagCompound(root);
        net.minecraft.entity.item.EntityFireworkRocket entity = new net.minecraft.entity.item.EntityFireworkRocket(player.world, player.posX, player.posY + 0.8D, player.posZ, rocket);
        player.world.spawnEntity(entity);
    }
    @SubscribeEvent public void giftVillager(PlayerInteractEvent.EntityInteract e) {
        if (!(e.getTarget() instanceof EntityVillager) || e.getItemStack().getItem()!=gift) return;
        e.setCanceled(true);
        if (e.getEntityPlayer().world.isRemote) return;
        EntityVillager v=(EntityVillager)e.getTarget();
        e.getItemStack().shrink(1);
        e.getEntityPlayer().sendMessage(new TextComponentString("§eЖитель: §f"+(v.world.rand.nextBoolean()?"Спасибо за подарок! Счастливого Нового года!":"Огромное спасибо! Вот тебе изумруд в ответ.")));
        if(v.world.rand.nextBoolean()) v.entityDropItem(new ItemStack(net.minecraft.init.Items.EMERALD),1);
    }
}
