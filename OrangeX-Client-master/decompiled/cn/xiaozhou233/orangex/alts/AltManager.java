package cn.xiaozhou233.orangex.alts;

import cn.xiaozhou233.gson.Gson;
import cn.xiaozhou233.gson.GsonBuilder;
import cn.xiaozhou233.gson.reflect.TypeToken;
import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.alts.Alt;
import cn.xiaozhou233.orangex.event.impl.EventTick;
import cn.xiaozhou233.orangex.ui.altmanager.GUIAltManager;
import cn.xiaozhou233.orangex.utils.SessionUtil;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.Session;
import org.greenrobot.eventbus.Subscribe;
import org.lwjgl.input.Keyboard;

public class AltManager {
    private Minecraft mc = Minecraft.getMinecraft();
    private List<Alt> alts = new ArrayList<Alt>();
    private File file;

    public void init() {
        OrangeX.getInstance().getEventBus().register(this);
        this.file = OrangeX.getInstance().getResourceManager().getAltConfig();
        this.load();
    }

    @Subscribe
    public void onTick(EventTick event) {
        if (!Keyboard.isKeyDown((int)54)) {
            return;
        }
        if (!(this.mc.currentScreen instanceof GuiMultiplayer)) {
            return;
        }
        this.mc.displayGuiScreen((GuiScreen)new GUIAltManager());
    }

    public void addAlt(Alt alt) {
        this.alts.add(alt);
        this.save();
    }

    public void removeAlt(String name) {
        this.alts.removeIf(alt -> alt.getName().equals(name));
        this.save();
    }

    public void removeAlt(Alt alt) {
        this.alts.remove(alt);
        this.save();
    }

    public Alt get(int index) {
        return this.alts.get(index);
    }

    public int size() {
        return this.alts.size();
    }

    public void save() {
        try {
            if (!this.file.getParentFile().exists()) {
                this.file.getParentFile().mkdirs();
            }
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            String json = gson.toJson(this.alts);
            try (FileWriter writer = new FileWriter(this.file);){
                writer.write(json);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void load() {
        try {
            if (!this.file.exists()) {
                return;
            }
            Gson gson = new Gson();
            Type listType = new TypeToken<List<Alt>>(){}.getType();
            try (FileReader reader = new FileReader(this.file);){
                List loaded = (List)gson.fromJson((Reader)reader, listType);
                if (loaded != null) {
                    this.alts = loaded;
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void login(Alt alt) {
        Session session = new Session(alt.getName(), alt.getUuid().toString(), alt.getAccessToken(), "mojang");
        SessionUtil.setSession(session);
        System.out.println("Logging in as " + alt.getName());
        System.out.println("UUID: " + alt.getUuid());
    }

    @Generated
    public List<Alt> getAlts() {
        return this.alts;
    }
}
