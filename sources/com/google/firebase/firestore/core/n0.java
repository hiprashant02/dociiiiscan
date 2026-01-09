package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.DocumentViewChange;
import com.google.firebase.firestore.core.LimboDocumentChange;
import com.google.firebase.firestore.core.ViewSnapshot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* compiled from: View.java */
/* loaded from: classes2.dex */
public class n0 {

    /* renamed from: a */
    private final Query f18774a;

    /* renamed from: c */
    private boolean f18776c;

    /* renamed from: d */
    private com.google.firebase.firestore.model.m f18777d;

    /* renamed from: e */
    private com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> f18778e;

    /* renamed from: b */
    private ViewSnapshot.SyncState f18775b = ViewSnapshot.SyncState.NONE;

    /* renamed from: f */
    private com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> f18779f = com.google.firebase.firestore.model.k.d();

    /* renamed from: g */
    private com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> f18780g = com.google.firebase.firestore.model.k.d();

    /* compiled from: View.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f18781a;

        static {
            int[] iArr = new int[DocumentViewChange.Type.values().length];
            f18781a = iArr;
            try {
                iArr[DocumentViewChange.Type.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18781a[DocumentViewChange.Type.MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18781a[DocumentViewChange.Type.METADATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18781a[DocumentViewChange.Type.REMOVED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: View.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a */
        final com.google.firebase.firestore.model.m f18782a;

        /* renamed from: b */
        final m f18783b;

        /* renamed from: c */
        private final boolean f18784c;

        /* renamed from: d */
        final com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> f18785d;

        /* synthetic */ b(com.google.firebase.firestore.model.m mVar, m mVar2, com.google.firebase.database.collection.d dVar, boolean z10, a aVar) {
            this(mVar, mVar2, dVar, z10);
        }

        public boolean b() {
            return this.f18784c;
        }

