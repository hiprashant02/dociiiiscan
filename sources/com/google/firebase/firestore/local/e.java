package com.google.firebase.firestore.local;

import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firebase.firestore.util.Logger;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
/* compiled from: IndexBackfiller.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: f */
    private static final long f18884f = TimeUnit.SECONDS.toMillis(15);

    /* renamed from: g */
    private static final long f18885g = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: a */
    private final a f18886a;

    /* renamed from: b */
    private final w f18887b;

    /* renamed from: c */
    private final com.google.common.base.u<IndexManager> f18888c;

    /* renamed from: d */
    private final com.google.common.base.u<f> f18889d;

    /* renamed from: e */
    private int f18890e;

    /* compiled from: IndexBackfiller.java */
    /* loaded from: classes2.dex */
    public class a implements tc.i0 {

        /* renamed from: a */
        private AsyncQueue.b f18891a;

        /* renamed from: b */
        private final AsyncQueue f18892b;

        public a(AsyncQueue asyncQueue) {
            e.this = r1;
            this.f18892b = asyncQueue;
        }

        public /* synthetic */ void b() {
            Logger.a("IndexBackfiller", "Documents written: %s", Integer.valueOf(e.this.d()));
            c(e.f18885g);
        }

        private void c(long j10) {
            this.f18891a = this.f18892b.h(AsyncQueue.TimerId.INDEX_BACKFILL, j10, new tc.f(this));
        }

        @Override // tc.i0
        public void start() {
            c(e.f18884f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(w wVar, AsyncQueue asyncQueue, i iVar) {
        this(wVar, asyncQueue, new tc.c(iVar), new tc.d(iVar));
        Objects.requireNonNull(iVar);
    }

    private FieldIndex.a e(FieldIndex.a aVar, tc.g gVar) {
        Iterator<Map.Entry<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h>> it2 = gVar.c().iterator();
        FieldIndex.a aVar2 = aVar;
        while (it2.hasNext()) {
            FieldIndex.a e10 = FieldIndex.a.e(it2.next().getValue());
            if (e10.compareTo(aVar2) > 0) {
                aVar2 = e10;
            }
        }
        return FieldIndex.a.c(aVar2.h(), aVar2.f(), Math.max(gVar.b(), aVar.g()));
    }

    public /* synthetic */ Integer g() {
        return Integer.valueOf(i());
    }

    private int h(String str, int i10) {
        IndexManager indexManager = this.f18888c.get();
        FieldIndex.a d10 = indexManager.d(str);
        tc.g j10 = this.f18889d.get().j(str, d10, i10);
        indexManager.a(j10.c());
        FieldIndex.a e10 = e(d10, j10);
        Logger.a("IndexBackfiller", "Updating offset: %s", e10);
        indexManager.h(str, e10);
        return j10.c().size();
    }

    private int i() {
        IndexManager indexManager = this.f18888c.get();
        HashSet hashSet = new HashSet();
        int i10 = this.f18890e;
        while (i10 > 0) {
            String b10 = indexManager.b();
            if (b10 == null || hashSet.contains(b10)) {
                break;
            }
            Logger.a("IndexBackfiller", "Processing collection: %s", b10);
            i10 -= h(b10, i10);
            hashSet.add(b10);
        }
        return this.f18890e - i10;
    }

    public int d() {
        return ((Integer) this.f18887b.j("Backfill Indexes", new tc.e(this))).intValue();
    }

    public a f() {
        return this.f18886a;
    }

    public e(w wVar, AsyncQueue asyncQueue, com.google.common.base.u<IndexManager> uVar, com.google.common.base.u<f> uVar2) {
        this.f18890e = 50;
        this.f18887b = wVar;
        this.f18886a = new a(asyncQueue);
        this.f18888c = uVar;
        this.f18889d = uVar2;
    }
}
