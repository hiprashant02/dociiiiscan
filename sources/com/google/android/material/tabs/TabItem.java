package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.p1;
import com.google.android.material.R$styleable;
/* loaded from: classes3.dex */
public class TabItem extends View {

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f17760a;

    /* renamed from: b  reason: collision with root package name */
    public final Drawable f17761b;

    /* renamed from: c  reason: collision with root package name */
    public final int f17762c;

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        p1 u10 = p1.u(context, attributeSet, R$styleable.TabItem);
        this.f17760a = u10.p(R$styleable.TabItem_android_text);
        this.f17761b = u10.g(R$styleable.TabItem_android_icon);
        this.f17762c = u10.n(R$styleable.TabItem_android_layout, 0);
        u10.w();
    }
}
