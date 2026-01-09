package com.microsoft.identity.common.java.telemetry.events;

import com.microsoft.identity.common.java.cache.CacheRecord;
import com.microsoft.identity.common.java.dto.AccessTokenRecord;
import com.microsoft.identity.common.java.eststelemetry.EstsTelemetry;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import com.microsoft.identity.common.java.util.StringUtil;
/* loaded from: classes4.dex */
public class CacheEndEvent extends BaseEvent {
    public CacheEndEvent() {
        names(TelemetryEventStrings.Event.CACHE_END_EVENT);
        types(TelemetryEventStrings.EventType.CACHE_EVENT);
    }

    public CacheEndEvent putAtStatus(String str) {
        put("Microsoft.MSAL.at_status", str);
        return this;
    }

    public CacheEndEvent putCacheRecordStatus(CacheRecord cacheRecord) {
        String str;
        String str2;
        String str3;
        String str4;
        if (cacheRecord == null) {
            return this;
        }
        AccessTokenRecord accessToken = cacheRecord.getAccessToken();
        String str5 = TelemetryEventStrings.Value.FALSE;
        if (accessToken != null) {
            str = "true";
        } else {
            str = TelemetryEventStrings.Value.FALSE;
        }
        put("Microsoft.MSAL.at_status", str);
        if (cacheRecord.getRefreshToken() != null) {
            put("Microsoft.MSAL.mrrt_status", "true");
            put("Microsoft.MSAL.rt_status", "true");
            if (!StringUtil.isNullOrEmpty(cacheRecord.getRefreshToken().getFamilyId())) {
                str4 = "true";
            } else {
                str4 = TelemetryEventStrings.Value.FALSE;
            }
            put("Microsoft.MSAL.frt_status", str4);
        } else {
            put("Microsoft.MSAL.rt_status", TelemetryEventStrings.Value.FALSE);
        }
        if (cacheRecord.getIdToken() != null) {
            str2 = "true";
        } else {
            str2 = TelemetryEventStrings.Value.FALSE;
        }
        put("Microsoft.MSAL.id_token_status", str2);
        if (cacheRecord.getV1IdToken() != null) {
            str3 = "true";
        } else {
            str3 = TelemetryEventStrings.Value.FALSE;
        }
        put(TelemetryEventStrings.Key.V1_ID_TOKEN_STATUS, str3);
        if (cacheRecord.getAccount() != null) {
            str5 = "true";
        }
        put("Microsoft.MSAL.account_status", str5);
        EstsTelemetry.getInstance().emit(getProperties());
        return this;
    }

    public CacheEndEvent putFrtStatus(String str) {
        put("Microsoft.MSAL.frt_status", str);
        return this;
    }

    public CacheEndEvent putRtStatus(String str) {
        put("Microsoft.MSAL.rt_status", str);
        return this;
    }

    public CacheEndEvent putSpeInfo(String str) {
        put(TelemetryEventStrings.Key.SPE_INFO, str);
        return this;
    }
}
