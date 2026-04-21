package org.greenrobot.eventbus;

import java.util.logging.Level;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.PendingPost;
import org.greenrobot.eventbus.PendingPostQueue;
import org.greenrobot.eventbus.Poster;
import org.greenrobot.eventbus.Subscription;

final class BackgroundPoster
implements Runnable,
Poster {
    private final PendingPostQueue queue;
    private final EventBus eventBus;
    private volatile boolean executorRunning;

    BackgroundPoster(EventBus eventBus) {
        this.eventBus = eventBus;
        this.queue = new PendingPostQueue();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void enqueue(Subscription subscription, Object event) {
        PendingPost pendingPost = PendingPost.obtainPendingPost(subscription, event);
        BackgroundPoster backgroundPoster = this;
        synchronized (backgroundPoster) {
            this.queue.enqueue(pendingPost);
            if (!this.executorRunning) {
                this.executorRunning = true;
                this.eventBus.getExecutorService().execute(this);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public void run() {
        try {
            while (true) {
                if ((pendingPost = this.queue.poll(1000)) != null) ** GOTO lbl13
                var2_3 = this;
                // MONITORENTER : var2_3
                pendingPost = this.queue.poll();
                if (pendingPost == null) {
                    this.executorRunning = false;
                    // MONITOREXIT : var2_3
                    return;
                }
                // MONITOREXIT : var2_3
lbl13:
                // 2 sources

                this.eventBus.invokeSubscriber(pendingPost);
                continue;
                break;
            }
        }
        catch (InterruptedException e) {
            this.eventBus.getLogger().log(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e);
            return;
        }
        finally {
            this.executorRunning = false;
        }
    }
}
