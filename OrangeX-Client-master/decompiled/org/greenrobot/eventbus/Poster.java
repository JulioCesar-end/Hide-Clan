package org.greenrobot.eventbus;

import org.greenrobot.eventbus.Subscription;

interface Poster {
    public void enqueue(Subscription var1, Object var2);
}
