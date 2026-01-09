package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.cv.docscanner.R;
import com.cv.docscanner.YoutubeVideoKeyEnum;
import com.cv.lufick.common.helper.v2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.activity.PESEditActivity;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.TextSettingsOptionEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.TextDrawModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ImageBlendModesEnum;
import java.util.ArrayList;
import java.util.List;
import o7.e;
import org.greenrobot.eventbus.ThreadMode;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes2.dex */
public class TextMenuComponentView extends n7.b<m7.p> implements o7.a, SeekSlider.a, e.g, e.i {
    private static final int F = 2131559035;
    private SeekSlider A;
    private ArrayList<i7.r> B;
    private Context C;
    private o7.e D;

    /* renamed from: l */
    private m7.p f14214l;

    /* renamed from: m */
    private Paint.Align f14215m;

    /* renamed from: q */
    private SPEHRecycler f14219q;

    /* renamed from: r */
    sg.b f14220r;

    /* renamed from: s */
    private SPEHRecycler f14221s;

    /* renamed from: t */
    private SPEHRecycler f14222t;

    /* renamed from: u */
    private sg.b f14223u;

    /* renamed from: v */
    private tg.a f14224v;

    /* renamed from: w */
    private sg.b f14225w;

    /* renamed from: x */
    private sg.b f14226x;

    /* renamed from: y */
    private sg.b f14227y;

    /* renamed from: j */
    private final int f14212j = -1;

    /* renamed from: k */
    private final int f14213k = 16777215;
    public String E = "TextMenuComponentView";

    /* renamed from: n */
    private int f14216n = -1;

    /* renamed from: o */
    private int f14217o = 16777215;

    /* renamed from: p */
    private com.cv.lufick.common.model.r f14218p = null;

    /* renamed from: z */
    private TextSettingsOptionEnum f14228z = TextSettingsOptionEnum.NONE;

    /* loaded from: classes2.dex */
    public enum OPTION {
        UNDO,
        REDO
    }

