package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class KN extends QlQ {

    /* renamed from: ri  reason: collision with root package name */
    private static String f10716ri = "";
    private Runnable Ry;
    private volatile boolean eJ;

    /* renamed from: kp  reason: collision with root package name */
    private ImageView f10717kp;
    private Runnable tU;
    protected com.bytedance.sdk.component.adexpress.dynamic.zJ.QM vv;

    /* loaded from: classes.dex */
    private static class Ry implements com.bytedance.sdk.component.QlQ.pjf<Bitmap> {
        private final WeakReference<View> Ry;
        private final WeakReference<DynamicRootView> tU;
        private final com.bytedance.sdk.component.adexpress.dynamic.LbE.jC zJ;

        public Ry(View view, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
            this.Ry = new WeakReference<>(view);
            this.tU = new WeakReference<>(dynamicRootView);
            this.zJ = jCVar;
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(int i10, String str, Throwable th2) {
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(com.bytedance.sdk.component.QlQ.jOT<Bitmap> jot) {
            View view = this.Ry.get();
            if (!com.bytedance.sdk.component.adexpress.LbE.tU()) {
                DynamicRootView dynamicRootView = this.tU.get();
                if (dynamicRootView == null) {
                    return;
                }
                if (!"open_ad".equals(dynamicRootView.getRenderRequest().LbE()) && !"splash_ad".equals(dynamicRootView.getRenderRequest().LbE())) {
                    view.setBackground(new BitmapDrawable(jot.tU()));
                } else {
                    view.setBackground(new BitmapDrawable(jot.tU()));
                }
            } else if (view == null) {
            } else {
                view.setBackground(new BitmapDrawable(jot.tU()));
                com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar = this.zJ;
                if (jCVar == null || jCVar.BOt() == null || 6 != this.zJ.BOt().Ry() || view.getBackground() == null) {
                    return;
                }
                view.getBackground().setAutoMirrored(true);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class tU implements com.bytedance.sdk.component.QlQ.pjf<Bitmap> {
        private final WeakReference<View> Ry;
        private final WeakReference<QlQ> tU;

        public tU(View view, QlQ qlQ) {
            this.Ry = new WeakReference<>(view);
            this.tU = new WeakReference<>(qlQ);
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(int i10, String str, Throwable th2) {
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(com.bytedance.sdk.component.QlQ.jOT<Bitmap> jot) {
            Bitmap tU;
            QlQ qlQ;
            View view = this.Ry.get();
            if (view == null || (tU = jot.tU()) == null || jot.zJ() == null || (qlQ = this.tU.get()) == null) {
                return;
            }
            view.setBackground(qlQ.Ry(tU));
        }
    }

    /* loaded from: classes.dex */
    private static class zJ implements com.bytedance.sdk.component.QlQ.jC {
        private final WeakReference<Context> Ry;
        private final int tU;

        public zJ(Context context, int i10) {
            this.Ry = new WeakReference<>(context);
            this.tU = i10;
        }

        @Override // com.bytedance.sdk.component.QlQ.jC
        public Bitmap Ry(Bitmap bitmap) {
            Context context = this.Ry.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.LbE.Ry.Ry(context, bitmap, this.tU);
            }
            return null;
        }
    }

    public KN(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        this.eJ = true;
        setTag(Integer.valueOf(getClickArea()));
        String tU2 = jCVar.BOt().tU();
        if ("logo-union".equals(tU2)) {
            dynamicRootView.setLogoUnionHeight(this.jC - ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, this.AC.tU() + this.AC.Ry())));
        } else if ("scoreCountWithIcon".equals(tU2)) {
            dynamicRootView.setScoreCountWithIcon(this.jC - ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, this.AC.tU() + this.AC.Ry())));
        }
    }

    private static String getBuildModel() {
        try {
            f10716ri = com.bytedance.sdk.component.utils.eJ.Ry();
        } catch (Throwable unused) {
            f10716ri = Build.MODEL;
        }
        if (TextUtils.isEmpty(f10716ri)) {
            f10716ri = Build.MODEL;
        }
        return f10716ri;
    }

    private String tU(String str) {
        try {
            Map<String, String> jOT = this.fzd.getRenderRequest().jOT();
            if (jOT != null && jOT.size() > 0) {
                return jOT.get(str);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable zJ(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            String str2 = "";
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (jSONArray.getString(i10).startsWith("#")) {
                    arrayList.add(jSONArray.getString(i10));
                } else if (jSONArray.getString(i10).endsWith("deg")) {
                    str2 = jSONArray.getString(i10);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            int[] iArr = new int[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                iArr[i11] = com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU.Ry(((String) arrayList.get(i11)).substring(0, 7));
            }
            GradientDrawable Ry2 = Ry(Ry(str2), iArr);
            Ry2.setShape(0);
            Ry2.setCornerRadius(com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.kj()));
            return Ry2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean QM() {
        String str;
        int i10;
        int i11;
        Drawable backgroundDrawable;
        DynamicRootView dynamicRootView;
        JSONObject optJSONObject;
        final View view = this.f10720kj;
        if (view == null) {
            view = this;
        }
        setContentDescription(this.yN.Ry(this.AC.VgX()));
        String LM = this.AC.LM();
        String str2 = null;
        if (!TextUtils.isEmpty(LM) && (dynamicRootView = this.fzd) != null && dynamicRootView.getRenderRequest() != null && this.fzd.getRenderRequest().zJ() != null && (optJSONObject = this.fzd.getRenderRequest().zJ().optJSONObject("creative")) != null) {
            str = Ry(optJSONObject.opt(LM));
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = this.AC.eJ();
        }
        com.bytedance.sdk.component.adexpress.Ry.Ry.zJ zJ2 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ();
        if (zJ2 != null) {
            i10 = zJ2.kj();
            i11 = zJ2.pjf();
        } else {
            i10 = 0;
            i11 = 0;
        }
        if (this.AC.ri()) {
            int vv = this.AC.vv();
            String str3 = this.AC.tU;
            com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().QlQ().Ry(str3).Ry(this.ISU).tU(this.jC).LbE(i10).QlQ(i11).Ry(tU(str3)).zJ(2).Ry(new zJ(this.jOT, vv)).Ry(new tU(view, this));
        } else if (!TextUtils.isEmpty(str)) {
            if (!str.startsWith("http:") && !str.startsWith("https:")) {
                DynamicRootView dynamicRootView2 = this.fzd;
                if (dynamicRootView2 != null && dynamicRootView2.getRenderRequest() != null) {
                    str2 = this.fzd.getRenderRequest().qv();
                }
                str = com.bytedance.sdk.component.adexpress.dynamic.QlQ.QM.tU(str, str2);
            }
            com.bytedance.sdk.component.QlQ.BOt zJ3 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().QlQ().Ry(str).Ry(this.ISU).tU(this.jC).LbE(i10).QlQ(i11).Ry(tU(str)).zJ(2);
            Ry(zJ3);
            if (!com.bytedance.sdk.component.adexpress.LbE.tU()) {
                if ((view instanceof FrameLayout) && TextUtils.equals(this.yN.BOt().tU(), "vessel")) {
                    if (com.bytedance.sdk.component.adexpress.LbE.BOt.tU(str)) {
                        this.f10717kp = new com.bytedance.sdk.component.adexpress.KN.yN(this.jOT);
                    } else {
                        this.f10717kp = new ImageView(this.jOT);
                    }
                    ((FrameLayout) view).addView(this.f10717kp, new FrameLayout.LayoutParams(-1, -1));
                    zJ3.zJ(3).Ry(new com.bytedance.sdk.component.QlQ.pjf() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN.1
                        @Override // com.bytedance.sdk.component.QlQ.pjf
                        public void Ry(int i12, String str4, Throwable th2) {
                        }

                        @Override // com.bytedance.sdk.component.QlQ.pjf
                        public void Ry(com.bytedance.sdk.component.QlQ.jOT jot) {
                            Object tU2 = jot.tU();
                            if (tU2 instanceof byte[]) {
                                KN kn2 = KN.this;
                                com.bytedance.sdk.component.adexpress.LbE.KN.tU(KN.this.f10717kp, (byte[]) tU2, kn2.ISU, kn2.jC);
                            }
                        }
                    });
                } else {
                    Ry(zJ3, view);
                }
            } else {
                zJ3.Ry(new Ry(view, this.fzd, this.yN));
            }
        }
        if (getBackground() == null && (backgroundDrawable = getBackgroundDrawable()) != null) {
            view.setBackground(backgroundDrawable);
        }
        if (this.AC.iy() > 0.0d) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (KN.this.AC.xD() > 0) {
                            KN kn2 = KN.this;
                            Drawable zJ4 = kn2.zJ(kn2.fzd.getBgMaterialCenterCalcColor().get(Integer.valueOf(KN.this.AC.xD())));
                            if (zJ4 == null) {
                                KN kn3 = KN.this;
                                zJ4 = kn3.Ry(true, kn3.fzd.getBgMaterialCenterCalcColor().get(Integer.valueOf(KN.this.AC.xD())));
                            }
                            if (zJ4 != null) {
                                view.setBackground(zJ4);
                                return;
                            }
                            View view2 = view;
                            KN kn4 = KN.this;
                            view2.setBackground(kn4.Ry(true, kn4.fzd.getBgColor()));
                        }
                    } catch (Exception unused) {
                    }
                }
            }, (long) (this.AC.iy() * 1000.0d));
        }
        View view2 = this.f10720kj;
        if (view2 != null) {
            view2.setPadding((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.zJ()), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.tU()), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.LbE()), (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.Ry()));
        }
        if (this.pjf || this.AC.fzd() > 0.0d) {
            setShouldInvisible(true);
            view.setVisibility(4);
            setVisibility(4);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.ISU, this.jC);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        View view = this.f10720kj;
        if (view == null) {
            view = this;
        }
        double ri2 = this.yN.BOt().QlQ().ri();
        if (ri2 < 90.0d && ri2 > 0.0d) {
            com.bytedance.sdk.component.utils.ISU.tU().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN.4
                @Override // java.lang.Runnable
                public void run() {
                    KN.this.setVisibility(8);
                }
            }, (long) (ri2 * 1000.0d));
        }
        Ry(this.yN.BOt().QlQ().vv(), view);
        if (!TextUtils.isEmpty(this.AC.cD())) {
            Ry();
        }
        super.onAttachedToWindow();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            removeCallbacks(this.Ry);
            removeCallbacks(this.tU);
        } catch (Exception unused) {
        }
    }

    private String Ry(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof JSONArray) {
            return Ry(((JSONArray) obj).opt(0));
        }
        if (obj instanceof JSONObject) {
            return Ry((Object) ((JSONObject) obj).optString("url"));
        }
        return null;
    }

    private void Ry(com.bytedance.sdk.component.QlQ.BOt bOt, final View view) {
        bOt.Ry(new com.bytedance.sdk.component.QlQ.pjf<Bitmap>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN.3
            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(int i10, String str, Throwable th2) {
            }

            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(com.bytedance.sdk.component.QlQ.jOT<Bitmap> jot) {
                DynamicRootView dynamicRootView = KN.this.fzd;
                if (dynamicRootView == null) {
                    return;
                }
                if (!"open_ad".equals(dynamicRootView.getRenderRequest().LbE()) && !"splash_ad".equals(KN.this.fzd.getRenderRequest().LbE())) {
                    view.setBackground(new BitmapDrawable(jot.tU()));
                } else if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    view.setBackground(new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Ry(jot.tU(), ((ACI) KN.this.fzd.getChildAt(0)).Ry));
                } else {
                    view.setBackground(new BitmapDrawable(jot.tU()));
                }
            }
        });
    }

    private static void Ry(com.bytedance.sdk.component.QlQ.BOt bOt) {
        if ("SMARTISAN".equals(Build.BRAND) && "SM901".equals(getBuildModel())) {
            bOt.Ry(Bitmap.Config.ARGB_8888);
        }
    }

    private void Ry(double d10, final View view) {
        if (d10 > 0.0d) {
            com.bytedance.sdk.component.utils.ISU.tU().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN.5
                @Override // java.lang.Runnable
                public void run() {
                    if (KN.this.yN.BOt().QlQ().OT() != null) {
                        return;
                    }
                    view.setVisibility(0);
                    KN.this.setVisibility(0);
                }
            }, (long) (d10 * 1000.0d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return;
        }
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            if (viewGroup.getChildAt(i10) instanceof com.bytedance.sdk.component.adexpress.dynamic.zJ.QM) {
                viewGroup.removeViewAt(i10);
            }
        }
    }

    private void Ry() {
        if (this.eJ) {
            int nvZ = this.AC.nvZ();
            int FQj = this.AC.FQj();
            Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN.6
                @Override // java.lang.Runnable
                public void run() {
                    DynamicRootView dynamicRootView = KN.this.fzd;
                    if (dynamicRootView != null && dynamicRootView.getRenderRequest() != null) {
                        com.bytedance.sdk.component.adexpress.tU.yN renderRequest = KN.this.fzd.getRenderRequest();
                        com.bytedance.sdk.component.adexpress.dynamic.LbE.BOt bOt = new com.bytedance.sdk.component.adexpress.dynamic.LbE.BOt();
                        bOt.Ry(renderRequest.kj());
                        bOt.tU(renderRequest.pjf());
                        bOt.zJ(renderRequest.FtF());
                        bOt.Ry(renderRequest.ACI());
                        bOt.tU(renderRequest.vv());
                        bOt.zJ(renderRequest.ri());
                        bOt.LbE(renderRequest.eJ());
                        bOt.QlQ(renderRequest.kp());
                        KN kn2 = KN.this;
                        KN kn3 = KN.this;
                        kn2.vv = new com.bytedance.sdk.component.adexpress.dynamic.zJ.QM(kn3.jOT, kn3, kn3.AC, bOt, renderRequest);
                    } else {
                        KN kn4 = KN.this;
                        KN kn5 = KN.this;
                        kn4.vv = new com.bytedance.sdk.component.adexpress.dynamic.zJ.QM(kn5.jOT, kn5, kn5.AC);
                    }
                    KN kn6 = KN.this;
                    kn6.tU(kn6.vv);
                    if (KN.this.getParent() instanceof ViewGroup) {
                        ((ViewGroup) KN.this.getParent()).setClipChildren(false);
                    }
                    KN.this.setClipChildren(false);
                    KN.this.vv.setTag(2);
                    KN kn7 = KN.this;
                    kn7.Ry((ViewGroup) kn7);
                    KN kn8 = KN.this;
                    kn8.addView(kn8.vv, new FrameLayout.LayoutParams(-1, -1));
                    KN.this.vv.zJ();
                }
            };
            this.Ry = runnable;
            postDelayed(runnable, nvZ * 1000);
            if (this.AC.qH() || FQj >= Integer.MAX_VALUE || nvZ >= FQj) {
                return;
            }
            Runnable runnable2 = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN.7
                @Override // java.lang.Runnable
                public void run() {
                    KN kn2 = KN.this;
                    if (kn2.vv != null) {
                        kn2.eJ = false;
                        KN.this.vv.LbE();
                        KN.this.vv.setVisibility(4);
                        KN kn3 = KN.this;
                        kn3.removeView(kn3.vv);
                    }
                }
            };
            this.tU = runnable2;
            postDelayed(runnable2, FQj * 1000);
        }
    }
}
