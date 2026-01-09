package com.google.firebase.firestore.remote;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApiNotAvailableException;
import com.google.firebase.firestore.util.Logger;
import com.google.firebase.internal.api.FirebaseNoSignedInUserException;
import io.grpc.Status;
import io.grpc.b;
import io.grpc.p0;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FirestoreCallCredentials.java */
/* loaded from: classes2.dex */
public final class m extends io.grpc.b {

    /* renamed from: c */
    private static final p0.g<String> f19212c;

    /* renamed from: d */
    private static final p0.g<String> f19213d;

    /* renamed from: a */
    private final qc.a<qc.j> f19214a;

    /* renamed from: b */
    private final qc.a<String> f19215b;

    static {
        p0.d<String> dVar = p0.f46499e;
        f19212c = p0.g.e("Authorization", dVar);
        f19213d = p0.g.e("x-firebase-appcheck", dVar);
    }

    public m(qc.a<qc.j> aVar, qc.a<String> aVar2) {
        this.f19214a = aVar;
        this.f19215b = aVar2;
    }

    public static /* synthetic */ void c(Task task, b.a aVar, Task task2, Task task3) {
        p0 p0Var = new p0();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            Logger.a("FirestoreCallCredentials", "Successfully fetched auth token.", new Object[0]);
            if (str != null) {
                p0.g<String> gVar = f19212c;
                p0Var.p(gVar, "Bearer " + str);
            }
        } else {
            Exception exception = task.getException();
            if (exception instanceof FirebaseApiNotAvailableException) {
                Logger.a("FirestoreCallCredentials", "Firebase Auth API not available, not using authentication.", new Object[0]);
            } else if (exception instanceof FirebaseNoSignedInUserException) {
                Logger.a("FirestoreCallCredentials", "No user signed in, not using authentication.", new Object[0]);
            } else {
                Logger.d("FirestoreCallCredentials", "Failed to get auth token: %s.", exception);
                aVar.b(Status.f45247n.p(exception));
                return;
            }
        }
        if (task2.isSuccessful()) {
            String str2 = (String) task2.getResult();
            if (str2 != null && !str2.isEmpty()) {
                Logger.a("FirestoreCallCredentials", "Successfully fetched AppCheck token.", new Object[0]);
                p0Var.p(f19213d, str2);
            }
        } else {
            Exception exception2 = task2.getException();
            if (exception2 instanceof FirebaseApiNotAvailableException) {
                Logger.a("FirestoreCallCredentials", "Firebase AppCheck API not available.", new Object[0]);
            } else {
                Logger.d("FirestoreCallCredentials", "Failed to get AppCheck token: %s.", exception2);
                aVar.b(Status.f45247n.p(exception2));
                return;
            }
        }
        aVar.a(p0Var);
    }

    @Override // io.grpc.b
    public void a(b.AbstractC0582b abstractC0582b, Executor executor, b.a aVar) {
        Task<String> a10 = this.f19214a.a();
        Task<String> a11 = this.f19215b.a();
        Tasks.whenAll(a10, a11).addOnCompleteListener(xc.i.f54717b, new l(a10, aVar, a11));
    }
}
