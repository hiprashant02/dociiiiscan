package jd;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.remoteconfig.a f47120a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Task f47121b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Task f47122c;

    public /* synthetic */ g(com.google.firebase.remoteconfig.a aVar, Task task, Task task2) {
        this.f47120a = aVar;
        this.f47121b = task;
        this.f47122c = task2;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task n10;
        n10 = this.f47120a.n(this.f47121b, this.f47122c, task);
        return n10;
    }
}
