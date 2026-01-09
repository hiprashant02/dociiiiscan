package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
/* renamed from: com.inmobi.media.a8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0807a8 implements G8 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0852d8 f22235a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C8 f22236b;

    public C0807a8(C0852d8 c0852d8, C8 c82) {
        this.f22235a = c0852d8;
        this.f22236b = c82;
    }

    public final void a(byte b10) {
        C1087t7 c1087t7 = this.f22235a.f22388b;
        if (!c1087t7.f22960t && (c1087t7 instanceof A8) && b10 != 4) {
            try {
                if (b10 == 0) {
                    AbstractC0977ld abstractC0977ld = ((A8) c1087t7).f22956p;
                    if (abstractC0977ld != null) {
                        abstractC0977ld.a((byte) 5);
                    }
                } else if (b10 == 1) {
                    ((A8) c1087t7).g(this.f22236b);
                } else if (b10 == 2) {
                    ((A8) c1087t7).f(this.f22236b);
                } else if (b10 == 3) {
                    ((A8) c1087t7).h(this.f22236b);
                } else if (b10 == 5) {
                    ((A8) c1087t7).d(this.f22236b);
                }
            } catch (Exception e10) {
                C0852d8 c0852d8 = this.f22235a;
                InterfaceC0879f5 interfaceC0879f5 = c0852d8.f22392f;
                if (interfaceC0879f5 != null) {
                    String str = c0852d8.f22393g;
                    kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
                    StringBuilder sb2 = new StringBuilder("SDK encountered unexpected error in handling (");
                    sb2.append((int) b10);
                    sb2.append(") event; ");
                    ((C0894g5) interfaceC0879f5).b(str, Ed.a(e10, sb2));
                }
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            }
        }
    }
}
