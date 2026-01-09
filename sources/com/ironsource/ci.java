package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public interface ci {

    /* loaded from: classes4.dex */
    public interface a {
        void a(ws wsVar);
    }

    int a(IronSource.AD_UNIT ad_unit);

    List<String> a();

    Map<String, JSONObject> a(ts tsVar);

    JSONObject a(ft ftVar);
}
