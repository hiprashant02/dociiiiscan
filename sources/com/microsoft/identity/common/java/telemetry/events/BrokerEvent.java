package com.microsoft.identity.common.java.telemetry.events;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class BrokerEvent extends BaseEvent {
    public BrokerEvent(String str) {
        types(TelemetryEventStrings.EventType.BROKER_EVENT);
        names(str);
    }

    public BrokerEvent putIPCStrategy(@NonNull String str) {
        if (str != null) {
            put(TelemetryEventStrings.Key.IPC_STRATEGY, str);
            return this;
        }
        throw new NullPointerException("ipcStrategy is marked non-null but is null");
    }

    public BrokerEvent() {
        this(null);
    }
}
