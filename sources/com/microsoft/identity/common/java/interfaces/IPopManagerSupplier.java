package com.microsoft.identity.common.java.interfaces;

import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import lombok.NonNull;
/* loaded from: classes4.dex */
public interface IPopManagerSupplier {
    @NonNull
    default IDevicePopManager getDefaultDevicePopManager() {
        return getDevicePopManager(null);
    }

    @NonNull
    IDevicePopManager getDevicePopManager(String str);
}
