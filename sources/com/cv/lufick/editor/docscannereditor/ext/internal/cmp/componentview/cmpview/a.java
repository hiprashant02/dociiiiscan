package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.cv.docscanner.R;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.BlendTextureEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider;
import java.util.ArrayList;
import java.util.List;
/* compiled from: BlendComponentView.java */
/* loaded from: classes2.dex */
public class a extends n7.b<m7.a> implements SeekSlider.a {

    /* renamed from: q  reason: collision with root package name */
    private static final int f14247q = 2131559031;

    /* renamed from: j  reason: collision with root package name */
    private SeekSlider f14248j;

    /* renamed from: k  reason: collision with root package name */
    private m7.a f14249k;

    /* renamed from: l  reason: collision with root package name */
    private SPEHRecycler f14250l;

    /* renamed from: m  reason: collision with root package name */
    private SPEHRecycler f14251m;

    /* renamed from: n  reason: collision with root package name */
    private sg.b f14252n;

    /* renamed from: o  reason: collision with root package name */
    private tg.a f14253o;

    /* renamed from: p  reason: collision with root package name */
    private sg.b f14254p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BlendComponentView.java */
    /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0291a implements xg.h<i7.d> {
        C0291a() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.d> cVar, i7.d dVar, int i10) {
            a.this.f14249k.R(dVar);
            a.this.N(dVar);
            if (dVar.isSelected()) {
                if (i7.d.f44909f.equals(dVar)) {
                    a.this.f14248j.setVisibility(8);
                    a.this.f14251m.setVisibility(8);
                    return true;
                }
                a.this.f14248j.setVisibility(0);
                a.this.f14251m.setVisibility(0);
                return true;
            }
            a.this.f14248j.setVisibility(8);
            a.this.f14251m.setVisibility(8);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BlendComponentView.java */
    /* loaded from: classes2.dex */
    public class b implements xg.h<i7.c> {
        b() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.c> cVar, i7.c cVar2, int i10) {
            a.this.f14249k.O().j(cVar2.g());
            a.this.f14249k.Q(cVar2.g());
            a.this.f14251m.C1(Math.min(i10 + 1, a.this.f14253o.f()));
            return true;
        }
    }

    public ArrayList<i7.c> J() {
        ArrayList<i7.c> arrayList = new ArrayList<>();
        arrayList.add(new i7.c(18, BlendTextureEnum.OVERLAY));
        arrayList.add(new i7.c(15, BlendTextureEnum.MULTIPLY));
        arrayList.add(new i7.c(5, BlendTextureEnum.DARKEN));
        arrayList.add(new i7.c(21, BlendTextureEnum.REFLECT));
        arrayList.add(new i7.c(23, BlendTextureEnum.SOFT_LIGHT));
        arrayList.add(new i7.c(3, BlendTextureEnum.COLOR_BURN));
        arrayList.add(new i7.c(20, BlendTextureEnum.PIN_LIGHT));
        arrayList.add(new i7.c(4, BlendTextureEnum.COLOR_DODGE));
        arrayList.add(new i7.c(22, BlendTextureEnum.SCREEN));
        arrayList.add(new i7.c(9, BlendTextureEnum.HARD_LIGHT));
        arrayList.add(new i7.c(12, BlendTextureEnum.LINEAR_BURN));
        arrayList.add(new i7.c(6, BlendTextureEnum.DIFFERENCE));
        arrayList.add(new i7.c(19, BlendTextureEnum.PHOENIX));
        arrayList.add(new i7.c(10, BlendTextureEnum.HARD_MIX));
        arrayList.add(new i7.c(16, BlendTextureEnum.NEGATION));
        arrayList.add(new i7.c(7, BlendTextureEnum.EXCLUSION));
        arrayList.add(new i7.c(11, BlendTextureEnum.LIGHTEN));
        arrayList.add(new i7.c(13, BlendTextureEnum.LINEAR_DODGE));
        arrayList.add(new i7.c(14, BlendTextureEnum.LINEAR_LIGHT));
        arrayList.add(new i7.c(17, BlendTextureEnum.NORMAL));
        arrayList.add(new i7.c(24, BlendTextureEnum.SUBTRACT));
        arrayList.add(new i7.c(25, BlendTextureEnum.VIVID_LIGHT));
        arrayList.add(new i7.c(1, BlendTextureEnum.ADD));
        arrayList.add(new i7.c(2, BlendTextureEnum.AVERAGE));
        arrayList.add(new i7.c(8, BlendTextureEnum.GLOW));
        return arrayList;
    }

    public int K(BlendTextureEnum blendTextureEnum) {
        List<Item> l10 = this.f14253o.l();
        if (l10 == 0) {
            return -1;
        }
        for (int i10 = 0; i10 < l10.size(); i10++) {
            if ((l10.get(i10) instanceof i7.c) && ((i7.c) l10.get(i10)).g() == blendTextureEnum) {
                return i10;
            }
        }
        return -1;
    }

    public void L() {
        try {
            this.f14248j.y(0.0f, 1.0f);
            this.f14248j.setSteps(200);
            this.f14248j.setValue(this.f14249k.P());
            this.f14248j.setOnSeekBarChangeListener(this);
            if (!i7.d.f44909f.equals(this.f14249k.O())) {
                this.f14248j.setVisibility(0);
                this.f14251m.setVisibility(0);
            } else {
                this.f14248j.setVisibility(8);
                this.f14251m.setVisibility(8);
            }
            sg.b bVar = this.f14254p;
            bVar.i0(bVar.K(this.f14249k.O()));
            int K = K(this.f14249k.N());
            if (K != -1) {
                this.f14251m.t1(K);
                this.f14252n.i0(K);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n7.b
    /* renamed from: M */
    public void v(Context context, View view, m7.a aVar) {
        super.v(context, view, aVar);
        this.f14250l = (SPEHRecycler) view.findViewById(R.id.optionList);
        this.f14251m = (SPEHRecycler) view.findViewById(R.id.blendModes);
        this.f14248j = (SeekSlider) view.findViewById(R.id.seekBar);
        this.f14249k = aVar;
        tg.a aVar2 = new tg.a();
        sg.b l02 = sg.b.l0(aVar2);
        this.f14254p = l02;
        this.f14250l.setAdapter(l02);
        aVar2.r(aVar.o().a());
        this.f14254p.z0(true);
        this.f14254p.q0(new C0291a());
        tg.a aVar3 = new tg.a();
        this.f14253o = aVar3;
        sg.b l03 = sg.b.l0(aVar3);
        this.f14252n = l03;
        this.f14251m.setAdapter(l03);
        this.f14253o.r(J());
        this.f14252n.z0(true);
        this.f14252n.p0(false);
        this.f14252n.q0(new b());
        L();
    }

    protected void N(i7.d dVar) {
        this.f14252n.v();
        int K = K(dVar.f());
        if (K != -1) {
            this.f14252n.i0(K);
            this.f14251m.t1(K);
        }
        this.f14248j.setValue(this.f14249k.P());
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
    public void b(SeekSlider seekSlider, float f10) {
        this.f14249k.S(f10);
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, this.f14250l.getHeight()));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", this.f14250l.getHeight(), 0.0f));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected int r() {
        return f14247q;
    }

    @Override // n7.b
    protected void x() {
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
    public void c(SeekSlider seekSlider, float f10) {
    }
}
