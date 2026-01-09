package com.microsoft.identity.common.java.telemetry.events;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
/* loaded from: classes4.dex */
public class CacheStartEvent extends BaseEvent {
    public CacheStartEvent() {
        names(TelemetryEventStrings.Event.CACHE_START_EVENT);
        types(TelemetryEventStrings.EventType.CACHE_EVENT);
    }

    public CacheStartEvent isAt(boolean z10) {
        put(TelemetryEventStrings.Key.IS_AT, String.valueOf(z10));
        return this;
    }

    public CacheStartEvent isFrt(boolean z10) {
        put(TelemetryEventStrings.Key.IS_FRT, String.valueOf(z10));
        return this;
    }

    public CacheStartEvent isMrrt(boolean z10) {
        put(TelemetryEventStrings.Key.IS_MRRT, String.valueOf(z10));
        return this;
    }

    public CacheStartEvent isRt(boolean z10) {
        put(TelemetryEventStrings.Key.IS_RT, String.valueOf(z10));
        return this;
    }

    public CacheStartEvent putTokenType(String str) {
        put(TelemetryEventStrings.Key.TOKEN_TYPE, str);
        return this;
    }

    public CacheStartEvent putWipeApp(boolean z10) {
        put(TelemetryEventStrings.Key.WIPE_APP, String.valueOf(z10));
        return this;
    }
}
