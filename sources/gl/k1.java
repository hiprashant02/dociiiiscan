package gl;
/* compiled from: Tuples.kt */
/* loaded from: classes5.dex */
public final class k1<K, V> extends t0<K, V, xj.o<? extends K, ? extends V>> {

    /* renamed from: c  reason: collision with root package name */
    private final el.f f43906c;

    /* compiled from: Tuples.kt */
    /* loaded from: classes5.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.l<el.a, xj.e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ cl.c<K> f43907e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ cl.c<V> f43908f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(cl.c<K> cVar, cl.c<V> cVar2) {
            super(1);
            this.f43907e = cVar;
            this.f43908f = cVar2;
        }

        public final void a(el.a buildClassSerialDescriptor) {
            kotlin.jvm.internal.r.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
            el.a.b(buildClassSerialDescriptor, "first", this.f43907e.getDescriptor(), null, false, 12, null);
            el.a.b(buildClassSerialDescriptor, "second", this.f43908f.getDescriptor(), null, false, 12, null);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ xj.e0 invoke(el.a aVar) {
            a(aVar);
            return xj.e0.f54843a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(cl.c<K> keySerializer, cl.c<V> valueSerializer) {
        super(keySerializer, valueSerializer, null);
        kotlin.jvm.internal.r.g(keySerializer, "keySerializer");
        kotlin.jvm.internal.r.g(valueSerializer, "valueSerializer");
        this.f43906c = el.i.b("kotlin.Pair", new el.f[0], new a(keySerializer, valueSerializer));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.t0
    /* renamed from: d */
    public K a(xj.o<? extends K, ? extends V> oVar) {
        kotlin.jvm.internal.r.g(oVar, "<this>");
        return oVar.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.t0
    /* renamed from: e */
    public V b(xj.o<? extends K, ? extends V> oVar) {
        kotlin.jvm.internal.r.g(oVar, "<this>");
        return oVar.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.t0
    /* renamed from: f */
    public xj.o<K, V> c(K k10, V v10) {
        return xj.u.a(k10, v10);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.f43906c;
    }
}
