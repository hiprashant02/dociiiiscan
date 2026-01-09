package com.inmobi.media;

import android.view.ViewTreeObserver;
import com.inmobi.ads.InMobiAudio;
/* loaded from: classes4.dex */
public final class W4 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InMobiAudio f22054a;

    public W4(InMobiAudio inMobiAudio) {
        this.f22054a = inMobiAudio;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean b10;
        try {
            InMobiAudio inMobiAudio = this.f22054a;
            inMobiAudio.f21223f = AbstractC1152y2.b(inMobiAudio.getMeasuredWidth() / N3.b());
            InMobiAudio inMobiAudio2 = this.f22054a;
            inMobiAudio2.f21224g = AbstractC1152y2.b(inMobiAudio2.getMeasuredHeight() / N3.b());
            b10 = this.f22054a.b();
            if (b10) {
                this.f22054a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        } catch (Exception unused) {
            I6.a((byte) 1, "InMobiAudio", "InMobiAudio$1.onGlobalLayout() handler threw unexpected error");
        }
    }
}
