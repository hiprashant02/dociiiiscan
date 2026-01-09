package com.inmobi.media;

import android.os.Debug;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
/* renamed from: com.inmobi.media.a  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0798a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0813b f22217a;

    public RunnableC0798a(C0813b c0813b) {
        this.f22217a = c0813b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f22217a.f22252d.get()) {
            if (this.f22217a.f22254f.hasMessages(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT)) {
                this.f22217a.f22254f.removeMessages(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT);
                this.f22217a.getClass();
                if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && this.f22217a.f22253e.get()) {
                    StackTraceElement[] a10 = C0813b.a(this.f22217a);
                    A3 a32 = this.f22217a.f23153a;
                    kotlin.jvm.internal.r.d(a10);
                    a32.a(new zd(a10));
                }
            }
            this.f22217a.f22253e.getAndSet(true);
            this.f22217a.f22254f.sendEmptyMessage(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT);
        }
    }
}
