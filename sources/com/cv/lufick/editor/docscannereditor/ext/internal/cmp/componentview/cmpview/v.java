package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.cv.docscanner.R;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: FilterComponentView.java */
/* loaded from: classes2.dex */
public class v extends n7.b<m7.k> implements SeekSlider.a {

    /* renamed from: o  reason: collision with root package name */
    private static final int f14455o = 2131559028;

    /* renamed from: j  reason: collision with root package name */
    private SeekSlider f14456j;

    /* renamed from: k  reason: collision with root package name */
    private m7.k f14457k;

    /* renamed from: l  reason: collision with root package name */
    private SPEHRecycler f14458l;

    /* renamed from: m  reason: collision with root package name */
    private sg.b f14459m;

    /* renamed from: n  reason: collision with root package name */
    private tg.a f14460n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FilterComponentView.java */
    /* loaded from: classes2.dex */
    public class a implements xg.h<q7.b> {
        a() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<q7.b> cVar, q7.b bVar, int i10) {
            if (!bVar.isSelected()) {
                v.this.K(false, false);
                return true;
            }
            v.this.f14457k.P(bVar);
            v.this.f14458l.M1(bVar, v.this.f14460n);
            v.this.K(bVar.i(), false);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(boolean z10, boolean z11) {
        if (z10) {
            this.f14456j.setVisibility(0);
        } else {
            this.f14456j.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n7.b
    /* renamed from: J */
    public void v(Context context, View view, m7.k kVar) {
        boolean z10;
        super.v(context, view, kVar);
        this.f14458l = (SPEHRecycler) view.findViewById(R.id.optionList);
        this.f14456j = (SeekSlider) view.findViewById(R.id.seekBar);
        this.f14457k = kVar;
        tg.a aVar = new tg.a();
        this.f14460n = aVar;
        sg.b l02 = sg.b.l0(aVar);
        this.f14459m = l02;
        this.f14458l.setAdapter(l02);
        this.f14460n.r(kVar.o().g());
        this.f14459m.z0(true);
        int L1 = this.f14458l.L1(this.f14457k.N(), this.f14460n.l());
        this.f14459m.i0(L1);
        this.f14458l.t1(L1);
        this.f14459m.q0(new a());
        this.f14456j.y(0.0f, 1.0f);
        this.f14456j.setSteps(LoaderCallbackInterface.INIT_FAILED);
        this.f14456j.setValue(this.f14457k.O());
        this.f14456j.setOnSeekBarChangeListener(this);
        this.f14456j.setVisibility(8);
        if (this.f14457k.N() != null && this.f14457k.N().i()) {
            z10 = true;
        } else {
            z10 = false;
        }
        K(z10, true);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
    public void b(SeekSlider seekSlider, float f10) {
        this.f14457k.Q(f10);
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, this.f14458l.getHeight()));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", this.f14458l.getHeight(), 0.0f));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected int r() {
        return f14455o;
    }

    @Override // n7.b
    protected void x() {
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
    public void c(SeekSlider seekSlider, float f10) {
    }
}
