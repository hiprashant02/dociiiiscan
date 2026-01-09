package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigFetchHandler f19763a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f19764b;

    public /* synthetic */ h(ConfigFetchHandler configFetchHandler, Map map) {
        this.f19763a = configFetchHandler;
        this.f19764b = map;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task y10;
        y10 = this.f19763a.y(this.f19764b, task);
        return y10;
    }
}
