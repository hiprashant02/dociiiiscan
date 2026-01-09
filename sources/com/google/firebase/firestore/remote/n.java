package com.google.firebase.firestore.remote;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f19216a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ io.grpc.f[] f19217b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ q f19218c;

    public /* synthetic */ n(o oVar, io.grpc.f[] fVarArr, q qVar) {
        this.f19216a = oVar;
        this.f19217b = fVarArr;
        this.f19218c = qVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        o.a(this.f19216a, this.f19217b, this.f19218c, task);
    }
}
