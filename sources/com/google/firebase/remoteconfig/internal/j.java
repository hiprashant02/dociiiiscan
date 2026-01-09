package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Date;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigFetchHandler f19768a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Task f19769b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Task f19770c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Date f19771d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Map f19772e;

    public /* synthetic */ j(ConfigFetchHandler configFetchHandler, Task task, Task task2, Date date, Map map) {
        this.f19768a = configFetchHandler;
        this.f19769b = task;
        this.f19770c = task2;
        this.f19771d = date;
        this.f19772e = map;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task w10;
        w10 = this.f19768a.w(this.f19769b, this.f19770c, this.f19771d, this.f19772e, task);
        return w10;
    }
}
