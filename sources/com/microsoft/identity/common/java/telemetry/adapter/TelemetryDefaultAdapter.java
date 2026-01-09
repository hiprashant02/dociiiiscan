package com.microsoft.identity.common.java.telemetry.adapter;

import com.microsoft.identity.common.java.telemetry.observers.ITelemetryDefaultObserver;
import java.util.List;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public final class TelemetryDefaultAdapter implements ITelemetryAdapter<List<Map<String, String>>> {
    private ITelemetryDefaultObserver mObserver;

    public TelemetryDefaultAdapter(@NonNull ITelemetryDefaultObserver iTelemetryDefaultObserver) {
        if (iTelemetryDefaultObserver != null) {
            this.mObserver = iTelemetryDefaultObserver;
            return;
        }
        throw new NullPointerException("observer is marked non-null but is null");
    }

    public ITelemetryDefaultObserver getObserver() {
        return this.mObserver;
    }

    @Override // com.microsoft.identity.common.java.telemetry.adapter.ITelemetryAdapter
    public void process(@NonNull List<Map<String, String>> list) {
        if (list != null) {
            ITelemetryDefaultObserver iTelemetryDefaultObserver = this.mObserver;
            if (iTelemetryDefaultObserver == null) {
                return;
            }
            iTelemetryDefaultObserver.onReceived(list);
            return;
        }
        throw new NullPointerException("rawData is marked non-null but is null");
    }
}
