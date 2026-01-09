package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Map;
/* compiled from: TextScale.java */
/* loaded from: classes3.dex */
public class q extends z1.m {

    /* compiled from: TextScale.java */
    /* loaded from: classes3.dex */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f17527a;

        a(TextView textView) {
            this.f17527a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f17527a.setScaleX(floatValue);
            this.f17527a.setScaleY(floatValue);
        }
    }

    private void g0(z1.t tVar) {
        View view = tVar.f55629b;
        if (view instanceof TextView) {
            tVar.f55628a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // z1.m
    public void g(z1.t tVar) {
        g0(tVar);
    }

    @Override // z1.m
    public void j(z1.t tVar) {
        g0(tVar);
    }

    @Override // z1.m
    public Animator o(ViewGroup viewGroup, z1.t tVar, z1.t tVar2) {
        float f10;
        if (tVar == null || tVar2 == null || !(tVar.f55629b instanceof TextView)) {
            return null;
        }
        View view = tVar2.f55629b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = tVar.f55628a;
        Map<String, Object> map2 = tVar2.f55628a;
        float f11 = 1.0f;
        if (map.get("android:textscale:scale") != null) {
            f10 = ((Float) map.get("android:textscale:scale")).floatValue();
        } else {
            f10 = 1.0f;
        }
        if (map2.get("android:textscale:scale") != null) {
            f11 = ((Float) map2.get("android:textscale:scale")).floatValue();
        }
        if (f10 == f11) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f10, f11);
        ofFloat.addUpdateListener(new a(textView));
        return ofFloat;
    }
}
