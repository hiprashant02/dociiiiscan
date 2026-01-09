package com.microsoft.identity.common.java.eststelemetry;

import lombok.NonNull;
/* loaded from: classes4.dex */
class CurrentRequestTelemetry extends RequestTelemetry implements ICurrentTelemetry {
    private String mApiId;
    private boolean mForceRefresh;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CurrentRequestTelemetry() {
        super("2");
    }

    public String getApiId() {
        return this.mApiId;
    }

    @Override // com.microsoft.identity.common.java.eststelemetry.IRequestTelemetry
    public String getHeaderStringForFields() {
        return TelemetryUtils.getSchemaCompliantString(this.mApiId) + SchemaConstants.SEPARATOR_COMMA + TelemetryUtils.getSchemaCompliantStringFromBoolean(this.mForceRefresh);
    }

    public boolean isForceRefresh() {
        return this.mForceRefresh;
    }

    @Override // com.microsoft.identity.common.java.eststelemetry.ICurrentTelemetry
    public void put(@NonNull String str, @NonNull String str2) {
        if (str != null) {
            if (str2 != null) {
                if (!str.equals("Microsoft.MSAL.force_refresh")) {
                    if (!str.equals("Microsoft.MSAL.api_id")) {
                        putInPlatformTelemetry(str, str2);
                        return;
                    } else {
                        this.mApiId = str2;
                        return;
                    }
                }
                this.mForceRefresh = TelemetryUtils.getBooleanFromString(str2);
                return;
            }
            throw new NullPointerException("value is marked non-null but is null");
        }
        throw new NullPointerException("key is marked non-null but is null");
    }
}
