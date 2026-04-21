package cn.yapeteam.ymixin;

public interface Logger {
    public void error(String var1, Object ... var2);

    public void info(String var1, Object ... var2);

    public void warn(String var1, Object ... var2);

    public void success(String var1, Object ... var2);

    public void exception(Throwable var1);
}
