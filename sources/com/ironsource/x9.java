package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
/* loaded from: classes4.dex */
public final class x9 implements ei, di {

    /* renamed from: a  reason: collision with root package name */
    private final nf f28365a;

    public x9() {
        this(null, 1, null);
    }

    @Override // com.ironsource.ei
    public String a(Context context, w9 source, String key) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(source, "source");
        kotlin.jvm.internal.r.g(key, "key");
        ca a10 = this.f28365a.a(context, source);
        if (a10 != null) {
            return ca.a(a10, key, null, 2, null);
        }
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.error("Shared storage does not exist for source: " + source);
        return null;
    }

    public x9(nf sharedSignalsStorageFactory) {
        kotlin.jvm.internal.r.g(sharedSignalsStorageFactory, "sharedSignalsStorageFactory");
        this.f28365a = sharedSignalsStorageFactory;
    }

    @Override // com.ironsource.di
    public void a(Context context, w9 source, String key, String value) {
        xj.e0 e0Var;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(source, "source");
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(value, "value");
        ca a10 = this.f28365a.a(context, source);
        if (a10 != null) {
            a10.a(key, value);
            e0Var = xj.e0.f54843a;
        } else {
            e0Var = null;
        }
        if (e0Var == null) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Shared storage does not exist for source: " + source);
        }
    }

    public /* synthetic */ x9(nf nfVar, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? new aa() : nfVar);
    }
}
