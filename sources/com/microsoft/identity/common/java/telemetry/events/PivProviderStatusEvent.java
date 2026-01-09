package com.microsoft.identity.common.java.telemetry.events;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
/* loaded from: classes4.dex */
public class PivProviderStatusEvent extends BaseEvent {
    public PivProviderStatusEvent() {
        names(TelemetryEventStrings.Event.PIV_PROVIDER_STATUS_EVENT);
        types(TelemetryEventStrings.EventType.YUBIKEY_EVENT);
    }

    public PivProviderStatusEvent putIsExistingPivProviderPresent(boolean z10) {
        put(TelemetryEventStrings.Key.IS_EXISTING_PIVPROVIDER_PRESENT, String.valueOf(z10));
        return this;
    }

    public PivProviderStatusEvent putPivProviderRemoved(boolean z10) {
        put(TelemetryEventStrings.Key.PIVPROVIDER_REMOVED, String.valueOf(z10));
        return this;
    }
}
