package com.bytedance.sdk.openadsdk.core.yN.tU;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.widget.ACI;
import com.bytedance.sdk.openadsdk.utils.QM;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.uV;
import e4.a;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import y3.c;
/* loaded from: classes.dex */
public class LbE extends QlQ {
    private final Rect CD;
    private final int Cn;
    private float Cps;
    private TextView FBi;
    private boolean FGr;
    private ColorStateList FKK;
    private SeekBar FQj;
    private ImageView Fyd;
    private final Rect GzA;
    private TextView HVo;
    private View Jl;
    private ColorStateList Kk;
    private float Kuk;
    private final View.OnTouchListener LM;
    private View MC;
    private ImageView NpP;
    private int OgT;
    private final Rect Qd;
    private final ACI SaP;
    private int Un;
    private int WI;
    private final Rect XXD;
    private ImageView YrO;
    private int ZRY;
    private int akK;
    private TextView cD;

    /* renamed from: cm  reason: collision with root package name */
    private TextView f10951cm;
    private boolean fEc;
    private ColorStateList fS;

    /* renamed from: il  reason: collision with root package name */
    private float f10952il;
    private float jM;

    /* renamed from: ka  reason: collision with root package name */
    private int f10953ka;
    private float muP;
    private View nvZ;
    private ImageView pNK;
    private TextView qH;

    /* renamed from: rn  reason: collision with root package name */
    private final qv f10954rn;
    private final Rect sI;
    private TextView uV;
    private final int wJ;

    /* renamed from: wb  reason: collision with root package name */
    private TextView f10955wb;

