package cn.xiaozhou233.orangex.module.value;

public class StringValue extends Value<String> {
    
    public StringValue(String name, String description, String value) {
        super(name, description, value);
    }

    @Override
    public Class<String> getValueClass() {
        return String.class;
    }
}
