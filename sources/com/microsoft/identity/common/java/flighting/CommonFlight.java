package com.microsoft.identity.common.java.flighting;

import lombok.NonNull;
/* loaded from: classes4.dex */
public enum CommonFlight implements IFlightConfig {
    USE_NETWORK_CAPABILITY_FOR_NETWORK_CHECK("UseNetworkCapabilityForNetworkCheck", Boolean.FALSE),
    EXPOSE_CCS_REQUEST_ID_IN_TOKENRESPONSE("ExposeCcsRequestIdInTokenResponse", Boolean.TRUE);
    
    private Object defaultValue;
    private String key;

    CommonFlight(@NonNull String str, @NonNull Object obj) {
        if (str != null) {
            if (obj != null) {
                this.key = str;
                this.defaultValue = obj;
                return;
            }
            throw new NullPointerException("defaultValue is marked non-null but is null");
        }
        throw new NullPointerException("key is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.flighting.IFlightConfig
    public Object getDefaultValue() {
        return this.defaultValue;
    }

    @Override // com.microsoft.identity.common.java.flighting.IFlightConfig
    public String getKey() {
        return this.key;
    }
}
