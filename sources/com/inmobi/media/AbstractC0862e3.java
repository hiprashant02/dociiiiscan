package com.inmobi.media;

import com.ironsource.b9;
import com.ironsource.ge;
import java.util.List;
import org.json.JSONArray;
/* renamed from: com.inmobi.media.e3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0862e3 {
    public static JSONArray a(C0847d3 it2, List skipList) {
        kotlin.jvm.internal.r.g(it2, "it");
        kotlin.jvm.internal.r.g(skipList, "skipList");
        JSONArray jSONArray = new JSONArray();
        List list = C0847d3.f22362j;
        kotlin.jvm.internal.r.g("ac", b9.h.W);
        kotlin.jvm.internal.r.g(skipList, "skipList");
        if (!skipList.contains("ac")) {
            jSONArray.put(it2.f22363a);
        }
        kotlin.jvm.internal.r.g(ge.f24514f, b9.h.W);
        kotlin.jvm.internal.r.g(skipList, "skipList");
        if (!skipList.contains(ge.f24514f)) {
            jSONArray.put(it2.f22364b);
        }
        kotlin.jvm.internal.r.g("its", b9.h.W);
        kotlin.jvm.internal.r.g(skipList, "skipList");
        if (!skipList.contains("its")) {
            jSONArray.put(it2.f22365c);
        }
        kotlin.jvm.internal.r.g("vtm", b9.h.W);
        kotlin.jvm.internal.r.g(skipList, "skipList");
        if (!skipList.contains("vtm")) {
            jSONArray.put(it2.f22366d);
        }
        kotlin.jvm.internal.r.g("plid", b9.h.W);
        kotlin.jvm.internal.r.g(skipList, "skipList");
        if (!skipList.contains("plid")) {
            jSONArray.put(it2.f22367e);
        }
        kotlin.jvm.internal.r.g("catid", b9.h.W);
        kotlin.jvm.internal.r.g(skipList, "skipList");
        if (!skipList.contains("catid")) {
            jSONArray.put(it2.f22368f);
        }
        kotlin.jvm.internal.r.g("hcd", b9.h.W);
        kotlin.jvm.internal.r.g(skipList, "skipList");
        if (!skipList.contains("hcd")) {
            jSONArray.put(it2.f22369g);
        }
        kotlin.jvm.internal.r.g("hsv", b9.h.W);
        kotlin.jvm.internal.r.g(skipList, "skipList");
        if (!skipList.contains("hsv")) {
            jSONArray.put(it2.f22370h);
        }
        kotlin.jvm.internal.r.g("hcv", b9.h.W);
        kotlin.jvm.internal.r.g(skipList, "skipList");
        if (!skipList.contains("hcv")) {
            jSONArray.put(it2.f22371i);
        }
        return jSONArray;
    }
}
