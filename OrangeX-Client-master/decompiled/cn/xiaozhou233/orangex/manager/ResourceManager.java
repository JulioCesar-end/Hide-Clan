package cn.xiaozhou233.orangex.manager;

import java.io.File;
import lombok.Generated;

public class ResourceManager {
    private final File orangeXDir = new File(System.getProperty("user.home") + "/.orangex");
    private File altConfig = new File(this.orangeXDir, "alts.json");
    private File panelConfig = new File(this.orangeXDir, "panel.json");
    private File modulesConfig = new File(this.orangeXDir, "modules.json");

    @Generated
    public File getOrangeXDir() {
        return this.orangeXDir;
    }

    @Generated
    public File getAltConfig() {
        return this.altConfig;
    }

    @Generated
    public File getPanelConfig() {
        return this.panelConfig;
    }

    @Generated
    public File getModulesConfig() {
        return this.modulesConfig;
    }
}
