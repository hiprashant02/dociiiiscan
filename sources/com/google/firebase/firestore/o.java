package com.google.firebase.firestore;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.model.s;
import com.google.firebase.firestore.model.v;
import com.google.firebase.firestore.util.Logger;
import com.google.firestore.v1.Value;
import com.google.protobuf.r1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: UserDataWriter.java */
/* loaded from: classes2.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private final FirebaseFirestore f19139a;

    /* renamed from: b  reason: collision with root package name */
    private final DocumentSnapshot.ServerTimestampBehavior f19140b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserDataWriter.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19141a;

        static {
            int[] iArr = new int[DocumentSnapshot.ServerTimestampBehavior.values().length];
            f19141a = iArr;
            try {
                iArr[DocumentSnapshot.ServerTimestampBehavior.PREVIOUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19141a[DocumentSnapshot.ServerTimestampBehavior.ESTIMATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public o(FirebaseFirestore firebaseFirestore, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        this.f19139a = firebaseFirestore;
        this.f19140b = serverTimestampBehavior;
    }

    private List<Object> a(com.google.firestore.v1.a aVar) {
        ArrayList arrayList = new ArrayList(aVar.k());
        for (Value value : aVar.a()) {
            arrayList.add(f(value));
        }
        return arrayList;
    }

    private Object c(Value value) {
        com.google.firebase.firestore.model.f c10 = com.google.firebase.firestore.model.f.c(value.v());
        com.google.firebase.firestore.model.k e10 = com.google.firebase.firestore.model.k.e(value.v());
        com.google.firebase.firestore.model.f d10 = this.f19139a.d();
        if (!c10.equals(d10)) {
            Logger.d("DocumentSnapshot", "Document %s contains a document reference within a different database (%s/%s) which is not supported. It will be treated as a reference in the current database (%s/%s) instead.", e10.k(), c10.e(), c10.d(), d10.e(), d10.d());
        }
        return new f(e10, this.f19139a);
    }

    private Object d(Value value) {
        int i10 = a.f19141a[this.f19140b.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            return e(s.a(value));
        }
        Value b10 = s.b(value);
        if (b10 == null) {
            return null;
        }
        return f(b10);
    }

    private Object e(r1 r1Var) {
        return new com.google.firebase.m(r1Var.getSeconds(), r1Var.getNanos());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, Object> b(Map<String, Value> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, Value> entry : map.entrySet()) {
            hashMap.put(entry.getKey(), f(entry.getValue()));
        }
        return hashMap;
    }

    public Object f(Value value) {
        switch (v.G(value)) {
            case 0:
                return null;
            case 1:
                return Boolean.valueOf(value.o());
            case 2:
                if (value.y().equals(Value.ValueTypeCase.INTEGER_VALUE)) {
                    return Long.valueOf(value.t());
                }
                return Double.valueOf(value.r());
            case 3:
                return e(value.x());
            case 4:
                return d(value);
            case 5:
                return value.w();
            case 6:
                return com.google.firebase.firestore.a.b(value.p());
            case 7:
                return c(value);
            case 8:
                return new k(value.s().f(), value.s().g());
            case 9:
                return a(value.n());
            case 10:
                return b(value.u().f());
            default:
                throw xc.b.a("Unknown value type: " + value.y(), new Object[0]);
        }
    }
}
