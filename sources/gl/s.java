package gl;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Caching.kt */
/* loaded from: classes5.dex */
public final class s<T> implements b2<T> {

    /* renamed from: a  reason: collision with root package name */
    private final jk.l<pk.c<?>, cl.c<T>> f43957a;

    /* renamed from: b  reason: collision with root package name */
    private final a f43958b;

    /* compiled from: Caching.kt */
    /* loaded from: classes5.dex */
    public static final class a extends ClassValue<m<T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s<T> f43959a;

        a(s<T> sVar) {
            this.f43959a = sVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public m<T> computeValue(Class<?> type) {
            kotlin.jvm.internal.r.g(type, "type");
            return new m<>((cl.c) ((s) this.f43959a).f43957a.invoke(ik.a.c(type)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s(jk.l<? super pk.c<?>, ? extends cl.c<T>> compute) {
        kotlin.jvm.internal.r.g(compute, "compute");
        this.f43957a = compute;
        this.f43958b = c();
    }

    private final a c() {
        return new a(this);
    }

    @Override // gl.b2
    public cl.c<T> a(pk.c<Object> key) {
        kotlin.jvm.internal.r.g(key, "key");
        return ((m) this.f43958b.get(ik.a.a(key))).f43915a;
    }
}
