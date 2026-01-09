package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.activity.PESEditActivity;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.btn.OkBtn;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.DocColorState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import java.util.ArrayList;
/* compiled from: DocColorComponentView.java */
/* loaded from: classes2.dex */
public class o extends n7.b<m7.h> implements SeekSlider.a {

    /* renamed from: j */
    private SeekSlider f14407j;

    /* renamed from: k */
    private SeekSlider f14408k;

    /* renamed from: l */
    private SeekSlider f14409l;

    /* renamed from: m */
    private SeekSlider f14410m;

    /* renamed from: n */
    private SeekSlider f14411n;

    /* renamed from: o */
    private SeekSlider f14412o;

    /* renamed from: p */
    private SPEHRecycler f14413p;

    /* renamed from: q */
    private m7.h f14414q;

    /* renamed from: r */
    private tg.a f14415r;

    /* renamed from: s */
    private sg.b f14416s;

    /* renamed from: t */
    private i7.e f14417t;

    /* renamed from: u */
    private DocColorState f14418u;

    /* renamed from: v */
    private ArrayList<i7.e> f14419v;

    /* renamed from: w */
    private com.cv.lufick.editor.activity.a f14420w;

    /* compiled from: DocColorComponentView.java */
    /* loaded from: classes2.dex */
    public class a implements xg.h<i7.e> {
        a() {
            o.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.e> cVar, i7.e eVar, int i10) {
            ColorOptionEnum colorOptionEnum = eVar.f44917a;
            if (colorOptionEnum != null) {
                w4.k1("DOC_FILTER", "name", colorOptionEnum.name());
            }
            if (!eVar.isSelected()) {
                o.this.O();
                return true;
            }
            w4.v("Click Color/BW's " + eVar.f44917a.name() + " option");
            o.this.f14417t = eVar;
            o.this.f14418u.setCurrentMode(eVar.f44917a);
            o.this.f14418u.setIntensity(eVar.h());
            o.this.f14418u.setIntensity2(eVar.i());
            o.this.f14418u.setIntensity3(eVar.j());
            o.this.f14418u.glslIntensity1 = eVar.f44921e;
            o.this.f14418u.glslIntensity2 = eVar.f44922f;
            o.this.f14418u.glslIntensity3 = eVar.f44923g;
            if (o.this.f14418u.getCurrentMode() == ColorOptionEnum.GRAY || o.this.f14418u.getCurrentMode() == ColorOptionEnum.ORIGINAL) {
                o.this.O();
            } else {
                o.this.O();
            }
            o.this.f14414q.O().callPreviewDirty();
            return true;
        }
    }

    /* compiled from: DocColorComponentView.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f14422a;

        static {
            int[] iArr = new int[ColorOptionEnum.values().length];
            f14422a = iArr;
            try {
                iArr[ColorOptionEnum.BW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14422a[ColorOptionEnum.BW1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14422a[ColorOptionEnum.BW2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14422a[ColorOptionEnum.COLOR1.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14422a[ColorOptionEnum.BW_OPEN_CV_FILTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14422a[ColorOptionEnum.COLOR_OPEN_CV_FILTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14422a[ColorOptionEnum.TEST_OPEN_CV_FILTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14422a[ColorOptionEnum.NATIVE_COLOR_FILTER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14422a[ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14422a[ColorOptionEnum.SIMPLE_COLOR_FILTER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private int L(ColorOptionEnum colorOptionEnum) {
        for (int i10 = 0; i10 < K().size(); i10++) {
            if (K().get(i10).f44917a == colorOptionEnum) {
                return i10;
            }
        }
        return -1;
    }

    public /* synthetic */ void M(OkBtn okBtn, View view) {
        ColorOptionEnum currentMode = this.f14418u.getCurrentMode();
        if (currentMode != ColorOptionEnum.ORIGINAL && currentMode != ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER && currentMode != ColorOptionEnum.NATIVE_COLOR_FILTER) {
            ColorOptionEnum colorOptionEnum = ColorOptionEnum.BW;
        }
        this.f14420w.f14050b.f13920l = currentMode;
        okBtn.onClick(view);
    }

