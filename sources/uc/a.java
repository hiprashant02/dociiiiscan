package uc;

import com.google.firebase.firestore.model.v;
import com.google.firestore.v1.Value;
import com.google.firestore.v1.a;
import java.util.Collections;
import java.util.List;
/* compiled from: ArrayTransformOperation.java */
/* loaded from: classes2.dex */
public abstract class a implements p {

    /* renamed from: a  reason: collision with root package name */
    private final List<Value> f53612a;

    /* compiled from: ArrayTransformOperation.java */
    /* renamed from: uc.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0721a extends a {
        public C0721a(List<Value> list) {
            super(list);
        }

        @Override // uc.a
        protected Value c(Value value) {
            a.b d10 = a.d(value);
            for (Value value2 : e()) {
                int i10 = 0;
                while (i10 < d10.e()) {
                    if (v.q(d10.d(i10), value2)) {
                        d10.g(i10);
                    } else {
                        i10++;
                    }
                }
            }
            return Value.z().b(d10).build();
        }
    }

    /* compiled from: ArrayTransformOperation.java */
    /* loaded from: classes2.dex */
    public static class b extends a {
        public b(List<Value> list) {
            super(list);
        }

        @Override // uc.a
        protected Value c(Value value) {
            a.b d10 = a.d(value);
            for (Value value2 : e()) {
                if (!v.p(d10, value2)) {
                    d10.c(value2);
                }
            }
            return Value.z().b(d10).build();
        }
    }

    a(List<Value> list) {
        this.f53612a = Collections.unmodifiableList(list);
    }

    static a.b d(Value value) {
        if (v.t(value)) {
            return value.n().toBuilder();
        }
        return com.google.firestore.v1.a.l();
    }

    @Override // uc.p
    public Value a(Value value, com.google.firebase.m mVar) {
        return c(value);
    }

    @Override // uc.p
    public Value b(Value value, Value value2) {
        return c(value);
    }

    protected abstract Value c(Value value);

    public List<Value> e() {
        return this.f53612a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.f53612a.equals(((a) obj).f53612a);
        }
        return false;
    }

    public int hashCode() {
        return (getClass().hashCode() * 31) + this.f53612a.hashCode();
    }
}
