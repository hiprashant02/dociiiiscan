package com.microsoft.identity.common.adal.internal.util;

import com.google.gson.Gson;
import com.google.gson.d;
import com.google.gson.reflect.a;
import com.microsoft.identity.common.internal.broker.BrokerResult;
import com.microsoft.identity.common.internal.util.ICacheRecordGsonAdapter;
import com.microsoft.identity.common.java.cache.ICacheRecord;
import java.util.List;
/* loaded from: classes4.dex */
public final class JsonExtensions {
    private JsonExtensions() {
    }

    public static BrokerResult getBrokerResultFromJsonString(String str) {
        return (BrokerResult) new d().e(ICacheRecord.class, new ICacheRecordGsonAdapter()).b().o(str, BrokerResult.class);
    }

    public static List<ICacheRecord> getICacheRecordListFromJsonString(String str) {
        d dVar = new d();
        dVar.e(ICacheRecord.class, new ICacheRecordGsonAdapter());
        return (List) dVar.b().p(str, a.getParameterized(List.class, ICacheRecord.class).getType());
    }

    public static String getJsonStringFromICacheRecordList(List<ICacheRecord> list) {
        return new Gson().y(list, a.getParameterized(List.class, ICacheRecord.class).getType());
    }
}
