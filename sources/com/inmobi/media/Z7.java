package com.inmobi.media;
/* loaded from: classes4.dex */
public final class Z7 implements H8 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0852d8 f22206a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C8 f22207b;

    public Z7(C0852d8 c0852d8, C8 c82) {
        this.f22206a = c0852d8;
        this.f22207b = c82;
    }

    public final void a(byte b10) {
        C1087t7 c1087t7 = this.f22206a.f22388b;
        if (!c1087t7.f22960t && (c1087t7 instanceof A8)) {
            A8 a82 = (A8) c1087t7;
            C8 videoAsset = this.f22207b;
            kotlin.jvm.internal.r.g(videoAsset, "videoAsset");
            if (!a82.f22960t) {
                Boolean bool = null;
                if (b10 == 0) {
                    videoAsset.a("firstQuartile", a82.j(videoAsset), (C0971l7) null, a82.W);
                    InterfaceC0879f5 interfaceC0879f5 = a82.W;
                    if (interfaceC0879f5 != null) {
                        String TAG = a82.X;
                        kotlin.jvm.internal.r.f(TAG, "TAG");
                        ((C0894g5) interfaceC0879f5).c(TAG, "onVideoQuartileEvent(Q1)");
                    }
                    AbstractC0977ld abstractC0977ld = a82.f22956p;
                    if (abstractC0977ld != null) {
                        abstractC0977ld.a((byte) 9);
                    }
                } else if (b10 == 1) {
                    videoAsset.a("midpoint", a82.j(videoAsset), (C0971l7) null, a82.W);
                    InterfaceC0879f5 interfaceC0879f52 = a82.W;
                    if (interfaceC0879f52 != null) {
                        String TAG2 = a82.X;
                        kotlin.jvm.internal.r.f(TAG2, "TAG");
                        ((C0894g5) interfaceC0879f52).c(TAG2, "onVideoQuartileEvent(Q2)");
                    }
                    AbstractC0977ld abstractC0977ld2 = a82.f22956p;
                    if (abstractC0977ld2 != null) {
                        abstractC0977ld2.a((byte) 10);
                    }
                } else if (b10 == 2) {
                    videoAsset.a("thirdQuartile", a82.j(videoAsset), (C0971l7) null, a82.W);
                    InterfaceC0879f5 interfaceC0879f53 = a82.W;
                    if (interfaceC0879f53 != null) {
                        String TAG3 = a82.X;
                        kotlin.jvm.internal.r.f(TAG3, "TAG");
                        ((C0894g5) interfaceC0879f53).c(TAG3, "onVideoQuartileEvent(Q3)");
                    }
                    AbstractC0977ld abstractC0977ld3 = a82.f22956p;
                    if (abstractC0977ld3 != null) {
                        abstractC0977ld3.a((byte) 11);
                    }
                } else if (b10 == 3) {
                    Object obj = videoAsset.f21404t.get("didQ4Fire");
                    if (obj instanceof Boolean) {
                        bool = (Boolean) obj;
                    }
                    if (kotlin.jvm.internal.r.b(bool, Boolean.FALSE)) {
                        a82.d(videoAsset);
                    }
                } else {
                    InterfaceC0879f5 interfaceC0879f54 = a82.W;
                    if (interfaceC0879f54 != null) {
                        String TAG4 = a82.X;
                        kotlin.jvm.internal.r.f(TAG4, "TAG");
                        ((C0894g5) interfaceC0879f54).b(TAG4, "Unhandled quartileEvent ( " + ((int) b10) + " ) for Native Video");
                    }
                }
            }
            if (3 == b10) {
                try {
                    ((A8) this.f22206a.f22388b).c(this.f22207b);
                } catch (Exception e10) {
                    C0852d8 c0852d8 = this.f22206a;
                    InterfaceC0879f5 interfaceC0879f55 = c0852d8.f22392f;
                    if (interfaceC0879f55 != null) {
                        String str = c0852d8.f22393g;
                        ((C0894g5) interfaceC0879f55).b(str, Ed.a(e10, AbstractC0940j6.a(str, "access$getTAG$p(...)", "SDK encountered unexpected error in handling the onVideoCompleted event; ")));
                    }
                }
            }
        }
    }
}
