package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements SuccessContinuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f19742a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f19743b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g f19744c;

    public /* synthetic */ e(f fVar, boolean z10, g gVar) {
        this.f19742a = fVar;
        this.f19743b = z10;
        this.f19744c = gVar;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Task j10;
        j10 = this.f19742a.j(this.f19743b, this.f19744c, (Void) obj);
        return j10;
    }
}
