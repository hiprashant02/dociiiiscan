package uc;

import com.google.firebase.firestore.model.v;
import com.google.firestore.v1.Value;
/* compiled from: NumericIncrementTransformOperation.java */
/* loaded from: classes2.dex */
public class j implements p {

    /* renamed from: a  reason: collision with root package name */
    private Value f53633a;

    public j(Value value) {
        xc.b.d(v.A(value), "NumericIncrementTransformOperation expects a NumberValue operand", new Object[0]);
        this.f53633a = value;
    }

    private double e() {
        if (v.u(this.f53633a)) {
            return this.f53633a.r();
        }
        if (v.v(this.f53633a)) {
            return this.f53633a.t();
        }
        throw xc.b.a("Expected 'operand' to be of Number type, but was " + this.f53633a.getClass().getCanonicalName(), new Object[0]);
    }

    private long f() {
        if (v.u(this.f53633a)) {
            return (long) this.f53633a.r();
        }
        if (v.v(this.f53633a)) {
            return this.f53633a.t();
        }
        throw xc.b.a("Expected 'operand' to be of Number type, but was " + this.f53633a.getClass().getCanonicalName(), new Object[0]);
    }

    private long g(long j10, long j11) {
        long j12 = j10 + j11;
        if (((j10 ^ j12) & (j11 ^ j12)) >= 0) {
            return j12;
        }
        if (j12 >= 0) {
            return Long.MIN_VALUE;
        }
        return Long.MAX_VALUE;
    }

    @Override // uc.p
    public Value a(Value value, com.google.firebase.m mVar) {
        Value c10 = c(value);
        if (v.v(c10) && v.v(this.f53633a)) {
            return Value.z().i(g(c10.t(), f())).build();
        }
        if (v.v(c10)) {
            return Value.z().g(c10.t() + e()).build();
        }
        xc.b.d(v.u(c10), "Expected NumberValue to be of type DoubleValue, but was ", value.getClass().getCanonicalName());
        return Value.z().g(c10.r() + e()).build();
    }

    public Value c(Value value) {
        if (!v.A(value)) {
            return Value.z().i(0L).build();
        }
        return value;
    }

    public Value d() {
        return this.f53633a;
    }

    @Override // uc.p
    public Value b(Value value, Value value2) {
        return value2;
    }
}
