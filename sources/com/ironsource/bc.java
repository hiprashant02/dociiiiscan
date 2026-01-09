package com.ironsource;

import android.os.Handler;
import android.os.HandlerThread;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public final class bc extends HandlerThread {

    /* renamed from: a  reason: collision with root package name */
    private Handler f23709a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc(String name) {
        super(name);
        kotlin.jvm.internal.r.g(name, "name");
    }

    public final void a() {
        this.f23709a = new Handler(getLooper());
    }

    public final void a(Runnable task) {
        kotlin.jvm.internal.r.g(task, "task");
        Handler handler = this.f23709a;
        if (handler != null) {
            handler.post(task);
        }
    }
}
