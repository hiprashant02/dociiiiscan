package gh;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.mikepenz.iconics.view.R$styleable;
import dh.c;
/* compiled from: IconicsViewsAttrsApplier.java */
/* loaded from: classes2.dex */
public class a extends fh.a {
    public static c b(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.IconicsImageView);
        try {
            return new fh.b(context, obtainStyledAttributes).n(R$styleable.IconicsImageView_iiv_icon).e(R$styleable.IconicsImageView_iiv_color).v(R$styleable.IconicsImageView_iiv_size).q(R$styleable.IconicsImageView_iiv_padding).f(R$styleable.IconicsImageView_iiv_contour_color).g(R$styleable.IconicsImageView_iiv_contour_width).b(R$styleable.IconicsImageView_iiv_background_color).i(R$styleable.IconicsImageView_iiv_corner_radius).c(R$styleable.IconicsImageView_iiv_background_contour_color).d(R$styleable.IconicsImageView_iiv_background_contour_width).u(R$styleable.IconicsImageView_iiv_shadow_radius).s(R$styleable.IconicsImageView_iiv_shadow_dx).t(R$styleable.IconicsImageView_iiv_shadow_dy).r(R$styleable.IconicsImageView_iiv_shadow_color).a(R$styleable.IconicsImageView_iiv_animations).k();
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
