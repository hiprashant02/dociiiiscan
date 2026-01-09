package com.inmobi.media;

import com.inmobi.media.RunnableC1035pb;
import java.util.Set;
/* renamed from: com.inmobi.media.pb  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC1035pb implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final C0990mb f22827a;

    /* renamed from: b  reason: collision with root package name */
    public final C1005nb f22828b;

    public RunnableC1035pb(C0990mb request, C1005nb c1005nb) {
        kotlin.jvm.internal.r.g(request, "request");
        this.f22827a = request;
        this.f22828b = c1005nb;
    }

    /* JADX WARN: Type inference failed for: r9v6, types: [kotlin.jvm.internal.s, jk.l] */
    public static final void a(RunnableC1035pb this$0, C1050qb response) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(response, "$response");
        C0990mb request = this$0.f22827a;
        request.getClass();
        kotlin.jvm.internal.r.g(response, "response");
        C0958k9 c0958k9 = request.f22734l;
        if (c0958k9 != null) {
            kotlin.jvm.internal.r.g(response, "response");
            kotlin.jvm.internal.r.g(response, "<this>");
            C0988m9 response2 = new C0988m9();
            byte[] value = response.f22853c;
            if (value != null) {
                kotlin.jvm.internal.r.g(value, "value");
                if (value.length == 0) {
                    response2.f22719b = new byte[0];
                } else {
                    byte[] bArr = new byte[value.length];
                    response2.f22719b = bArr;
                    System.arraycopy(value, 0, bArr, 0, value.length);
                }
            }
            response2.f22722e = response.f22852b;
            response2.f22721d = response.f22855e;
            response2.f22720c = response.f22851a;
            C0973l9 request2 = c0958k9.f22644a;
            kotlin.jvm.internal.r.g(response2, "response");
            kotlin.jvm.internal.r.g(request2, "request");
            c0958k9.f22645b.invoke(response2);
        }
        request.f22734l = null;
        Set set = AbstractC1020ob.f22806a;
        kotlin.jvm.internal.r.g(request, "request");
        try {
            AbstractC1020ob.f22806a.remove(request);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        EnumC0833c4 enumC0833c4;
        this.f22827a.getClass();
        int i10 = AbstractC0913h9.f22536a;
        final C1050qb a10 = AbstractC0913h9.a(this.f22827a, this.f22828b);
        C0928i9 c0928i9 = a10.f22851a;
        if (c0928i9 != null) {
            enumC0833c4 = c0928i9.f22567a;
        } else {
            enumC0833c4 = null;
        }
        if (enumC0833c4 != EnumC0833c4.f22317m) {
            P6 p62 = (P6) AbstractC0983m4.f22708d.getValue();
            Runnable runnable = new Runnable() { // from class: af.i6
                @Override // java.lang.Runnable
                public final void run() {
                    RunnableC1035pb.a(RunnableC1035pb.this, a10);
                }
            };
            p62.getClass();
            kotlin.jvm.internal.r.g(runnable, "runnable");
            p62.f21825a.post(runnable);
            this.f22827a.getClass();
        }
    }
}
