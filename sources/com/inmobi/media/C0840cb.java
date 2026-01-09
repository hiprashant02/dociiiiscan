package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.C0840cb;
/* renamed from: com.inmobi.media.cb  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0840cb {

    /* renamed from: a  reason: collision with root package name */
    public Ya f22351a;

    /* renamed from: b  reason: collision with root package name */
    public final long f22352b;

    public C0840cb(Ya view, long j10) {
        kotlin.jvm.internal.r.g(view, "view");
        this.f22351a = view;
        this.f22352b = j10;
    }

    public final void a() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: af.c5
            @Override // java.lang.Runnable
            public final void run() {
                C0840cb.a(C0840cb.this);
            }
        }, this.f22352b);
    }

    public static final void a(C0840cb this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        Ya ya2 = this$0.f22351a;
        if (ya2 != null) {
            InterfaceC0879f5 interfaceC0879f5 = ya2.f22137i;
            if (interfaceC0879f5 != null) {
                String str = Ya.P0;
                ((C0894g5) interfaceC0879f5).a(str, Wa.a(ya2, str, "TAG", "deferredDestroy "));
            }
            ya2.destroy();
        }
        this$0.f22351a = null;
    }
}
