package com.inmobi.media;

import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.controllers.PublisherCallbacks;
/* loaded from: classes4.dex */
public final class Z4 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InMobiBanner f22190a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PublisherCallbacks f22191b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f22192c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z4(InMobiBanner inMobiBanner, PublisherCallbacks publisherCallbacks, boolean z10) {
        super(0);
        this.f22190a = inMobiBanner;
        this.f22191b = publisherCallbacks;
        this.f22192c = z10;
    }

    @Override // jk.a
    public final Object invoke() {
        P1 mAdManager$media_release;
        String frameSizeString;
        this.f22190a.a();
        if (InMobiBanner.access$checkForRefreshRate(this.f22190a) && (mAdManager$media_release = this.f22190a.getMAdManager$media_release()) != null) {
            PublisherCallbacks publisherCallbacks = this.f22191b;
            frameSizeString = this.f22190a.getFrameSizeString();
            mAdManager$media_release.a(publisherCallbacks, frameSizeString, this.f22192c);
        }
        return xj.e0.f54843a;
    }
}
