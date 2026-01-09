package com.microsoft.identity.common.java.ui;

import java.io.Serializable;
import java.util.Collections;
import java.util.Set;
import lombok.NonNull;
import md.c;
/* loaded from: classes4.dex */
public class BrowserDescriptor implements Serializable {
    private static final long serialVersionUID = 3745812401643512530L;
    @c("browser_package_name")
    private String mPackageName;
    @c("browser_signature_hashes")
    private Set<String> mSignatureHashes;
    @c("browser_version_lower_bound")
    private String mVersionLowerBound;
    @c("browser_version_upper_bound")
    private String mVersionUpperBound;

    public BrowserDescriptor(@NonNull String str, @NonNull Set<String> set, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("packageName is marked non-null but is null");
        }
        if (set != null) {
            this.mPackageName = str;
            this.mSignatureHashes = set;
            this.mVersionLowerBound = str2;
            this.mVersionUpperBound = str3;
            return;
        }
        throw new NullPointerException("signatureHashes is marked non-null but is null");
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public Set<String> getSignatureHashes() {
        return this.mSignatureHashes;
    }

    public String getVersionLowerBound() {
        return this.mVersionLowerBound;
    }

    public String getVersionUpperBound() {
        return this.mVersionUpperBound;
    }

    public BrowserDescriptor(@NonNull String str, @NonNull String str2, String str3, String str4) {
        if (str == null) {
            throw new NullPointerException("packageName is marked non-null but is null");
        }
        if (str2 != null) {
            this.mPackageName = str;
            this.mSignatureHashes = Collections.singleton(str2);
            this.mVersionLowerBound = str3;
            this.mVersionUpperBound = str4;
            return;
        }
        throw new NullPointerException("signatureHash is marked non-null but is null");
    }
}
