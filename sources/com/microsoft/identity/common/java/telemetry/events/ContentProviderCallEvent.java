package com.microsoft.identity.common.java.telemetry.events;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class ContentProviderCallEvent extends BaseEvent {
    public ContentProviderCallEvent(@NonNull String str) {
        if (str != null) {
            types(TelemetryEventStrings.EventType.CONTENT_PROVIDER_EVENT);
            names(TelemetryEventStrings.Event.CONTENT_PROVIDER_CALL_EVENT);
            put(TelemetryEventStrings.Key.CONTENT_PROVIDER_URI, str);
            return;
        }
        throw new NullPointerException("contentUri is marked non-null but is null");
    }
}
