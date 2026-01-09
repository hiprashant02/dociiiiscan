package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import com.cv.docscanner.R;
import com.cv.docscanner.YoutubeVideoKeyEnum;
import com.cv.lufick.common.enums.StickerOpenMode;
import com.cv.lufick.common.helper.v2;
import com.cv.lufick.editor.activity.PESEditActivity;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.ColorSubMenuOptionEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.StickerSettingsOptionEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.StickerModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ImageBlendModesEnum;
import java.util.ArrayList;
/* compiled from: StickerMenuComponentView.java */
/* loaded from: classes2.dex */
public class l0 extends n7.b<m7.o> implements SeekSlider.a, o7.a {

    /* renamed from: z */
    private static final int f14368z = 2131559037;

    /* renamed from: j */
    private m7.o f14369j;

    /* renamed from: k */
    private SPEHRecycler f14370k;

    /* renamed from: l */
    private SPEHRecycler f14371l;

    /* renamed from: m */
    private SPEHRecycler f14372m;

    /* renamed from: n */
    private SPEHRecycler f14373n;

    /* renamed from: o */
    private View f14374o;

    /* renamed from: p */
    private SeekSlider f14375p;

    /* renamed from: q */
    private SeekSlider f14376q;

    /* renamed from: r */
    private StickerSettingsOptionEnum f14377r = StickerSettingsOptionEnum.NONE;

    /* renamed from: s */
    private AnimatorSet f14378s = null;

    /* renamed from: t */
    sg.b f14379t;

    /* renamed from: u */
    tg.a f14380u;

    /* renamed from: v */
    sg.b f14381v;

    /* renamed from: w */
    private RelativeLayout f14382w;

    /* renamed from: x */
    private RelativeLayout f14383x;

    /* renamed from: y */
    Context f14384y;

    /* compiled from: StickerMenuComponentView.java */
    /* loaded from: classes2.dex */
    public class a implements xg.h<i7.o> {
        a() {
            l0.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.o> cVar, i7.o oVar, int i10) {
            l0.this.P(oVar.f44974a);
            return true;
        }
    }

    /* compiled from: StickerMenuComponentView.java */
    /* loaded from: classes2.dex */
    public class b implements xg.h<i7.o> {
        b() {
            l0.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.o> cVar, i7.o oVar, int i10) {
            l0.this.P(oVar.f44974a);
            return true;
        }
    }

    /* compiled from: StickerMenuComponentView.java */
    /* loaded from: classes2.dex */
    public class c implements xg.h<i7.l> {
        c() {
            l0.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.l> cVar, i7.l lVar, int i10) {
            l0.this.f14369j.n0(lVar.f44964a);
            return true;
        }
    }

    /* compiled from: StickerMenuComponentView.java */
    /* loaded from: classes2.dex */
    public class d implements xg.h<i7.f> {
        d() {
            l0.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.f> cVar, i7.f fVar, int i10) {
            l0.this.O(fVar);
            return true;
        }
    }

    /* compiled from: StickerMenuComponentView.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class e {

        /* renamed from: a */
        static final /* synthetic */ int[] f14389a;

        /* renamed from: b */
        static final /* synthetic */ int[] f14390b;

