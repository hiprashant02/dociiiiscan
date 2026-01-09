package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.AdjustOptionEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.colorpickerseekbar.ColorSeekBar;
import java.util.ArrayList;
import u6.b;
/* loaded from: classes2.dex */
public class TuneComponentView extends n7.b<m7.c> implements SeekSlider.a {

    /* renamed from: q  reason: collision with root package name */
    private static final int f14235q = 2131559025;

    /* renamed from: j  reason: collision with root package name */
    private SeekSlider f14236j;

    /* renamed from: k  reason: collision with root package name */
    private m7.c f14237k;

    /* renamed from: l  reason: collision with root package name */
    private SPEHRecycler f14238l;

    /* renamed from: m  reason: collision with root package name */
    private sg.b f14239m;

    /* renamed from: n  reason: collision with root package name */
    private AdjustOptionEnum f14240n = AdjustOptionEnum.NONE;

    /* renamed from: o  reason: collision with root package name */
    private ColorSeekBar f14241o;

    /* renamed from: p  reason: collision with root package name */
    private ColorSeekBar f14242p;

    /* loaded from: classes2.dex */
    public enum OPTION {
        UNDO,
        REDO
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements xg.h<i7.b> {
        a() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.b> cVar, i7.b bVar, int i10) {
            TuneComponentView.this.I(bVar.f44902a);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements ColorSeekBar.a {
        b() {
        }

        @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.colorpickerseekbar.ColorSeekBar.a
        public void a(int i10, int i11, int i12) {
            TuneComponentView.this.b(null, androidx.core.graphics.a.k(i12, i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements ColorSeekBar.a {
        c() {
        }

        @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.colorpickerseekbar.ColorSeekBar.a
        public void a(int i10, int i11, int i12) {
            TuneComponentView.this.f14237k.W().N(i12);
            TuneComponentView.this.f14237k.W().callPreviewDirty();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14246a;

        static {
            int[] iArr = new int[AdjustOptionEnum.values().length];
            f14246a = iArr;
            try {
                iArr[AdjustOptionEnum.BRIGHTNESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14246a[AdjustOptionEnum.CONTRAST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14246a[AdjustOptionEnum.GAMMA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14246a[AdjustOptionEnum.SATURATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14246a[AdjustOptionEnum.CLARITY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14246a[AdjustOptionEnum.SHADOW.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14246a[AdjustOptionEnum.HIGHLIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14246a[AdjustOptionEnum.EXPOSURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14246a[AdjustOptionEnum.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14246a[AdjustOptionEnum.AUTO_FIX.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14246a[AdjustOptionEnum.COLOR_INTENSITY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14246a[AdjustOptionEnum.DOCUMENTARY.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14246a[AdjustOptionEnum.DUO_TONE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14246a[AdjustOptionEnum.FILL_LIGHT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14246a[AdjustOptionEnum.GRAIN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14246a[AdjustOptionEnum.SEPIA.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14246a[AdjustOptionEnum.TEMPERATURE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f14246a[AdjustOptionEnum.TINT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f14246a[AdjustOptionEnum.VIGNETTE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    protected ArrayList<i7.b> G() {
        ArrayList<i7.b> arrayList = new ArrayList<>();
        arrayList.add(new i7.b(AdjustOptionEnum.BRIGHTNESS));
        arrayList.add(new i7.b(AdjustOptionEnum.CONTRAST));
        arrayList.add(new i7.b(AdjustOptionEnum.SATURATION));
        arrayList.add(new i7.b(AdjustOptionEnum.EXPOSURE));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n7.b
    /* renamed from: H */
    public void v(Context context, View view, m7.c cVar) {
        super.v(context, view, cVar);
        this.f14237k = cVar;
        this.f14238l = (SPEHRecycler) view.findViewById(R.id.optionList);
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        this.f14239m = l02;
        this.f14238l.setAdapter(l02);
        aVar.r(G());
        this.f14239m.z0(true);
        this.f14239m.m0(false);
        this.f14239m.q0(new a());
        SeekSlider seekSlider = (SeekSlider) view.findViewById(R.id.seekBar);
        this.f14236j = seekSlider;
        seekSlider.setOnSeekBarChangeListener(this);
        this.f14236j.setVisibility(8);
        ColorSeekBar colorSeekBar = (ColorSeekBar) view.findViewById(R.id.colorSliderOne);
        this.f14241o = colorSeekBar;
        colorSeekBar.setOnColorChangeListener(new b());
        ColorSeekBar colorSeekBar2 = (ColorSeekBar) view.findViewById(R.id.colorSliderTwo);
        this.f14242p = colorSeekBar2;
        colorSeekBar2.setOnColorChangeListener(new c());
    }

    public void I(AdjustOptionEnum adjustOptionEnum) {
        boolean z10;
        if (this.f14240n == adjustOptionEnum) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            adjustOptionEnum = AdjustOptionEnum.NONE;
        }
        this.f14240n = adjustOptionEnum;
        if (z10) {
            this.f14239m.v();
        }
        L();
    }

    public void J(float f10) {
        K(f10, -1.0f, 1.0f, 1024);
    }

    public void K(float f10, float f11, float f12, int i10) {
        float percentageProgress = this.f14236j.getPercentageProgress();
        this.f14236j.setSteps(i10);
        this.f14236j.setMin(f11);
        this.f14236j.setMax(f12);
        this.f14236j.setPercentageProgress(percentageProgress);
        this.f14236j.setValue(f10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    protected void L() {
        float f10;
        boolean z10;
        boolean z11;
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.c W = this.f14237k.W();
        boolean z12 = true;
        switch (d.f14246a[this.f14240n.ordinal()]) {
            case 1:
                w4.v("Click Adjust's BRIGHTNESS option");
                J(this.f14237k.N());
                z10 = false;
                z11 = false;
                break;
            case 2:
                w4.v("Click Adjust's CONTRAST option");
                float P = this.f14237k.P();
                if (P > 0.0f) {
                    P /= 2.0f;
                }
                J(P);
                z10 = false;
                z11 = false;
                break;
            case 3:
                float R = this.f14237k.R() - 1.0f;
                if (R > 0.0f) {
                    f10 = R / 2.0f;
                } else {
                    f10 = R / 0.5f;
                }
                J(f10);
                z10 = false;
                z11 = false;
                break;
            case 4:
                w4.v("Click Adjust's SATURATION option");
                J(this.f14237k.U());
                z10 = false;
                z11 = false;
                break;
            case 5:
                J(this.f14237k.O());
                z10 = false;
                z11 = false;
                break;
            case 6:
                J(this.f14237k.X() / 2.0f);
                z10 = false;
                z11 = false;
                break;
            case 7:
                J(this.f14237k.S());
                z10 = false;
                z11 = false;
                break;
            case 8:
                w4.v("Click Adjust's EXPOSURE option");
                J(this.f14237k.Q());
                z10 = false;
                z11 = false;
                break;
            case 9:
                J(0.0f);
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 10:
                K(W.a(), 0.0f, 0.8f, 10);
                z10 = false;
                z11 = false;
                break;
            case 11:
                z10 = false;
                z11 = false;
                z12 = z11;
                break;
            case 12:
                K(W.i(), 0.0f, 1.0f, 3);
                z10 = false;
                z11 = false;
                break;
            case 13:
                int j10 = W.j();
                int l10 = W.l();
                this.f14241o.setColor(j10);
                this.f14242p.setColor(l10);
                z10 = true;
                z11 = true;
                z12 = false;
                break;
            case 14:
                K(W.o(), 0.0f, 1.0f, 100);
                z10 = false;
                z11 = false;
                break;
            case 15:
                K(W.z(), 0.0f, 1.0f, 100);
                z10 = false;
                z11 = false;
                break;
            case 16:
                K(W.C(), 0.0f, 1.0f, 3);
                z10 = false;
                z11 = false;
                break;
            case 17:
                K(W.E(), -0.5f, 0.5f, 100);
                z10 = false;
                z11 = false;
                break;
            case 18:
                this.f14241o.setColor(W.F());
                z10 = true;
                z11 = false;
                z12 = z11;
                break;
            case 19:
                K(W.G(), 0.0f, 1.0f, 100);
                z10 = false;
                z11 = false;
                break;
            default:
                throw new RuntimeException("Slider unspported" + this.f14240n);
        }
        if (z12) {
            this.f14236j.setVisibility(0);
        } else {
            this.f14236j.setVisibility(8);
        }
        if (z10) {
            this.f14241o.setVisibility(0);
        } else {
            this.f14241o.setVisibility(8);
        }
        if (z11) {
            this.f14242p.setVisibility(0);
        } else {
            this.f14242p.setVisibility(8);
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
    public void b(SeekSlider seekSlider, float f10) {
        float f11;
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.c W = this.f14237k.W();
        switch (d.f14246a[this.f14240n.ordinal()]) {
            case 1:
                this.f14237k.Y(f10);
                return;
            case 2:
                m7.c cVar = this.f14237k;
                if (f10 > 0.0f) {
                    f10 *= 2.0f;
                }
                cVar.b0(f10);
                return;
            case 3:
                m7.c cVar2 = this.f14237k;
                if (f10 > 0.0f) {
                    f11 = f10 * 2.0f;
                } else {
                    f11 = f10 * 0.5f;
                }
                cVar2.e0(f11 + 1.0f);
                return;
            case 4:
                this.f14237k.g0(f10);
                return;
            case 5:
                this.f14237k.Z(f10);
                return;
            case 6:
                this.f14237k.h0(f10 * 2.0f);
                return;
            case 7:
                this.f14237k.f0(f10);
                return;
            case 8:
                this.f14237k.d0(f10);
                return;
            case 9:
            case 11:
            default:
                return;
            case 10:
                W.H(f10);
                W.callPreviewDirty();
                return;
            case 12:
                W.L(f10);
                W.callPreviewDirty();
                return;
            case 13:
                W.M((int) f10);
                W.callPreviewDirty();
                return;
            case 14:
                W.P(f10);
                W.callPreviewDirty();
                return;
            case 15:
                W.R(f10);
                W.callPreviewDirty();
                return;
            case 16:
                W.W(f10);
                W.callPreviewDirty();
                return;
            case 17:
                W.Y(f10);
                W.callPreviewDirty();
                return;
            case 18:
                W.Z((int) f10);
                W.callPreviewDirty();
                return;
            case 19:
                W.b0(f10);
                W.callPreviewDirty();
                return;
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
    public void c(SeekSlider seekSlider, float f10) {
        this.f14237k.F();
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, this.f14238l.getHeight()));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", this.f14238l.getHeight(), 0.0f));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected int r() {
        return f14235q;
    }

    @Override // n7.b
    protected void x() {
        SeekSlider seekSlider = this.f14236j;
        if (seekSlider != null) {
            seekSlider.setOnSeekBarChangeListener(null);
        }
        ColorSeekBar colorSeekBar = this.f14241o;
        if (colorSeekBar != null) {
            colorSeekBar.setOnColorChangeListener(null);
        }
        ColorSeekBar colorSeekBar2 = this.f14242p;
        if (colorSeekBar2 != null) {
            colorSeekBar2.setOnColorChangeListener(null);
        }
        q().m(new b.C0716b());
    }
}
