package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class le {

    /* renamed from: a  reason: collision with root package name */
    private final bk f25137a;

    public le(bk globalDataWriter) {
        kotlin.jvm.internal.r.g(globalDataWriter, "globalDataWriter");
        this.f25137a = globalDataWriter;
    }

    public final void a(JSONObject metaDataJson) {
        kotlin.jvm.internal.r.g(metaDataJson, "metaDataJson");
        if (metaDataJson.has(com.ironsource.mediationsdk.metadata.a.f25794i)) {
            try {
                Object remove = metaDataJson.remove(com.ironsource.mediationsdk.metadata.a.f25794i);
                kotlin.jvm.internal.r.e(remove, "null cannot be cast to non-null type java.util.ArrayList<*>{ kotlin.collections.TypeAliasesKt.ArrayList<*> }");
                ArrayList arrayList = (ArrayList) remove;
                if (!arrayList.isEmpty()) {
                    Object obj = arrayList.get(0);
                    kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlin.String");
                    this.f25137a.d((String) obj);
                }
            } catch (ClassCastException e10) {
                o9.d().a(e10);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("got the following error " + e10.getMessage());
            }
        }
    }
}
