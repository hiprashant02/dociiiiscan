package com.inmobi.ads;

import android.content.Context;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.I6;
import com.inmobi.media.R5;
import com.inmobi.media.S5;
import com.inmobi.media.Y9;
import kotlin.jvm.internal.r;
/* loaded from: classes2.dex */
public final class f implements PreloadManager {

    /* renamed from: a  reason: collision with root package name */
    public final R5 f21268a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InMobiInterstitial f21269b;

    public f(InMobiInterstitial inMobiInterstitial) {
        this.f21269b = inMobiInterstitial;
        this.f21268a = new R5(inMobiInterstitial);
    }

    @Override // com.inmobi.ads.PreloadManager
    public final void load() {
        try {
            this.f21269b.getMAdManager$media_release().D();
        } catch (IllegalStateException e10) {
            String access$getTAG$cp = InMobiInterstitial.access$getTAG$cp();
            r.f(access$getTAG$cp, "access$getTAG$cp(...)");
            I6.a((byte) 1, access$getTAG$cp, e10.getMessage());
            this.f21269b.getMPubListener$media_release().a(this.f21269b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        }
    }

    @Override // com.inmobi.ads.PreloadManager
    public final void preload() {
        Y9 y92;
        Y9 y93;
        Context context;
        this.f21269b.f21241b = true;
        y92 = this.f21269b.f21243d;
        y92.f22120e = "Preload";
        S5 mAdManager$media_release = this.f21269b.getMAdManager$media_release();
        y93 = this.f21269b.f21243d;
        context = this.f21269b.f21240a;
        if (context == null) {
            r.x("mContext");
            context = null;
        }
        S5.a(mAdManager$media_release, y93, context, false, null, 12, null);
        this.f21269b.getMAdManager$media_release().c(this.f21268a);
    }
}
