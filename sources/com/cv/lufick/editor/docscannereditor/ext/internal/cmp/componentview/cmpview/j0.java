package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.StickerModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
/* compiled from: StickerComponentView.java */
/* loaded from: classes2.dex */
public class j0 extends n7.b<StickerComponent> {

    /* renamed from: p  reason: collision with root package name */
    private static final int f14344p = 2131559033;

    /* renamed from: j  reason: collision with root package name */
    private StickerComponent f14345j;

    /* renamed from: k  reason: collision with root package name */
    private SPEHRecycler f14346k;

    /* renamed from: l  reason: collision with root package name */
    private RecyclerView f14347l;

    /* renamed from: m  reason: collision with root package name */
    private tg.a f14348m;

    /* renamed from: n  reason: collision with root package name */
    private AppBarLayout f14349n;

    /* renamed from: o  reason: collision with root package name */
    sg.b f14350o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StickerComponentView.java */
    /* loaded from: classes2.dex */
    public class a implements xg.h<StickerModel> {
        a() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<StickerModel> cVar, StickerModel stickerModel, int i10) {
            j0.this.f14345j.N(stickerModel);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StickerComponentView.java */
    /* loaded from: classes2.dex */
    public class b implements xg.h<i7.n> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LinearLayout f14352a;

        b(LinearLayout linearLayout) {
            this.f14352a = linearLayout;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.n> cVar, i7.n nVar, int i10) {
            this.f14352a.setBackgroundColor(nVar.f44970b);
            j0.this.f14349n.setBackgroundColor(nVar.f44970b);
            j0.this.I(nVar.f44971c);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n7.b
    /* renamed from: H */
    public void v(Context context, View view, StickerComponent stickerComponent) {
        super.v(context, view, stickerComponent);
        this.f14346k = (SPEHRecycler) view.findViewById(R.id.optionList);
        this.f14349n = (AppBarLayout) view.findViewById(R.id.app_bar_layout);
        this.f14345j = stickerComponent;
        this.f14347l = (RecyclerView) view.findViewById(R.id.grid);
        tg.a aVar = new tg.a();
        this.f14348m = aVar;
        sg.b l02 = sg.b.l0(aVar);
        this.f14347l.setAdapter(l02);
        l02.q0(new a());
        tg.a aVar2 = new tg.a();
        sg.b l03 = sg.b.l0(aVar2);
        this.f14350o = l03;
        this.f14346k.setAdapter(l03);
        aVar2.r(stickerComponent.o().i());
        this.f14350o.z0(true);
        this.f14350o.q0(new b((LinearLayout) view.findViewById(R.id.sticker_button_header)));
        this.f14350o.j0(this.f14345j.X(), true);
    }

    public void I(ArrayList<com.mikepenz.fastadapter.items.a> arrayList) {
        this.f14347l.t1(0);
        this.f14348m.clear();
        this.f14348m.r(arrayList);
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, this.f14346k.getHeight()));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", this.f14346k.getHeight(), 0.0f));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected int r() {
        return f14344p;
    }

    @Override // n7.b
    protected void x() {
    }
}
