package com.inmobi.ads;

import com.inmobi.ads.InMobiBanner;
import com.inmobi.media.C0894g5;
import com.inmobi.media.InterfaceC0879f5;
import com.inmobi.media.P1;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
/* loaded from: classes2.dex */
public final class d extends s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InMobiBanner f21264a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ byte[] f21265b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(InMobiBanner inMobiBanner, byte[] bArr) {
        super(0);
        this.f21264a = inMobiBanner;
        this.f21265b = bArr;
    }

    @Override // jk.a
    public final Object invoke() {
        InMobiBanner.a aVar;
        InterfaceC0879f5 p10;
        P1 mAdManager$media_release = this.f21264a.getMAdManager$media_release();
        if (mAdManager$media_release != null && (p10 = mAdManager$media_release.p()) != null) {
            String access$getTAG$cp = InMobiBanner.access$getTAG$cp();
            r.f(access$getTAG$cp, "access$getTAG$cp(...)");
            ((C0894g5) p10).c(access$getTAG$cp, "load with response");
        }
        P1 mAdManager$media_release2 = this.f21264a.getMAdManager$media_release();
        if (mAdManager$media_release2 != null) {
            byte[] bArr = this.f21265b;
            aVar = this.f21264a.f21229e;
            mAdManager$media_release2.a(bArr, aVar);
        }
        return e0.f54843a;
    }
}
