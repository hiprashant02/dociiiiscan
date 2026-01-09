package com.google.firebase.firestore;

import android.app.Activity;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.core.ViewSnapshot;
import com.google.firebase.firestore.core.d0;
import com.google.firebase.firestore.core.n;
import com.google.firebase.firestore.model.r;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
/* compiled from: DocumentReference.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a */
    private final com.google.firebase.firestore.model.k f18823a;

    /* renamed from: b */
    private final FirebaseFirestore f18824b;

    public f(com.google.firebase.firestore.model.k kVar, FirebaseFirestore firebaseFirestore) {
        this.f18823a = (com.google.firebase.firestore.model.k) xc.n.b(kVar);
        this.f18824b = firebaseFirestore;
    }

    private l d(Executor executor, n.a aVar, Activity activity, g<DocumentSnapshot> gVar) {
        com.google.firebase.firestore.core.h hVar = new com.google.firebase.firestore.core.h(executor, new e(this, gVar));
        return com.google.firebase.firestore.core.d.c(activity, new d0(this.f18824b.c(), this.f18824b.c().t(e(), aVar, hVar), hVar));
    }

    private com.google.firebase.firestore.core.Query e() {
        return com.google.firebase.firestore.core.Query.b(this.f18823a.k());
    }

    public static f f(r rVar, FirebaseFirestore firebaseFirestore) {
        if (rVar.j() % 2 == 0) {
            return new f(com.google.firebase.firestore.model.k.f(rVar), firebaseFirestore);
        }
        throw new IllegalArgumentException("Invalid document reference. Document references must have an even number of segments, but " + rVar.c() + " has " + rVar.j());
    }

    private Task<DocumentSnapshot> h(Source source) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        n.a aVar = new n.a();
        aVar.f18768a = true;
        aVar.f18769b = true;
        aVar.f18770c = true;
        taskCompletionSource2.setResult(d(xc.i.f54717b, aVar, null, new d(taskCompletionSource, taskCompletionSource2, source)));
        return taskCompletionSource.getTask();
    }

    public /* synthetic */ void i(g gVar, ViewSnapshot viewSnapshot, FirebaseFirestoreException firebaseFirestoreException) {
        boolean z10;
        DocumentSnapshot c10;
        if (firebaseFirestoreException != null) {
            gVar.a(null, firebaseFirestoreException);
            return;
        }
        boolean z11 = true;
        if (viewSnapshot != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Got event without value or error set", new Object[0]);
        if (viewSnapshot.e().size() > 1) {
            z11 = false;
        }
        xc.b.d(z11, "Too many documents returned on a document query", new Object[0]);
        com.google.firebase.firestore.model.h d10 = viewSnapshot.e().d(this.f18823a);
        if (d10 != null) {
            c10 = DocumentSnapshot.b(this.f18824b, d10, viewSnapshot.j(), viewSnapshot.f().contains(d10.getKey()));
        } else {
            c10 = DocumentSnapshot.c(this.f18824b, this.f18823a, viewSnapshot.j());
        }
        gVar.a(c10, null);
    }

    public /* synthetic */ DocumentSnapshot j(Task task) {
        boolean z10;
        com.google.firebase.firestore.model.h hVar = (com.google.firebase.firestore.model.h) task.getResult();
        if (hVar != null && hVar.c()) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new DocumentSnapshot(this.f18824b, this.f18823a, hVar, true, z10);
    }

    public static /* synthetic */ void k(TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, Source source, DocumentSnapshot documentSnapshot, FirebaseFirestoreException firebaseFirestoreException) {
        if (firebaseFirestoreException != null) {
            taskCompletionSource.setException(firebaseFirestoreException);
            return;
        }
        try {
            ((l) Tasks.await(taskCompletionSource2.getTask())).remove();
            if (!documentSnapshot.a() && documentSnapshot.f().a()) {
                taskCompletionSource.setException(new FirebaseFirestoreException("Failed to get document because the client is offline.", FirebaseFirestoreException.Code.UNAVAILABLE));
            } else if (documentSnapshot.a() && documentSnapshot.f().a() && source == Source.SERVER) {
                taskCompletionSource.setException(new FirebaseFirestoreException("Failed to get document from server. (However, this document does exist in the local cache. Run again without setting source to SERVER to retrieve the cached document.)", FirebaseFirestoreException.Code.UNAVAILABLE));
            } else {
                taskCompletionSource.setResult(documentSnapshot);
            }
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            throw xc.b.b(e10, "Failed to register a listener for a single document", new Object[0]);
        } catch (ExecutionException e11) {
            throw xc.b.b(e11, "Failed to register a listener for a single document", new Object[0]);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f18823a.equals(fVar.f18823a) && this.f18824b.equals(fVar.f18824b)) {
            return true;
        }
        return false;
    }

    public Task<DocumentSnapshot> g(Source source) {
        if (source == Source.CACHE) {
            return this.f18824b.c().i(this.f18823a).continueWith(xc.i.f54717b, new c(this));
        }
        return h(source);
    }

    public int hashCode() {
        return (this.f18823a.hashCode() * 31) + this.f18824b.hashCode();
    }
}
