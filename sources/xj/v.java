package xj;

import com.inmobi.commons.core.configs.AdConfig;
/* compiled from: UByte.kt */
/* loaded from: classes5.dex */
public final class v implements Comparable<v> {

    /* renamed from: b  reason: collision with root package name */
    public static final a f54870b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final byte f54871a;

    /* compiled from: UByte.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    private /* synthetic */ v(byte b10) {
        this.f54871a = b10;
    }

    public static final /* synthetic */ v a(byte b10) {
        return new v(b10);
    }

    public static boolean c(byte b10, Object obj) {
        if (!(obj instanceof v) || b10 != ((v) obj).f()) {
            return false;
        }
        return true;
    }

    public static int d(byte b10) {
        return Byte.hashCode(b10);
    }

    public static String e(byte b10) {
        return String.valueOf(b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(v vVar) {
        return kotlin.jvm.internal.r.i(f() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, vVar.f() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    public boolean equals(Object obj) {
        return c(this.f54871a, obj);
    }

    public final /* synthetic */ byte f() {
        return this.f54871a;
    }

    public int hashCode() {
        return d(this.f54871a);
    }

    public String toString() {
        return e(this.f54871a);
    }

    public static byte b(byte b10) {
        return b10;
    }
}