    public void O() {
        boolean z10;
        boolean z11;
        boolean z12;
        DocColorState O = this.f14414q.O();
        boolean z13 = true;
        switch (b.f14422a[O.getCurrentMode().ordinal()]) {
            case 1:
                this.f14407j.setMin(0.0f);
                this.f14407j.setMax(23.0f);
                this.f14407j.setSteps(12);
                this.f14407j.setValue(O.getIntensity());
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 2:
                this.f14407j.setMin(0.0f);
                this.f14407j.setMax(10.0f);
                this.f14407j.setSteps(11);
                this.f14407j.setValue(O.getIntensity());
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 3:
                this.f14407j.setMin(0.0f);
                this.f14407j.setMax(6.0f);
                this.f14407j.setSteps(10);
                this.f14407j.setValue(O.getIntensity());
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 4:
                this.f14407j.setMin(0.0f);
                this.f14407j.setMax(23.0f);
                this.f14407j.setSteps(12);
                this.f14407j.setValue(O.getIntensity());
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 5:
                this.f14407j.setMin(9.0f);
                this.f14407j.setMax(13.0f);
                this.f14407j.setSteps(24);
                this.f14407j.setValue(O.getIntensity());
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 6:
                this.f14407j.setMin(9.0f);
                this.f14407j.setMax(12.0f);
                this.f14407j.setSteps(24);
                this.f14407j.setValue(O.getIntensity());
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 7:
                this.f14407j.setMin(8.0f);
                this.f14407j.setMax(14.0f);
                this.f14407j.setSteps(24);
                this.f14407j.setValue(O.getIntensity());
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 8:
                this.f14407j.setMin(0.2f);
                this.f14407j.setMax(1.5f);
                this.f14407j.setSteps(100);
                this.f14407j.setValue(O.getIntensity());
                this.f14408k.setMin(0.0f);
                this.f14408k.setMax(100.0f);
                this.f14408k.setSteps(100);
                this.f14408k.setValue(O.getIntensity2());
                z10 = true;
                z11 = false;
                z12 = z11;
                break;
            case 9:
                this.f14407j.setMin(0.0f);
                this.f14407j.setMax(100.0f);
                this.f14407j.setSteps(100);
                this.f14407j.setValue(O.getIntensity());
                this.f14410m.setMin(0.0f);
                this.f14410m.setMax(2.0f);
                this.f14410m.setSteps(100);
                this.f14410m.setValue(O.glslIntensity1);
                z12 = true;
                z10 = false;
                z11 = false;
                break;
            case 10:
                this.f14407j.setMin(-0.5f);
                this.f14407j.setMax(0.5f);
                this.f14407j.setSteps(50);
                this.f14407j.setValue(O.getIntensity());
                this.f14408k.setMin(0.0f);
                this.f14408k.setMax(3.0f);
                this.f14408k.setSteps(50);
                this.f14408k.setValue(O.getIntensity2());
                this.f14409l.setMin(0.0f);
                this.f14409l.setMax(2.0f);
                this.f14409l.setSteps(100);
                this.f14409l.setValue(O.getIntensity3());
                z10 = true;
                z11 = true;
                z12 = false;
                break;
            default:
                z10 = false;
                z11 = false;
                z12 = false;
                z13 = false;
                break;
        }
        if (z13) {
            this.f14407j.setVisibility(0);
        } else {
            this.f14407j.setVisibility(8);
        }
        if (z10) {
            this.f14408k.setVisibility(0);
        } else {
            this.f14408k.setVisibility(8);
        }
        if (z11) {
            this.f14409l.setVisibility(0);
        } else {
            this.f14409l.setVisibility(8);
        }
        if (z12) {
            this.f14410m.setVisibility(0);
        } else {
            this.f14410m.setVisibility(8);
        }
        this.f14411n.setVisibility(8);
        this.f14412o.setVisibility(8);
    }

