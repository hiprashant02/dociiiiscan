package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.core.DocumentViewChange;
import java.util.HashMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TargetState.java */
/* loaded from: classes2.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    private int f19279a = 0;

    /* renamed from: b  reason: collision with root package name */
    private final Map<com.google.firebase.firestore.model.k, DocumentViewChange.Type> f19280b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private boolean f19281c = true;

    /* renamed from: d  reason: collision with root package name */
    private com.google.protobuf.k f19282d = com.google.protobuf.k.EMPTY;

    /* renamed from: e  reason: collision with root package name */
    private boolean f19283e = false;

    /* compiled from: TargetState.java */
    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19284a;

        static {
            int[] iArr = new int[DocumentViewChange.Type.values().length];
            f19284a = iArr;
            try {
                iArr[DocumentViewChange.Type.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19284a[DocumentViewChange.Type.MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19284a[DocumentViewChange.Type.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.google.firebase.firestore.model.k kVar, DocumentViewChange.Type type) {
        this.f19281c = true;
        this.f19280b.put(kVar, type);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f19281c = false;
        this.f19280b.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return this.f19281c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.f19283e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        if (this.f19279a != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        this.f19281c = true;
        this.f19283e = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        this.f19279a++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        this.f19279a--;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(com.google.firebase.firestore.model.k kVar) {
        this.f19281c = true;
        this.f19280b.remove(kVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public wc.p j() {
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> d10 = com.google.firebase.firestore.model.k.d();
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> d11 = com.google.firebase.firestore.model.k.d();
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> d12 = com.google.firebase.firestore.model.k.d();
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar = d10;
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar2 = d11;
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar3 = d12;
        for (Map.Entry<com.google.firebase.firestore.model.k, DocumentViewChange.Type> entry : this.f19280b.entrySet()) {
            com.google.firebase.firestore.model.k key = entry.getKey();
            DocumentViewChange.Type value = entry.getValue();
            int i10 = a.f19284a[value.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        dVar3 = dVar3.c(key);
                    } else {
                        throw xc.b.a("Encountered invalid change type: %s", value);
                    }
                } else {
                    dVar2 = dVar2.c(key);
                }
            } else {
                dVar = dVar.c(key);
            }
        }
        return new wc.p(this.f19282d, this.f19283e, dVar, dVar2, dVar3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(com.google.protobuf.k kVar) {
        if (!kVar.isEmpty()) {
            this.f19281c = true;
            this.f19282d = kVar;
        }
    }
}
