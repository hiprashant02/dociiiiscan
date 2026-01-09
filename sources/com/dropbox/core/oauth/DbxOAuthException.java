package com.dropbox.core.oauth;

import com.dropbox.core.DbxException;
import p8.b;
/* loaded from: classes2.dex */
public class DbxOAuthException extends DbxException {

    /* renamed from: b  reason: collision with root package name */
    private final b f15553b;

    public DbxOAuthException(String str, b bVar) {
        super(str, bVar.b());
        this.f15553b = bVar;
    }

    public b a() {
        return this.f15553b;
    }
}