    public ArrayList<i7.e> K() {
        ArrayList<i7.e> arrayList = this.f14419v;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<i7.e> arrayList2 = new ArrayList<>();
        this.f14419v = arrayList2;
        arrayList2.add(new i7.e(ColorOptionEnum.ORIGINAL));
        this.f14419v.add(new i7.e(ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER));
        this.f14419v.add(new i7.e(ColorOptionEnum.NATIVE_COLOR_FILTER));
        this.f14419v.add(new i7.e(ColorOptionEnum.COLOR_OPEN_CV_FILTER));
        this.f14419v.add(new i7.e(ColorOptionEnum.NEW_BLACK_AND_WHITE));
        this.f14419v.add(new i7.e(ColorOptionEnum.BW));
        this.f14419v.add(new i7.e(ColorOptionEnum.BW2));
        this.f14419v.add(new i7.e(ColorOptionEnum.BW_OPEN_CV_FILTER));
        this.f14419v.add(new i7.e(ColorOptionEnum.GRAY));
        this.f14419v.add(new i7.e(ColorOptionEnum.SIMPLE_COLOR_FILTER));
        return this.f14419v;
    }

    @Override // n7.b
    /* renamed from: N */
    public void v(Context context, View view, m7.h hVar) {
        super.v(context, view, hVar);
        this.f14414q = hVar;
        this.f14420w = ((PESEditActivity) context).d0();
        this.f14413p = (SPEHRecycler) view.findViewById(R.id.color_settings);
        this.f14418u = this.f14414q.O();
        if (!TextUtils.isEmpty(this.f14420w.m().p())) {
            this.f14418u.setFilter(z7.f.b(this.f14420w.m().p()));
        }
        this.f14407j = (SeekSlider) view.findViewById(R.id.seekBar);
        this.f14408k = (SeekSlider) view.findViewById(R.id.seekBar2);
        this.f14409l = (SeekSlider) view.findViewById(R.id.seekBar3);
        this.f14410m = (SeekSlider) view.findViewById(R.id.glslSeekBar);
        this.f14411n = (SeekSlider) view.findViewById(R.id.glslSeekBar2);
        this.f14412o = (SeekSlider) view.findViewById(R.id.glslSeekBar3);
        tg.a aVar = new tg.a();
        this.f14415r = aVar;
        sg.b l02 = sg.b.l0(aVar);
        this.f14416s = l02;
        this.f14413p.setAdapter(l02);
        this.f14416s.z0(true);
        int i10 = 0;
        this.f14416s.m0(false);
        this.f14415r.r(K());
        this.f14416s.q0(new a());
        try {
            int L = L(z7.f.b(this.f14420w.m().p()));
            ColorOptionEnum colorOptionEnum = this.f14420w.f14050b.f13920l;
            if (colorOptionEnum != null) {
                i10 = L(colorOptionEnum);
            } else if (L != -1) {
                this.f14419v.get(L).n(this.f14418u.getIntensity());
                this.f14419v.get(L).o(this.f14418u.getIntensity2());
                this.f14419v.get(L).p(this.f14418u.getIntensity3());
                this.f14419v.get(L).f44921e = this.f14418u.glslIntensity1;
                this.f14419v.get(L).f44922f = this.f14418u.glslIntensity2;
                this.f14419v.get(L).f44923g = this.f14418u.glslIntensity3;
                i10 = L;
            }
            this.f14416s.j0(i10, true);
            if (i10 > 4) {
                try {
                    this.f14413p.t1(i10);
                } catch (Exception unused) {
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        this.f14407j.setOnSeekBarChangeListener(this);
        this.f14408k.setOnSeekBarChangeListener(this);
        this.f14409l.setOnSeekBarChangeListener(this);
        this.f14410m.setOnSeekBarChangeListener(this);
        this.f14411n.setOnSeekBarChangeListener(this);
        this.f14412o.setOnSeekBarChangeListener(this);
        OkBtn okBtn = (OkBtn) view.findViewById(R.id.component_okbutton);
        okBtn.setOnClickListener(new n(this, okBtn));
        B(view, "FvnIxmAR418");
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
    public void b(SeekSlider seekSlider, float f10) {
        DocColorState O = this.f14414q.O();
        if (O.getCurrentMode() == ColorOptionEnum.SIMPLE_COLOR_FILTER) {
            if (seekSlider.getId() == R.id.seekBar) {
                O.setIntensity(f10);
                i7.e eVar = this.f14417t;
                if (eVar != null) {
                    eVar.n(f10);
                }
            } else if (seekSlider.getId() == R.id.seekBar2) {
                O.setIntensity2(f10);
                i7.e eVar2 = this.f14417t;
                if (eVar2 != null) {
                    eVar2.o(f10);
                }
            } else if (seekSlider.getId() == R.id.seekBar3) {
                O.setIntensity3(f10);
                i7.e eVar3 = this.f14417t;
                if (eVar3 != null) {
                    eVar3.p(f10);
                }
            } else if (seekSlider.getId() == R.id.glslSeekBar) {
                O.glslIntensity1 = f10;
                i7.e eVar4 = this.f14417t;
                if (eVar4 != null) {
                    eVar4.f44921e = f10;
                }
            } else if (seekSlider.getId() == R.id.glslSeekBar2) {
                O.glslIntensity2 = f10;
                i7.e eVar5 = this.f14417t;
                if (eVar5 != null) {
                    eVar5.f44922f = f10;
                }
            } else if (seekSlider.getId() == R.id.glslSeekBar3) {
                O.glslIntensity3 = f10;
                i7.e eVar6 = this.f14417t;
                if (eVar6 != null) {
                    eVar6.f44923g = f10;
                }
            }
            O.callPreviewDirty();
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
    public void c(SeekSlider seekSlider, float f10) {
        DocColorState O = this.f14414q.O();
        if (O.getCurrentMode() == ColorOptionEnum.GRAY) {
            return;
        }
        if (seekSlider.getId() == R.id.seekBar) {
            O.setIntensity(f10);
            i7.e eVar = this.f14417t;
            if (eVar != null) {
                eVar.n(f10);
            }
        } else if (seekSlider.getId() == R.id.seekBar2) {
            O.setIntensity2(f10);
            i7.e eVar2 = this.f14417t;
            if (eVar2 != null) {
                eVar2.o(f10);
            }
        } else if (seekSlider.getId() == R.id.seekBar3) {
            O.setIntensity3(f10);
            i7.e eVar3 = this.f14417t;
            if (eVar3 != null) {
                eVar3.p(f10);
            }
        } else if (seekSlider.getId() == R.id.glslSeekBar) {
            O.glslIntensity1 = f10;
            i7.e eVar4 = this.f14417t;
            if (eVar4 != null) {
                eVar4.f44921e = f10;
            }
        } else if (seekSlider.getId() == R.id.glslSeekBar2) {
            O.glslIntensity2 = f10;
            i7.e eVar5 = this.f14417t;
            if (eVar5 != null) {
                eVar5.f44922f = f10;
            }
        } else if (seekSlider.getId() == R.id.glslSeekBar3) {
            O.glslIntensity3 = f10;
            i7.e eVar6 = this.f14417t;
            if (eVar6 != null) {
                eVar6.f44923g = f10;
            }
        }
        O.callPreviewDirty();
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, this.f14413p.getHeight()));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", this.f14413p.getHeight(), 0.0f));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected int r() {
        return R.layout.pes_doc_color_filter_layout;
    }

    @Override // n7.b
    protected void x() {
        q().p(new u6.a0());
    }
}
