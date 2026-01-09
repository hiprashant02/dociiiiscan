package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.j0;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: EventManager.java */
/* loaded from: classes2.dex */
public final class n implements j0.c {

    /* renamed from: a  reason: collision with root package name */
    private final j0 f18764a;

    /* renamed from: c  reason: collision with root package name */
    private final Set<com.google.firebase.firestore.g<Void>> f18766c = new HashSet();

    /* renamed from: d  reason: collision with root package name */
    private OnlineState f18767d = OnlineState.UNKNOWN;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Query, b> f18765b = new HashMap();

    /* compiled from: EventManager.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f18768a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f18769b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f18770c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EventManager.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final List<g0> f18771a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private ViewSnapshot f18772b;

        /* renamed from: c  reason: collision with root package name */
        private int f18773c;

        b() {
        }
    }

    public n(j0 j0Var) {
        this.f18764a = j0Var;
        j0Var.t(this);
    }

    private void e() {
        for (com.google.firebase.firestore.g<Void> gVar : this.f18766c) {
            gVar.a(null, null);
        }
    }

    @Override // com.google.firebase.firestore.core.j0.c
    public void a(OnlineState onlineState) {
        this.f18767d = onlineState;
        boolean z10 = false;
        for (b bVar : this.f18765b.values()) {
            for (g0 g0Var : bVar.f18771a) {
                if (g0Var.c(onlineState)) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            e();
        }
    }

    @Override // com.google.firebase.firestore.core.j0.c
    public void b(Query query, Status status) {
        b bVar = this.f18765b.get(query);
        if (bVar != null) {
            for (g0 g0Var : bVar.f18771a) {
                g0Var.b(xc.w.r(status));
            }
        }
        this.f18765b.remove(query);
    }

    @Override // com.google.firebase.firestore.core.j0.c
    public void c(List<ViewSnapshot> list) {
        boolean z10 = false;
        for (ViewSnapshot viewSnapshot : list) {
            b bVar = this.f18765b.get(viewSnapshot.h());
            if (bVar != null) {
                for (g0 g0Var : bVar.f18771a) {
                    if (g0Var.d(viewSnapshot)) {
                        z10 = true;
                    }
                }
                bVar.f18772b = viewSnapshot;
            }
        }
        if (z10) {
            e();
        }
    }

    public int d(g0 g0Var) {
        boolean z10;
        Query a10 = g0Var.a();
        b bVar = this.f18765b.get(a10);
        if (bVar == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            bVar = new b();
            this.f18765b.put(a10, bVar);
        }
        bVar.f18771a.add(g0Var);
        xc.b.d(true ^ g0Var.c(this.f18767d), "onOnlineStateChanged() shouldn't raise an event for brand-new listeners.", new Object[0]);
        if (bVar.f18772b != null && g0Var.d(bVar.f18772b)) {
            e();
        }
        if (z10) {
            bVar.f18773c = this.f18764a.m(a10);
        }
        return bVar.f18773c;
    }

    public void f(g0 g0Var) {
        boolean z10;
        Query a10 = g0Var.a();
        b bVar = this.f18765b.get(a10);
        if (bVar != null) {
            bVar.f18771a.remove(g0Var);
            z10 = bVar.f18771a.isEmpty();
        } else {
            z10 = false;
        }
        if (z10) {
            this.f18765b.remove(a10);
            this.f18764a.u(a10);
        }
    }
}
