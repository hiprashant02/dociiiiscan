package com.unity3d.mediation;

import com.ironsource.nr;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class LevelPlayInitError {

    /* renamed from: a  reason: collision with root package name */
    private final int f40960a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40961b;

    public LevelPlayInitError(int i10, String errorMessage) {
        r.g(errorMessage, "errorMessage");
        this.f40960a = i10;
        this.f40961b = errorMessage;
    }

    public final int getErrorCode() {
        return this.f40960a;
    }

    public final String getErrorMessage() {
        return this.f40961b;
    }

    public String toString() {
        return "LevelPlayError(errorCode=" + this.f40960a + ", errorMessage='" + this.f40961b + "')";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayInitError(nr sdkError) {
        this(sdkError.c(), sdkError.d());
        r.g(sdkError, "sdkError");
    }
}
