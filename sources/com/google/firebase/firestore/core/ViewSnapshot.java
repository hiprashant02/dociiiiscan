package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.DocumentViewChange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes2.dex */
public class ViewSnapshot {

    /* renamed from: a  reason: collision with root package name */
    private final Query f18674a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.firebase.firestore.model.m f18675b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.firebase.firestore.model.m f18676c;

    /* renamed from: d  reason: collision with root package name */
    private final List<DocumentViewChange> f18677d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f18678e;

    /* renamed from: f  reason: collision with root package name */
    private final com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> f18679f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f18680g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f18681h;

    /* loaded from: classes2.dex */
    public enum SyncState {
        NONE,
        LOCAL,
        SYNCED
    }

    public ViewSnapshot(Query query, com.google.firebase.firestore.model.m mVar, com.google.firebase.firestore.model.m mVar2, List<DocumentViewChange> list, boolean z10, com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar, boolean z11, boolean z12) {
        this.f18674a = query;
        this.f18675b = mVar;
        this.f18676c = mVar2;
        this.f18677d = list;
        this.f18678e = z10;
        this.f18679f = dVar;
        this.f18680g = z11;
        this.f18681h = z12;
    }

    public static ViewSnapshot c(Query query, com.google.firebase.firestore.model.m mVar, com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        Iterator<com.google.firebase.firestore.model.h> it2 = mVar.iterator();
        while (it2.hasNext()) {
            arrayList.add(DocumentViewChange.a(DocumentViewChange.Type.ADDED, it2.next()));
        }
        return new ViewSnapshot(query, mVar, com.google.firebase.firestore.model.m.c(query.c()), arrayList, z10, dVar, true, z11);
    }

    public boolean a() {
        return this.f18680g;
    }

    public boolean b() {
        return this.f18681h;
    }

    public List<DocumentViewChange> d() {
        return this.f18677d;
    }

    public com.google.firebase.firestore.model.m e() {
        return this.f18675b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewSnapshot)) {
            return false;
        }
        ViewSnapshot viewSnapshot = (ViewSnapshot) obj;
        if (this.f18678e != viewSnapshot.f18678e || this.f18680g != viewSnapshot.f18680g || this.f18681h != viewSnapshot.f18681h || !this.f18674a.equals(viewSnapshot.f18674a) || !this.f18679f.equals(viewSnapshot.f18679f) || !this.f18675b.equals(viewSnapshot.f18675b) || !this.f18676c.equals(viewSnapshot.f18676c)) {
            return false;
        }
        return this.f18677d.equals(viewSnapshot.f18677d);
    }

    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> f() {
        return this.f18679f;
    }

    public com.google.firebase.firestore.model.m g() {
        return this.f18676c;
    }

    public Query h() {
        return this.f18674a;
    }

    public int hashCode() {
        return (((((((((((((this.f18674a.hashCode() * 31) + this.f18675b.hashCode()) * 31) + this.f18676c.hashCode()) * 31) + this.f18677d.hashCode()) * 31) + this.f18679f.hashCode()) * 31) + (this.f18678e ? 1 : 0)) * 31) + (this.f18680g ? 1 : 0)) * 31) + (this.f18681h ? 1 : 0);
    }

    public boolean i() {
        return !this.f18679f.isEmpty();
    }

    public boolean j() {
        return this.f18678e;
    }

    public String toString() {
        return "ViewSnapshot(" + this.f18674a + ", " + this.f18675b + ", " + this.f18676c + ", " + this.f18677d + ", isFromCache=" + this.f18678e + ", mutatedKeys=" + this.f18679f.size() + ", didSyncStateChange=" + this.f18680g + ", excludesMetadataChanges=" + this.f18681h + ")";
    }
}
