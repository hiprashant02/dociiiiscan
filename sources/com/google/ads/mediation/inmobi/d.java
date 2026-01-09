package com.google.ads.mediation.inmobi;

import android.view.ViewGroup;
import android.widget.FrameLayout;
/* compiled from: InMobiAdViewHolder.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f16357a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(FrameLayout frameLayout) {
        this.f16357a = frameLayout;
    }

    public void a(f fVar) {
        this.f16357a.addView(fVar.a());
    }

    public FrameLayout b() {
        return this.f16357a;
    }

    public void c(ViewGroup.LayoutParams layoutParams) {
        this.f16357a.setLayoutParams(layoutParams);
    }
}
