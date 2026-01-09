package com.google.mlkit.common;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
public class MlKitException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final int f20163a;

    @KeepForSdk
    public MlKitException(String str, int i10) {
        super(Preconditions.checkNotEmpty(str, "Provided message must not be empty."));
        this.f20163a = i10;
    }

    public int a() {
        return this.f20163a;
    }

    @KeepForSdk
    public MlKitException(String str, int i10, Throwable th2) {
        super(Preconditions.checkNotEmpty(str, "Provided message must not be empty."), th2);
        this.f20163a = i10;
    }
}
