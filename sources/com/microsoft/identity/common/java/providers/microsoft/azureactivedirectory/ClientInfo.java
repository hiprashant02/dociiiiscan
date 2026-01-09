package com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory;

import com.microsoft.identity.common.java.exception.ServiceException;
import com.microsoft.identity.common.java.util.JsonUtil;
import com.microsoft.identity.common.java.util.StringUtil;
import gj.a;
import java.io.Serializable;
import java.util.Map;
import lombok.NonNull;
import org.json.JSONException;
/* loaded from: classes4.dex */
public class ClientInfo implements Serializable {
    private static final String UNIQUE_IDENTIFIER = "uid";
    private static final String UNIQUE_TENANT_IDENTIFIER = "utid";
    private static final long serialVersionUID = 3326461566190095403L;
    private String mRawClientInfo;
    private String mUid;
    private String mUtid;

    public ClientInfo(@NonNull String str) {
        if (str != null) {
            if (!StringUtil.isNullOrEmpty(str)) {
                try {
                    Map<String, String> extractJsonObjectIntoMap = JsonUtil.extractJsonObjectIntoMap(StringUtil.fromByteArray(a.a(str, 8)));
                    this.mUid = extractJsonObjectIntoMap.get(UNIQUE_IDENTIFIER);
                    this.mUtid = extractJsonObjectIntoMap.get(UNIQUE_TENANT_IDENTIFIER);
                    this.mRawClientInfo = str;
                    return;
                } catch (JSONException e10) {
                    throw new ServiceException("", "invalid_jwt", e10);
                }
            }
            throw new IllegalArgumentException("ClientInfo cannot be null or blank.");
        }
        throw new NullPointerException("rawClientInfo is marked non-null but is null");
    }

    public String getRawClientInfo() {
        return this.mRawClientInfo;
    }

    public String getUid() {
        return this.mUid;
    }

    public String getUtid() {
        return this.mUtid;
    }
}
