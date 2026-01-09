package androidx.core.view.accessibility;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
/* compiled from: AccessibilityClickableSpanCompat.java */
/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    private final int f4806a;

    /* renamed from: b  reason: collision with root package name */
    private final y f4807b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4808c;

    public a(int i10, y yVar, int i11) {
        this.f4806a = i10;
        this.f4807b = yVar;
        this.f4808c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f4806a);
        this.f4807b.R(this.f4808c, bundle);
    }
}
