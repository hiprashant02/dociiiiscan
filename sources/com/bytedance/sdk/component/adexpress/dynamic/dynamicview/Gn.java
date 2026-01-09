package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.box.androidsdk.content.models.BoxEvent;
import com.ironsource.b9;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
/* loaded from: classes.dex */
public class Gn extends KN {
    public Gn(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
        this.jC += 6;
        if (this.AC.MC()) {
            com.bytedance.sdk.component.adexpress.KN.Ry ry = new com.bytedance.sdk.component.adexpress.KN.Ry(context, this.AC.ISU(), this.AC.QlQ(), 1, this.AC.jC());
            this.f10720kj = ry;
            ry.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            this.f10720kj = textView;
            textView.setIncludeFontPadding(false);
        }
        this.f10720kj.setTag(Integer.valueOf(getClickArea()));
        addView(this.f10720kj, getWidgetLayoutParams());
    }

    private void BOt() {
        int Ry;
        if (TextUtils.equals(this.yN.BOt().tU(), BoxEvent.FIELD_SOURCE) || TextUtils.equals(this.yN.BOt().tU(), b9.h.D0) || TextUtils.equals(this.yN.BOt().tU(), "text_star")) {
            int[] tU = com.bytedance.sdk.component.adexpress.dynamic.QlQ.jOT.tU(this.AC.KN(), this.AC.QlQ(), true);
            int Ry2 = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), this.AC.tU());
            int Ry3 = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), this.AC.zJ());
            int Ry4 = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), this.AC.LbE());
            int Ry5 = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), this.AC.Ry());
            int min = Math.min(Ry2, Ry5);
            if (TextUtils.equals(this.yN.BOt().tU(), BoxEvent.FIELD_SOURCE) && (Ry = ((this.jC - ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), this.AC.QlQ()))) - Ry2) - Ry5) > 1 && Ry <= min * 2) {
                int i10 = Ry / 2;
                this.f10720kj.setPadding(Ry3, Ry2 - i10, Ry4, Ry5 - (Ry - i10));
                return;
            }
            int i11 = (((tU[1] + Ry2) + Ry5) - this.jC) - 2;
            if (i11 <= 1) {
                return;
            }
            if (i11 <= min * 2) {
                int i12 = i11 / 2;
                this.f10720kj.setPadding(Ry3, Ry2 - i12, Ry4, Ry5 - (i11 - i12));
            } else if (i11 <= Ry2 + Ry5) {
                if (Ry2 > Ry5) {
                    this.f10720kj.setPadding(Ry3, Ry2 - (i11 - min), Ry4, Ry5 - min);
                } else {
                    this.f10720kj.setPadding(Ry3, Ry2 - min, Ry4, Ry5 - (i11 - min));
                }
            } else {
                final int i13 = (i11 - Ry2) - Ry5;
                this.f10720kj.setPadding(Ry3, 0, Ry4, 0);
                if (i13 <= ((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), 1.0f)) + 1) {
                    ((TextView) this.f10720kj).setTextSize(this.AC.QlQ() - 1.0f);
                } else if (i13 <= (((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.f10720kj).setTextSize(this.AC.QlQ() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Gn.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = Gn.this.f10720kj.getLayoutParams();
                                Gn gn2 = Gn.this;
                                layoutParams.height = gn2.jC + i13;
                                gn2.f10720kj.setLayoutParams(layoutParams);
                                Gn.this.f10720kj.setTranslationY(-i13);
                                ((ViewGroup) Gn.this.f10720kj.getParent()).setClipChildren(false);
                                ((ViewGroup) Gn.this.f10720kj.getParent().getParent()).setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            }
        }
        if (TextUtils.equals(this.yN.BOt().tU(), "fillButton")) {
            this.f10720kj.setTextAlignment(2);
            ((TextView) this.f10720kj).setGravity(17);
        }
    }

    private boolean Ry() {
        DynamicRootView dynamicRootView = this.fzd;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || this.fzd.getRenderRequest().BOt() == 4) ? false : true;
    }

    private void jOT() {
        if (!(this.f10720kj instanceof com.bytedance.sdk.component.adexpress.KN.Ry)) {
            return;
        }
        String text = getText();
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(text);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                arrayList.add(jSONArray.optString(i10));
            }
        } catch (JSONException unused) {
            arrayList.add(text);
        }
        ((com.bytedance.sdk.component.adexpress.KN.Ry) this.f10720kj).setMaxLines(1);
        ((com.bytedance.sdk.component.adexpress.KN.Ry) this.f10720kj).setTextColor(this.AC.ISU());
        ((com.bytedance.sdk.component.adexpress.KN.Ry) this.f10720kj).setTextSize(this.AC.QlQ());
        ((com.bytedance.sdk.component.adexpress.KN.Ry) this.f10720kj).setAnimationText(arrayList);
        ((com.bytedance.sdk.component.adexpress.KN.Ry) this.f10720kj).setAnimationType(this.AC.wb());
        ((com.bytedance.sdk.component.adexpress.KN.Ry) this.f10720kj).setAnimationDuration(this.AC.cm() * 1000);
        ((com.bytedance.sdk.component.adexpress.KN.Ry) this.f10720kj).Ry();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        int i10;
        double d10;
        super.QM();
        if (TextUtils.isEmpty(getText())) {
            this.f10720kj.setVisibility(4);
            return true;
        } else if (this.AC.MC()) {
            jOT();
            return true;
        } else {
            ((TextView) this.f10720kj).setText(this.AC.KN());
            ((TextView) this.f10720kj).setTextDirection(5);
            this.f10720kj.setTextAlignment(this.AC.jC());
            ((TextView) this.f10720kj).setTextColor(this.AC.ISU());
            ((TextView) this.f10720kj).setTextSize(this.AC.QlQ());
            if (!this.AC.kp()) {
                ((TextView) this.f10720kj).setMaxLines(1);
                ((TextView) this.f10720kj).setGravity(17);
                ((TextView) this.f10720kj).setEllipsize(TextUtils.TruncateAt.END);
            } else {
                int pIU = this.AC.pIU();
                if (pIU > 0) {
                    ((TextView) this.f10720kj).setLines(pIU);
                    ((TextView) this.f10720kj).setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar = this.yN;
            if (jCVar != null && jCVar.BOt() != null) {
                if (com.bytedance.sdk.component.adexpress.LbE.tU() && Ry() && (TextUtils.equals(this.yN.BOt().tU(), "text_star") || TextUtils.equals(this.yN.BOt().tU(), "score-count") || TextUtils.equals(this.yN.BOt().tU(), "score-count-type-1") || TextUtils.equals(this.yN.BOt().tU(), "score-count-type-2"))) {
                    setVisibility(8);
                    return true;
                }
                if (!TextUtils.equals(this.yN.BOt().tU(), "score-count") && !TextUtils.equals(this.yN.BOt().tU(), "score-count-type-2")) {
                    if (TextUtils.equals(this.yN.BOt().tU(), "text_star")) {
                        try {
                            d10 = Double.parseDouble(getText());
                        } catch (Exception e10) {
                            com.bytedance.sdk.component.utils.AC.Ry("DynamicStarView applyNativeStyle", e10.toString());
                            d10 = -1.0d;
                        }
                        if (d10 < 0.0d || d10 > 5.0d) {
                            if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                                setVisibility(8);
                                return true;
                            }
                            this.f10720kj.setVisibility(0);
                        }
                        ((TextView) this.f10720kj).setIncludeFontPadding(false);
                        ((TextView) this.f10720kj).setText(String.format("%.1f", Double.valueOf(d10)));
                    } else if (TextUtils.equals("privacy-detail", this.yN.BOt().tU())) {
                        ((TextView) this.f10720kj).setText("Permission list | Privacy policy");
                    } else if (TextUtils.equals(this.yN.BOt().tU(), "development-name")) {
                        ((TextView) this.f10720kj).setText(com.bytedance.sdk.component.utils.vv.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), "tt_text_privacy_development") + getText());
                    } else if (TextUtils.equals(this.yN.BOt().tU(), "app-version")) {
                        ((TextView) this.f10720kj).setText(com.bytedance.sdk.component.utils.vv.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), "tt_text_privacy_app_version") + getText());
                    } else {
                        ((TextView) this.f10720kj).setText(getText());
                    }
                } else {
                    try {
                        try {
                            i10 = Integer.parseInt(getText());
                        } catch (NumberFormatException unused) {
                            i10 = -1;
                        }
                        if (i10 < 0) {
                            if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                                setVisibility(8);
                                return true;
                            }
                            this.f10720kj.setVisibility(0);
                        }
                        if (TextUtils.equals(this.yN.BOt().tU(), "score-count-type-2")) {
                            ((TextView) this.f10720kj).setText(String.format(new DecimalFormat("(###,###,###)").format(i10), Integer.valueOf(i10)));
                            ((TextView) this.f10720kj).setGravity(17);
                            return true;
                        }
                        Ry((TextView) this.f10720kj, i10, getContext(), "tt_comment_num");
                    } catch (Exception unused2) {
                    }
                }
                this.f10720kj.setTextAlignment(this.AC.jC());
                ((TextView) this.f10720kj).setGravity(this.AC.QM());
                if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    BOt();
                }
            }
            return true;
        }
    }

    public String getText() {
        String KN = this.AC.KN();
        if (TextUtils.isEmpty(KN)) {
            if (!com.bytedance.sdk.component.adexpress.LbE.tU() && TextUtils.equals(this.yN.BOt().tU(), "text_star")) {
                KN = "5";
            }
            if (!com.bytedance.sdk.component.adexpress.LbE.tU() && TextUtils.equals(this.yN.BOt().tU(), "score-count")) {
                KN = "6870";
            }
        }
        if (TextUtils.equals(this.yN.BOt().tU(), b9.h.D0) || TextUtils.equals(this.yN.BOt().tU(), "subtitle")) {
            return KN.replace("\n", "");
        }
        return KN;
    }

    public void Ry(TextView textView, int i10, Context context, String str) {
        String format = String.format(com.bytedance.sdk.component.utils.vv.Ry(context, str), Integer.valueOf(i10));
        textView.setText("(" + format + ")");
        if (i10 == -1) {
            textView.setVisibility(8);
        }
    }
}
