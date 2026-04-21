package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.SubscriberMethod;

public interface SubscriberInfo {
    public Class<?> getSubscriberClass();

    public SubscriberMethod[] getSubscriberMethods();

    public SubscriberInfo getSuperSubscriberInfo();

    public boolean shouldCheckSuperclass();
}
