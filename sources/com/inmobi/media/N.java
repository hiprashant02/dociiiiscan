package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public final class N {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f21733a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21734b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f21735c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f21736d;

    /* renamed from: e  reason: collision with root package name */
    public final String f21737e;

    /* renamed from: f  reason: collision with root package name */
    public InterfaceC0879f5 f21738f;

    public N(WeakReference adUnitEventListener, String adtype, boolean z10) {
        kotlin.jvm.internal.r.g(adUnitEventListener, "adUnitEventListener");
        kotlin.jvm.internal.r.g(adtype, "adtype");
        this.f21733a = adUnitEventListener;
        this.f21734b = adtype;
        this.f21735c = z10;
        this.f21736d = new AtomicBoolean(false);
        this.f21737e = String.valueOf(kotlin.jvm.internal.g0.b(N.class).e());
    }

    public final void a(C1064rc c1064rc) {
        C1078sc c1078sc;
        AtomicBoolean atomicBoolean;
        if (this.f21736d.getAndSet(true)) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21738f;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).c(this.f21737e, "skipping as Impression is already Called");
            }
            if (c1064rc != null) {
                S0 s02 = c1064rc.f22898a;
                if (s02 == null || (c1078sc = s02.f21944b) == null || (atomicBoolean = c1078sc.f22924a) == null || !atomicBoolean.getAndSet(true)) {
                    c1064rc.a().put("networkType", E3.q());
                    c1064rc.a().put("errorCode", (short) 2179);
                    LinkedHashMap a10 = c1064rc.a();
                    C0931ic c0931ic = C0931ic.f22580a;
                    C0931ic.b("AdImpressionSuccessful", a10, EnumC0991mc.f22736a);
                    return;
                }
                return;
            }
            return;
        }
        Pb pb2 = Pb.f21848a;
        String str = this.f21734b;
        Boolean valueOf = Boolean.valueOf(this.f21735c);
        pb2.getClass();
        Pb.a(str, valueOf);
        E0 e02 = (E0) this.f21733a.get();
        if (e02 == null) {
            if (c1064rc != null) {
                c1064rc.c();
            }
        } else {
            e02.a(c1064rc);
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21738f;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).a(this.f21737e, "==== CHECKPOINT REACHED - IMPRESSION FIRED ====");
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f21738f;
        if (interfaceC0879f53 != null) {
            ((C0894g5) interfaceC0879f53).b();
        }
    }
}
