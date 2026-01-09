package jd;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.remoteconfig.a f47123a;

    public /* synthetic */ h(com.google.firebase.remoteconfig.a aVar) {
        this.f47123a = aVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean r10;
        r10 = this.f47123a.r(task);
        return Boolean.valueOf(r10);
    }
}