    /* loaded from: classes2.dex */
    public class a implements xg.h<i7.r> {
        a() {
            TextMenuComponentView.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.r> cVar, i7.r rVar, int i10) {
            TextMenuComponentView.this.e0(rVar);
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class b implements xg.h<com.cv.lufick.common.model.r> {
        b() {
            TextMenuComponentView.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<com.cv.lufick.common.model.r> cVar, com.cv.lufick.common.model.r rVar, int i10) {
            TextMenuComponentView.this.h0(rVar);
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class c implements xg.h<i7.m> {
        c() {
            TextMenuComponentView.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.m> cVar, i7.m mVar, int i10) {
            TextMenuComponentView.this.f14214l.U0(mVar);
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class d implements xg.h<i7.l> {
        d() {
            TextMenuComponentView.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.l> cVar, i7.l lVar, int i10) {
            TextMenuComponentView.this.f14214l.O0(lVar.f44964a);
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class e {

        /* renamed from: a */
        static final /* synthetic */ int[] f14233a;

        /* renamed from: b */
        static final /* synthetic */ int[] f14234b;

        static {
            int[] iArr = new int[Paint.Align.values().length];
            f14234b = iArr;
            try {
                iArr[Paint.Align.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14234b[Paint.Align.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14234b[Paint.Align.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[TextSettingsOptionEnum.values().length];
            f14233a = iArr2;
            try {
                iArr2[TextSettingsOptionEnum.COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14233a[TextSettingsOptionEnum.BG_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14233a[TextSettingsOptionEnum.ADD.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14233a[TextSettingsOptionEnum.EDIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14233a[TextSettingsOptionEnum.FONT.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14233a[TextSettingsOptionEnum.ALIGN.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14233a[TextSettingsOptionEnum.DELETE.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14233a[TextSettingsOptionEnum.FLIP_V.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14233a[TextSettingsOptionEnum.FLIP_H.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14233a[TextSettingsOptionEnum.TO_FRONT.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14233a[TextSettingsOptionEnum.STRAIGHTEN.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14233a[TextSettingsOptionEnum.LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14233a[TextSettingsOptionEnum.CENTER.ordinal()] = 13;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14233a[TextSettingsOptionEnum.RIGHT.ordinal()] = 14;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f14233a[TextSettingsOptionEnum.BOLD.ordinal()] = 15;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f14233a[TextSettingsOptionEnum.ITALIC.ordinal()] = 16;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f14233a[TextSettingsOptionEnum.UNDERLINE.ordinal()] = 17;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f14233a[TextSettingsOptionEnum.TEXTURE.ordinal()] = 18;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f14233a[TextSettingsOptionEnum.BLEND.ordinal()] = 19;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f14233a[TextSettingsOptionEnum.OPACITY.ordinal()] = 20;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f14233a[TextSettingsOptionEnum.SHADOW.ordinal()] = 21;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f14233a[TextSettingsOptionEnum.LETTER_SPACING.ordinal()] = 22;
            } catch (NoSuchFieldError unused25) {
            }
        }
    }

    public /* synthetic */ boolean Y(View view, sg.c cVar, i7.r rVar, int i10) {
        e0(rVar);
        return true;
    }

    public /* synthetic */ boolean Z(View view, sg.c cVar, i7.s sVar, int i10) {
        e0(sVar);
        return true;
    }

    public /* synthetic */ boolean a0(View view, sg.c cVar, i7.t tVar, int i10) {
        int f10 = tVar.f();
        this.f14216n = f10;
        this.f14214l.Q0(f10, this.f14217o);
        return true;
    }

    public /* synthetic */ void b0(int i10) {
        this.f14217o = i10;
        this.f14214l.Q0(this.f14216n, i10);
    }

    public /* synthetic */ void c0(int i10) {
        this.f14216n = i10;
        this.f14214l.Q0(i10, this.f14217o);
    }

    private void g0() {
        if (T() != null && !T().isWaterMark()) {
            try {
                v2.b(this.f14216n, ((PESEditActivity) this.C).getSupportFragmentManager(), new r0(this));
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    @Override // n7.b
    public void A() {
        this.f14214l.A0();
    }

    @Override // o7.e.g
    public void C(Bundle bundle) {
        try {
            String string = bundle.getString("TEXT_INPUT");
            if (T() == null) {
                w4.v("TextMenuComponentView textDrawModel object config is null");
            } else if (!TextUtils.isEmpty(string)) {
                this.f14214l.c1(string);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    protected ArrayList<com.cv.lufick.common.model.r> L() {
        return this.f14214l.o().h();
    }

    protected ArrayList<i7.r> M() {
        ArrayList<i7.r> arrayList = this.B;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<i7.r> arrayList2 = new ArrayList<>();
        this.B = arrayList2;
        arrayList2.add(new i7.r(TextSettingsOptionEnum.BOLD));
        this.B.add(new i7.r(TextSettingsOptionEnum.ITALIC));
        this.B.add(new i7.r(TextSettingsOptionEnum.UNDERLINE));
        this.B.add(new i7.r(TextSettingsOptionEnum.LEFT));
        this.B.add(new i7.r(TextSettingsOptionEnum.CENTER));
        this.B.add(new i7.r(TextSettingsOptionEnum.RIGHT));
        return this.B;
    }

    protected ArrayList<com.mikepenz.fastadapter.items.a> N() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new i7.r(TextSettingsOptionEnum.EDIT));
        arrayList.add(new i7.r(TextSettingsOptionEnum.FONT));
        arrayList.add(new i7.r(TextSettingsOptionEnum.COLOR));
        if (T() != null && !T().isWaterMark()) {
            arrayList.add(new i7.r(TextSettingsOptionEnum.BG_COLOR));
        }
        arrayList.add(new i7.r(TextSettingsOptionEnum.ALIGN));
        if (T() != null && !T().isWaterMark()) {
            arrayList.add(new i7.r(TextSettingsOptionEnum.FLIP_H));
            arrayList.add(new i7.r(TextSettingsOptionEnum.FLIP_V));
        }
        if (T() != null && !T().isWaterMark()) {
            arrayList.add(new i7.s(TextSettingsOptionEnum.TEXTURE));
        }
        arrayList.add(new i7.s(TextSettingsOptionEnum.OPACITY));
        if (T() != null && !T().isWaterMark()) {
            arrayList.add(new i7.s(TextSettingsOptionEnum.SHADOW));
            arrayList.add(new i7.s(TextSettingsOptionEnum.LETTER_SPACING));
            arrayList.add(new i7.s(TextSettingsOptionEnum.BLEND));
        }
        return arrayList;
    }

    protected ArrayList<com.mikepenz.fastadapter.items.a> O() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new i7.m(-1));
        arrayList.add(new i7.m((int) R.drawable.pattern1));
        arrayList.add(new i7.m((int) R.drawable.pattern2));
        arrayList.add(new i7.m((int) R.drawable.spe_texures_01));
        arrayList.add(new i7.m((int) R.drawable.spe_texures_02));
        arrayList.add(new i7.m((int) R.drawable.spe_texures_03));
        arrayList.add(new i7.m((int) R.drawable.spe_texures_04));
        arrayList.add(new i7.m((int) R.drawable.spe_texures_05));
        arrayList.add(new i7.m((int) R.drawable.spe_texures_06));
        arrayList.add(new i7.m((int) R.drawable.spe_texures_07));
        arrayList.add(new i7.m((int) R.drawable.spe_texures_08));
        return arrayList;
    }

    protected ArrayList<com.mikepenz.fastadapter.items.a> P() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new i7.s(TextSettingsOptionEnum.ADD));
        arrayList.add(new i7.s(TextSettingsOptionEnum.DELETE));
        return arrayList;
    }

    public sg.b Q() {
        sg.b bVar = this.f14223u;
        if (bVar != null) {
            return bVar;
        }
        tg.a aVar = new tg.a();
        this.f14224v = aVar;
        sg.b l02 = sg.b.l0(aVar);
        this.f14223u = l02;
        this.f14221s.setAdapter(l02);
        this.f14224v.r(M());
        this.f14223u.z0(true);
        this.f14223u.p0(true);
        this.f14223u.q0(new a());
        return this.f14223u;
    }

    public sg.b R() {
        sg.b bVar = this.f14227y;
        if (bVar != null) {
            return bVar;
        }
        tg.a aVar = new tg.a();
        this.f14227y = sg.b.l0(aVar);
        aVar.r(S());
        this.f14227y.z0(true);
        this.f14227y.q0(new d());
        return this.f14227y;
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> S() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new i7.l(ImageBlendModesEnum.NONE));
        arrayList.add(new i7.l(ImageBlendModesEnum.ADD));
        arrayList.add(new i7.l(ImageBlendModesEnum.MULTIPLY));
        arrayList.add(new i7.l(ImageBlendModesEnum.SCREEN));
        arrayList.add(new i7.l(ImageBlendModesEnum.LIGHTEN));
        arrayList.add(new i7.l(ImageBlendModesEnum.DARKEN));
        return arrayList;
    }

    TextDrawModel T() {
        return this.f14214l.A0();
    }

    public sg.b U() {
        sg.b bVar = this.f14225w;
        if (bVar != null) {
            return bVar;
        }
        tg.a aVar = new tg.a();
        this.f14225w = sg.b.l0(aVar);
        aVar.r(L());
        this.f14225w.z0(true);
        this.f14225w.q0(new b());
        return this.f14225w;
    }

    public int V(TextSettingsOptionEnum textSettingsOptionEnum) {
        List<Item> l10 = this.f14224v.l();
        if (l10 == 0) {
            return -1;
        }
        for (int i10 = 0; i10 < l10.size(); i10++) {
            if ((l10.get(i10) instanceof i7.r) && ((i7.r) l10.get(i10)).f44978a == textSettingsOptionEnum) {
                return i10;
            }
        }
        return -1;
    }

    public sg.b W() {
        sg.b bVar = this.f14226x;
        if (bVar != null) {
            return bVar;
        }
        tg.a aVar = new tg.a();
        this.f14226x = sg.b.l0(aVar);
        aVar.r(O());
        this.f14226x.z0(true);
        this.f14226x.q0(new c());
        return this.f14226x;
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> X() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new i7.t(1, Color.parseColor("#000000")));
        arrayList.add(new i7.t(2, Color.parseColor("#ffffff")));
        arrayList.add(new i7.t(3, Color.parseColor("#5e391f")));
        arrayList.add(new i7.t(4, Color.parseColor("#d616ff")));
        arrayList.add(new i7.t(5, Color.parseColor("#ff2f91")));
        arrayList.add(new i7.t(6, Color.parseColor("#fe1e1e")));
        arrayList.add(new i7.t(7, Color.parseColor("#f4773c")));
        arrayList.add(new i7.t(8, Color.parseColor("#ffa143")));
        arrayList.add(new i7.t(9, Color.parseColor("#fff79b")));
        arrayList.add(new i7.t(10, Color.parseColor("#7fdc13")));
        arrayList.add(new i7.t(11, Color.parseColor("#1aa247")));
        arrayList.add(new i7.t(12, Color.parseColor("#fff314")));
        arrayList.add(new i7.t(13, Color.parseColor("#3af4d3")));
        arrayList.add(new i7.t(14, Color.parseColor("#6edeff")));
        arrayList.add(new i7.t(15, Color.parseColor("#c4c4ff")));
        arrayList.add(new i7.t(16, Color.parseColor("#4e6dd7")));
        arrayList.add(new i7.t(17, Color.parseColor("#8e68b5")));
        arrayList.add(new i7.t(18, Color.parseColor("#ffddff")));
        arrayList.add(new i7.t(19, Color.parseColor("#ff9fcf")));
        arrayList.add(new i7.t(20, Color.parseColor("#c2bfb6")));
        return arrayList;
    }

    @Override // o7.a
    public void a(int i10) {
        int i11 = e.f14233a[this.f14228z.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                this.f14217o = i10;
            }
        } else {
            this.f14216n = i10;
        }
        this.f14214l.Q0(this.f14216n, this.f14217o);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
    public void c(SeekSlider seekSlider, float f10) {
        switch (e.f14233a[this.f14228z.ordinal()]) {
            case 20:
                this.f14214l.v0((int) f10);
                return;
            case 21:
                this.f14214l.Y0(f10);
                return;
            case 22:
                this.f14214l.W0(f10);
                return;
            default:
                return;
        }
    }

    @Override // n7.b
    /* renamed from: d0 */
    public void v(Context context, View view, m7.p pVar) {
        Paint.Align align;
        int X;
        com.cv.lufick.common.model.r rVar;
        int i10;
        super.v(context, view, pVar);
        this.C = context;
        this.f14214l = pVar;
        TextDrawModel A0 = pVar.A0();
        if (A0 != null) {
            align = A0.getAlign();
        } else {
            align = Paint.Align.LEFT;
        }
        this.f14215m = align;
        if (A0 != null) {
            X = A0.getColor();
        } else {
            X = w4.X();
        }
        this.f14216n = X;
        if (A0 != null) {
            rVar = A0.getFont();
        } else {
            rVar = this.f14214l.o().h().get(0);
        }
        this.f14218p = rVar;
        if (A0 != null) {
            i10 = A0.getBackgroundColor();
        } else {
            i10 = 16777215;
        }
        this.f14217o = i10;
        this.f14219q = (SPEHRecycler) view.findViewById(R.id.optionList);
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        this.f14220r = l02;
        this.f14219q.setAdapter(l02);
        aVar.r(N());
        this.f14220r.z0(true);
        this.f14220r.q0(new n0(this));
        tg.a aVar2 = new tg.a();
        sg.b l03 = sg.b.l0(aVar2);
        ((SPEHRecycler) view.findViewById(R.id.titlebar_tool_list)).setAdapter(l03);
        aVar2.r(P());
        l03.q0(new o0(this));
        o7.e eVar = (o7.e) ((androidx.appcompat.app.d) context).getSupportFragmentManager().k0(this.E);
        this.D = eVar;
        if (eVar != null) {
            eVar.N(this);
            this.D.P(this);
        }
        this.f14221s = (SPEHRecycler) view.findViewById(R.id.extraOptionsList);
        SeekSlider seekSlider = (SeekSlider) view.findViewById(R.id.seekBar);
        this.A = seekSlider;
        seekSlider.setOnSeekBarChangeListener(this);
        SPEHRecycler sPEHRecycler = (SPEHRecycler) view.findViewById(R.id.quickOptionList);
        this.f14222t = sPEHRecycler;
        sPEHRecycler.setVisibility(8);
        tg.a aVar3 = new tg.a();
        sg.b l04 = sg.b.l0(aVar3);
        this.f14222t.setAdapter(l04);
        aVar3.r(X());
        l04.z0(true);
        l04.q0(new p0(this));
        try {
            q().r(this);
        } catch (Exception unused) {
        }
        if (A0.isWaterMark()) {
            B(view, YoutubeVideoKeyEnum.WATERMARK_VIDEO.getKey());
        } else {
            B(view, YoutubeVideoKeyEnum.TEXT_EDIT_SCREEN.getKey());
        }
    }

    public void e0(i7.r rVar) {
        TextSettingsOptionEnum textSettingsOptionEnum = rVar.f44978a;
        if (this.f14228z == textSettingsOptionEnum && textSettingsOptionEnum.seekbarMode) {
            this.f14228z = TextSettingsOptionEnum.NONE;
            this.f14220r.v();
        } else {
            this.f14228z = textSettingsOptionEnum;
        }
        try {
            k0(rVar);
        } catch (Exception e10) {
            super.o(false);
            o6.a.h(e10);
        }
    }

    protected void f0() {
        try {
            v2.b(this.f14217o, ((PESEditActivity) this.C).getSupportFragmentManager(), new q0(this));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void h0(com.cv.lufick.common.model.r rVar) {
        this.f14218p = rVar;
        this.f14214l.S0(rVar);
    }

    public void i0(TextDrawModel textDrawModel) {
        Bundle bundle = new Bundle();
        bundle.putString("TEXT_INPUT", textDrawModel.getSafeText());
        o7.e o10 = new e.f(this.C).x(R.string.edit_text).r(R.string.f11025ok).v(this).w(this).t(o7.b.class, bundle).o();
        this.D = o10;
        o10.show(((PESEditActivity) this.C).getSupportFragmentManager(), this.E);
    }

    public void j0() {
        int V;
        if (this.f14223u == null) {
            Q();
        }
        this.f14223u.v();
        int i10 = e.f14234b[this.f14215m.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    V = 0;
                } else {
                    V = V(TextSettingsOptionEnum.RIGHT);
                }
            } else {
                V = V(TextSettingsOptionEnum.CENTER);
            }
        } else {
            V = V(TextSettingsOptionEnum.LEFT);
        }
        if (V != -1) {
            this.f14223u.i0(V);
        }
        if (this.f14214l.z0()) {
            this.f14223u.i0(V(TextSettingsOptionEnum.BOLD));
        }
        if (this.f14214l.F0()) {
            this.f14223u.i0(V(TextSettingsOptionEnum.ITALIC));
        }
        if (this.f14214l.K0()) {
            this.f14223u.i0(V(TextSettingsOptionEnum.UNDERLINE));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void k0(i7.r rVar) {
        boolean z10;
        boolean z11;
        m7.p pVar;
        m7.p pVar2;
        m7.p pVar3;
        if (T() == null) {
            return;
        }
        boolean z12 = true;
        switch (e.f14233a[this.f14228z.ordinal()]) {
            case 1:
                g0();
                z10 = false;
                z11 = true;
                z12 = false;
                break;
            case 2:
                f0();
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 3:
                m7.p pVar4 = this.f14214l;
                if (pVar4.f14133l) {
                    pVar4.M0();
                } else {
                    pVar4.L0();
                }
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 4:
                i0(this.f14214l.E0());
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 5:
                this.f14221s.setAdapter(U());
                z10 = false;
                z11 = false;
                break;
            case 6:
                this.f14221s.setAdapter(Q());
                j0();
                z10 = false;
                z11 = false;
                break;
            case 7:
                this.f14214l.S();
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 8:
                this.f14214l.U(true);
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 9:
                this.f14214l.U(false);
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 10:
                this.f14214l.R();
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 11:
                this.f14214l.y0();
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 12:
                Paint.Align align = Paint.Align.LEFT;
                this.f14215m = align;
                this.f14214l.N0(align);
                j0();
                z10 = false;
                z11 = false;
                break;
            case 13:
                Paint.Align align2 = Paint.Align.CENTER;
                this.f14215m = align2;
                this.f14214l.N0(align2);
                j0();
                z10 = false;
                z11 = false;
                break;
            case 14:
                Paint.Align align3 = Paint.Align.RIGHT;
                this.f14215m = align3;
                this.f14214l.N0(align3);
                j0();
                z10 = false;
                z11 = false;
                break;
            case 15:
                this.f14214l.P0(!pVar.z0());
                j0();
                z10 = false;
                z11 = false;
                break;
            case 16:
                this.f14214l.V0(!pVar2.F0());
                j0();
                z10 = false;
                z11 = false;
                break;
            case 17:
                this.f14214l.d1(!pVar3.K0());
                j0();
                z10 = false;
                z11 = false;
                break;
            case 18:
                this.f14221s.setAdapter(W());
                z10 = false;
                z11 = false;
                break;
            case 19:
                this.f14221s.setAdapter(R());
                z10 = false;
                z11 = false;
                break;
            case 20:
                this.A.setMin(0.0f);
                this.A.setMax(255.0f);
                this.A.setSteps(LoaderCallbackInterface.INIT_FAILED);
                this.A.setValue(this.f14214l.h0());
                z11 = false;
                z10 = true;
                z12 = z11;
                break;
            case 21:
                this.A.setMin(0.0f);
                this.A.setMax(100.0f);
                this.A.setSteps(100);
                this.A.setValue(this.f14214l.J0());
                z11 = false;
                z10 = true;
                z12 = z11;
                break;
            case 22:
                this.A.setMin(-1.0f);
                this.A.setMax(1.0f);
                this.A.setSteps(500);
                this.A.setValue(this.f14214l.H0());
                z11 = false;
                z10 = true;
                z12 = z11;
                break;
            default:
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
        }
        if (z12) {
            this.f14221s.setVisibility(0);
        } else {
            this.f14221s.setVisibility(8);
        }
        if (z10) {
            this.A.setVisibility(0);
        } else {
            this.A.setVisibility(8);
        }
        if (T() != null && T().isWaterMark()) {
            if (z11 && rVar.isSelected()) {
                this.f14222t.setVisibility(0);
            } else {
                this.f14222t.setVisibility(8);
            }
        }
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, this.f14219q.getHeight()));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", this.f14219q.getHeight(), 0.0f));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(w7.g gVar) {
        i0(this.f14214l.E0());
    }

    @Override // n7.b
    protected int r() {
        return F;
    }

    @Override // n7.b
    protected void x() {
        m7.p pVar = this.f14214l;
        if (pVar != null) {
            pVar.B().l(this);
        }
        sg.b bVar = this.f14223u;
        if (bVar != null) {
            bVar.q0(null);
            this.f14223u = null;
        }
        sg.b bVar2 = this.f14225w;
        if (bVar2 != null) {
            bVar2.q0(null);
            this.f14225w = null;
        }
        sg.b bVar3 = this.f14226x;
        if (bVar3 != null) {
            bVar3.q0(null);
            this.f14226x = null;
        }
        sg.b bVar4 = this.f14227y;
        if (bVar4 != null) {
            bVar4.q0(null);
            this.f14227y = null;
        }
        o7.e eVar = this.D;
        if (eVar != null && eVar.isAdded()) {
            this.D.I();
        }
        try {
            q().w(this);
        } catch (Exception unused) {
        }
    }

    @Override // o7.e.i
    public void E() {
    }

    @to.l(priority = -1, sticky = true, threadMode = ThreadMode.MAIN)
    public void changeQuickOptionVisibility(u6.y yVar) {
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
    public void b(SeekSlider seekSlider, float f10) {
    }
}
