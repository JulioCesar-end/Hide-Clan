package cn.xiaozhou233.orangex.ui.clickgui.utils;

public class Animation {
    private final Easing easing;
    private final long duration;
    private double value = 0.0;
    private double target = 0.0;
    private long startTime = 0;
    private boolean running = false;

    public Animation(Easing easing, long durationMs) {
        this.easing = easing;
        this.duration = durationMs;
    }

    public void run(double targetValue) {
        if (this.target != targetValue) {
            this.target = targetValue;
            this.startTime = System.currentTimeMillis();
            this.running = true;
        }

        if (running) {
            long elapsed = System.currentTimeMillis() - startTime;
            double progress = Math.min(1.0, (double) elapsed / duration);
            double easedProgress = easing.apply(progress);
            
            double oldValue = this.value;
            this.value = oldValue + (target - oldValue) * easedProgress;

            if (progress >= 1.0) {
                this.value = target;
                this.running = false;
            }
        }
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
        this.target = value;
        this.running = false;
    }
}
