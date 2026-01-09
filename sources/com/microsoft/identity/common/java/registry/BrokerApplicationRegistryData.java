package com.microsoft.identity.common.java.registry;

import com.microsoft.identity.common.java.cache.AbstractApplicationMetadata;
import md.c;
/* loaded from: classes4.dex */
public class BrokerApplicationRegistryData extends AbstractApplicationMetadata {
    @c("wpj_account_access_allowed")
    private boolean mWpjAccountAccessAllowed;

    /* loaded from: classes4.dex */
    private static final class SerializedNames extends AbstractApplicationMetadata.SerializedNames {
        static final String ALLOW_WPJ_ACCESS = "wpj_account_access_allowed";

        private SerializedNames() {
        }
    }

    @Override // com.microsoft.identity.common.java.cache.AbstractApplicationMetadata
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj) && this.mWpjAccountAccessAllowed == ((BrokerApplicationRegistryData) obj).mWpjAccountAccessAllowed) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.cache.AbstractApplicationMetadata
    public int hashCode() {
        return (super.hashCode() * 31) + (this.mWpjAccountAccessAllowed ? 1 : 0);
    }

    public boolean isWpjAccountAccessAllowed() {
        return this.mWpjAccountAccessAllowed;
    }

    public void setWpjAccountAccessAllowed(boolean z10) {
        this.mWpjAccountAccessAllowed = z10;
    }
}