        private b(com.google.firebase.firestore.model.m mVar, m mVar2, com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar, boolean z10) {
            this.f18782a = mVar;
            this.f18783b = mVar2;
            this.f18785d = dVar;
            this.f18784c = z10;
        }
    }

    public n0(Query query, com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar) {
        this.f18774a = query;
        this.f18777d = com.google.firebase.firestore.model.m.c(query.c());
        this.f18778e = dVar;
    }

    private void e(wc.p pVar) {
        if (pVar != null) {
            Iterator<com.google.firebase.firestore.model.k> it2 = pVar.b().iterator();
            while (it2.hasNext()) {
                this.f18778e = this.f18778e.c(it2.next());
            }
            Iterator<com.google.firebase.firestore.model.k> it3 = pVar.c().iterator();
            while (it3.hasNext()) {
                com.google.firebase.firestore.model.k next = it3.next();
                xc.b.d(this.f18778e.contains(next), "Modified document %s not found in view.", next);
            }
            Iterator<com.google.firebase.firestore.model.k> it4 = pVar.d().iterator();
            while (it4.hasNext()) {
                this.f18778e = this.f18778e.e(it4.next());
            }
            this.f18776c = pVar.f();
        }
    }

    private static int f(DocumentViewChange documentViewChange) {
        int i10 = a.f18781a[documentViewChange.c().ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 3) {
                if (i10 == 4) {
                    return 0;
                }
                throw new IllegalArgumentException("Unknown change type: " + documentViewChange.c());
            }
        }
        return i11;
    }

    public /* synthetic */ int k(DocumentViewChange documentViewChange, DocumentViewChange documentViewChange2) {
        int k10 = xc.w.k(f(documentViewChange), f(documentViewChange2));
        documentViewChange.c().compareTo(documentViewChange2.c());
        if (k10 != 0) {
            return k10;
        }
        return this.f18774a.c().compare(documentViewChange.b(), documentViewChange2.b());
    }

    private boolean l(com.google.firebase.firestore.model.k kVar) {
        com.google.firebase.firestore.model.h d10;
        if (this.f18778e.contains(kVar) || (d10 = this.f18777d.d(kVar)) == null || d10.c()) {
            return false;
        }
        return true;
    }

    private boolean m(com.google.firebase.firestore.model.h hVar, com.google.firebase.firestore.model.h hVar2) {
        if (hVar.c() && hVar2.b() && !hVar2.c()) {
            return true;
        }
        return false;
    }

    private List<LimboDocumentChange> n() {
        if (!this.f18776c) {
            return Collections.emptyList();
        }
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar = this.f18779f;
        this.f18779f = com.google.firebase.firestore.model.k.d();
        Iterator<com.google.firebase.firestore.model.h> it2 = this.f18777d.iterator();
        while (it2.hasNext()) {
            com.google.firebase.firestore.model.h next = it2.next();
            if (l(next.getKey())) {
                this.f18779f = this.f18779f.c(next.getKey());
            }
        }
        ArrayList arrayList = new ArrayList(dVar.size() + this.f18779f.size());
        Iterator<com.google.firebase.firestore.model.k> it3 = dVar.iterator();
        while (it3.hasNext()) {
            com.google.firebase.firestore.model.k next2 = it3.next();
            if (!this.f18779f.contains(next2)) {
                arrayList.add(new LimboDocumentChange(LimboDocumentChange.Type.REMOVED, next2));
            }
        }
        Iterator<com.google.firebase.firestore.model.k> it4 = this.f18779f.iterator();
        while (it4.hasNext()) {
            com.google.firebase.firestore.model.k next3 = it4.next();
            if (!dVar.contains(next3)) {
                arrayList.add(new LimboDocumentChange(LimboDocumentChange.Type.ADDED, next3));
            }
        }
        return arrayList;
    }

    public o0 b(b bVar) {
        return c(bVar, null);
    }

    public o0 c(b bVar, wc.p pVar) {
        boolean z10;
        ViewSnapshot.SyncState syncState;
        boolean z11;
        boolean z12;
        ViewSnapshot viewSnapshot;
        xc.b.d(!bVar.f18784c, "Cannot apply changes that need a refill", new Object[0]);
        com.google.firebase.firestore.model.m mVar = this.f18777d;
        this.f18777d = bVar.f18782a;
        this.f18780g = bVar.f18785d;
        List<DocumentViewChange> b10 = bVar.f18783b.b();
        Collections.sort(b10, new m0(this));
        e(pVar);
        List<LimboDocumentChange> n10 = n();
        if (this.f18779f.size() == 0 && this.f18776c) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            syncState = ViewSnapshot.SyncState.SYNCED;
        } else {
            syncState = ViewSnapshot.SyncState.LOCAL;
        }
        if (syncState != this.f18775b) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f18775b = syncState;
        if (b10.size() == 0 && !z11) {
            viewSnapshot = null;
        } else {
            if (syncState == ViewSnapshot.SyncState.LOCAL) {
                z12 = true;
            } else {
                z12 = false;
            }
            viewSnapshot = new ViewSnapshot(this.f18774a, bVar.f18782a, mVar, b10, z12, bVar.f18785d, z11, false);
        }
        return new o0(viewSnapshot, n10);
    }

    public o0 d(OnlineState onlineState) {
        if (this.f18776c && onlineState == OnlineState.OFFLINE) {
            this.f18776c = false;
            return b(new b(this.f18777d, new m(), this.f18780g, false, null));
        }
        return new o0(null, Collections.emptyList());
    }

    public b g(com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> bVar) {
        return h(bVar, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x00f4, code lost:
        if (r18.f18774a.c().compare(r6, r4) > 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0102, code lost:
        if (r18.f18774a.c().compare(r6, r7) < 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0131, code lost:
        if (r7 == null) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.firebase.firestore.core.n0.b h(com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> r19, com.google.firebase.firestore.core.n0.b r20) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.firestore.core.n0.h(com.google.firebase.database.collection.b, com.google.firebase.firestore.core.n0$b):com.google.firebase.firestore.core.n0$b");
    }

    public ViewSnapshot.SyncState i() {
        return this.f18775b;
    }

    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> j() {
        return this.f18778e;
    }
}
