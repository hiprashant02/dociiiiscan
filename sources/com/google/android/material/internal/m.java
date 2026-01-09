package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;
/* compiled from: StateListAnimator.java */
/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<b> f17499a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private b f17500b = null;

    /* renamed from: c  reason: collision with root package name */
    ValueAnimator f17501c = null;

    /* renamed from: d  reason: collision with root package name */
    private final Animator.AnimatorListener f17502d = new a();

    /* compiled from: StateListAnimator.java */
    /* loaded from: classes3.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m mVar = m.this;
            if (mVar.f17501c == animator) {
                mVar.f17501c = null;
            }
        }
    }

    /* compiled from: StateListAnimator.java */
    /* loaded from: classes3.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        final int[] f17504a;

        /* renamed from: b  reason: collision with root package name */
        final ValueAnimator f17505b;

        b(int[] iArr, ValueAnimator valueAnimator) {
            this.f17504a = iArr;
            this.f17505b = valueAnimator;
        }
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f17502d);
        this.f17499a.add(bVar);
    }
}