        static {
            int[] iArr = new int[StickerSettingsOptionEnum.values().length];
            f14390b = iArr;
            try {
                iArr[StickerSettingsOptionEnum.DARKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14390b[StickerSettingsOptionEnum.OPACITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14390b[StickerSettingsOptionEnum.BLEND_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14390b[StickerSettingsOptionEnum.SHADOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14390b[StickerSettingsOptionEnum.ADD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14390b[StickerSettingsOptionEnum.COLOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14390b[StickerSettingsOptionEnum.DELETE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14390b[StickerSettingsOptionEnum.FLIP_V.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14390b[StickerSettingsOptionEnum.FLIP_H.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14390b[StickerSettingsOptionEnum.TO_FRONT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14390b[StickerSettingsOptionEnum.STRAIGHTEN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14390b[StickerSettingsOptionEnum.NONE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr2 = new int[ColorSubMenuOptionEnum.values().length];
            f14389a = iArr2;
            try {
                iArr2[ColorSubMenuOptionEnum.LIGHT_BLUE_SIGNATURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14389a[ColorSubMenuOptionEnum.DARK_BLUE_SIGNATURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14389a[ColorSubMenuOptionEnum.LIGHT_BLACK_SIGNATURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14389a[ColorSubMenuOptionEnum.DARK_BLACK_SIGNATURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14389a[ColorSubMenuOptionEnum.ADD_NEW_COLOR_SIGNATURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private ArrayList<com.mikepenz.fastadapter.items.a> L() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new i7.f(ColorSubMenuOptionEnum.LIGHT_BLUE_SIGNATURE));
        arrayList.add(new i7.f(ColorSubMenuOptionEnum.DARK_BLUE_SIGNATURE));
        arrayList.add(new i7.f(ColorSubMenuOptionEnum.LIGHT_BLACK_SIGNATURE));
        arrayList.add(new i7.f(ColorSubMenuOptionEnum.DARK_BLACK_SIGNATURE));
        arrayList.add(new i7.f(ColorSubMenuOptionEnum.ADD_NEW_COLOR_SIGNATURE));
        return arrayList;
    }

    public /* synthetic */ void M(int i10) {
        this.f14369j.r0(i10);
    }

    public void O(i7.f fVar) {
        int i10 = e.f14389a[fVar.f44939a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            Q();
                            return;
                        }
                        return;
                    }
                    this.f14369j.r0(-16777216);
                    return;
                }
                this.f14369j.r0(Color.parseColor("#666666"));
                return;
            }
            this.f14369j.r0(Color.parseColor("#101956"));
            return;
        }
        this.f14369j.r0(Color.parseColor("#2196F3"));
    }

    @Override // n7.b
    public void A() {
        StickerModel Z;
        int i10;
        if (this.f14374o != null && (Z = this.f14369j.Z()) != null) {
            I(Z);
            View view = this.f14374o;
            if (this.f14379t.getItemCount() == 0) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            view.setVisibility(i10);
        }
    }

    protected void I(StickerModel stickerModel) {
        ArrayList arrayList = new ArrayList();
        if (this.f14369j.l0() == StickerOpenMode.SIGNATURE) {
            arrayList.add(new i7.o(StickerSettingsOptionEnum.DARKEN));
        }
        if (this.f14369j.k0() != null && this.f14369j.k0().f14119f) {
            arrayList.add(new i7.p(StickerSettingsOptionEnum.COLOR, this.f14369j.o0()));
        }
        arrayList.add(new i7.o(StickerSettingsOptionEnum.OPACITY));
        arrayList.add(new i7.o(StickerSettingsOptionEnum.BLEND_MODE));
        arrayList.add(new i7.o(StickerSettingsOptionEnum.FLIP_H));
        arrayList.add(new i7.o(StickerSettingsOptionEnum.FLIP_V));
        this.f14380u.clear();
        this.f14380u.r(arrayList);
    }

    protected ArrayList<com.mikepenz.fastadapter.items.a> J() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        if (this.f14369j.k0() != null && this.f14369j.k0().f14118e) {
            arrayList.add(new i7.q(StickerSettingsOptionEnum.ADD));
        }
        arrayList.add(new i7.q(StickerSettingsOptionEnum.DELETE));
        return arrayList;
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> K() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new i7.l(ImageBlendModesEnum.NONE));
        arrayList.add(new i7.l(ImageBlendModesEnum.ADD));
        arrayList.add(new i7.l(ImageBlendModesEnum.MULTIPLY));
        arrayList.add(new i7.l(ImageBlendModesEnum.SCREEN));
        arrayList.add(new i7.l(ImageBlendModesEnum.LIGHTEN));
        arrayList.add(new i7.l(ImageBlendModesEnum.DARKEN));
        return arrayList;
    }

    @Override // n7.b
    /* renamed from: N */
    public void v(Context context, View view, m7.o oVar) {
        super.v(context, view, oVar);
        this.f14384y = context;
        this.f14369j = oVar;
        this.f14375p = (SeekSlider) view.findViewById(R.id.seekBar);
        this.f14376q = (SeekSlider) view.findViewById(R.id.darken_seekBar);
        SeekSlider seekSlider = this.f14375p;
        if (seekSlider != null) {
            seekSlider.setOnSeekBarChangeListener(this);
            this.f14375p.setMin(-1.0f);
            this.f14375p.setMax(1.0f);
            this.f14375p.setValue(0.0f);
        }
        SeekSlider seekSlider2 = this.f14376q;
        if (seekSlider2 != null) {
            seekSlider2.setOnSeekBarChangeListener(this);
            this.f14376q.setMin(-3.0f);
            this.f14376q.setMax(3.0f);
            this.f14376q.setSteps(12);
            this.f14376q.setValue(this.f14369j.e0());
        }
        StickerOpenMode stickerOpenMode = oVar.f48765m;
        if (stickerOpenMode != null) {
            this.f14369j.x0(stickerOpenMode);
        }
        this.f14371l = (SPEHRecycler) view.findViewById(R.id.titlebar_tool_list);
        this.f14382w = (RelativeLayout) view.findViewById(R.id.signature_blend_sub_menu_relative);
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        this.f14371l.setAdapter(l02);
        aVar.r(J());
        l02.q0(new a());
        this.f14374o = view.findViewById(R.id.optionBar);
        this.f14370k = (SPEHRecycler) view.findViewById(R.id.optionList);
        tg.a aVar2 = new tg.a();
        this.f14380u = aVar2;
        sg.b l03 = sg.b.l0(aVar2);
        this.f14379t = l03;
        this.f14370k.setAdapter(l03);
        this.f14379t.z0(true);
        this.f14379t.q0(new b());
        this.f14372m = (SPEHRecycler) view.findViewById(R.id.blendingOptions);
        tg.a aVar3 = new tg.a();
        sg.b l04 = sg.b.l0(aVar3);
        this.f14381v = l04;
        this.f14372m.setAdapter(l04);
        aVar3.r(K());
        this.f14381v.z0(true);
        this.f14381v.q0(new c());
        if (this.f14369j.l0() == StickerOpenMode.ADD_PHOTO) {
            B(view, YoutubeVideoKeyEnum.ADD_PHOTO_DEMO_VIDEO.getKey());
        }
        this.f14379t.j0(0, true);
        this.f14383x = (RelativeLayout) view.findViewById(R.id.color_sub_menu_relative);
        this.f14373n = (SPEHRecycler) view.findViewById(R.id.color_options);
        tg.a aVar4 = new tg.a();
        sg.b l05 = sg.b.l0(aVar4);
        this.f14373n.setAdapter(l05);
        aVar4.r(L());
        this.f14373n.setLayoutManager(new GridLayoutManager(context, L().size()));
        l05.q0(new d());
    }

    public void P(StickerSettingsOptionEnum stickerSettingsOptionEnum) {
        if (this.f14377r == stickerSettingsOptionEnum && stickerSettingsOptionEnum.seekbarMode) {
            this.f14377r = StickerSettingsOptionEnum.NONE;
            this.f14379t.v();
        } else {
            this.f14377r = stickerSettingsOptionEnum;
        }
        S();
    }

    public void Q() {
        try {
            int Y = this.f14369j.Y();
            v2.b((Y == 0 || Y == -1) ? -16776961 : -16776961, ((PESEditActivity) this.f14384y).getSupportFragmentManager(), new k0(this));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void R() {
        this.f14369j.m0();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    protected void S() {
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.f14375p != null) {
            float f10 = 0.0f;
            boolean z13 = true;
            switch (e.f14390b[this.f14377r.ordinal()]) {
                case 1:
                    if (this.f14376q.getVisibility() != 8) {
                        z13 = false;
                    }
                    z10 = z13;
                    z13 = false;
                    z11 = z13;
                    z12 = z11;
                    break;
                case 2:
                    this.f14375p.setMin(0.0f);
                    this.f14375p.setMax(255.0f);
                    f10 = this.f14369j.h0();
                    z10 = false;
                    z11 = false;
                    z12 = z11;
                    break;
                case 3:
                    int K = this.f14381v.K(new i7.l(this.f14369j.W()));
                    if (K != -1) {
                        this.f14381v.i0(K);
                    }
                    z11 = true;
                    z10 = false;
                    z13 = false;
                    z12 = false;
                    break;
                case 4:
                    f10 = this.f14369j.j0();
                    z10 = false;
                    z11 = false;
                    z12 = z11;
                    break;
                case 5:
                    R();
                    z10 = false;
                    z13 = false;
                    z11 = z13;
                    z12 = z11;
                    break;
                case 6:
                    if (this.f14383x.getVisibility() != 8) {
                        z13 = false;
                    }
                    z12 = z13;
                    z10 = false;
                    z13 = false;
                    z11 = false;
                    break;
                case 7:
                    this.f14369j.S();
                    z10 = false;
                    z13 = false;
                    z11 = z13;
                    z12 = z11;
                    break;
                case 8:
                    this.f14369j.U(true);
                    z10 = false;
                    z13 = false;
                    z11 = z13;
                    z12 = z11;
                    break;
                case 9:
                    this.f14369j.U(false);
                    z10 = false;
                    z13 = false;
                    z11 = z13;
                    z12 = z11;
                    break;
                case 10:
                    this.f14369j.R();
                    z10 = false;
                    z13 = false;
                    z11 = z13;
                    z12 = z11;
                    break;
                case 11:
                    this.f14369j.y0();
                    z10 = false;
                    z13 = false;
                    z11 = z13;
                    z12 = z11;
                    break;
                case 12:
                default:
                    z10 = false;
                    z13 = false;
                    z11 = z13;
                    z12 = z11;
                    break;
            }
            this.f14375p.setValue(f10);
            if (z13) {
                this.f14375p.setVisibility(0);
            } else {
                this.f14375p.setVisibility(8);
            }
            if (z10) {
                this.f14376q.setVisibility(0);
            } else {
                this.f14376q.setVisibility(8);
            }
            if (z11) {
                this.f14382w.setVisibility(0);
                this.f14372m.setVisibility(0);
            } else {
                this.f14382w.setVisibility(8);
                this.f14372m.setVisibility(8);
            }
            if (z12) {
                this.f14383x.setVisibility(0);
            } else {
                this.f14383x.setVisibility(8);
            }
        }
    }

    @Override // o7.a
    public void a(int i10) {
        if (e.f14390b[this.f14377r.ordinal()] == 6) {
            this.f14369j.r0(i10);
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
    public void b(SeekSlider seekSlider, float f10) {
        if (e.f14390b[this.f14377r.ordinal()] == 1) {
            this.f14369j.t0(f10);
        }
        this.f14369j.F();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
    public void c(SeekSlider seekSlider, float f10) {
        int i10 = e.f14390b[this.f14377r.ordinal()];
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 == 4) {
                    this.f14369j.w0(f10);
                }
            } else {
                this.f14369j.p0(f10);
            }
        } else {
            this.f14369j.v0((int) f10);
        }
        this.f14369j.F();
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, this.f14370k.getHeight()));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", this.f14370k.getHeight(), 0.0f));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected int r() {
        return f14368z;
    }

    @Override // n7.b
    protected void x() {
    }
}
