package fh;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.mikepenz.iconics.core.R$styleable;
import dh.c;
/* compiled from: IconicsAttrsApplier.java */
/* loaded from: classes2.dex */
public class a {
    public static c a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Iconics);
        try {
            return new b(context, obtainStyledAttributes).n(R$styleable.Iconics_ico_icon).e(R$styleable.Iconics_ico_color).v(R$styleable.Iconics_ico_size).q(R$styleable.Iconics_ico_padding).o(R$styleable.Iconics_ico_offset_x).p(R$styleable.Iconics_ico_offset_y).f(R$styleable.Iconics_ico_contour_color).g(R$styleable.Iconics_ico_contour_width).b(R$styleable.Iconics_ico_background_color).i(R$styleable.Iconics_ico_corner_radius).c(R$styleable.Iconics_ico_background_contour_color).d(R$styleable.Iconics_ico_background_contour_width).u(R$styleable.Iconics_ico_shadow_radius).s(R$styleable.Iconics_ico_shadow_dx).t(R$styleable.Iconics_ico_shadow_dy).r(R$styleable.Iconics_ico_shadow_color).a(R$styleable.Iconics_ico_animations).m();
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
