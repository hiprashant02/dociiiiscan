package com.microsoft.identity.common.java.eststelemetry;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import lombok.NonNull;
import md.c;
/* loaded from: classes4.dex */
public abstract class RequestTelemetry implements IRequestTelemetry {
    private static final String TAG = "RequestTelemetry";
    @c("platform_telemetry")
    private final ConcurrentMap<String, String> mPlatformTelemetry;
    @c(SchemaConstants.SCHEMA_VERSION_KEY)
    private final String mSchemaVersion;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestTelemetry(@NonNull String str) {
        if (str != null) {
            this.mSchemaVersion = str;
            this.mPlatformTelemetry = new ConcurrentHashMap();
            return;
        }
        throw new NullPointerException("schemaVersion is marked non-null but is null");
    }

    @NonNull
    private String getHeaderStringForFields(List<String> list, Map<String, String> map) {
        if (list != null && map != null) {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < list.size(); i10++) {
                sb2.append(TelemetryUtils.getSchemaCompliantString(map.get(list.get(i10))));
                if (i10 != list.size() - 1) {
                    sb2.append(',');
                }
            }
            return sb2.toString();
        }
        return "";
    }

    private String getPlatformTelemetryHeaderString() {
        List<String> lastRequestPlatformFields;
        this.mPlatformTelemetry.putIfAbsent(SchemaConstants.Key.PLATFORM_SCHEMA_VERSION, "2");
        if (this instanceof CurrentRequestTelemetry) {
            lastRequestPlatformFields = SchemaConstants.getCurrentRequestPlatformFields(TelemetryUtils.getBooleanFromString(this.mPlatformTelemetry.get(SchemaConstants.Key.IS_SHARED_DEVICE)));
        } else {
            lastRequestPlatformFields = SchemaConstants.getLastRequestPlatformFields();
        }
        return getHeaderStringForFields(lastRequestPlatformFields, this.mPlatformTelemetry);
    }

    private boolean isPlatformTelemetryField(String str) {
        if (this instanceof CurrentRequestTelemetry) {
            return SchemaConstants.isCurrentPlatformField(str);
        }
        if (this instanceof LastRequestTelemetry) {
            return SchemaConstants.isLastPlatformField(str);
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.eststelemetry.IRequestTelemetry
    public IRequestTelemetry copySharedValues(@NonNull IRequestTelemetry iRequestTelemetry) {
        if (iRequestTelemetry != null) {
            for (Map.Entry<String, String> entry : this.mPlatformTelemetry.entrySet()) {
                putInPlatformTelemetry(entry.getKey(), entry.getValue());
            }
            return this;
        }
        throw new NullPointerException("requestTelemetry is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.eststelemetry.IRequestTelemetry
    public String getCompleteHeaderString() {
        if (StringUtil.isNullOrEmpty(this.mSchemaVersion)) {
            Logger.verbose(TAG + ":getCompleteHeaderString", "SCHEMA_VERSION is null or empty. Telemetry Header String cannot be formed.");
            return null;
        }
        return this.mSchemaVersion + "|" + getHeaderStringForFields() + "|" + getPlatformTelemetryHeaderString();
    }

    @Override // com.microsoft.identity.common.java.eststelemetry.IRequestTelemetry
    public String getSchemaVersion() {
        return this.mSchemaVersion;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void putInPlatformTelemetry(String str, String str2) {
        if (isPlatformTelemetryField(str)) {
            this.mPlatformTelemetry.putIfAbsent(str, str2);
        }
    }
}
