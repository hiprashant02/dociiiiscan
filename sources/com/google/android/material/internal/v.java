package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
/* compiled from: VisibilityAwareImageButton.java */
/* loaded from: classes3.dex */
public class v extends ImageButton {

    /* renamed from: a  reason: collision with root package name */
    private int f17539a;

    public v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(int i10, boolean z10) {
        super.setVisibility(i10);
        if (z10) {
            this.f17539a = i10;
        }
    }

    public final int getUserSetVisibility() {
        return this.f17539a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        a(i10, true);
    }

    public v(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f17539a = getVisibility();
    }
}
