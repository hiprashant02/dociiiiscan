package zk;
/* compiled from: Dispatcher.kt */
/* loaded from: classes5.dex */
public final class b extends e {

    /* renamed from: i  reason: collision with root package name */
    public static final b f56808i = new b();

    private b() {
        super(k.f56821c, k.f56822d, k.f56823e, k.f56819a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // sk.d0
    public String toString() {
        return "Dispatchers.Default";
    }
}
