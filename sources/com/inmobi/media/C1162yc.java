package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.C1162yc;
import java.util.HashMap;
/* renamed from: com.inmobi.media.yc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1162yc {

    /* renamed from: a  reason: collision with root package name */
    public final Q0 f23136a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f23137b;

    public C1162yc(Q0 timeOutInformer) {
        kotlin.jvm.internal.r.g(timeOutInformer, "timeOutInformer");
        this.f23136a = timeOutInformer;
        this.f23137b = new HashMap();
    }

    public final void a(final byte b10) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: af.a8
            @Override // java.lang.Runnable
            public final void run() {
                C1162yc.a(C1162yc.this, b10);
            }
        });
    }

    public static final void a(C1162yc this$0, byte b10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f23136a.a(b10);
    }
}
