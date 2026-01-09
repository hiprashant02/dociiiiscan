package com.bytedance.sdk.openadsdk.pIU;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class Ry {
    private static int Ry(int i10) {
        int i11 = 2;
        if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                i11 = 4;
                if (i10 != 4) {
                    i11 = 5;
                    if (i10 != 5 && i10 != 15) {
                        return -1;
                    }
                }
            }
        }
        return i11;
    }

    public static List<String> Ry(List<String> list, boolean z10) {
        String Ry = AC.Ry(FtF.Ry());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(Ry)) {
                next = next.replace("{UID}", Ry).replace("__UID__", Ry);
            }
            if (z10) {
                next = Ry(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    private static String Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return str.replace("[ss_random]", String.valueOf(new SecureRandom().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TrackAdUrlUtils", e10.getMessage());
            return str;
        }
    }

    public static List<String> Ry(List<String> list, boolean z10, vv vvVar) {
        String Ry = AC.Ry(FtF.Ry());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(Ry)) {
                next = next.replace("{UID}", Ry).replace("__UID__", Ry);
            }
            if (next.contains("__CID__") && vvVar != null && !TextUtils.isEmpty(vvVar.FKK())) {
                next = next.replace("__CID__", vvVar.FKK());
            }
            if (next.contains("__CTYPE__") && vvVar != null) {
                next = next.replace("__CTYPE__", String.valueOf(Ry(vvVar.wJ())));
            }
            if (next.contains("__GAID__")) {
                next = next.replace("__GAID__", com.bytedance.sdk.openadsdk.ACI.Ry.tU.Ry.Ry().tU());
            }
            if (next.contains("__OS__")) {
                next = next.replace("__OS__", "0");
            }
            if (next.contains("__UA1__")) {
                next = next.replace("__UA1__", URLEncoder.encode(xD.zJ()));
            }
            if (z10) {
                next = Ry(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }
}
