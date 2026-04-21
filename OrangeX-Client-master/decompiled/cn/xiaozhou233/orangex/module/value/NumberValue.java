package cn.xiaozhou233.orangex.module.value;

import cn.xiaozhou233.orangex.module.value.Value;
import lombok.Generated;

public class NumberValue
extends Value<Double> {
    private final double min;
    private final double max;
    private final double increment;

    public NumberValue(String name, String description, Double defaultValue, double min, double max, double increment) {
        super(name, description, defaultValue);
        this.min = min;
        this.max = max;
        this.increment = increment;
    }

    @Override
    public Class<Double> getValueClass() {
        return Double.class;
    }

    @Generated
    public double getMin() {
        return this.min;
    }

    @Generated
    public double getMax() {
        return this.max;
    }

    @Generated
    public double getIncrement() {
        return this.increment;
    }
}
