package com.inmobi.media;

import android.view.View;
/* loaded from: classes4.dex */
public final class Ja implements rd {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ya f21597a;

    public Ja(Ya ya2) {
        this.f21597a = ya2;
    }

    @Override // com.inmobi.media.rd
    public final void a(View view, boolean z10) {
        kotlin.jvm.internal.r.g(view, "view");
        if (!(view instanceof Ya)) {
            return;
        }
        if (this.f21597a.hasWindowFocus()) {
            this.f21597a.c(z10);
        } else {
            this.f21597a.c(false);
        }
    }
}
