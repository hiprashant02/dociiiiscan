package com.pgl.ssdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
/* loaded from: classes3.dex */
public class a1 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    protected WeakReference<a> f40453a;

    /* loaded from: classes3.dex */
    public interface a {
        void a(Message message);
    }

    public a1(Looper looper, a aVar) {
        super(looper);
        if (aVar != null) {
            this.f40453a = new WeakReference<>(aVar);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar;
        WeakReference<a> weakReference = this.f40453a;
        if (weakReference != null && (aVar = weakReference.get()) != null && message != null) {
            aVar.a(message);
        }
    }
}
