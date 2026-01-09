package com.google.firebase.firestore.local;

import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.proto.MaybeDocument;
import com.google.firebase.firestore.proto.Target;
import com.google.firebase.firestore.proto.a;
import com.google.firebase.firestore.proto.b;
import com.google.firestore.admin.v1.Index;
import com.google.firestore.v1.DocumentTransform;
import com.google.firestore.v1.Write;
import com.google.firestore.v1.c;
import java.util.ArrayList;
import java.util.List;
/* compiled from: LocalSerializer.java */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.firebase.firestore.remote.t f18919a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LocalSerializer.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18920a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f18921b;

        static {
            int[] iArr = new int[Target.TargetTypeCase.values().length];
            f18921b = iArr;
            try {
                iArr[Target.TargetTypeCase.DOCUMENTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18921b[Target.TargetTypeCase.QUERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[MaybeDocument.DocumentTypeCase.values().length];
            f18920a = iArr2;
            try {
                iArr2[MaybeDocument.DocumentTypeCase.DOCUMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18920a[MaybeDocument.DocumentTypeCase.NO_DOCUMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18920a[MaybeDocument.DocumentTypeCase.UNKNOWN_DOCUMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public g(com.google.firebase.firestore.remote.t tVar) {
        this.f18919a = tVar;
    }

    private MutableDocument a(com.google.firestore.v1.c cVar, boolean z10) {
        MutableDocument q10 = MutableDocument.q(this.f18919a.k(cVar.i()), this.f18919a.v(cVar.j()), com.google.firebase.firestore.model.q.g(cVar.g()));
        if (z10) {
            return q10.u();
        }
        return q10;
    }

    private MutableDocument f(com.google.firebase.firestore.proto.a aVar, boolean z10) {
        MutableDocument s10 = MutableDocument.s(this.f18919a.k(aVar.f()), this.f18919a.v(aVar.g()));
        if (z10) {
            return s10.u();
        }
        return s10;
    }

    private MutableDocument h(com.google.firebase.firestore.proto.b bVar) {
        return MutableDocument.t(this.f18919a.k(bVar.f()), this.f18919a.v(bVar.g()));
    }

    private com.google.firestore.v1.c i(com.google.firebase.firestore.model.h hVar) {
        c.b m10 = com.google.firestore.v1.c.m();
        m10.c(this.f18919a.I(hVar.getKey()));
        m10.b(hVar.getData().i());
        m10.d(this.f18919a.S(hVar.i().b()));
        return m10.build();
    }

    private com.google.firebase.firestore.proto.a l(com.google.firebase.firestore.model.h hVar) {
        a.b h10 = com.google.firebase.firestore.proto.a.h();
        h10.b(this.f18919a.I(hVar.getKey()));
        h10.c(this.f18919a.S(hVar.i().b()));
        return h10.build();
    }

    private com.google.firebase.firestore.proto.b n(com.google.firebase.firestore.model.h hVar) {
        b.C0362b h10 = com.google.firebase.firestore.proto.b.h();
        h10.b(this.f18919a.I(hVar.getKey()));
        h10.c(this.f18919a.S(hVar.i().b()));
        return h10.build();
    }

    public List<FieldIndex.Segment> b(Index index) {
        FieldIndex.Segment.Kind kind;
        ArrayList arrayList = new ArrayList();
        for (Index.IndexField indexField : index.c()) {
            com.google.firebase.firestore.model.p n10 = com.google.firebase.firestore.model.p.n(indexField.c());
            if (indexField.e().equals(Index.IndexField.ValueModeCase.ARRAY_CONFIG)) {
                kind = FieldIndex.Segment.Kind.CONTAINS;
            } else if (indexField.d().equals(Index.IndexField.Order.ASCENDING)) {
                kind = FieldIndex.Segment.Kind.ASCENDING;
            } else {
                kind = FieldIndex.Segment.Kind.DESCENDING;
            }
            arrayList.add(FieldIndex.Segment.b(n10, kind));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableDocument c(MaybeDocument maybeDocument) {
        int i10 = a.f18920a[maybeDocument.h().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return h(maybeDocument.k());
                }
                throw xc.b.a("Unknown MaybeDocument %s", maybeDocument);
            }
            return f(maybeDocument.j(), maybeDocument.i());
        }
        return a(maybeDocument.g(), maybeDocument.i());
    }

    public uc.f d(Write write) {
        return this.f18919a.l(write);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public uc.g e(vc.a aVar) {
        boolean z10;
        int e10 = aVar.e();
        com.google.firebase.m t10 = this.f18919a.t(aVar.f());
        int d10 = aVar.d();
        ArrayList arrayList = new ArrayList(d10);
        for (int i10 = 0; i10 < d10; i10++) {
            arrayList.add(this.f18919a.l(aVar.c(i10)));
        }
        ArrayList arrayList2 = new ArrayList(aVar.h());
        int i11 = 0;
        while (i11 < aVar.h()) {
            Write g10 = aVar.g(i11);
            int i12 = i11 + 1;
            if (i12 < aVar.h() && aVar.g(i12).t()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                xc.b.d(aVar.g(i11).u(), "TransformMutation should be preceded by a patch or set mutation", new Object[0]);
                Write.b x10 = Write.x(g10);
                for (DocumentTransform.FieldTransform fieldTransform : aVar.g(i12).n().d()) {
                    x10.b(fieldTransform);
                }
                arrayList2.add(this.f18919a.l(x10.build()));
                i11 = i12;
            } else {
                arrayList2.add(this.f18919a.l(g10));
            }
            i11++;
        }
        return new uc.g(e10, t10, arrayList, arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h2 g(Target target) {
        com.google.firebase.firestore.core.k0 e10;
        int r10 = target.r();
        com.google.firebase.firestore.model.t v10 = this.f18919a.v(target.q());
        com.google.firebase.firestore.model.t v11 = this.f18919a.v(target.m());
        com.google.protobuf.k p10 = target.p();
        long n10 = target.n();
        int i10 = a.f18921b[target.s().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                e10 = this.f18919a.q(target.o());
            } else {
                throw xc.b.a("Unknown targetType %d", target.s());
            }
        } else {
            e10 = this.f18919a.e(target.l());
        }
        return new h2(e10, r10, n10, QueryPurpose.LISTEN, v10, v11, p10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MaybeDocument j(com.google.firebase.firestore.model.h hVar) {
        MaybeDocument.b l10 = MaybeDocument.l();
        if (hVar.g()) {
            l10.d(l(hVar));
        } else if (hVar.j()) {
            l10.b(i(hVar));
        } else if (hVar.h()) {
            l10.e(n(hVar));
        } else {
            throw xc.b.a("Cannot encode invalid document %s", hVar);
        }
        l10.c(hVar.b());
        return l10.build();
    }

    public Write k(uc.f fVar) {
        return this.f18919a.L(fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Target m(h2 h2Var) {
        QueryPurpose queryPurpose = QueryPurpose.LISTEN;
        xc.b.d(queryPurpose.equals(h2Var.b()), "Only queries with purpose %s may be stored, got %s", queryPurpose, h2Var.b());
        Target.b t10 = Target.t();
        t10.j(h2Var.g()).e(h2Var.d()).d(this.f18919a.U(h2Var.a())).i(this.f18919a.U(h2Var.e())).h(h2Var.c());
        com.google.firebase.firestore.core.k0 f10 = h2Var.f();
        if (f10.s()) {
            t10.c(this.f18919a.C(f10));
        } else {
            t10.g(this.f18919a.P(f10));
        }
        return t10.build();
    }
}
