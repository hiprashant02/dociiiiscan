package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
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
import org.greenrobot.eventbus.ThreadMode;
/* compiled from: DoodleComponentViewNew.java */
/* loaded from: classes2.dex */
public class r extends n7.b<m7.i> {

    /* renamed from: s */
    private static final int f14428s = 2131559055;

    /* renamed from: j */
    int f14429j;

    /* renamed from: k */
    private m7.i f14430k;

    /* renamed from: l */
    private t7.c f14431l;

    /* renamed from: m */
    private sg.b f14432m;

    /* renamed from: n */
    private SPEHRecycler f14433n;

    /* renamed from: o */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.b f14434o;

    /* renamed from: p */
    public int f14435p = 0;

    /* renamed from: q */
    ArrayList<com.cv.lufick.common.model.j> f14436q;

    /* renamed from: r */
    Context f14437r;

    /* compiled from: DoodleComponentViewNew.java */
    /* loaded from: classes2.dex */
    public class a implements xg.h<com.cv.lufick.common.model.j> {
        a() {
            r.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<com.cv.lufick.common.model.j> cVar, com.cv.lufick.common.model.j jVar, int i10) {
            r.this.N((BrushOptions) jVar.f13883a);
            return true;
        }
    }

    /* compiled from: DoodleComponentViewNew.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f14439a;

        static {
            int[] iArr = new int[BrushOptions.values().length];
            f14439a = iArr;
            try {
                iArr[BrushOptions.BRUSH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14439a[BrushOptions.ERASER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14439a[BrushOptions.ADJUST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14439a[BrushOptions.MOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14439a[BrushOptions.COLOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14439a[BrushOptions.COLOR_PICKER.ordinal()] = 6;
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

    public /* synthetic */ void K(int i10) {
        Q();
    }

    public /* synthetic */ void L(int i10) {
        this.f14431l.setBrushColor(i10);
        if (this.f14432m != null) {
            Q();
        }
    }

    private void O() {
        try {
            v2.b(this.f14431l.getBrushColor(), ((PESEditActivity) this.f14437r).getSupportFragmentManager(), new q(this));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    protected ArrayList<com.cv.lufick.common.model.j> H() {
        ArrayList<com.cv.lufick.common.model.j> arrayList = this.f14436q;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<com.cv.lufick.common.model.j> arrayList2 = new ArrayList<>();
        this.f14436q = arrayList2;
        arrayList2.add(new com.cv.lufick.common.model.j(BrushOptions.BRUSH));
        this.f14436q.add(new com.cv.lufick.common.model.j(BrushOptions.ERASER));
        this.f14436q.add(new com.cv.lufick.common.model.j(BrushOptions.ADJUST).withSelectable(false));
        this.f14436q.add(new com.cv.lufick.common.model.j(BrushOptions.COLOR).withSelectable(false));
        this.f14436q.add(new com.cv.lufick.common.model.j(BrushOptions.COLOR_PICKER));
        return this.f14436q;
    }

    int J() {
        for (int i10 = 0; i10 < this.f14436q.size(); i10++) {
            if (this.f14436q.get(i10).f13883a.getIcon().equals(BrushOptions.COLOR.getIcon())) {
                return i10;
            }
        }
        return -1;
    }

    @Override // n7.b
    /* renamed from: M */
    public void v(Context context, View view, m7.i iVar) {
        super.v(context, view, iVar);
        this.f14437r = context;
        this.f14430k = iVar;
        t7.c N = iVar.N();
        this.f14431l = N;
        this.f14434o = new com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.b(view, N);
        this.f14433n = (SPEHRecycler) view.findViewById(R.id.optionList);
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        this.f14432m = l02;
        this.f14433n.setAdapter(l02);
        aVar.r(H());
        this.f14432m.z0(true);
        this.f14432m.p0(false);
        this.f14432m.m0(false);
        this.f14432m.y0(true);
        this.f14432m.q0(new a());
        this.f14432m.j0(0, true);
        to.c.d().r(this);
        this.f14429j = this.f14431l.brushColor;
        P();
        B(view, YoutubeVideoKeyEnum.DOODLE_BRUSH_VIDEO.getKey());
        if (this.f14431l.getLayer() instanceof u7.b) {
            ((u7.b) this.f14431l.getLayer()).L = new p(this);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void N(BrushOptions brushOptions) {
        yg.a aVar;
        boolean z10 = false;
        this.f14431l.autoPickColor = false;
        boolean z11 = true;
        switch (b.f14439a[brushOptions.ordinal()]) {
            case 1:
                this.f14431l.setCurrentMode(DoodleBrushModeEnum.NORMAL_BRUSH);
                z11 = false;
                break;
            case 2:
                this.f14431l.setCurrentMode(DoodleBrushModeEnum.ERASE);
                z11 = false;
                break;
            case 3:
                z10 = true;
                z11 = false;
                break;
            case 4:
                break;
            case 5:
                sg.b bVar = this.f14432m;
                if (bVar != null && (aVar = (yg.a) bVar.A(yg.a.class)) != null) {
                    aVar.o();
                    aVar.y(0);
                }
                this.f14431l.setCurrentMode(DoodleBrushModeEnum.NORMAL_BRUSH);
                O();
                z11 = false;
                break;
            case 6:
                x0.p(this.f14437r, q3.e(R.string.two_finger_move_info), R.drawable.ic_drag_blue_svg, 32, "finger_move_key", null);
                this.f14431l.autoPickColor = true;
                z11 = false;
                break;
            default:
                z11 = false;
                break;
        }
        if (z10 && !this.f14434o.e()) {
            this.f14434o.g();
        } else {
            this.f14434o.d();
        }
        this.f14431l.setMoveMode(z11);
        this.f14431l.renderChanges();
    }

    public void P() {
        if (this.f14432m != null) {
            int J = J();
            this.f14436q.get(J).f13884b = Integer.valueOf(this.f14429j);
            this.f14432m.U(J);
        }
    }

    public void Q() {
        try {
            if (this.f14432m != null) {
                int I = I(BrushOptions.COLOR);
                this.f14436q.get(I).f13884b = Integer.valueOf(this.f14431l.getBrushColor());
                this.f14432m.U(I);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, this.f14433n.getHeight()));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", this.f14433n.getHeight(), 0.0f));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void onMassageEvent(u6.c0 c0Var) {
        to.c.d().u(c0Var);
        throw null;
    }

    @Override // n7.b
    protected int r() {
        return f14428s;
    }

    @Override // n7.b
    protected void x() {
        to.c.d().w(this);
        this.f14431l.autoPickColor = false;
    }

    @Override // n7.b
    public void y() {
        super.y();
    }

    @Override // n7.b
    public void z() {
        super.z();
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.b bVar = this.f14434o;
        if (bVar != null) {
            bVar.d();
        }
    }
}
