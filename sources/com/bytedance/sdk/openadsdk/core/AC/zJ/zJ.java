package com.bytedance.sdk.openadsdk.core.AC.zJ;

import android.text.TextUtils;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class zJ {
    private final List<String> Ry;
    private final Map<tU, String> tU;

    public zJ(List<String> list) {
        this.Ry = list;
        HashMap hashMap = new HashMap();
        this.tU = hashMap;
        hashMap.put(tU.CACHEBUSTING, tU());
    }

    private String tU() {
        return String.format(Locale.US, "%08d", Long.valueOf(Math.round(Math.random() * 1.0E8d)));
    }

    public List<String> Ry() {
        tU[] values;
        ArrayList arrayList = new ArrayList();
        for (String str : this.Ry) {
            if (!TextUtils.isEmpty(str)) {
                for (tU tUVar : tU.values()) {
                    String str2 = this.tU.get(tUVar);
                    if (str2 == null) {
                        str2 = "";
                    }
                    str = str.replaceAll("\\[" + tUVar.name() + "\\]", str2);
                }
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    private String tU(long j10) {
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(locale, "%02d:%02d:%02d.%03d", Long.valueOf(timeUnit.toHours(j10)), Long.valueOf(timeUnit.toMinutes(j10) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(timeUnit.toSeconds(j10) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j10 % 1000));
    }

    public zJ Ry(com.bytedance.sdk.openadsdk.core.AC.Ry.Ry ry) {
        if (ry != null) {
            this.tU.put(tU.ERRORCODE, ry.Ry());
        }
        return this;
    }

    public zJ Ry(long j10) {
        if (j10 >= 0) {
            String tU = tU(j10);
            if (!TextUtils.isEmpty(tU)) {
                this.tU.put(tU.CONTENTPLAYHEAD, tU);
            }
        }
        return this;
    }

    public zJ Ry(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, "UTF-8");
            } catch (Throwable unused) {
            }
            this.tU.put(tU.ASSETURI, str);
        }
        return this;
    }
}
