package com.google.firebase.firestore.core;

import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.core.DocumentViewChange;
import com.google.firebase.firestore.core.n;
import java.util.ArrayList;
/* compiled from: QueryListener.java */
/* loaded from: classes2.dex */
public class g0 {

    /* renamed from: a  reason: collision with root package name */
    private final Query f18700a;

    /* renamed from: b  reason: collision with root package name */
    private final n.a f18701b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.firebase.firestore.g<ViewSnapshot> f18702c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f18703d = false;

    /* renamed from: e  reason: collision with root package name */
    private OnlineState f18704e = OnlineState.UNKNOWN;

    /* renamed from: f  reason: collision with root package name */
    private ViewSnapshot f18705f;

    public g0(Query query, n.a aVar, com.google.firebase.firestore.g<ViewSnapshot> gVar) {
        this.f18700a = query;
        this.f18702c = gVar;
        this.f18701b = aVar;
    }

    private void e(ViewSnapshot viewSnapshot) {
        xc.b.d(!this.f18703d, "Trying to raise initial event for second time", new Object[0]);
        ViewSnapshot c10 = ViewSnapshot.c(viewSnapshot.h(), viewSnapshot.e(), viewSnapshot.f(), viewSnapshot.j(), viewSnapshot.b());
        this.f18703d = true;
        this.f18702c.a(c10, null);
    }

    private boolean f(ViewSnapshot viewSnapshot) {
        boolean z10 = true;
        if (!viewSnapshot.d().isEmpty()) {
            return true;
        }
        ViewSnapshot viewSnapshot2 = this.f18705f;
        if (viewSnapshot2 == null || viewSnapshot2.i() == viewSnapshot.i()) {
            z10 = false;
        }
        if (!viewSnapshot.a() && !z10) {
            return false;
        }
        return this.f18701b.f18769b;
    }

    private boolean g(ViewSnapshot viewSnapshot, OnlineState onlineState) {
        xc.b.d(!this.f18703d, "Determining whether to raise first event but already had first event.", new Object[0]);
        if (!viewSnapshot.j()) {
            return true;
        }
        OnlineState onlineState2 = OnlineState.OFFLINE;
        boolean z10 = !onlineState.equals(onlineState2);
        if (this.f18701b.f18770c && z10) {
            xc.b.d(viewSnapshot.j(), "Waiting for sync, but snapshot is not from cache", new Object[0]);
            return false;
        } else if (!viewSnapshot.e().isEmpty() || onlineState.equals(onlineState2)) {
            return true;
        } else {
            return false;
        }
    }

    public Query a() {
        return this.f18700a;
    }

    public void b(FirebaseFirestoreException firebaseFirestoreException) {
        this.f18702c.a(null, firebaseFirestoreException);
    }

    public boolean c(OnlineState onlineState) {
        this.f18704e = onlineState;
        ViewSnapshot viewSnapshot = this.f18705f;
        if (viewSnapshot != null && !this.f18703d && g(viewSnapshot, onlineState)) {
            e(this.f18705f);
            return true;
        }
        return false;
    }

    public boolean d(ViewSnapshot viewSnapshot) {
        boolean z10;
        boolean z11 = false;
        if (viewSnapshot.d().isEmpty() && !viewSnapshot.a()) {
            z10 = false;
        } else {
            z10 = true;
        }
        xc.b.d(z10, "We got a new snapshot with no changes?", new Object[0]);
        if (!this.f18701b.f18768a) {
            ArrayList arrayList = new ArrayList();
            for (DocumentViewChange documentViewChange : viewSnapshot.d()) {
                if (documentViewChange.c() != DocumentViewChange.Type.METADATA) {
                    arrayList.add(documentViewChange);
                }
            }
            viewSnapshot = new ViewSnapshot(viewSnapshot.h(), viewSnapshot.e(), viewSnapshot.g(), arrayList, viewSnapshot.j(), viewSnapshot.f(), viewSnapshot.a(), true);
        }
        if (!this.f18703d) {
            if (g(viewSnapshot, this.f18704e)) {
                e(viewSnapshot);
                z11 = true;
            }
        } else if (f(viewSnapshot)) {
            this.f18702c.a(viewSnapshot, null);
            z11 = true;
        }
        this.f18705f = viewSnapshot;
        return z11;
    }
}
