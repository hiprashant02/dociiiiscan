package com.microsoft.identity.common.java.telemetry.relay;

import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.telemetry.observers.ITelemetryObserver;
import lombok.NonNull;
/* loaded from: classes4.dex */
public abstract class AbstractTelemetryRelayClient<T> implements ITelemetryObserver<T> {
    private static final String TAG = "AbstractTelemetryRelayClient";
    private ITelemetryEventFilter<T> mEventFilter = null;

    public abstract void flush();

    @Override // com.microsoft.identity.common.java.telemetry.observers.ITelemetryObserver
    public void onReceived(T t10) {
        String str = TAG + ":onReceived";
        ITelemetryEventFilter<T> iTelemetryEventFilter = this.mEventFilter;
        if (iTelemetryEventFilter != null) {
            t10 = iTelemetryEventFilter.apply(t10);
        }
        if (t10 != null) {
            try {
                relayEvent(t10);
            } catch (TelemetryRelayException e10) {
                Logger.error(str, "Error relaying telemetry data", e10);
            }
        }
    }

    public abstract void relayEvent(@NonNull T t10);

    public void setFilter(ITelemetryEventFilter<T> iTelemetryEventFilter) {
        this.mEventFilter = iTelemetryEventFilter;
    }
}
