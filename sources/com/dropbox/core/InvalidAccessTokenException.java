package com.dropbox.core;

import com.dropbox.core.v2.auth.AuthError;
/* loaded from: classes2.dex */
public class InvalidAccessTokenException extends DbxException {

    /* renamed from: b  reason: collision with root package name */
    private AuthError f15468b;

    public InvalidAccessTokenException(String str, String str2, AuthError authError) {
        super(str, str2);
        this.f15468b = authError;
    }

    public AuthError a() {
        return this.f15468b;
    }
}
