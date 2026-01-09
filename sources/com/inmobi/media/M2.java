package com.inmobi.media;

import android.content.ContentValues;
import com.inmobi.commons.core.configs.Config;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class M2 extends R1 {
    public M2() {
        super("config_db", "(account_id TEXT NOT NULL,config_value TEXT NOT NULL,config_type TEXT NOT NULL,update_ts INTEGER DEFAULT 0,UNIQUE(account_id,config_type))");
    }

    @Override // com.inmobi.media.R1
    public final Object a(ContentValues contentValues) {
        kotlin.jvm.internal.r.g(contentValues, "contentValues");
        String asString = contentValues.getAsString("config_value");
        if (asString == null) {
            return null;
        }
        String asString2 = contentValues.getAsString("account_id");
        Long asLong = contentValues.getAsLong("update_ts");
        C2 c22 = Config.Companion;
        String asString3 = contentValues.getAsString("config_type");
        kotlin.jvm.internal.r.f(asString3, "getAsString(...)");
        JSONObject jSONObject = new JSONObject(asString);
        kotlin.jvm.internal.r.d(asLong);
        long longValue = asLong.longValue();
        c22.getClass();
        return C2.a(asString3, jSONObject, asString2, longValue);
    }

    @Override // com.inmobi.media.R1
    public final ContentValues b(Object obj) {
        Config config = (Config) obj;
        kotlin.jvm.internal.r.g(config, "config");
        ContentValues contentValues = new ContentValues();
        contentValues.put("account_id", config.getAccountId$media_release());
        contentValues.put("config_value", config.toJson().toString());
        contentValues.put("config_type", config.getType());
        contentValues.put("update_ts", Long.valueOf(config.getLastUpdateTimeStamp()));
        return contentValues;
    }

    public final boolean b(String type, String accountId) {
        kotlin.jvm.internal.r.g(type, "type");
        kotlin.jvm.internal.r.g(accountId, "accountId");
        boolean z10 = false;
        try {
            z10 = !C1111v3.b(this.f21921a, null, "account_id=? AND config_type=?", new String[]{accountId, type}, null, null, null, null).isEmpty();
        } catch (Exception unused) {
        }
        return !z10;
    }

    public final long a(String type, String str) {
        kotlin.jvm.internal.r.g(type, "type");
        String[] strArr = {str, type};
        L2 transform = L2.f21640a;
        kotlin.jvm.internal.r.g(transform, "transform");
        Object obj = null;
        try {
            List<ContentValues> b10 = C1111v3.b(this.f21921a, null, "account_id=? AND config_type=?", strArr, null, null, null, null);
            if (!b10.isEmpty()) {
                obj = transform.invoke(b10.get(0));
            }
        } catch (Exception unused) {
        }
        Long l10 = (Long) obj;
        long longValue = l10 != null ? l10.longValue() : 0L;
        kotlin.jvm.internal.r.f("M2", "TAG");
        return longValue;
    }
}
