package kh;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.core.view.g1;
import com.mikepenz.materialdrawer.R$drawable;
/* compiled from: BadgeStyle.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    private Drawable f47783b;

    /* renamed from: c  reason: collision with root package name */
    private ColorStateList f47784c;

    /* renamed from: d  reason: collision with root package name */
    private c f47785d;

    /* renamed from: a  reason: collision with root package name */
    private int f47782a = R$drawable.material_drawer_badge;

    /* renamed from: e  reason: collision with root package name */
    private c f47786e = c.e(2);

    /* renamed from: f  reason: collision with root package name */
    private c f47787f = c.e(3);

    /* renamed from: g  reason: collision with root package name */
    private c f47788g = c.e(20);

    public b a() {
        return null;
    }

    public b b() {
        return null;
    }

    public c c() {
        return this.f47785d;
    }

    public int d() {
        return this.f47782a;
    }

    public void e(TextView textView, ColorStateList colorStateList) {
        Context context = textView.getContext();
        Drawable drawable = this.f47783b;
        if (drawable == null) {
            g1.t0(textView, new nh.a(this).a(context));
        } else {
            g1.t0(textView, drawable);
        }
        ColorStateList colorStateList2 = this.f47784c;
        if (colorStateList2 != null) {
            textView.setTextColor(colorStateList2);
        } else if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        int a10 = this.f47787f.a(context);
        int a11 = this.f47786e.a(context);
        textView.setPadding(a10, a11, a10, a11);
        textView.setMinWidth(this.f47788g.a(context));
    }
}
