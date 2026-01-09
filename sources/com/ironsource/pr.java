package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* loaded from: classes4.dex */
public final class pr extends IllegalArgumentException {

    /* renamed from: a  reason: collision with root package name */
    private final IronSourceError f26729a;

    /* renamed from: b  reason: collision with root package name */
    private final int f26730b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr(IronSourceError error) {
        super(error.getErrorMessage());
        kotlin.jvm.internal.r.g(error, "error");
        this.f26729a = error;
        this.f26730b = error.getErrorCode();
    }

    public final IronSourceError a() {
        return this.f26729a;
    }

    public final int b() {
        return this.f26730b;
    }
}
