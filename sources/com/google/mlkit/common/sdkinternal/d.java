package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.Executor;
/* compiled from: com.google.mlkit:common@@18.8.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final ad.b f20171a;

    public d(ad.b bVar) {
        this.f20171a = bVar;
    }

    @KeepForSdk
    public Executor a(Executor executor) {
        if (executor != null) {
            return executor;
        }
        return (Executor) this.f20171a.get();
    }
}
