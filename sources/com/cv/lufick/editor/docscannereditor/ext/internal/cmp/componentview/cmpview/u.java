package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.cv.docscanner.R;
import com.cv.docscanner.YoutubeVideoKeyEnum;
import com.cv.lufick.common.enums.BrushOptions;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.v2;
import com.cv.lufick.common.helper.x0;
import com.cv.lufick.editor.activity.PESEditActivity;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.DoodleBrushModeEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import java.util.ArrayList;
/* compiled from: EraserComponentView.java */
/* loaded from: classes2.dex */
public class u extends n7.b<m7.j> implements o7.a {

    /* renamed from: s */
    private static final int f14443s = 2131559055;

    /* renamed from: j */
    private m7.j f14444j;

    /* renamed from: k */
    public t7.d f14445k;

    /* renamed from: l */
    private sg.b f14446l;

    /* renamed from: m */
    private SPEHRecycler f14447m;

    /* renamed from: n */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.b f14448n;

    /* renamed from: o */
    public int f14449o = 0;

    /* renamed from: p */
    ArrayList<com.cv.lufick.common.model.j> f14450p;

    /* renamed from: q */
    Context f14451q;

    /* renamed from: r */
    Activity f14452r;

    /* compiled from: EraserComponentView.java */
    /* loaded from: classes2.dex */
    public class a implements xg.h<com.cv.lufick.common.model.j> {
        a() {
            u.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<com.cv.lufick.common.model.j> cVar, com.cv.lufick.common.model.j jVar, int i10) {
            u.this.M((BrushOptions) jVar.f13883a);
            return true;
        }
    }

    /* compiled from: EraserComponentView.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f14454a;

        static {
            int[] iArr = new int[BrushOptions.values().length];
            f14454a = iArr;
            try {
                iArr[BrushOptions.ERASER_BRUSH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14454a[BrushOptions.ERASER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14454a[BrushOptions.ADJUST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14454a[BrushOptions.MOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14454a[BrushOptions.COLOR_PICKER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14454a[BrushOptions.COLOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private int I(BrushOptions brushOptions) {
        for (int i10 = 0; i10 < H().size(); i10++) {
            if (H().get(i10).f13883a == brushOptions) {
                return i10;
            }
        }
        return -1;
    }

    public /* synthetic */ void J(int i10) {
        O();
    }

    public /* synthetic */ void K(int i10) {
        this.f14445k.setBrushColor(i10);
        this.f14446l.v();
        this.f14446l.j0(0, true);
        O();
    }

    private void N() {
        try {
            v2.b(this.f14445k.getBrushColor(), ((PESEditActivity) this.f14451q).getSupportFragmentManager(), new t(this));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    protected ArrayList<com.cv.lufick.common.model.j> H() {
        ArrayList<com.cv.lufick.common.model.j> arrayList = this.f14450p;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<com.cv.lufick.common.model.j> arrayList2 = new ArrayList<>();
        this.f14450p = arrayList2;
        arrayList2.add(new com.cv.lufick.common.model.j(BrushOptions.ERASER_BRUSH));
        this.f14450p.add(new com.cv.lufick.common.model.j(BrushOptions.ERASER));
        this.f14450p.add(new com.cv.lufick.common.model.j(BrushOptions.ADJUST).withSelectable(false));
        this.f14450p.add(new com.cv.lufick.common.model.j(BrushOptions.COLOR_PICKER));
        this.f14450p.add(new com.cv.lufick.common.model.j(BrushOptions.COLOR).withSelectable(false));
        return this.f14450p;
    }

    @Override // n7.b
    /* renamed from: L */
    public void v(Context context, View view, m7.j jVar) {
        super.v(context, view, jVar);
        this.f14444j = jVar;
        t7.d N = jVar.N();
        this.f14445k = N;
        this.f14448n = new com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.b(view, N);
        this.f14451q = context;
        this.f14452r = com.cv.lufick.common.helper.e0.l(view);
        this.f14447m = (SPEHRecycler) view.findViewById(R.id.optionList);
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        this.f14446l = l02;
        this.f14447m.setAdapter(l02);
        aVar.r(H());
        this.f14446l.z0(true);
        this.f14446l.p0(false);
        this.f14446l.m0(false);
        this.f14446l.y0(true);
        this.f14446l.q0(new a());
        O();
        this.f14446l.j0(0, true);
        B(view, YoutubeVideoKeyEnum.ERASER_VIDEO.getKey());
        if (this.f14445k.getLayer() instanceof u7.b) {
            ((u7.b) this.f14445k.getLayer()).L = new s(this);
        }
        to.c.d().r(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void M(BrushOptions brushOptions) {
        boolean z10 = false;
        this.f14445k.autoPickColor = false;
        boolean z11 = true;
        switch (b.f14454a[brushOptions.ordinal()]) {
            case 1:
                t7.d dVar = this.f14445k;
                dVar.f52884c = true;
                dVar.setCurrentMode(DoodleBrushModeEnum.NORMAL_BRUSH);
                O();
                z11 = false;
                break;
            case 2:
                this.f14445k.setCurrentMode(DoodleBrushModeEnum.ERASE);
                z11 = false;
                break;
            case 3:
                z10 = true;
                z11 = false;
                break;
            case 4:
                break;
            case 5:
                this.f14445k.autoPickColor = true;
                x0.p(this.f14451q, q3.e(R.string.two_finger_move_info), R.drawable.ic_drag_blue_svg, 32, "finger_move_key", null);
                z11 = false;
                break;
            case 6:
                N();
                z11 = false;
                break;
            default:
                z11 = false;
                break;
        }
        if (z10 && !this.f14448n.e()) {
            this.f14448n.g();
        } else {
            this.f14448n.d();
        }
        this.f14445k.setMoveMode(z11);
        this.f14445k.renderChanges();
    }

    public void O() {
        try {
            if (this.f14446l != null) {
                int I = I(BrushOptions.COLOR);
                this.f14450p.get(I).f13884b = Integer.valueOf(this.f14445k.getBrushColor());
                this.f14446l.U(I);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, this.f14447m.getHeight()));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", this.f14447m.getHeight(), 0.0f));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected int r() {
        return f14443s;
    }

    @Override // n7.b
    protected void x() {
        to.c.d().w(this);
    }

    @Override // n7.b
    public void y() {
        super.y();
    }

    @Override // n7.b
    public void z() {
        super.z();
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.b bVar = this.f14448n;
        if (bVar != null) {
            bVar.d();
        }
    }

    @Override // o7.a
    public void a(int i10) {
    }
}