    public LbE(Context context, ViewGroup viewGroup, boolean z10, int i10, vv vvVar, c cVar, boolean z11) {
        super(context, viewGroup, z10, i10, vvVar, cVar, z11);
        this.f10954rn = new qv(this);
        this.fEc = false;
        this.FGr = false;
        this.WI = 0;
        this.Un = 0;
        this.ZRY = 0;
        this.f10953ka = 0;
        this.OgT = 0;
        this.sI = new Rect();
        this.XXD = new Rect();
        this.akK = 0;
        this.LM = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.LbE.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        view.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                } else {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                return false;
            }
        };
        this.CD = new Rect();
        this.GzA = new Rect();
        this.Qd = new Rect();
        this.utO = FtF.Ry().getApplicationContext();
        LbE(z11);
        this.zJ = viewGroup;
        this.eJ = z10;
        ACI aci = new ACI(this);
        this.SaP = aci;
        aci.Ry(this.eJ);
        DisplayMetrics displayMetrics = this.utO.getResources().getDisplayMetrics();
        this.Cn = displayMetrics.widthPixels;
        this.wJ = displayMetrics.heightPixels;
        this.qv = i10;
        this.kV = cVar;
        this.Gn = vvVar;
        LbE(8);
        Ry(context, this.zJ);
        LbE();
        AC();
    }

    private void Gn() {
        DisplayMetrics displayMetrics = this.utO.getResources().getDisplayMetrics();
        TextView textView = this.FBi;
        if (textView != null) {
            this.Kuk = textView.getTextSize();
            this.FBi.setTextSize(2, 14.0f);
            ColorStateList textColors = this.FBi.getTextColors();
            this.fS = textColors;
            if (textColors != null) {
                this.FBi.setTextColor(-1);
            }
            this.Cps = this.FBi.getAlpha();
            this.FBi.setAlpha(0.85f);
            this.FBi.setShadowLayer(0.0f, uV.zJ(this.utO, 0.5f), uV.zJ(this.utO, 0.5f), com.bytedance.sdk.component.utils.vv.ISU(this.utO, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams = this.FBi.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.CD.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                uV.Ry(this.FBi, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.CD.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.CD.bottom);
            }
        }
        TextView textView2 = this.qH;
        if (textView2 != null) {
            this.f10952il = textView2.getTextSize();
            this.qH.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.qH.getTextColors();
            this.Kk = textColors2;
            if (textColors2 != null) {
                this.qH.setTextColor(-1);
            }
            this.muP = this.qH.getAlpha();
            this.qH.setAlpha(0.85f);
            this.qH.setShadowLayer(0.0f, uV.zJ(this.utO, 0.5f), uV.zJ(this.utO, 0.5f), com.bytedance.sdk.component.utils.vv.ISU(this.utO, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams2 = this.qH.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.GzA.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                Rect rect = this.GzA;
                uV.Ry(this.qH, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.pNK;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.Qd.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.pNK;
                Rect rect2 = this.Qd;
                uV.Ry(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.Qd.bottom);
            }
        }
        ImageView imageView3 = this.pNK;
        if (imageView3 != null) {
            imageView3.setImageDrawable(com.bytedance.sdk.component.utils.vv.zJ(this.utO, "tt_shrink_fullscreen"));
        }
        TextView textView3 = this.f10955wb;
        if (textView3 != null) {
            ColorStateList textColors3 = textView3.getTextColors();
            this.FKK = textColors3;
            if (textColors3 != null) {
                this.f10955wb.setTextColor(-1);
            }
            this.jM = this.f10955wb.getAlpha();
            this.f10955wb.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.f10955wb.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.XXD.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                Rect rect3 = this.GzA;
                uV.Ry(this.f10955wb, (int) TypedValue.applyDimension(1, 1.0f, displayMetrics), rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.MC;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.akK = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.MC.setLayoutParams(layoutParams5);
            this.MC.setBackgroundResource(com.bytedance.sdk.component.utils.vv.LbE(this.utO, "tt_shadow_fullscreen_top"));
        }
        tU(false, true);
    }

    private void utO() {
        TextView textView = this.FBi;
        if (textView != null) {
            textView.setTextSize(0, this.Kuk);
            ColorStateList colorStateList = this.fS;
            if (colorStateList != null) {
                this.FBi.setTextColor(colorStateList);
            }
            this.FBi.setAlpha(this.Cps);
            this.FBi.setShadowLayer(uV.zJ(this.utO, 1.0f), 0.0f, 0.0f, com.bytedance.sdk.component.utils.vv.ISU(this.utO, "tt_72000000"));
            TextView textView2 = this.FBi;
            Rect rect = this.CD;
            uV.Ry(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.qH;
        if (textView3 != null) {
            textView3.setTextSize(0, this.f10952il);
            ColorStateList colorStateList2 = this.Kk;
            if (colorStateList2 != null) {
                this.qH.setTextColor(colorStateList2);
            }
            this.qH.setAlpha(this.muP);
            this.qH.setShadowLayer(uV.zJ(this.utO, 1.0f), 0.0f, 0.0f, com.bytedance.sdk.component.utils.vv.ISU(this.utO, "tt_72000000"));
            TextView textView4 = this.qH;
            Rect rect2 = this.GzA;
            uV.Ry(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.pNK;
        if (imageView != null) {
            Rect rect3 = this.Qd;
            uV.Ry(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.pNK;
        if (imageView2 != null) {
            imageView2.setImageDrawable(com.bytedance.sdk.component.utils.vv.zJ(this.utO, "tt_enlarge_video"));
        }
        TextView textView5 = this.f10955wb;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.FKK;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.f10955wb.setAlpha(this.jM);
            TextView textView6 = this.f10955wb;
            Rect rect4 = this.GzA;
            uV.Ry(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.MC;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.akK;
            this.MC.setLayoutParams(layoutParams);
            this.MC.setBackground(QM.Ry(this.utO, "tt_video_black_desc_gradient"));
        }
        tU(false, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ, com.bytedance.sdk.openadsdk.core.widget.vv.tU
    public boolean BOt() {
        return this.fEc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void ISU() {
        vv vvVar;
        uV.KN(this.KN);
        uV.KN(this.ISU);
        uV.QlQ(this.Jl);
        if (this.jC != null && (vvVar = this.Gn) != null && vvVar.Jl() != null && this.Gn.Jl().c() != null) {
            uV.KN(this.jC);
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.Gn.Jl().c(), this.Gn.Jl().L(), this.Gn.Jl().G(), this.jC, this.Gn);
        }
        if (this.QlQ.getVisibility() == 0) {
            uV.Ry((View) this.QlQ, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void KN() {
        this.f10954rn.removeMessages(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void LbE() {
        int i10;
        super.LbE();
        this.SaP.Ry(this.zJ);
        ImageView imageView = this.NpP;
        int i11 = 8;
        if (!this.eJ && (this.qv & 1) != 1) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        uV.Ry((View) imageView, i10);
        this.NpP.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.LbE.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LbE.this.pjf()) {
                    LbE lbE = LbE.this;
                    lbE.f10956bi.zJ(lbE, view);
                }
            }
        });
        TextView textView = this.uV;
        if (!this.eJ || (this.qv & 2) == 2) {
            i11 = 0;
        }
        uV.Ry((View) textView, i11);
        this.uV.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.LbE.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LbE.this.pjf()) {
                    LbE lbE = LbE.this;
                    lbE.f10956bi.LbE(lbE, view);
                }
            }
        });
        this.YrO.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.LbE.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LbE.this.pjf()) {
                    LbE lbE = LbE.this;
                    lbE.f10956bi.QlQ(lbE, view);
                }
            }
        });
        this.Fyd.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.LbE.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LbE.this.tU(false, true);
                LbE.this.jC();
                LbE.this.ISU();
                LbE.this.pjf();
            }
        });
        this.pNK.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.LbE.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LbE.this.pjf()) {
                    LbE lbE = LbE.this;
                    lbE.f10956bi.tU(lbE, view);
                }
            }
        });
        this.FQj.setThumbOffset(0);
        this.FQj.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.LbE.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i12, boolean z10) {
                if (LbE.this.pjf()) {
                    LbE lbE = LbE.this;
                    lbE.f10956bi.Ry(lbE, i12, z10);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!LbE.this.fEc && LbE.this.utO != null) {
                    seekBar.setThumb(QM.Ry(FtF.Ry(), "tt_seek_thumb_press"));
                }
                if (LbE.this.pjf()) {
                    seekBar.setThumbOffset(0);
                    LbE lbE = LbE.this;
                    lbE.f10956bi.tU(lbE, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!LbE.this.fEc && LbE.this.utO != null) {
                    seekBar.setThumb(QM.Ry(FtF.Ry(), "tt_seek_thumb_normal"));
                }
                if (LbE.this.pjf()) {
                    seekBar.setThumbOffset(0);
                    LbE lbE = LbE.this;
                    lbE.f10956bi.Ry(lbE, seekBar.getProgress());
                }
            }
        });
        this.FQj.setOnTouchListener(this.LM);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void QM() {
        this.FQj.setProgress(0);
        this.FQj.setSecondaryProgress(0);
        this.qH.setText(com.bytedance.sdk.component.utils.vv.Ry(this.utO, "tt_00_00"));
        this.FBi.setText(com.bytedance.sdk.component.utils.vv.Ry(this.utO, "tt_00_00"));
        LbE(8);
        if (qv()) {
            this.LbE.setVisibility(8);
        }
        ImageView imageView = this.jC;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        LbE(8);
        uV.Ry(this.nvZ, 8);
        uV.Ry(this.BOt, 8);
        uV.Ry((View) this.jOT, 8);
        uV.Ry(this.AC, 8);
        uV.Ry((View) this.yN, 8);
        uV.Ry((View) this.fzd, 8);
        uV.Ry((View) this.f10957kj, 8);
        com.bytedance.sdk.openadsdk.core.widget.vv vvVar = this.VgX;
        if (vvVar != null) {
            vvVar.Ry(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void QlQ() {
        this.f10954rn.removeMessages(1);
        this.f10954rn.sendMessageDelayed(this.f10954rn.obtainMessage(1), 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ, y3.b
    public /* bridge */ /* synthetic */ void Ry(Object obj, WeakReference weakReference, boolean z10) {
        Ry((vv) obj, (WeakReference<Context>) weakReference, z10);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void jC() {
        uV.QlQ(this.KN);
        uV.QlQ(this.Jl);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ, com.bytedance.sdk.openadsdk.core.widget.vv.tU
    public void jOT() {
        Ry(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void tU(boolean z10) {
        int i10 = BOt() ? this.wJ : this.FtF;
        int i11 = BOt() ? this.Cn : this.ACI;
        if (this.f10960ri <= 0 || this.vv <= 0 || i10 <= 0) {
            return;
        }
        if (!eJ() && !BOt() && (this.qv & 8) != 8) {
            i11 = uV.zJ(this.utO, 228.0f);
        }
        int i12 = this.vv;
        int i13 = this.f10960ri;
        int i14 = (int) (i13 * ((i10 * 1.0f) / i12));
        if (i14 > i11) {
            i10 = (int) (i12 * ((i11 * 1.0f) / i13));
        } else {
            i11 = i14;
        }
        if (!z10 && !BOt()) {
            i10 = this.FtF;
            i11 = this.ACI;
        }
        this.LbE.Ry(i10, i11);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void zJ(boolean z10) {
        int i10;
        TextView textView = this.f10951cm;
        if (textView != null) {
            if (!this.eJ && z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            uV.Ry((View) textView, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void Ry(Context context, View view) {
        super.Ry(context, view);
        this.uV = (TextView) view.findViewById(fzd.Ya);
        this.NpP = (ImageView) view.findViewById(fzd.DL);
        this.MC = view.findViewById(fzd.XJ);
        this.YrO = (ImageView) view.findViewById(fzd.f10980nd);
        this.f10951cm = (TextView) view.findViewById(fzd.f10976kf);
        this.f10955wb = (TextView) view.findViewById(fzd.f10979mn);
        this.cD = (TextView) view.findViewById(fzd.YHl);
        this.Jl = view.findViewById(fzd.APM);
        this.Fyd = (ImageView) view.findViewById(fzd.IYK);
        TextView textView = (TextView) view.findViewById(fzd.Dct);
        this.HVo = textView;
        textView.setText(com.bytedance.sdk.component.utils.vv.Ry(context, "tt_video_retry_des_txt"));
        this.FQj = (SeekBar) view.findViewById(fzd.mPR);
        this.qH = (TextView) view.findViewById(fzd.mKs);
        this.FBi = (TextView) view.findViewById(fzd.poV);
        this.nvZ = view.findViewById(fzd.ANN);
        this.pNK = (ImageView) view.findViewById(fzd.him);
        this.QM = view.findViewById(fzd.JjF);
    }

    private void QlQ(boolean z10) {
        if (z10) {
            Gn();
        } else {
            utO();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void tU(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        AC.Ry("FullScreen", "Detail exitFullScreen.....");
        if (viewGroup == null || (viewGroup2 = this.zJ) == null || !(viewGroup2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.fEc = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.zJ.getLayoutParams();
        marginLayoutParams.width = this.ZRY;
        marginLayoutParams.height = this.f10953ka;
        marginLayoutParams.leftMargin = this.Un;
        marginLayoutParams.topMargin = this.WI;
        this.zJ.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.OgT);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            Rect rect = this.sI;
            uV.Ry(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
        }
        tU(true);
        this.pNK.setImageDrawable(com.bytedance.sdk.component.utils.vv.zJ(this.utO, "tt_enlarge_video"));
        this.FQj.setThumb(QM.Ry(this.utO, "tt_seek_thumb_normal"));
        this.FQj.setThumbOffset(0);
        a.c(this.zJ, true);
        QlQ(this.fEc);
        uV.Ry(this.MC, 8);
        if ((this.qv & 2) == 2) {
            uV.Ry((View) this.uV, 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void Ry(String str) {
        TextView textView = this.f10951cm;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.f10955wb;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void Ry(int i10) {
        View view = this.nvZ;
        if (view == null || view.getVisibility() != 0) {
            this.FQj.setProgress(i10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void Ry(long j10, long j11) {
        this.qH.setText(a.b(j11));
        this.FBi.setText(a.b(j10));
        this.FQj.setProgress(a.a(j10, j11));
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ, y3.b
    public void Ry() {
        Ry(false, this.eJ);
        vv();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void Ry(long j10) {
        this.FBi.setText(a.b(j10));
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void Ry(vv vvVar, WeakReference<Context> weakReference, boolean z10) {
        String OgT;
        String Ry;
        vv vvVar2;
        if (vvVar == null) {
            return;
        }
        Ry(this.zJ, FtF.Ry());
        Ry(false, this.eJ);
        uV.Ry(this.BOt, 0);
        uV.Ry((View) this.jOT, 0);
        uV.Ry(this.AC, 0);
        if (this.jOT != null && (vvVar2 = this.Gn) != null && vvVar2.Jl() != null && this.Gn.Jl().c() != null) {
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.Gn.Jl().c(), this.Gn.Jl().L(), this.Gn.Jl().G(), this.jOT, this.Gn);
        }
        if (!TextUtils.isEmpty(vvVar.Fyd())) {
            OgT = vvVar.Fyd();
        } else if (!TextUtils.isEmpty(vvVar.ka())) {
            OgT = vvVar.ka();
        } else {
            OgT = !TextUtils.isEmpty(vvVar.OgT()) ? vvVar.OgT() : "";
        }
        vv vvVar3 = this.Gn;
        if (vvVar3 != null && vvVar3.FBi() != null && this.Gn.FBi().Ry() != null) {
            uV.Ry((View) this.yN, 0);
            uV.Ry((View) this.fzd, 4);
            if (this.yN != null) {
                com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.Gn.FBi(), this.yN, vvVar);
                this.yN.setOnClickListener(this.f10959qi);
                this.yN.setOnTouchListener(this.f10959qi);
            }
        } else if (!TextUtils.isEmpty(OgT)) {
            uV.Ry((View) this.yN, 4);
            uV.Ry((View) this.fzd, 0);
            TextView textView = this.fzd;
            if (textView != null) {
                textView.setText(OgT.substring(0, 1));
                this.fzd.setOnClickListener(this.f10959qi);
                this.fzd.setOnTouchListener(this.f10959qi);
            }
        }
        if (this.f10957kj != null && !TextUtils.isEmpty(OgT)) {
            this.f10957kj.setText(OgT);
        }
        uV.Ry((View) this.f10957kj, 0);
        uV.Ry((View) this.pjf, 0);
        int HVo = vvVar.HVo();
        if (HVo == 4) {
            Ry = com.bytedance.sdk.component.utils.vv.Ry(this.utO, "tt_video_download_apk");
        } else if (HVo != 5) {
            Ry = com.bytedance.sdk.component.utils.vv.Ry(this.utO, "tt_video_mobile_go_detail");
        } else {
            Ry = com.bytedance.sdk.component.utils.vv.Ry(this.utO, "tt_video_dial_phone");
        }
        TextView textView2 = this.pjf;
        if (textView2 != null) {
            textView2.setText(Ry);
            this.pjf.setOnClickListener(this.f10959qi);
            this.pjf.setOnTouchListener(this.f10959qi);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public boolean tU(int i10) {
        SeekBar seekBar = this.FQj;
        return seekBar != null && i10 > seekBar.getSecondaryProgress();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void Ry(ViewGroup viewGroup) {
        if (viewGroup != null && (this.zJ.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.fEc = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.zJ.getLayoutParams();
            this.Un = marginLayoutParams.leftMargin;
            this.WI = marginLayoutParams.topMargin;
            this.ZRY = marginLayoutParams.width;
            this.f10953ka = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.zJ.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.OgT = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.sI.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                uV.Ry(viewGroup, 0, 0, 0, 0);
            }
            tU(true);
            this.pNK.setImageDrawable(com.bytedance.sdk.component.utils.vv.zJ(this.utO, "tt_shrink_video"));
            this.FQj.setThumb(QM.Ry(this.utO, "tt_seek_thumb_fullscreen_selector"));
            this.FQj.setThumbOffset(0);
            a.c(this.zJ, false);
            QlQ(this.fEc);
            uV.Ry(this.MC, 8);
            if (!this.eJ) {
                uV.Ry((View) this.NpP, 8);
                uV.Ry((View) this.uV, 8);
            } else if ((this.qv & 1) == 1) {
                uV.Ry((View) this.NpP, 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ, com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
        if (message.what != 1) {
            return;
        }
        jOT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void Ry(boolean z10, boolean z11, boolean z12) {
        uV.Ry(this.nvZ, 0);
        if (this.fEc) {
            uV.Ry(this.MC, 0);
            uV.Ry((View) this.f10955wb, 0);
        } else if (z12) {
            uV.Ry(this.MC, 8);
        }
        uV.Ry((View) this.QlQ, (!z10 || this.KN.getVisibility() == 0) ? 8 : 0);
        if (!this.eJ && !this.fEc) {
            if ((this.qv & 1) != 1 && !z12) {
                uV.Ry((View) this.NpP, 0);
            }
            uV.Ry((View) this.uV, z12 ? 8 : 0);
        }
        uV.Ry((View) this.qH, 0);
        uV.Ry((View) this.FBi, 0);
        uV.Ry((View) this.FQj, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ
    public void Ry(boolean z10, boolean z11) {
        uV.Ry(this.nvZ, 8);
        uV.Ry(this.MC, 8);
        uV.Ry((View) this.QlQ, 8);
        if (!this.eJ && !this.fEc) {
            uV.Ry((View) this.NpP, 8);
            if ((this.qv & 2) != 2) {
                uV.Ry((View) this.uV, 8);
            }
        } else if ((this.qv & 1) == 1) {
            uV.Ry((View) this.NpP, 8);
        }
        if (z11) {
            uV.Ry((View) this.NpP, 8);
            uV.Ry((View) this.uV, 8);
        }
        zJ(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.QlQ, com.bytedance.sdk.openadsdk.core.widget.ACI.Ry
    public void Ry(View view, boolean z10) {
        if (BOt()) {
            String format = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            vv vvVar = this.Gn;
            if (vvVar != null && !TextUtils.isEmpty(vvVar.ka())) {
                Ry(this.Gn.ka());
            }
            this.cD.setText(format);
        } else {
            Ry("");
            this.cD.setText("");
        }
        if (this.iy) {
            return;
        }
        zJ(this.eJ && !this.fEc);
        if (pjf()) {
            this.f10956bi.Ry(this, view, true, this.KN.getVisibility() != 0);
        }
    }
}
