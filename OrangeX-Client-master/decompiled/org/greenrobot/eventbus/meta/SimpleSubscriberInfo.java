package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.SubscriberMethod;
import org.greenrobot.eventbus.meta.AbstractSubscriberInfo;
import org.greenrobot.eventbus.meta.SubscriberMethodInfo;

public class SimpleSubscriberInfo
extends AbstractSubscriberInfo {
    private final SubscriberMethodInfo[] methodInfos;

    public SimpleSubscriberInfo(Class subscriberClass, boolean shouldCheckSuperclass, SubscriberMethodInfo[] methodInfos) {
        super(subscriberClass, null, shouldCheckSuperclass);
        this.methodInfos = methodInfos;
    }

    @Override
    public synchronized SubscriberMethod[] getSubscriberMethods() {
        int length = this.methodInfos.length;
        SubscriberMethod[] methods = new SubscriberMethod[length];
        for (int i = 0; i < length; ++i) {
            SubscriberMethodInfo info = this.methodInfos[i];
            methods[i] = this.createSubscriberMethod(info.methodName, info.eventType, info.threadMode, info.priority, info.sticky);
        }
        return methods;
    }
}
