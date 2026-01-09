package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.core.CompositeFilter;
import com.google.firebase.firestore.core.FieldFilter;
import com.google.firebase.firestore.core.OrderBy;
import com.google.firebase.firestore.core.Query;
import com.google.firebase.firestore.core.k0;
import com.google.firebase.firestore.local.QueryPurpose;
import com.google.firebase.firestore.local.h2;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.remote.WatchChange;
import com.google.firestore.v1.DocumentTransform;
import com.google.firestore.v1.ListenResponse;
import com.google.firestore.v1.Precondition;
import com.google.firestore.v1.StructuredQuery;
import com.google.firestore.v1.Target;
import com.google.firestore.v1.TargetChange;
import com.google.firestore.v1.Write;
import com.google.firestore.v1.b;
import com.google.firestore.v1.c;
import com.google.firestore.v1.f;
import com.google.protobuf.r1;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import uc.a;
/* compiled from: RemoteSerializer.java */
/* loaded from: classes2.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.firebase.firestore.model.f f19250a;

    /* renamed from: b  reason: collision with root package name */
    private final String f19251b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RemoteSerializer.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19252a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f19253b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f19254c;

        /* renamed from: d  reason: collision with root package name */
        static final /* synthetic */ int[] f19255d;

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f19256e;

        /* renamed from: f  reason: collision with root package name */
        static final /* synthetic */ int[] f19257f;

        /* renamed from: g  reason: collision with root package name */
        static final /* synthetic */ int[] f19258g;

        /* renamed from: h  reason: collision with root package name */
        static final /* synthetic */ int[] f19259h;

        /* renamed from: i  reason: collision with root package name */
        static final /* synthetic */ int[] f19260i;

        /* renamed from: j  reason: collision with root package name */
        static final /* synthetic */ int[] f19261j;

        /* renamed from: k  reason: collision with root package name */
        static final /* synthetic */ int[] f19262k;

        /* renamed from: l  reason: collision with root package name */
        static final /* synthetic */ int[] f19263l;

        /* renamed from: m  reason: collision with root package name */
        static final /* synthetic */ int[] f19264m;

        static {
            int[] iArr = new int[ListenResponse.ResponseTypeCase.values().length];
            f19264m = iArr;
            try {
                iArr[ListenResponse.ResponseTypeCase.TARGET_CHANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19264m[ListenResponse.ResponseTypeCase.DOCUMENT_CHANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19264m[ListenResponse.ResponseTypeCase.DOCUMENT_DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19264m[ListenResponse.ResponseTypeCase.DOCUMENT_REMOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19264m[ListenResponse.ResponseTypeCase.FILTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19264m[ListenResponse.ResponseTypeCase.RESPONSETYPE_NOT_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[TargetChange.TargetChangeType.values().length];
            f19263l = iArr2;
            try {
                iArr2[TargetChange.TargetChangeType.NO_CHANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19263l[TargetChange.TargetChangeType.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19263l[TargetChange.TargetChangeType.REMOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f19263l[TargetChange.TargetChangeType.CURRENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f19263l[TargetChange.TargetChangeType.RESET.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f19263l[TargetChange.TargetChangeType.UNRECOGNIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr3 = new int[StructuredQuery.Direction.values().length];
            f19262k = iArr3;
            try {
                iArr3[StructuredQuery.Direction.ASCENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f19262k[StructuredQuery.Direction.DESCENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            int[] iArr4 = new int[StructuredQuery.FieldFilter.Operator.values().length];
            f19261j = iArr4;
            try {
                iArr4[StructuredQuery.FieldFilter.Operator.LESS_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f19261j[StructuredQuery.FieldFilter.Operator.LESS_THAN_OR_EQUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f19261j[StructuredQuery.FieldFilter.Operator.EQUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f19261j[StructuredQuery.FieldFilter.Operator.NOT_EQUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f19261j[StructuredQuery.FieldFilter.Operator.GREATER_THAN_OR_EQUAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f19261j[StructuredQuery.FieldFilter.Operator.GREATER_THAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f19261j[StructuredQuery.FieldFilter.Operator.ARRAY_CONTAINS.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f19261j[StructuredQuery.FieldFilter.Operator.IN.ordinal()] = 8;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f19261j[StructuredQuery.FieldFilter.Operator.ARRAY_CONTAINS_ANY.ordinal()] = 9;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f19261j[StructuredQuery.FieldFilter.Operator.NOT_IN.ordinal()] = 10;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr5 = new int[FieldFilter.Operator.values().length];
            f19260i = iArr5;
            try {
                iArr5[FieldFilter.Operator.LESS_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f19260i[FieldFilter.Operator.LESS_THAN_OR_EQUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f19260i[FieldFilter.Operator.EQUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f19260i[FieldFilter.Operator.NOT_EQUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f19260i[FieldFilter.Operator.GREATER_THAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f19260i[FieldFilter.Operator.GREATER_THAN_OR_EQUAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f19260i[FieldFilter.Operator.ARRAY_CONTAINS.ordinal()] = 7;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f19260i[FieldFilter.Operator.IN.ordinal()] = 8;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f19260i[FieldFilter.Operator.ARRAY_CONTAINS_ANY.ordinal()] = 9;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f19260i[FieldFilter.Operator.NOT_IN.ordinal()] = 10;
            } catch (NoSuchFieldError unused34) {
            }
            int[] iArr6 = new int[StructuredQuery.UnaryFilter.Operator.values().length];
            f19259h = iArr6;
            try {
                iArr6[StructuredQuery.UnaryFilter.Operator.IS_NAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f19259h[StructuredQuery.UnaryFilter.Operator.IS_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f19259h[StructuredQuery.UnaryFilter.Operator.IS_NOT_NAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f19259h[StructuredQuery.UnaryFilter.Operator.IS_NOT_NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused38) {
            }
            int[] iArr7 = new int[StructuredQuery.Filter.FilterTypeCase.values().length];
            f19258g = iArr7;
            try {
                iArr7[StructuredQuery.Filter.FilterTypeCase.COMPOSITE_FILTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f19258g[StructuredQuery.Filter.FilterTypeCase.FIELD_FILTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f19258g[StructuredQuery.Filter.FilterTypeCase.UNARY_FILTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused41) {
            }
            int[] iArr8 = new int[StructuredQuery.CompositeFilter.Operator.values().length];
            f19257f = iArr8;
            try {
                iArr8[StructuredQuery.CompositeFilter.Operator.AND.ordinal()] = 1;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f19257f[StructuredQuery.CompositeFilter.Operator.OR.ordinal()] = 2;
            } catch (NoSuchFieldError unused43) {
            }
            int[] iArr9 = new int[CompositeFilter.Operator.values().length];
            f19256e = iArr9;
            try {
                iArr9[CompositeFilter.Operator.AND.ordinal()] = 1;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f19256e[CompositeFilter.Operator.OR.ordinal()] = 2;
            } catch (NoSuchFieldError unused45) {
            }
            int[] iArr10 = new int[QueryPurpose.values().length];
            f19255d = iArr10;
            try {
                iArr10[QueryPurpose.LISTEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f19255d[QueryPurpose.EXISTENCE_FILTER_MISMATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f19255d[QueryPurpose.LIMBO_RESOLUTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused48) {
            }
            int[] iArr11 = new int[DocumentTransform.FieldTransform.TransformTypeCase.values().length];
            f19254c = iArr11;
            try {
                iArr11[DocumentTransform.FieldTransform.TransformTypeCase.SET_TO_SERVER_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f19254c[DocumentTransform.FieldTransform.TransformTypeCase.APPEND_MISSING_ELEMENTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f19254c[DocumentTransform.FieldTransform.TransformTypeCase.REMOVE_ALL_FROM_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f19254c[DocumentTransform.FieldTransform.TransformTypeCase.INCREMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused52) {
            }
            int[] iArr12 = new int[Precondition.ConditionTypeCase.values().length];
            f19253b = iArr12;
            try {
                iArr12[Precondition.ConditionTypeCase.UPDATE_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f19253b[Precondition.ConditionTypeCase.EXISTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f19253b[Precondition.ConditionTypeCase.CONDITIONTYPE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused55) {
            }
            int[] iArr13 = new int[Write.OperationCase.values().length];
            f19252a = iArr13;
            try {
                iArr13[Write.OperationCase.UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f19252a[Write.OperationCase.DELETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f19252a[Write.OperationCase.VERIFY.ordinal()] = 3;
            } catch (NoSuchFieldError unused58) {
            }
        }
    }

    public t(com.google.firebase.firestore.model.f fVar) {
        this.f19250a = fVar;
        this.f19251b = V(fVar).c();
    }

    private com.google.firestore.v1.f B(uc.d dVar) {
        f.b i10 = com.google.firestore.v1.f.i();
        for (com.google.firebase.firestore.model.p pVar : dVar.b()) {
            i10.b(pVar.c());
        }
        return i10.build();
    }

    private StructuredQuery.FieldFilter.Operator D(FieldFilter.Operator operator) {
        switch (a.f19260i[operator.ordinal()]) {
            case 1:
                return StructuredQuery.FieldFilter.Operator.LESS_THAN;
            case 2:
                return StructuredQuery.FieldFilter.Operator.LESS_THAN_OR_EQUAL;
            case 3:
                return StructuredQuery.FieldFilter.Operator.EQUAL;
            case 4:
                return StructuredQuery.FieldFilter.Operator.NOT_EQUAL;
            case 5:
                return StructuredQuery.FieldFilter.Operator.GREATER_THAN;
            case 6:
                return StructuredQuery.FieldFilter.Operator.GREATER_THAN_OR_EQUAL;
            case 7:
                return StructuredQuery.FieldFilter.Operator.ARRAY_CONTAINS;
            case 8:
                return StructuredQuery.FieldFilter.Operator.IN;
            case 9:
                return StructuredQuery.FieldFilter.Operator.ARRAY_CONTAINS_ANY;
            case 10:
                return StructuredQuery.FieldFilter.Operator.NOT_IN;
            default:
                throw xc.b.a("Unknown operator %d", operator);
        }
    }

    private StructuredQuery.d E(com.google.firebase.firestore.model.p pVar) {
        return StructuredQuery.d.f().b(pVar.c()).build();
    }

    private DocumentTransform.FieldTransform F(uc.e eVar) {
        uc.p b10 = eVar.b();
        if (b10 instanceof uc.n) {
            return DocumentTransform.FieldTransform.n().c(eVar.a().c()).g(DocumentTransform.FieldTransform.ServerValue.REQUEST_TIME).build();
        }
        if (b10 instanceof a.b) {
            return DocumentTransform.FieldTransform.n().c(eVar.a().c()).b(com.google.firestore.v1.a.l().b(((a.b) b10).e())).build();
        }
        if (b10 instanceof a.C0721a) {
            return DocumentTransform.FieldTransform.n().c(eVar.a().c()).e(com.google.firestore.v1.a.l().b(((a.C0721a) b10).e())).build();
        }
        if (b10 instanceof uc.j) {
            return DocumentTransform.FieldTransform.n().c(eVar.a().c()).d(((uc.j) b10).d()).build();
        }
        throw xc.b.a("Unknown transform: %s", b10);
    }

    private StructuredQuery.Filter H(List<com.google.firebase.firestore.core.o> list) {
        return G(new CompositeFilter(list, CompositeFilter.Operator.AND));
    }

    private String J(QueryPurpose queryPurpose) {
        int i10 = a.f19255d[queryPurpose.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return "limbo-document";
                }
                throw xc.b.a("Unrecognized query purpose: %s", queryPurpose);
            }
            return "existence-filter-mismatch";
        }
        return null;
    }

    private StructuredQuery.e M(OrderBy orderBy) {
        StructuredQuery.e.a g10 = StructuredQuery.e.g();
        if (orderBy.b().equals(OrderBy.Direction.ASCENDING)) {
            g10.b(StructuredQuery.Direction.ASCENDING);
        } else {
            g10.b(StructuredQuery.Direction.DESCENDING);
        }
        g10.c(E(orderBy.c()));
        return g10.build();
    }

    private Precondition N(uc.m mVar) {
        xc.b.d(!mVar.d(), "Can't serialize an empty precondition", new Object[0]);
        Precondition.b i10 = Precondition.i();
        if (mVar.c() != null) {
            return i10.c(U(mVar.c())).build();
        }
        if (mVar.b() != null) {
            return i10.b(mVar.b().booleanValue()).build();
        }
        throw xc.b.a("Unknown Precondition", new Object[0]);
    }

    private String O(com.google.firebase.firestore.model.r rVar) {
        return Q(this.f19250a, rVar);
    }

    private String Q(com.google.firebase.firestore.model.f fVar, com.google.firebase.firestore.model.r rVar) {
        return V(fVar).b("documents").a(rVar).c();
    }

    private static com.google.firebase.firestore.model.r V(com.google.firebase.firestore.model.f fVar) {
        return com.google.firebase.firestore.model.r.n(Arrays.asList("projects", fVar.e(), "databases", fVar.d()));
    }

    private static com.google.firebase.firestore.model.r W(com.google.firebase.firestore.model.r rVar) {
        boolean z10;
        if (rVar.j() > 4 && rVar.g(4).equals("documents")) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Tried to deserialize invalid key %s", rVar);
        return rVar.k(5);
    }

    private Status X(ce.a aVar) {
        return Status.h(aVar.c()).q(aVar.getMessage());
    }

    private static boolean Y(com.google.firebase.firestore.model.r rVar) {
        if (rVar.j() < 4 || !rVar.g(0).equals("projects") || !rVar.g(2).equals("databases")) {
            return false;
        }
        return true;
    }

    private uc.d d(com.google.firestore.v1.f fVar) {
        int h10 = fVar.h();
        HashSet hashSet = new HashSet(h10);
        for (int i10 = 0; i10 < h10; i10++) {
            hashSet.add(com.google.firebase.firestore.model.p.n(fVar.g(i10)));
        }
        return uc.d.a(hashSet);
    }

    private FieldFilter.Operator g(StructuredQuery.FieldFilter.Operator operator) {
        switch (a.f19261j[operator.ordinal()]) {
            case 1:
                return FieldFilter.Operator.LESS_THAN;
            case 2:
                return FieldFilter.Operator.LESS_THAN_OR_EQUAL;
            case 3:
                return FieldFilter.Operator.EQUAL;
            case 4:
                return FieldFilter.Operator.NOT_EQUAL;
            case 5:
                return FieldFilter.Operator.GREATER_THAN_OR_EQUAL;
            case 6:
                return FieldFilter.Operator.GREATER_THAN;
            case 7:
                return FieldFilter.Operator.ARRAY_CONTAINS;
            case 8:
                return FieldFilter.Operator.IN;
            case 9:
                return FieldFilter.Operator.ARRAY_CONTAINS_ANY;
            case 10:
                return FieldFilter.Operator.NOT_IN;
            default:
                throw xc.b.a("Unhandled FieldFilter.operator %d", operator);
        }
    }

    private uc.e h(DocumentTransform.FieldTransform fieldTransform) {
        boolean z10;
        int i10 = a.f19254c[fieldTransform.m().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return new uc.e(com.google.firebase.firestore.model.p.n(fieldTransform.i()), new uc.j(fieldTransform.j()));
                    }
                    throw xc.b.a("Unknown FieldTransform proto: %s", fieldTransform);
                }
                return new uc.e(com.google.firebase.firestore.model.p.n(fieldTransform.i()), new a.C0721a(fieldTransform.k().a()));
            }
            return new uc.e(com.google.firebase.firestore.model.p.n(fieldTransform.i()), new a.b(fieldTransform.h().a()));
        }
        if (fieldTransform.l() == DocumentTransform.FieldTransform.ServerValue.REQUEST_TIME) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Unknown transform setToServerValue: %s", fieldTransform.l());
        return new uc.e(com.google.firebase.firestore.model.p.n(fieldTransform.i()), uc.n.c());
    }

    private List<com.google.firebase.firestore.core.o> j(StructuredQuery.Filter filter) {
        com.google.firebase.firestore.core.o i10 = i(filter);
        if (i10 instanceof CompositeFilter) {
            CompositeFilter compositeFilter = (CompositeFilter) i10;
            if (compositeFilter.l()) {
                return compositeFilter.b();
            }
        }
        return Collections.singletonList(i10);
    }

    private OrderBy n(StructuredQuery.e eVar) {
        OrderBy.Direction direction;
        com.google.firebase.firestore.model.p n10 = com.google.firebase.firestore.model.p.n(eVar.f().e());
        int i10 = a.f19262k[eVar.e().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                direction = OrderBy.Direction.DESCENDING;
            } else {
                throw xc.b.a("Unrecognized direction %d", eVar.e());
            }
        } else {
            direction = OrderBy.Direction.ASCENDING;
        }
        return OrderBy.d(direction, n10);
    }

    private uc.m o(Precondition precondition) {
        int i10 = a.f19253b[precondition.e().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return uc.m.f53636c;
                }
                throw xc.b.a("Unknown precondition", new Object[0]);
            }
            return uc.m.a(precondition.g());
        }
        return uc.m.f(v(precondition.h()));
    }

    private com.google.firebase.firestore.model.r p(String str) {
        com.google.firebase.firestore.model.r s10 = s(str);
        if (s10.j() == 4) {
            return com.google.firebase.firestore.model.r.f19125b;
        }
        return W(s10);
    }

    private com.google.firebase.firestore.model.r s(String str) {
        com.google.firebase.firestore.model.r o10 = com.google.firebase.firestore.model.r.o(str);
        xc.b.d(Y(o10), "Tried to deserialize invalid key %s", o10);
        return o10;
    }

    private com.google.firebase.firestore.core.o u(StructuredQuery.UnaryFilter unaryFilter) {
        com.google.firebase.firestore.model.p n10 = com.google.firebase.firestore.model.p.n(unaryFilter.f().e());
        int i10 = a.f19259h[unaryFilter.g().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return FieldFilter.f(n10, FieldFilter.Operator.NOT_EQUAL, com.google.firebase.firestore.model.v.f19133b);
                    }
                    throw xc.b.a("Unrecognized UnaryFilter.operator %d", unaryFilter.g());
                }
                return FieldFilter.f(n10, FieldFilter.Operator.NOT_EQUAL, com.google.firebase.firestore.model.v.f19132a);
            }
            return FieldFilter.f(n10, FieldFilter.Operator.EQUAL, com.google.firebase.firestore.model.v.f19133b);
        }
        return FieldFilter.f(n10, FieldFilter.Operator.EQUAL, com.google.firebase.firestore.model.v.f19132a);
    }

    public com.google.firestore.v1.c A(com.google.firebase.firestore.model.k kVar, com.google.firebase.firestore.model.q qVar) {
        c.b m10 = com.google.firestore.v1.c.m();
        m10.c(I(kVar));
        m10.b(qVar.i());
        return m10.build();
    }

    public Target.c C(k0 k0Var) {
        Target.c.a i10 = Target.c.i();
        i10.b(O(k0Var.n()));
        return i10.build();
    }

    StructuredQuery.Filter G(com.google.firebase.firestore.core.o oVar) {
        if (oVar instanceof FieldFilter) {
            return T((FieldFilter) oVar);
        }
        if (oVar instanceof CompositeFilter) {
            return y((CompositeFilter) oVar);
        }
        throw xc.b.a("Unrecognized filter type %s", oVar.toString());
    }

    public String I(com.google.firebase.firestore.model.k kVar) {
        return Q(this.f19250a, kVar.k());
    }

    public Map<String, String> K(h2 h2Var) {
        String J = J(h2Var.b());
        if (J == null) {
            return null;
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put("goog-listen-tags", J);
        return hashMap;
    }

    public Write L(uc.f fVar) {
        Write.b w10 = Write.w();
        if (fVar instanceof uc.o) {
            w10.e(A(fVar.f(), ((uc.o) fVar).n()));
        } else if (fVar instanceof uc.l) {
            w10.e(A(fVar.f(), ((uc.l) fVar).p()));
            w10.g(B(fVar.d()));
        } else if (fVar instanceof uc.c) {
            w10.d(I(fVar.f()));
        } else if (fVar instanceof uc.q) {
            w10.h(I(fVar.f()));
        } else {
            throw xc.b.a("unknown mutation type %s", fVar.getClass());
        }
        for (uc.e eVar : fVar.e()) {
            w10.b(F(eVar));
        }
        if (!fVar.g().d()) {
            w10.c(N(fVar.g()));
        }
        return w10.build();
    }

    public Target.QueryTarget P(k0 k0Var) {
        boolean z10;
        boolean z11;
        Target.QueryTarget.a h10 = Target.QueryTarget.h();
        StructuredQuery.b z12 = StructuredQuery.z();
        com.google.firebase.firestore.model.r n10 = k0Var.n();
        if (k0Var.d() != null) {
            if (n10.j() % 2 == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            xc.b.d(z11, "Collection Group queries should be within a document path or root.", new Object[0]);
            h10.b(O(n10));
            StructuredQuery.c.a g10 = StructuredQuery.c.g();
            g10.c(k0Var.d());
            g10.b(true);
            z12.b(g10);
        } else {
            if (n10.j() % 2 != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            xc.b.d(z10, "Document queries with filters are not supported.", new Object[0]);
            h10.b(O(n10.l()));
            StructuredQuery.c.a g11 = StructuredQuery.c.g();
            g11.c(n10.f());
            z12.b(g11);
        }
        if (k0Var.h().size() > 0) {
            z12.h(H(k0Var.h()));
        }
        for (OrderBy orderBy : k0Var.m()) {
            z12.c(M(orderBy));
        }
        if (k0Var.r()) {
            z12.e(com.google.protobuf.z.newBuilder().setValue((int) k0Var.j()));
        }
        if (k0Var.p() != null) {
            b.C0370b i10 = com.google.firestore.v1.b.i();
            i10.b(k0Var.p().b());
            i10.c(k0Var.p().c());
            z12.g(i10);
        }
        if (k0Var.f() != null) {
            b.C0370b i11 = com.google.firestore.v1.b.i();
            i11.b(k0Var.f().b());
            i11.c(!k0Var.f().c());
            z12.d(i11);
        }
        h10.c(z12);
        return h10.build();
    }

    public Target R(h2 h2Var) {
        Target.b h10 = Target.h();
        k0 f10 = h2Var.f();
        if (f10.s()) {
            h10.b(C(f10));
        } else {
            h10.c(P(f10));
        }
        h10.g(h2Var.g());
        if (h2Var.c().isEmpty() && h2Var.e().compareTo(com.google.firebase.firestore.model.t.f19126b) > 0) {
            h10.d(S(h2Var.e().b()));
        } else {
            h10.e(h2Var.c());
        }
        return h10.build();
    }

    public r1 S(com.google.firebase.m mVar) {
        r1.b newBuilder = r1.newBuilder();
        newBuilder.setSeconds(mVar.f());
        newBuilder.setNanos(mVar.e());
        return newBuilder.build();
    }

    StructuredQuery.Filter T(FieldFilter fieldFilter) {
        StructuredQuery.UnaryFilter.Operator operator;
        StructuredQuery.UnaryFilter.Operator operator2;
        FieldFilter.Operator h10 = fieldFilter.h();
        FieldFilter.Operator operator3 = FieldFilter.Operator.EQUAL;
        if (h10 == operator3 || fieldFilter.h() == FieldFilter.Operator.NOT_EQUAL) {
            StructuredQuery.UnaryFilter.a h11 = StructuredQuery.UnaryFilter.h();
            h11.b(E(fieldFilter.g()));
            if (com.google.firebase.firestore.model.v.y(fieldFilter.i())) {
                if (fieldFilter.h() == operator3) {
                    operator2 = StructuredQuery.UnaryFilter.Operator.IS_NAN;
                } else {
                    operator2 = StructuredQuery.UnaryFilter.Operator.IS_NOT_NAN;
                }
                h11.c(operator2);
                return StructuredQuery.Filter.k().d(h11).build();
            } else if (com.google.firebase.firestore.model.v.z(fieldFilter.i())) {
                if (fieldFilter.h() == operator3) {
                    operator = StructuredQuery.UnaryFilter.Operator.IS_NULL;
                } else {
                    operator = StructuredQuery.UnaryFilter.Operator.IS_NOT_NULL;
                }
                h11.c(operator);
                return StructuredQuery.Filter.k().d(h11).build();
            }
        }
        StructuredQuery.FieldFilter.a j10 = StructuredQuery.FieldFilter.j();
        j10.b(E(fieldFilter.g()));
        j10.c(D(fieldFilter.h()));
        j10.d(fieldFilter.i());
        return StructuredQuery.Filter.k().c(j10).build();
    }

    public r1 U(com.google.firebase.firestore.model.t tVar) {
        return S(tVar.b());
    }

    public String a() {
        return this.f19251b;
    }

    CompositeFilter b(StructuredQuery.CompositeFilter compositeFilter) {
        ArrayList arrayList = new ArrayList();
        for (StructuredQuery.Filter filter : compositeFilter.h()) {
            arrayList.add(i(filter));
        }
        return new CompositeFilter(arrayList, c(compositeFilter.i()));
    }

    CompositeFilter.Operator c(StructuredQuery.CompositeFilter.Operator operator) {
        int i10 = a.f19257f[operator.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return CompositeFilter.Operator.OR;
            }
            throw xc.b.a("Only AND and OR composite filter types are supported.", new Object[0]);
        }
        return CompositeFilter.Operator.AND;
    }

    public k0 e(Target.c cVar) {
        boolean z10;
        int h10 = cVar.h();
        if (h10 == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "DocumentsTarget contained other than 1 document %d", Integer.valueOf(h10));
        return Query.b(p(cVar.g(0))).y();
    }

    FieldFilter f(StructuredQuery.FieldFilter fieldFilter) {
        return FieldFilter.f(com.google.firebase.firestore.model.p.n(fieldFilter.g().e()), g(fieldFilter.h()), fieldFilter.i());
    }

    com.google.firebase.firestore.core.o i(StructuredQuery.Filter filter) {
        int i10 = a.f19258g[filter.i().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return u(filter.j());
                }
                throw xc.b.a("Unrecognized Filter.filterType %d", filter.i());
            }
            return f(filter.h());
        }
        return b(filter.f());
    }

    public com.google.firebase.firestore.model.k k(String str) {
        com.google.firebase.firestore.model.r s10 = s(str);
        xc.b.d(s10.g(1).equals(this.f19250a.e()), "Tried to deserialize key from different project.", new Object[0]);
        xc.b.d(s10.g(3).equals(this.f19250a.d()), "Tried to deserialize key from different database.", new Object[0]);
        return com.google.firebase.firestore.model.k.f(W(s10));
    }

    public uc.f l(Write write) {
        uc.m mVar;
        if (write.s()) {
            mVar = o(write.k());
        } else {
            mVar = uc.m.f53636c;
        }
        uc.m mVar2 = mVar;
        ArrayList arrayList = new ArrayList();
        for (DocumentTransform.FieldTransform fieldTransform : write.q()) {
            arrayList.add(h(fieldTransform));
        }
        int i10 = a.f19252a[write.m().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return new uc.q(k(write.r()), mVar2);
                }
                throw xc.b.a("Unknown mutation operation: %d", write.m());
            }
            return new uc.c(k(write.l()), mVar2);
        } else if (write.v()) {
            return new uc.l(k(write.o().i()), com.google.firebase.firestore.model.q.g(write.o().g()), d(write.p()), mVar2, arrayList);
        } else {
            return new uc.o(k(write.o().i()), com.google.firebase.firestore.model.q.g(write.o().g()), mVar2, arrayList);
        }
    }

    public uc.i m(com.google.firestore.v1.l lVar, com.google.firebase.firestore.model.t tVar) {
        com.google.firebase.firestore.model.t v10 = v(lVar.e());
        if (!com.google.firebase.firestore.model.t.f19126b.equals(v10)) {
            tVar = v10;
        }
        int d10 = lVar.d();
        ArrayList arrayList = new ArrayList(d10);
        for (int i10 = 0; i10 < d10; i10++) {
            arrayList.add(lVar.c(i10));
        }
        return new uc.i(tVar, arrayList);
    }

    public k0 q(Target.QueryTarget queryTarget) {
        return r(queryTarget.f(), queryTarget.g());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.firebase.firestore.core.k0 r(java.lang.String r14, com.google.firestore.v1.StructuredQuery r15) {
        /*
            r13 = this;
            com.google.firebase.firestore.model.r r14 = r13.p(r14)
            int r0 = r15.p()
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 <= 0) goto L34
            if (r0 != r2) goto L11
            r0 = r2
            goto L12
        L11:
            r0 = r1
        L12:
            java.lang.String r4 = "StructuredQuery.from with more than one collection is not supported."
            java.lang.Object[] r5 = new java.lang.Object[r1]
            xc.b.d(r0, r4, r5)
            com.google.firestore.v1.StructuredQuery$c r0 = r15.o(r1)
            boolean r4 = r0.e()
            if (r4 == 0) goto L2a
            java.lang.String r0 = r0.f()
            r5 = r14
            r6 = r0
            goto L36
        L2a:
            java.lang.String r0 = r0.f()
            com.google.firebase.firestore.model.e r14 = r14.b(r0)
            com.google.firebase.firestore.model.r r14 = (com.google.firebase.firestore.model.r) r14
        L34:
            r5 = r14
            r6 = r3
        L36:
            boolean r14 = r15.y()
            if (r14 == 0) goto L45
            com.google.firestore.v1.StructuredQuery$Filter r14 = r15.u()
            java.util.List r14 = r13.j(r14)
            goto L49
        L45:
            java.util.List r14 = java.util.Collections.emptyList()
        L49:
            r7 = r14
            int r14 = r15.s()
            if (r14 <= 0) goto L67
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r14)
        L55:
            if (r1 >= r14) goto L65
            com.google.firestore.v1.StructuredQuery$e r4 = r15.r(r1)
            com.google.firebase.firestore.core.OrderBy r4 = r13.n(r4)
            r0.add(r4)
            int r1 = r1 + 1
            goto L55
        L65:
            r8 = r0
            goto L6c
        L67:
            java.util.List r14 = java.util.Collections.emptyList()
            r8 = r14
        L6c:
            boolean r14 = r15.w()
            if (r14 == 0) goto L7c
            com.google.protobuf.z r14 = r15.q()
            int r14 = r14.getValue()
            long r0 = (long) r14
            goto L7e
        L7c:
            r0 = -1
        L7e:
            r9 = r0
            boolean r14 = r15.x()
            if (r14 == 0) goto L9c
            com.google.firebase.firestore.core.i r14 = new com.google.firebase.firestore.core.i
            com.google.firestore.v1.b r0 = r15.t()
            java.util.List r0 = r0.a()
            com.google.firestore.v1.b r1 = r15.t()
            boolean r1 = r1.g()
            r14.<init>(r0, r1)
            r11 = r14
            goto L9d
        L9c:
            r11 = r3
        L9d:
            boolean r14 = r15.v()
            if (r14 == 0) goto Lb9
            com.google.firebase.firestore.core.i r3 = new com.google.firebase.firestore.core.i
            com.google.firestore.v1.b r14 = r15.n()
            java.util.List r14 = r14.a()
            com.google.firestore.v1.b r15 = r15.n()
            boolean r15 = r15.g()
            r15 = r15 ^ r2
            r3.<init>(r14, r15)
        Lb9:
            r12 = r3
            com.google.firebase.firestore.core.k0 r14 = new com.google.firebase.firestore.core.k0
            r4 = r14
            r4.<init>(r5, r6, r7, r8, r9, r11, r12)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.firestore.remote.t.r(java.lang.String, com.google.firestore.v1.StructuredQuery):com.google.firebase.firestore.core.k0");
    }

    public com.google.firebase.m t(r1 r1Var) {
        return new com.google.firebase.m(r1Var.getSeconds(), r1Var.getNanos());
    }

    public com.google.firebase.firestore.model.t v(r1 r1Var) {
        if (r1Var.getSeconds() == 0 && r1Var.getNanos() == 0) {
            return com.google.firebase.firestore.model.t.f19126b;
        }
        return new com.google.firebase.firestore.model.t(t(r1Var));
    }

    public com.google.firebase.firestore.model.t w(ListenResponse listenResponse) {
        if (listenResponse.h() != ListenResponse.ResponseTypeCase.TARGET_CHANGE) {
            return com.google.firebase.firestore.model.t.f19126b;
        }
        if (listenResponse.i().h() != 0) {
            return com.google.firebase.firestore.model.t.f19126b;
        }
        return v(listenResponse.i().e());
    }

    public WatchChange x(ListenResponse listenResponse) {
        WatchChange.WatchTargetChangeType watchTargetChangeType;
        WatchChange dVar;
        int i10 = a.f19264m[listenResponse.h().ordinal()];
        Status status = null;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            com.google.firestore.v1.h g10 = listenResponse.g();
                            return new WatchChange.c(g10.e(), new wc.a(g10.c()));
                        }
                        throw new IllegalArgumentException("Unknown change type set");
                    }
                    com.google.firestore.v1.g f10 = listenResponse.f();
                    dVar = new WatchChange.b(Collections.emptyList(), f10.e(), k(f10.d()), null);
                } else {
                    com.google.firestore.v1.e e10 = listenResponse.e();
                    List<Integer> f11 = e10.f();
                    MutableDocument s10 = MutableDocument.s(k(e10.d()), v(e10.e()));
                    return new WatchChange.b(Collections.emptyList(), f11, s10.getKey(), s10);
                }
            } else {
                com.google.firestore.v1.d d10 = listenResponse.d();
                List<Integer> f12 = d10.f();
                List<Integer> e11 = d10.e();
                com.google.firebase.firestore.model.k k10 = k(d10.d().i());
                com.google.firebase.firestore.model.t v10 = v(d10.d().j());
                xc.b.d(!v10.equals(com.google.firebase.firestore.model.t.f19126b), "Got a document change without an update time", new Object[0]);
                MutableDocument q10 = MutableDocument.q(k10, v10, com.google.firebase.firestore.model.q.g(d10.d().g()));
                dVar = new WatchChange.b(f12, e11, q10.getKey(), q10);
            }
        } else {
            TargetChange i11 = listenResponse.i();
            int i12 = a.f19263l[i11.g().ordinal()];
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 != 4) {
                            if (i12 == 5) {
                                watchTargetChangeType = WatchChange.WatchTargetChangeType.Reset;
                            } else {
                                throw new IllegalArgumentException("Unknown target change type");
                            }
                        } else {
                            watchTargetChangeType = WatchChange.WatchTargetChangeType.Current;
                        }
                    } else {
                        watchTargetChangeType = WatchChange.WatchTargetChangeType.Removed;
                        status = X(i11.c());
                    }
                } else {
                    watchTargetChangeType = WatchChange.WatchTargetChangeType.Added;
                }
            } else {
                watchTargetChangeType = WatchChange.WatchTargetChangeType.NoChange;
            }
            dVar = new WatchChange.d(watchTargetChangeType, i11.i(), i11.f(), status);
        }
        return dVar;
    }

    StructuredQuery.Filter y(CompositeFilter compositeFilter) {
        ArrayList arrayList = new ArrayList(compositeFilter.b().size());
        for (com.google.firebase.firestore.core.o oVar : compositeFilter.b()) {
            arrayList.add(G(oVar));
        }
        if (arrayList.size() == 1) {
            return (StructuredQuery.Filter) arrayList.get(0);
        }
        StructuredQuery.CompositeFilter.a j10 = StructuredQuery.CompositeFilter.j();
        j10.c(z(compositeFilter.h()));
        j10.b(arrayList);
        return StructuredQuery.Filter.k().b(j10).build();
    }

    StructuredQuery.CompositeFilter.Operator z(CompositeFilter.Operator operator) {
        int i10 = a.f19256e[operator.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return StructuredQuery.CompositeFilter.Operator.OR;
            }
            throw xc.b.a("Unrecognized composite filter type.", new Object[0]);
        }
        return StructuredQuery.CompositeFilter.Operator.AND;
    }
}
