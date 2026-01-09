package com.google.firebase.firestore;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f18647a;

    public /* synthetic */ c(f fVar) {
        this.f18647a = fVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        DocumentSnapshot j10;
        j10 = this.f18647a.j(task);
        return j10;
    }
}
