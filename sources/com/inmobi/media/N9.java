package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.ListIterator;
/* loaded from: classes4.dex */
public final class N9 extends Ic {

    /* renamed from: d  reason: collision with root package name */
    public final C0903h f21763d;

    /* renamed from: e  reason: collision with root package name */
    public final C1136x0 f21764e;

    /* renamed from: f  reason: collision with root package name */
    public InMobiAdRequestStatus f21765f;

    /* renamed from: g  reason: collision with root package name */
    public final InterfaceC0879f5 f21766g;

    /* renamed from: h  reason: collision with root package name */
    public final WeakReference f21767h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N9(Q0 adUnit, C0903h ad2, C1136x0 adSet, InMobiAdRequestStatus status, InterfaceC0879f5 interfaceC0879f5) {
        super(adUnit, (byte) 1);
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(adSet, "adSet");
        kotlin.jvm.internal.r.g(status, "status");
        this.f21763d = ad2;
        this.f21764e = adSet;
        this.f21765f = status;
        this.f21766g = interfaceC0879f5;
        this.f21767h = new WeakReference(adUnit);
    }

    @Override // com.inmobi.media.Ic
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        a(((Boolean) obj).booleanValue());
    }

    @Override // com.inmobi.media.E1
    public final void c() {
        super.c();
        this.f21765f = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY);
        a(false);
    }

    public final void a(boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21766g;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("ParseAdResponseWorker", "onComplete result - " + z10);
        }
        Q0 q02 = (Q0) this.f21767h.get();
        if (q02 != null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21766g;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).c("ParseAdResponseWorker", "updating vitals in logger");
            }
            q02.a(z10, this.f21765f);
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f21766g;
        if (interfaceC0879f53 != null) {
            ((C0894g5) interfaceC0879f53).b("ParseAdResponseWorker", "onComplete - adunit is null");
        }
    }

    @Override // com.inmobi.media.E1
    public final void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21766g;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("ParseAdResponseWorker", "execute task");
        }
        Q0 q02 = (Q0) this.f21767h.get();
        if (q02 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21766g;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b("ParseAdResponseWorker", "adUnit is null. fail.");
            }
            b(Boolean.FALSE);
        } else if (this.f21764e.n()) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21766g;
            if (interfaceC0879f53 != null) {
                ((C0894g5) interfaceC0879f53).c("ParseAdResponseWorker", "parsing for ad pods");
            }
            LinkedList<C0903h> f10 = this.f21764e.f();
            C0903h first = f10.getFirst();
            kotlin.jvm.internal.r.d(first);
            if (q02.a(first, 0, true)) {
                InterfaceC0879f5 interfaceC0879f54 = this.f21766g;
                if (interfaceC0879f54 != null) {
                    ((C0894g5) interfaceC0879f54).c("ParseAdResponseWorker", "parse success for ad index 0");
                }
                ListIterator<C0903h> listIterator = f10.listIterator(1);
                kotlin.jvm.internal.r.f(listIterator, "listIterator(...)");
                while (listIterator.hasNext()) {
                    C0903h next = listIterator.next();
                    if (!q02.a(next, f10.indexOf(next), false)) {
                        InterfaceC0879f5 interfaceC0879f55 = this.f21766g;
                        if (interfaceC0879f55 != null) {
                            ((C0894g5) interfaceC0879f55).b("ParseAdResponseWorker", "parseAdResponse fail for index - " + f10.indexOf(next));
                        }
                        listIterator.remove();
                    } else {
                        InterfaceC0879f5 interfaceC0879f56 = this.f21766g;
                        if (interfaceC0879f56 != null) {
                            ((C0894g5) interfaceC0879f56).c("ParseAdResponseWorker", "parseAdResponse success for index - " + f10.indexOf(next));
                        }
                    }
                }
                b(Boolean.TRUE);
                return;
            }
            InterfaceC0879f5 interfaceC0879f57 = this.f21766g;
            if (interfaceC0879f57 != null) {
                ((C0894g5) interfaceC0879f57).b("ParseAdResponseWorker", "didParseAdResponseAndExtractData failed");
            }
            b(Boolean.FALSE);
        } else {
            InterfaceC0879f5 interfaceC0879f58 = this.f21766g;
            if (interfaceC0879f58 != null) {
                ((C0894g5) interfaceC0879f58).c("ParseAdResponseWorker", "parsing for single ad");
            }
            b(Boolean.valueOf(q02.a(this.f21763d, 0, true)));
        }
    }
}
