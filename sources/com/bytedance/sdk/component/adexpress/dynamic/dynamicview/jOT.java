package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.box.androidsdk.content.models.BoxUser;
import java.lang.ref.WeakReference;
import java.util.Map;
import k3.b;
import k3.c;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jOT extends KN {
    private String Ry;

    /* loaded from: classes.dex */
    private static class Ry implements com.bytedance.sdk.component.QlQ.jC {
        private final WeakReference<Context> Ry;

        public Ry(Context context) {
            this.Ry = new WeakReference<>(context);
        }

        @Override // com.bytedance.sdk.component.QlQ.jC
        public Bitmap Ry(Bitmap bitmap) {
            Context context = this.Ry.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.LbE.Ry.Ry(context, bitmap, 25);
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    private static class tU implements com.bytedance.sdk.component.QlQ.pjf<Bitmap> {
        private WeakReference<View> Ry;
        private Resources tU;

        public tU(View view, Resources resources) {
            this.Ry = new WeakReference<>(view);
            this.tU = resources;
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(int i10, String str, Throwable th2) {
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(com.bytedance.sdk.component.QlQ.jOT<Bitmap> jot) {
            Bitmap tU;
            View view = this.Ry.get();
            if (view == null || (tU = jot.tU()) == null || jot.zJ() == null) {
                return;
            }
            view.setBackground(new BitmapDrawable(this.tU, tU));
        }
    }

    public jOT(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        if (!TextUtils.isEmpty(this.AC.jM()) && jCVar.vv()) {
            com.bytedance.sdk.component.adexpress.KN.BOt bOt = new com.bytedance.sdk.component.adexpress.KN.BOt(context);
            bOt.setAnimationsLoop(this.AC.XXD());
            bOt.setImageLottieTosPath(this.AC.jM());
            bOt.setLottieAppNameMaxLength(this.AC.wJ());
            bOt.setLottieAdTitleMaxLength(this.AC.Cn());
            bOt.setLottieAdDescMaxLength(this.AC.akK());
            bOt.setData(jCVar.ri());
            this.f10720kj = bOt;
        } else if (this.AC.kj() > 0.0f) {
            com.bytedance.sdk.component.adexpress.KN.Gn gn2 = new com.bytedance.sdk.component.adexpress.KN.Gn(context);
            this.f10720kj = gn2;
            gn2.setXRound((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, this.AC.kj()));
            ((com.bytedance.sdk.component.adexpress.KN.Gn) this.f10720kj).setYRound((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, this.AC.kj()));
        } else if (!jC() && "arrowButton".equals(jCVar.BOt().tU())) {
            com.bytedance.sdk.component.adexpress.dynamic.animation.view.tU tUVar = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.tU(context);
            tUVar.setBrickNativeValue(this.AC);
            this.f10720kj = tUVar;
        } else if (com.bytedance.sdk.component.adexpress.LbE.BOt.tU(this.AC.jOT())) {
            this.f10720kj = new com.bytedance.sdk.component.adexpress.KN.yN(context);
        } else {
            this.f10720kj = new ImageView(context);
        }
        this.Ry = getImageKey();
        this.f10720kj.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(jCVar.BOt().tU())) {
            if (this.AC.tU() <= 0 && this.AC.Ry() <= 0) {
                int max = Math.max(this.ISU, this.jC);
                this.ISU = max;
                this.jC = Math.max(max, this.jC);
            } else {
                int min = Math.min(this.ISU, this.jC);
                this.ISU = min;
                this.jC = Math.min(min, this.jC);
                this.QM = (int) (this.QM + com.bytedance.sdk.component.adexpress.LbE.jC.Ry(context, this.AC.tU() + (this.AC.Ry() / 2) + 0.5f));
            }
            this.AC.Ry(this.ISU / 2);
        }
        addView(this.f10720kj, new FrameLayout.LayoutParams(this.ISU, this.jC));
    }

    private boolean Ry() {
        String AC = this.AC.AC();
        if (this.AC.ri()) {
            return true;
        }
        if (TextUtils.isEmpty(AC)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(AC);
            return Math.abs((((float) this.ISU) / (((float) this.jC) * 1.0f)) - (((float) jSONObject.optInt("width")) / (((float) jSONObject.optInt("height")) * 1.0f))) > 0.01f;
        } catch (JSONException unused) {
            return false;
        }
    }

    private String getImageKey() {
        Map<String, String> jOT = this.fzd.getRenderRequest().jOT();
        if (jOT != null && jOT.size() > 0) {
            return jOT.get(this.AC.jOT());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        int i10;
        String str;
        super.QM();
        if (!TextUtils.isEmpty(this.AC.jM())) {
            ((ImageView) this.f10720kj).setScaleType(ImageView.ScaleType.CENTER_CROP);
            return true;
        }
        int i11 = 0;
        if ("arrowButton".equals(this.yN.BOt().tU())) {
            ((ImageView) this.f10720kj).setImageResource(com.bytedance.sdk.component.utils.vv.LbE(this.jOT, "tt_white_righterbackicon_titlebar"));
            if (((ImageView) this.f10720kj).getDrawable() != null) {
                ((ImageView) this.f10720kj).getDrawable().setAutoMirrored(true);
            }
            this.f10720kj.setPadding(0, 0, 0, 0);
            ((ImageView) this.f10720kj).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        this.f10720kj.setBackgroundColor(this.AC.bi());
        String zJ = this.yN.BOt().zJ();
        if (BoxUser.TYPE.equals(zJ)) {
            ((ImageView) this.f10720kj).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.f10720kj).setColorFilter(this.AC.ISU());
            ((ImageView) this.f10720kj).setImageDrawable(com.bytedance.sdk.component.utils.vv.zJ(getContext(), "tt_user"));
            int i12 = this.ISU;
            ((ImageView) this.f10720kj).setPadding(i12 / 10, this.jC / 5, i12 / 10, 0);
        } else if (zJ != null && zJ.startsWith("@")) {
            try {
                ((ImageView) this.f10720kj).setImageResource(Integer.parseInt(zJ.substring(1)));
            } catch (Exception unused) {
            }
        }
        com.bytedance.sdk.component.QlQ.kj QlQ = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().QlQ();
        String jOT = this.AC.jOT();
        if (!TextUtils.isEmpty(jOT) && !jOT.startsWith("http:") && !jOT.startsWith("https:")) {
            DynamicRootView dynamicRootView = this.fzd;
            if (dynamicRootView != null && dynamicRootView.getRenderRequest() != null) {
                str = this.fzd.getRenderRequest().qv();
            } else {
                str = null;
            }
            jOT = com.bytedance.sdk.component.adexpress.dynamic.QlQ.QM.tU(jOT, str);
        }
        com.bytedance.sdk.component.adexpress.Ry.Ry.zJ zJ2 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ();
        if (zJ2 != null) {
            i11 = zJ2.kj();
            i10 = zJ2.pjf();
        } else {
            i10 = 0;
        }
        com.bytedance.sdk.component.QlQ.BOt QlQ2 = QlQ.Ry(jOT).Ry(this.Ry).Ry(this.ISU).tU(this.jC).LbE(i11).QlQ(i10);
        String fzd = this.fzd.getRenderRequest().fzd();
        if (!TextUtils.isEmpty(fzd)) {
            QlQ2.tU(fzd);
        }
        if (Ry()) {
            ((ImageView) this.f10720kj).setScaleType(ImageView.ScaleType.FIT_CENTER);
            QlQ2.Ry(Bitmap.Config.ARGB_4444).zJ(2).Ry(new Ry(this.jOT)).Ry(new tU(this.f10720kj, getResources()));
        } else {
            if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                QlQ2.Ry((ImageView) this.f10720kj);
            }
            ((ImageView) this.f10720kj).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ((this.f10720kj instanceof ImageView) && "cover".equals(getImageObjectFit())) {
            ((ImageView) this.f10720kj).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        if (!com.bytedance.sdk.component.adexpress.LbE.tU()) {
            Ry(QlQ2);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = ((ImageView) this.f10720kj).getDrawable();
        if (Build.VERSION.SDK_INT >= 28 && b.a(drawable)) {
            c.a(drawable).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = ((ImageView) this.f10720kj).getDrawable();
        if (Build.VERSION.SDK_INT >= 28 && b.a(drawable)) {
            c.a(drawable).stop();
        }
    }

    private void Ry(com.bytedance.sdk.component.QlQ.BOt bOt) {
        bOt.zJ(3).Ry(new com.bytedance.sdk.component.QlQ.pjf() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jOT.1
            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(int i10, String str, Throwable th2) {
            }

            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(com.bytedance.sdk.component.QlQ.jOT jot) {
                Object tU2 = jot.tU();
                if (tU2 instanceof byte[]) {
                    jOT jot2 = jOT.this;
                    View view = jot2.f10720kj;
                    if (view instanceof ImageView) {
                        com.bytedance.sdk.component.adexpress.LbE.KN.tU((ImageView) view, (byte[]) tU2, jot2.ISU, jot2.jC);
                    }
                }
            }
        });
    }
}
