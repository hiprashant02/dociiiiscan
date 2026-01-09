package dl;

import cl.c;
import gl.a1;
import gl.b0;
import gl.b1;
import gl.c1;
import gl.d2;
import gl.e2;
import gl.f;
import gl.f2;
import gl.g0;
import gl.h;
import gl.h0;
import gl.i;
import gl.i1;
import gl.i2;
import gl.k;
import gl.k1;
import gl.l;
import gl.l2;
import gl.m2;
import gl.o2;
import gl.p2;
import gl.q;
import gl.q0;
import gl.r0;
import gl.r2;
import gl.s2;
import gl.u2;
import gl.v0;
import gl.v2;
import gl.w2;
import gl.y1;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.r;
import rk.a;
import xj.a0;
import xj.c0;
import xj.d0;
import xj.e0;
import xj.o;
import xj.t;
import xj.v;
import xj.w;
import xj.x;
import xj.y;
import xj.z;
/* compiled from: BuiltinSerializers.kt */
/* loaded from: classes5.dex */
public final class a {
    public static final c<Short> A(i0 i0Var) {
        r.g(i0Var, "<this>");
        return e2.f43862a;
    }

    public static final c<String> B(j0 j0Var) {
        r.g(j0Var, "<this>");
        return f2.f43867a;
    }

    public static final c<rk.a> C(a.C0692a c0692a) {
        r.g(c0692a, "<this>");
        return b0.f43828a;
    }

    public static final c<v> D(v.a aVar) {
        r.g(aVar, "<this>");
        return m2.f43917a;
    }

    public static final c<x> E(x.a aVar) {
        r.g(aVar, "<this>");
        return p2.f43930a;
    }

    public static final c<z> F(z.a aVar) {
        r.g(aVar, "<this>");
        return s2.f43961a;
    }

    public static final c<c0> G(c0.a aVar) {
        r.g(aVar, "<this>");
        return v2.f43974a;
    }

    public static final c<e0> H(e0 e0Var) {
        r.g(e0Var, "<this>");
        return w2.f43980b;
    }

    public static final <T, E extends T> c<E[]> a(pk.c<T> kClass, c<E> elementSerializer) {
        r.g(kClass, "kClass");
        r.g(elementSerializer, "elementSerializer");
        return new y1(kClass, elementSerializer);
    }

    public static final c<boolean[]> b() {
        return h.f43880c;
    }

    public static final c<byte[]> c() {
        return k.f43904c;
    }

    public static final c<char[]> d() {
        return q.f43932c;
    }

    public static final c<double[]> e() {
        return gl.z.f43992c;
    }

    public static final c<float[]> f() {
        return g0.f43871c;
    }

    public static final c<int[]> g() {
        return q0.f43933c;
    }

    public static final <T> c<List<T>> h(c<T> elementSerializer) {
        r.g(elementSerializer, "elementSerializer");
        return new f(elementSerializer);
    }

    public static final c<long[]> i() {
        return a1.f43827c;
    }

    public static final <K, V> c<Map.Entry<K, V>> j(c<K> keySerializer, c<V> valueSerializer) {
        r.g(keySerializer, "keySerializer");
        r.g(valueSerializer, "valueSerializer");
        return new c1(keySerializer, valueSerializer);
    }

    public static final <K, V> c<Map<K, V>> k(c<K> keySerializer, c<V> valueSerializer) {
        r.g(keySerializer, "keySerializer");
        r.g(valueSerializer, "valueSerializer");
        return new v0(keySerializer, valueSerializer);
    }

    public static final <K, V> c<o<K, V>> l(c<K> keySerializer, c<V> valueSerializer) {
        r.g(keySerializer, "keySerializer");
        r.g(valueSerializer, "valueSerializer");
        return new k1(keySerializer, valueSerializer);
    }

    public static final c<short[]> m() {
        return d2.f43854c;
    }

    public static final <A, B, C> c<t<A, B, C>> n(c<A> aSerializer, c<B> bSerializer, c<C> cSerializer) {
        r.g(aSerializer, "aSerializer");
        r.g(bSerializer, "bSerializer");
        r.g(cSerializer, "cSerializer");
        return new i2(aSerializer, bSerializer, cSerializer);
    }

    public static final c<w> o() {
        return l2.f43914c;
    }

    public static final c<y> p() {
        return o2.f43925c;
    }

    public static final c<a0> q() {
        return r2.f43956c;
    }

    public static final c<d0> r() {
        return u2.f43971c;
    }

    public static final <T> c<T> s(c<T> cVar) {
        r.g(cVar, "<this>");
        if (!cVar.getDescriptor().b()) {
            return new i1(cVar);
        }
        return cVar;
    }

    public static final c<Boolean> t(kotlin.jvm.internal.c cVar) {
        r.g(cVar, "<this>");
        return i.f43886a;
    }

    public static final c<Byte> u(d dVar) {
        r.g(dVar, "<this>");
        return l.f43911a;
    }

    public static final c<Character> v(kotlin.jvm.internal.f fVar) {
        r.g(fVar, "<this>");
        return gl.r.f43952a;
    }

    public static final c<Double> w(kotlin.jvm.internal.k kVar) {
        r.g(kVar, "<this>");
        return gl.a0.f43825a;
    }

    public static final c<Float> x(kotlin.jvm.internal.l lVar) {
        r.g(lVar, "<this>");
        return h0.f43881a;
    }

    public static final c<Integer> y(kotlin.jvm.internal.q qVar) {
        r.g(qVar, "<this>");
        return r0.f43954a;
    }

    public static final c<Long> z(kotlin.jvm.internal.t tVar) {
        r.g(tVar, "<this>");
        return b1.f43830a;
    }
}
