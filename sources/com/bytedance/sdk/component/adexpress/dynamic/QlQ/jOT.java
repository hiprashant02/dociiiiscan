package com.bytedance.sdk.component.adexpress.dynamic.QlQ;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU;
import com.vungle.ads.internal.presenter.i;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jOT {
    private static final Set<String> Ry = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", i.CLOSE, "close-fill", "webview-close")));
    private static String tU;

    /* JADX WARN: Can't wrap try/catch for region: R(9:(3:179|(1:182)|183)(2:208|(1:210)(5:211|185|(5:195|196|197|(3:199|(1:205)(1:202)|203)|206)|193|194))|184|185|(3:187|189|191)|195|196|197|(0)|206) */
    /* JADX WARN: Removed duplicated region for block: B:221:0x047f A[Catch: Exception -> 0x0490, TryCatch #0 {Exception -> 0x0490, blocks: (B:219:0x0475, B:221:0x047f, B:226:0x0489), top: B:270:0x0475 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU.zJ Ry(java.lang.String r20, java.lang.String r21, java.lang.String r22, boolean r23, boolean r24, int r25, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC r26, double r27, int r29, double r30, java.lang.String r32, com.bytedance.sdk.component.adexpress.tU.yN r33) {
        /*
            Method dump skipped, instructions count: 1337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.QlQ.jOT.Ry(java.lang.String, java.lang.String, java.lang.String, boolean, boolean, int, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC, double, int, double, java.lang.String, com.bytedance.sdk.component.adexpress.tU.yN):com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$zJ");
    }

    public static double tU(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString("fontSize"));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static int[] tU(String str, float f10, boolean z10) {
        try {
            TextView textView = new TextView(com.bytedance.sdk.component.adexpress.LbE.Ry());
            textView.setTextSize(f10);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z10) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    public static boolean tU() {
        return !TextUtils.isEmpty(tU);
    }

    public static String Ry(String str) {
        String[] split;
        return (TextUtils.isEmpty(str) || (split = str.split("adx:")) == null || split.length < 2) ? "" : split[1];
    }

    private static tU.zJ Ry(tU.zJ zJVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            zJVar.Ry = 0.0f;
            zJVar.tU = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = Ry(str);
            }
            if (TextUtils.isEmpty(str3)) {
                zJVar.Ry = 0.0f;
                zJVar.tU = 0.0f;
            } else {
                return Ry(str3, str2);
            }
        }
        return zJVar;
    }

    public static tU.zJ Ry(String str, String str2) {
        return Ry(str, str2, false);
    }

    public static tU.zJ Ry(String str, String str2, boolean z10) {
        tU.zJ zJVar = new tU.zJ();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] Ry2 = Ry(str, (float) tU(str2), z10);
            zJVar.Ry = Ry2[0];
            zJVar.tU = Ry2[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == 0.0d) {
                zJVar.tU = 0.0f;
            }
        } catch (Exception unused) {
        }
        return zJVar;
    }

    public static int[] Ry(String str, float f10, boolean z10) {
        int[] tU2 = tU(str, f10, z10);
        return new int[]{com.bytedance.sdk.component.adexpress.LbE.jC.tU(com.bytedance.sdk.component.adexpress.LbE.Ry(), tU2[0]), com.bytedance.sdk.component.adexpress.LbE.jC.tU(com.bytedance.sdk.component.adexpress.LbE.Ry(), tU2[1])};
    }

    public static String Ry() {
        return tU;
    }
}
