package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.A0;
import com.inmobi.media.C1164z0;
/* renamed from: com.inmobi.media.z0  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1164z0 implements InterfaceC1067s1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ A0 f23151a;

    public C1164z0(A0 a02) {
        this.f23151a = a02;
    }

    public static final void a(A0 this$0, byte b10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f21291a.a(this$0.f21293c, false, b10 == 1 ? (short) 78 : b10 == 2 ? (short) 79 : b10 == 3 ? (short) 80 : b10 == 4 ? (short) 81 : b10 == 5 ? (short) 5 : b10 == 6 ? (short) 77 : b10 == 7 ? (short) 31 : b10 == 8 ? (short) 27 : (short) 82);
    }

    public static final void a(A0 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f21291a.a(this$0.f21293c, true, (short) 0);
    }

    @Override // com.inmobi.media.InterfaceC1067s1
    public final void a(C0948k assetBatch, final byte b10) {
        kotlin.jvm.internal.r.g(assetBatch, "assetBatch");
        this.f23151a.f21298h.a(assetBatch, b10);
        A0 a02 = this.f23151a;
        InterfaceC0879f5 interfaceC0879f5 = a02.f21296f;
        if (interfaceC0879f5 != null) {
            String str = a02.f21294d;
            StringBuilder a10 = AbstractC0940j6.a(str, "access$getTAG$p(...)", "Notifying failure  to ad unit with placement ID (");
            a10.append(this.f23151a.f21293c);
            a10.append(')');
            ((C0894g5) interfaceC0879f5).b(str, a10.toString());
        }
        Handler handler = new Handler(Looper.getMainLooper());
        final A0 a03 = this.f23151a;
        handler.post(new Runnable() { // from class: af.b8
            @Override // java.lang.Runnable
            public final void run() {
                C1164z0.a(A0.this, b10);
            }
        });
    }

    @Override // com.inmobi.media.InterfaceC1067s1
    public final void a(C0948k assetBatch) {
        kotlin.jvm.internal.r.g(assetBatch, "assetBatch");
        this.f23151a.f21298h.a(assetBatch);
        A0 a02 = this.f23151a;
        InterfaceC0879f5 interfaceC0879f5 = a02.f21296f;
        if (interfaceC0879f5 != null) {
            String str = a02.f21294d;
            StringBuilder a10 = AbstractC0940j6.a(str, "access$getTAG$p(...)", "Notifying ad unit with placement ID (");
            a10.append(this.f23151a.f21293c);
            a10.append(')');
            ((C0894g5) interfaceC0879f5).a(str, a10.toString());
        }
        Handler handler = new Handler(Looper.getMainLooper());
        final A0 a03 = this.f23151a;
        handler.post(new Runnable() { // from class: af.c8
            @Override // java.lang.Runnable
            public final void run() {
                C1164z0.a(A0.this);
            }
        });
    }
}
