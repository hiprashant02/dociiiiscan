package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Objects;
/* loaded from: classes4.dex */
public final class rg extends Throwable {

    /* renamed from: a  reason: collision with root package name */
    private final IronSourceError f26938a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg(IronSourceError error) {
        super(error.getErrorMessage());
        kotlin.jvm.internal.r.g(error, "error");
        this.f26938a = error;
    }

    public final IronSourceError a() {
        return this.f26938a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.r.b(rg.class, obj.getClass())) {
            return false;
        }
        rg rgVar = (rg) obj;
        if (this.f26938a.getErrorCode() != rgVar.f26938a.getErrorCode()) {
            return false;
        }
        return kotlin.jvm.internal.r.b(this.f26938a.getErrorMessage(), rgVar.f26938a.getErrorMessage());
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f26938a.getErrorCode()), this.f26938a.getErrorMessage());
    }
}
