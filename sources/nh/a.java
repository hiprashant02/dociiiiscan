package nh;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
/* compiled from: BadgeDrawableBuilder.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private kh.a f49264a;

    public a(kh.a aVar) {
        this.f49264a = aVar;
    }

    public StateListDrawable a(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawable = (GradientDrawable) g.a.b(context, this.f49264a.d());
        GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.getConstantState().newDrawable().mutate();
        this.f49264a.a();
        rh.a.b(null, context, gradientDrawable);
        this.f49264a.b();
        this.f49264a.a();
        rh.a.b(null, context, gradientDrawable2);
        if (this.f49264a.c() != null) {
            gradientDrawable.setCornerRadius(this.f49264a.c().a(context));
            gradientDrawable2.setCornerRadius(this.f49264a.c().a(context));
        }
        stateListDrawable.addState(new int[]{16842919}, gradientDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
        return stateListDrawable;
    }
}
