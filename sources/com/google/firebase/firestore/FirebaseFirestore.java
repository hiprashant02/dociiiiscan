package com.google.firebase.firestore;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.firestore.core.x;
import com.google.firebase.firestore.h;
import com.google.firebase.firestore.model.r;
import com.google.firebase.firestore.util.AsyncQueue;
/* loaded from: classes2.dex */
public class FirebaseFirestore {

    /* renamed from: a  reason: collision with root package name */
    private final Context f18631a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.firebase.firestore.model.f f18632b;

    /* renamed from: c  reason: collision with root package name */
    private final String f18633c;

    /* renamed from: d  reason: collision with root package name */
    private final qc.a<qc.j> f18634d;

    /* renamed from: e  reason: collision with root package name */
    private final qc.a<String> f18635e;

    /* renamed from: f  reason: collision with root package name */
    private final AsyncQueue f18636f;

    /* renamed from: g  reason: collision with root package name */
    private final com.google.firebase.e f18637g;

    /* renamed from: h  reason: collision with root package name */
    private final n f18638h;

    /* renamed from: i  reason: collision with root package name */
    private final a f18639i;

    /* renamed from: j  reason: collision with root package name */
    private h f18640j = new h.b().e();

    /* renamed from: k  reason: collision with root package name */
    private volatile x f18641k;

    /* renamed from: l  reason: collision with root package name */
    private final wc.k f18642l;

    /* loaded from: classes2.dex */
    public interface a {
    }

    FirebaseFirestore(Context context, com.google.firebase.firestore.model.f fVar, String str, qc.a<qc.j> aVar, qc.a<String> aVar2, AsyncQueue asyncQueue, com.google.firebase.e eVar, a aVar3, wc.k kVar) {
        this.f18631a = (Context) xc.n.b(context);
        this.f18632b = (com.google.firebase.firestore.model.f) xc.n.b((com.google.firebase.firestore.model.f) xc.n.b(fVar));
        this.f18638h = new n(fVar);
        this.f18633c = (String) xc.n.b(str);
        this.f18634d = (qc.a) xc.n.b(aVar);
        this.f18635e = (qc.a) xc.n.b(aVar2);
        this.f18636f = (AsyncQueue) xc.n.b(asyncQueue);
        this.f18637g = eVar;
        this.f18639i = aVar3;
        this.f18642l = kVar;
    }

    private void b() {
        if (this.f18641k != null) {
            return;
        }
        synchronized (this.f18632b) {
            if (this.f18641k != null) {
                return;
            }
            this.f18641k = new x(this.f18631a, new com.google.firebase.firestore.core.l(this.f18632b, this.f18633c, this.f18640j.b(), this.f18640j.d()), this.f18640j, this.f18634d, this.f18635e, this.f18636f, this.f18642l);
        }
    }

    public static FirebaseFirestore e() {
        com.google.firebase.e l10 = com.google.firebase.e.l();
        if (l10 != null) {
            return f(l10, "(default)");
        }
        throw new IllegalStateException("You must call FirebaseApp.initializeApp first.");
    }

    private static FirebaseFirestore f(com.google.firebase.e eVar, String str) {
        xc.n.c(eVar, "Provided FirebaseApp must not be null.");
        i iVar = (i) eVar.j(i.class);
        xc.n.c(iVar, "Firestore component is not present.");
        return iVar.a(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static FirebaseFirestore g(Context context, com.google.firebase.e eVar, ad.a<gc.b> aVar, ad.a<ec.b> aVar2, String str, a aVar3, wc.k kVar) {
        String e10 = eVar.n().e();
        if (e10 != null) {
            com.google.firebase.firestore.model.f b10 = com.google.firebase.firestore.model.f.b(e10, str);
            AsyncQueue asyncQueue = new AsyncQueue();
            return new FirebaseFirestore(context, b10, eVar.m(), new qc.i(aVar), new qc.e(aVar2), asyncQueue, eVar, aVar3, kVar);
        }
        throw new IllegalArgumentException("FirebaseOptions.getProjectId() cannot be null");
    }

    @Keep
    static void setClientLanguage(String str) {
        com.google.firebase.firestore.remote.o.h(str);
    }

    public b a(String str) {
        xc.n.c(str, "Provided collection path must not be null.");
        b();
        return new b(r.o(str), this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x c() {
        return this.f18641k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.firebase.firestore.model.f d() {
        return this.f18632b;
    }
}
