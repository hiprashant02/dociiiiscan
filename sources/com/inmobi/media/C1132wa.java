package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.media.C1132wa;
import com.ironsource.io;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import s2.j;
/* renamed from: com.inmobi.media.wa  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1132wa {

    /* renamed from: a  reason: collision with root package name */
    public C0854da f23091a;

    /* renamed from: b  reason: collision with root package name */
    public com.android.billingclient.api.a f23092b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicInteger f23093c = new AtomicInteger(0);

    /* renamed from: d  reason: collision with root package name */
    public final C0899ga f23094d = new C0899ga();

    /* renamed from: e  reason: collision with root package name */
    public final int f23095e = 2;

    public static final void a(com.android.billingclient.api.d dVar, List list) {
        kotlin.jvm.internal.r.g(dVar, "<anonymous parameter 0>");
    }

    public static final void b(com.android.billingclient.api.d dVar, List list) {
        kotlin.jvm.internal.r.g(dVar, "<anonymous parameter 0>");
    }

    public static com.android.billingclient.api.a b(Context context) {
        try {
            return com.android.billingclient.api.a.f(context).c(com.android.billingclient.api.e.c().b().a()).d(new s2.i() { // from class: af.o7
                @Override // s2.i
                public final void a(com.android.billingclient.api.d dVar, List list) {
                    C1132wa.b(dVar, list);
                }
            }).a();
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return null;
        } catch (NoClassDefFoundError e11) {
            C1127w5 c1127w52 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e11);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            return null;
        }
    }

    public final void a(Context context, C0854da onComplete) {
        boolean K;
        boolean K2;
        jk.l c1118va;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(onComplete, "onComplete");
        try {
            this.f23091a = onComplete;
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            kotlin.jvm.internal.r.f(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            String string = bundle != null ? bundle.getString("com.google.android.play.billingclient.version") : null;
            if (string != null) {
                K = kotlin.text.u.K(string, "6", false, 2, null);
                if (!K) {
                    K2 = kotlin.text.u.K(string, io.f24811e, false, 2, null);
                    if (K2) {
                        c1118va = new C1104ua(this);
                    } else {
                        c1118va = new C1118va(this);
                    }
                } else {
                    c1118va = new C1090ta(this);
                }
                com.android.billingclient.api.a aVar = (com.android.billingclient.api.a) c1118va.invoke(context);
                if (aVar == null) {
                    a(new C0929ia((short) 2233), (C0899ga) null);
                    return;
                }
                this.f23092b = aVar;
                C1076sa onComplete2 = new C1076sa(this);
                kotlin.jvm.internal.r.g(onComplete2, "onComplete");
                com.android.billingclient.api.a aVar2 = this.f23092b;
                if (aVar2 != null) {
                    aVar2.i(new C1049qa(this, onComplete2));
                    return;
                }
                return;
            }
            a(new C0929ia((short) 2236), (C0899ga) null);
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            a(new C0929ia((short) 2237), (C0899ga) null);
        }
    }

    public static final void b(final C1132wa this$0, final jk.l onComplete, com.android.billingclient.api.d dVar, List purchasesResult) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(onComplete, "$onComplete");
        kotlin.jvm.internal.r.g(dVar, "<anonymous parameter 0>");
        kotlin.jvm.internal.r.g(purchasesResult, "purchasesResult");
        C0899ga c0899ga = this$0.f23094d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : purchasesResult) {
            Purchase purchase = (Purchase) obj;
            if (purchase.c() == 1 && purchase.f()) {
                arrayList.add(obj);
            }
        }
        c0899ga.f22499b = arrayList.size();
        Kb.a(new Runnable() { // from class: af.s7
            @Override // java.lang.Runnable
            public final void run() {
                C1132wa.b(jk.l.this, this$0);
            }
        });
    }

    public static final void b(jk.l onComplete, C1132wa this$0) {
        kotlin.jvm.internal.r.g(onComplete, "$onComplete");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        onComplete.invoke(this$0.f23094d);
    }

    public final void a(AbstractC0974la abstractC0974la, C0899ga c0899ga) {
        AbstractC0989ma.a(abstractC0974la);
        C0854da c0854da = this.f23091a;
        if (c0854da != null) {
            c0854da.invoke(c0899ga);
        }
    }

    public static com.android.billingclient.api.a a(Context context) {
        try {
            return com.android.billingclient.api.a.f(context).b().d(new s2.i() { // from class: af.t7
                @Override // s2.i
                public final void a(com.android.billingclient.api.d dVar, List list) {
                    C1132wa.a(dVar, list);
                }
            }).a();
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return null;
        } catch (NoClassDefFoundError e11) {
            C1127w5 c1127w52 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e11);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            return null;
        }
    }

    public final void a(final C1062ra onComplete) {
        kotlin.jvm.internal.r.g(onComplete, "onComplete");
        j.a a10 = s2.j.a();
        kotlin.jvm.internal.r.f(a10, "newBuilder(...)");
        a10.b("inapp");
        j.a a11 = s2.j.a();
        kotlin.jvm.internal.r.f(a11, "newBuilder(...)");
        a11.b("subs");
        com.android.billingclient.api.a aVar = this.f23092b;
        if (aVar != null) {
            aVar.h(a10.a(), new s2.h() { // from class: af.p7
                @Override // s2.h
                public final void a(com.android.billingclient.api.d dVar, List list) {
                    C1132wa.a(C1132wa.this, onComplete, dVar, list);
                }
            });
        }
        com.android.billingclient.api.a aVar2 = this.f23092b;
        if (aVar2 != null) {
            aVar2.h(a11.a(), new s2.h() { // from class: af.q7
                @Override // s2.h
                public final void a(com.android.billingclient.api.d dVar, List list) {
                    C1132wa.b(C1132wa.this, onComplete, dVar, list);
                }
            });
        }
    }

    public static final void a(final C1132wa this$0, final jk.l onComplete, com.android.billingclient.api.d dVar, List purchasesResult) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(onComplete, "$onComplete");
        kotlin.jvm.internal.r.g(dVar, "<anonymous parameter 0>");
        kotlin.jvm.internal.r.g(purchasesResult, "purchasesResult");
        C0899ga c0899ga = this$0.f23094d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : purchasesResult) {
            Purchase purchase = (Purchase) obj;
            if (purchase.c() == 1 && purchase.f()) {
                arrayList.add(obj);
            }
        }
        c0899ga.f22498a = arrayList.size();
        Kb.a(new Runnable() { // from class: af.r7
            @Override // java.lang.Runnable
            public final void run() {
                C1132wa.a(jk.l.this, this$0);
            }
        });
    }

    public static final void a(jk.l onComplete, C1132wa this$0) {
        kotlin.jvm.internal.r.g(onComplete, "$onComplete");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        onComplete.invoke(this$0.f23094d);
    }
}
