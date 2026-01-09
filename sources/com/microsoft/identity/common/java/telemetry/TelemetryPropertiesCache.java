package com.microsoft.identity.common.java.telemetry;

import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.UUID;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class TelemetryPropertiesCache {
    private static final String DEVICE_ID_GUID = "device_id_guid";
    private final INameValueStorage<String> mStorage;

    public TelemetryPropertiesCache(@NonNull INameValueStorage<String> iNameValueStorage) {
        if (iNameValueStorage != null) {
            this.mStorage = iNameValueStorage;
            return;
        }
        throw new NullPointerException("storage is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized String getOrCreateRandomStableDeviceId() {
        String str;
        str = this.mStorage.get(DEVICE_ID_GUID);
        if (StringUtil.isNullOrEmpty(str)) {
            str = UUID.randomUUID().toString();
            this.mStorage.put(DEVICE_ID_GUID, str);
        }
        return str;
    }
}
