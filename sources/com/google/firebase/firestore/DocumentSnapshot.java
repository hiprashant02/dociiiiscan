package com.google.firebase.firestore;

import java.util.Map;
/* loaded from: classes2.dex */
public class DocumentSnapshot {

    /* renamed from: a  reason: collision with root package name */
    private final FirebaseFirestore f18627a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.firebase.firestore.model.k f18628b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.firebase.firestore.model.h f18629c;

    /* renamed from: d  reason: collision with root package name */
    private final m f18630d;

    /* loaded from: classes2.dex */
    public enum ServerTimestampBehavior {
        NONE,
        ESTIMATE,
        PREVIOUS;
        
        static final ServerTimestampBehavior DEFAULT = NONE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DocumentSnapshot(FirebaseFirestore firebaseFirestore, com.google.firebase.firestore.model.k kVar, com.google.firebase.firestore.model.h hVar, boolean z10, boolean z11) {
        this.f18627a = (FirebaseFirestore) xc.n.b(firebaseFirestore);
        this.f18628b = (com.google.firebase.firestore.model.k) xc.n.b(kVar);
        this.f18629c = hVar;
        this.f18630d = new m(z11, z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DocumentSnapshot b(FirebaseFirestore firebaseFirestore, com.google.firebase.firestore.model.h hVar, boolean z10, boolean z11) {
        return new DocumentSnapshot(firebaseFirestore, hVar.getKey(), hVar, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DocumentSnapshot c(FirebaseFirestore firebaseFirestore, com.google.firebase.firestore.model.k kVar, boolean z10) {
        return new DocumentSnapshot(firebaseFirestore, kVar, null, z10, false);
    }

    public boolean a() {
        if (this.f18629c != null) {
            return true;
        }
        return false;
    }

    public Map<String, Object> d() {
        return e(ServerTimestampBehavior.DEFAULT);
    }

    public Map<String, Object> e(ServerTimestampBehavior serverTimestampBehavior) {
        xc.n.c(serverTimestampBehavior, "Provided serverTimestampBehavior value must not be null.");
        o oVar = new o(this.f18627a, serverTimestampBehavior);
        com.google.firebase.firestore.model.h hVar = this.f18629c;
        if (hVar == null) {
            return null;
        }
        return oVar.b(hVar.getData().i());
    }

    public boolean equals(Object obj) {
        com.google.firebase.firestore.model.h hVar;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DocumentSnapshot)) {
            return false;
        }
        DocumentSnapshot documentSnapshot = (DocumentSnapshot) obj;
        if (this.f18627a.equals(documentSnapshot.f18627a) && this.f18628b.equals(documentSnapshot.f18628b) && ((hVar = this.f18629c) != null ? hVar.equals(documentSnapshot.f18629c) : documentSnapshot.f18629c == null) && this.f18630d.equals(documentSnapshot.f18630d)) {
            return true;
        }
        return false;
    }

    public m f() {
        return this.f18630d;
    }

    public int hashCode() {
        int i10;
        int hashCode = ((this.f18627a.hashCode() * 31) + this.f18628b.hashCode()) * 31;
        com.google.firebase.firestore.model.h hVar = this.f18629c;
        int i11 = 0;
        if (hVar != null) {
            i10 = hVar.getKey().hashCode();
        } else {
            i10 = 0;
        }
        int i12 = (hashCode + i10) * 31;
        com.google.firebase.firestore.model.h hVar2 = this.f18629c;
        if (hVar2 != null) {
            i11 = hVar2.getData().hashCode();
        }
        return ((i12 + i11) * 31) + this.f18630d.hashCode();
    }

    public String toString() {
        return "DocumentSnapshot{key=" + this.f18628b + ", metadata=" + this.f18630d + ", doc=" + this.f18629c + '}';
    }
}
