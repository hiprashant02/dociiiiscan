package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigFetchHandler f19765a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f19766b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f19767c;

    public /* synthetic */ i(ConfigFetchHandler configFetchHandler, long j10, Map map) {
        this.f19765a = configFetchHandler;
        this.f19766b = j10;
        this.f19767c = map;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task u10;
        u10 = this.f19765a.u(this.f19766b, this.f19767c, task);
        return u10;
    }
}
