package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
/* compiled from: ResourceRecycler.java */
/* loaded from: classes.dex */
class w {

    /* renamed from: a  reason: collision with root package name */
    private boolean f9790a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f9791b = new Handler(Looper.getMainLooper(), new a());

    /* compiled from: ResourceRecycler.java */
    /* loaded from: classes.dex */
    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((t) message.obj).recycle();
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(t<?> tVar, boolean z10) {
        if (!this.f9790a && !z10) {
            this.f9790a = true;
            tVar.recycle();
            this.f9790a = false;
        }
        this.f9791b.obtainMessage(1, tVar).sendToTarget();
    }
}
