package com.microsoft.identity.common.java.dto;

import com.google.gson.i;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public abstract class AccountCredentialBase implements Cloneable {
    private transient Map<String, i> mAdditionalFields = Collections.synchronizedMap(new HashMap());

    public Map<String, i> getAdditionalFields() {
        return this.mAdditionalFields;
    }

    public void mergeAdditionalFields(@NonNull AccountCredentialBase accountCredentialBase) {
        if (accountCredentialBase != null) {
            if (this.mAdditionalFields == null) {
                this.mAdditionalFields = Collections.synchronizedMap(new HashMap());
            }
            if (accountCredentialBase.getAdditionalFields() != null) {
                for (Map.Entry<String, i> entry : accountCredentialBase.getAdditionalFields().entrySet()) {
                    if (!this.mAdditionalFields.containsKey(entry.getKey())) {
                        this.mAdditionalFields.put(entry.getKey(), entry.getValue());
                    }
                }
                return;
            }
            return;
        }
        throw new NullPointerException("other is marked non-null but is null");
    }

    public void setAdditionalFields(@NonNull Map<String, i> map) {
        if (map != null) {
            this.mAdditionalFields = Collections.synchronizedMap(map);
            return;
        }
        throw new NullPointerException("additionalFields is marked non-null but is null");
    }

    public String toString() {
        return "AccountCredentialBase{mAdditionalFields=" + this.mAdditionalFields + '}';
    }

    /* renamed from: clone */
    public AccountCredentialBase m6clone() {
        AccountCredentialBase accountCredentialBase = (AccountCredentialBase) super.clone();
        accountCredentialBase.setAdditionalFields(new HashMap(this.mAdditionalFields));
        return accountCredentialBase;
    }
}
