package r3;

import com.bumptech.glide.load.DataSource;
import r3.f;
/* compiled from: NoTransition.java */
/* loaded from: classes.dex */
public class e<R> implements f<R> {

    /* renamed from: a  reason: collision with root package name */
    static final e<?> f51325a = new e<>();

    /* renamed from: b  reason: collision with root package name */
    private static final g<?> f51326b = new a();

    /* compiled from: NoTransition.java */
    /* loaded from: classes.dex */
    public static class a<R> implements g<R> {
        @Override // r3.g
        public f<R> a(DataSource dataSource, boolean z10) {
            return e.f51325a;
        }
    }

    public static <R> f<R> b() {
        return f51325a;
    }

    public static <R> g<R> c() {
        return (g<R>) f51326b;
    }

    @Override // r3.f
    public boolean a(Object obj, f.a aVar) {
        return false;
    }
}
