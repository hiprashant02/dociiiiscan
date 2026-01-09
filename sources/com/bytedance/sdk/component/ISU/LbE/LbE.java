package com.bytedance.sdk.component.ISU.LbE;

import android.content.Context;
import com.bytedance.sdk.component.ISU.zJ.jC;
import java.util.LinkedHashMap;
/* loaded from: classes.dex */
public class LbE {
    public static void Ry(Context context, int i10, String str, int i11) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i10 == 1) {
                linkedHashMap.put(Ry(i11), str);
            }
            if (jC.Ry().Ry(i11).LbE() != null) {
                jC.Ry().Ry(i11).LbE().Ry(context, linkedHashMap);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String Ry(android.content.Context r2, int r3, int r4) {
        /*
            java.lang.String r0 = ""
            r1 = 1
            if (r3 == r1) goto L6
            goto L29
        L6:
            com.bytedance.sdk.component.ISU.zJ.jC r3 = com.bytedance.sdk.component.ISU.zJ.jC.Ry()     // Catch: java.lang.Exception -> L29
            com.bytedance.sdk.component.ISU.zJ.KN r3 = r3.Ry(r4)     // Catch: java.lang.Exception -> L29
            com.bytedance.sdk.component.ISU.zJ.tU r3 = r3.LbE()     // Catch: java.lang.Exception -> L29
            if (r3 == 0) goto L29
            com.bytedance.sdk.component.ISU.zJ.jC r3 = com.bytedance.sdk.component.ISU.zJ.jC.Ry()     // Catch: java.lang.Exception -> L29
            com.bytedance.sdk.component.ISU.zJ.KN r3 = r3.Ry(r4)     // Catch: java.lang.Exception -> L29
            com.bytedance.sdk.component.ISU.zJ.tU r3 = r3.LbE()     // Catch: java.lang.Exception -> L29
            java.lang.String r4 = Ry(r4)     // Catch: java.lang.Exception -> L29
            java.lang.String r2 = r3.Ry(r2, r4, r0)     // Catch: java.lang.Exception -> L29
            goto L2a
        L29:
            r2 = r0
        L2a:
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L32
            java.lang.String r0 = java.lang.String.valueOf(r2)
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.ISU.LbE.LbE.Ry(android.content.Context, int, int):java.lang.String");
    }

    private static String Ry(int i10) {
        return "tnc_config".concat(String.valueOf(i10));
    }
}
