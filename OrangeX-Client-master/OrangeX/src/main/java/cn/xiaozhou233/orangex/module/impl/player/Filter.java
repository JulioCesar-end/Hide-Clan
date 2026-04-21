package cn.xiaozhou233.orangex.module.impl.player;

import cn.xiaozhou233.orangex.event.impl.EventTick;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.NumberValue;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import org.greenrobot.eventbus.Subscribe;

public class Filter extends Module {
    private final NumberValue delay = new NumberValue("Delay", "Drop delay in ms", 100.0, 0.0, 1000.0, 10.0);
    private final NumberValue percentage = new NumberValue("Percentage", "Armor durability percentage", 20.0, 0.0, 100.0, 1.0);
    private long lastDrop = 0L;

    public Filter() {
        super("Filter", ModuleCategory.HIDDEN);
        addValue(delay);
        addValue(percentage);
    }

    @Subscribe
    public void onTick(EventTick event) {
        if (this.mc.thePlayer == null || !(this.mc.currentScreen instanceof GuiInventory)) {
            return;
        }
        
        if (System.currentTimeMillis() - this.lastDrop < this.delay.getValue().longValue()) {
            return;
        }
        
        for (int i = 0; i < 45; ++i) {
            // Skip armor slots (5-8)
            if (i >= 5 && i <= 8) continue;
            
            ItemStack stack = this.mc.thePlayer.inventoryContainer.getSlot(i).getStack();
            if (stack == null || !(stack.getItem() instanceof ItemArmor)) continue;
            
            double durability = this.getDurability(stack);
            if (durability <= this.percentage.getValue()) {
                this.dropItem(i);
                this.lastDrop = System.currentTimeMillis();
                break;
            }
        }
    }

    private double getDurability(ItemStack stack) {
        if (!stack.isItemStackDamageable()) {
            return 100.0;
        }
        return (double) (stack.getMaxDamage() - stack.getItemDamage()) * 100.0 / (double) stack.getMaxDamage();
    }

    private void dropItem(int slot) {
        this.mc.playerController.windowClick(
            this.mc.thePlayer.inventoryContainer.windowId, 
            slot, 
            1, 
            4, 
            this.mc.thePlayer
        );
    }
}
