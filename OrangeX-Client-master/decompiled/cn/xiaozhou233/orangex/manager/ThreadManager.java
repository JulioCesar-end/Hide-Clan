package cn.xiaozhou233.orangex.manager;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventTimerThread;
import lombok.Generated;

public class ThreadManager {
    private Thread timerThread;
    private volatile boolean running = false;
    private static final long TIMER_INTERVAL_MS = 10L;

    public void init() {
        if (this.running) {
            return;
        }
        this.running = true;
        this.timerThread = new Thread(() -> {
            while (this.running && !Thread.currentThread().isInterrupted()) {
                OrangeX.getInstance().getEventBus().post(new EventTimerThread());
                try {
                    Thread.sleep(10L);
                }
                catch (InterruptedException e) {
                    break;
                }
            }
        }, "OrangeX-Timer");
        this.timerThread.start();
        Runtime.getRuntime().addShutdownHook(new Thread(this::shutdown, "OrangeX-Timer-Shutdown"));
    }

    public void shutdown() {
        this.running = false;
        if (this.timerThread != null) {
            this.timerThread.interrupt();
        }
    }

    @Generated
    public Thread getTimerThread() {
        return this.timerThread;
    }

    @Generated
    public boolean isRunning() {
        return this.running;
    }
}
