package com.inmobi.media;

import android.view.ViewTreeObserver;
import com.inmobi.ads.InMobiBanner;
/* renamed from: com.inmobi.media.a5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ViewTreeObserver$OnGlobalLayoutListenerC0804a5 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InMobiBanner f22225a;

    public ViewTreeObserver$OnGlobalLayoutListenerC0804a5(InMobiBanner inMobiBanner) {
        this.f22225a = inMobiBanner;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        InterfaceC0879f5 p10;
        boolean b10;
        try {
            InMobiBanner inMobiBanner = this.f22225a;
            inMobiBanner.f21233i = AbstractC1152y2.b(inMobiBanner.getMeasuredWidth() / N3.b());
            InMobiBanner inMobiBanner2 = this.f22225a;
            inMobiBanner2.f21234j = AbstractC1152y2.b(inMobiBanner2.getMeasuredHeight() / N3.b());
            b10 = this.f22225a.b();
            if (b10) {
                this.f22225a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        } catch (Exception e10) {
            P1 mAdManager$media_release = this.f22225a.getMAdManager$media_release();
            if (mAdManager$media_release != null && (p10 = mAdManager$media_release.p()) != null) {
                String access$getTAG$cp = InMobiBanner.access$getTAG$cp();
                kotlin.jvm.internal.r.f(access$getTAG$cp, "access$getTAG$cp(...)");
                ((C0894g5) p10).a(access$getTAG$cp, "InMobiBanner$1.onGlobalLayout() handler threw unexpected error: ", e10);
            }
        }
    }
}
