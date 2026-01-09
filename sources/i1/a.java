package i1;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.r;
/* compiled from: CreationExtras.kt */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<b<?>, Object> f44736a = new LinkedHashMap();

    /* compiled from: CreationExtras.kt */
    /* renamed from: i1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0567a extends a {

        /* renamed from: b  reason: collision with root package name */
        public static final C0567a f44737b = new C0567a();

        private C0567a() {
        }

        @Override // i1.a
        public <T> T a(b<T> key) {
            r.g(key, "key");
            return null;
        }
    }

    /* compiled from: CreationExtras.kt */
    /* loaded from: classes.dex */
    public interface b<T> {
    }

    public abstract <T> T a(b<T> bVar);

    public final Map<b<?>, Object> b() {
        return this.f44736a;
    }
}
