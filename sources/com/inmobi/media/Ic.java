package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.Ic;
/* loaded from: classes4.dex */
public abstract class Ic extends E1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ic(Q0 obj, byte b10) {
        super(obj);
        kotlin.jvm.internal.r.g(obj, "obj");
    }

    public static final void a(Ic this$0, Object obj) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.a(obj);
    }

    public abstract void a(Object obj);

    public final void b(final Object obj) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: af.m0
            @Override // java.lang.Runnable
            public final void run() {
                Ic.a(Ic.this, obj);
            }
        });
    }
}
