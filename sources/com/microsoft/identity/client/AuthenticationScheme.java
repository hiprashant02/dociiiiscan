package com.microsoft.identity.client;

import com.microsoft.identity.common.java.authscheme.INameable;
/* loaded from: classes4.dex */
public abstract class AuthenticationScheme implements INameable {
    private final String mSchemeName;

    /* JADX INFO: Access modifiers changed from: protected */
    public AuthenticationScheme(String str) {
        this.mSchemeName = str;
    }

    @Override // com.microsoft.identity.common.java.authscheme.INameable
    public final String getName() {
        return this.mSchemeName;
    }
}
