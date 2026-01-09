package androidx.work;

import android.net.Uri;
import java.util.LinkedHashSet;
import java.util.Set;
import yj.r0;
import yj.z;
/* compiled from: Constraints.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: i  reason: collision with root package name */
    public static final b f7004i = new b(null);

    /* renamed from: j  reason: collision with root package name */
    public static final d f7005j = new d(null, false, false, false, 15, null);

    /* renamed from: a  reason: collision with root package name */
    private final NetworkType f7006a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f7007b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f7008c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f7009d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f7010e;

    /* renamed from: f  reason: collision with root package name */
    private final long f7011f;

    /* renamed from: g  reason: collision with root package name */
    private final long f7012g;

    /* renamed from: h  reason: collision with root package name */
    private final Set<c> f7013h;

    /* compiled from: Constraints.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f7014a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f7015b;

        /* renamed from: d  reason: collision with root package name */
        private boolean f7017d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f7018e;

        /* renamed from: c  reason: collision with root package name */
        private NetworkType f7016c = NetworkType.NOT_REQUIRED;

        /* renamed from: f  reason: collision with root package name */
        private long f7019f = -1;

        /* renamed from: g  reason: collision with root package name */
        private long f7020g = -1;

        /* renamed from: h  reason: collision with root package name */
        private Set<c> f7021h = new LinkedHashSet();

        public final d a() {
            Set m02;
            boolean z10;
            m02 = z.m0(this.f7021h);
            long j10 = this.f7019f;
            long j11 = this.f7020g;
            boolean z11 = this.f7014a;
            if (this.f7015b) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new d(this.f7016c, z11, z10, this.f7017d, this.f7018e, j10, j11, m02);
        }

        public final a b(NetworkType networkType) {
            kotlin.jvm.internal.r.g(networkType, "networkType");
            this.f7016c = networkType;
            return this;
        }
    }

    /* compiled from: Constraints.kt */
    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: Constraints.kt */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f7022a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f7023b;

        public c(Uri uri, boolean z10) {
            kotlin.jvm.internal.r.g(uri, "uri");
            this.f7022a = uri;
            this.f7023b = z10;
        }

        public final Uri a() {
            return this.f7022a;
        }

        public final boolean b() {
            return this.f7023b;
        }

        public boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!kotlin.jvm.internal.r.b(c.class, cls)) {
                return false;
            }
            kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            c cVar = (c) obj;
            if (kotlin.jvm.internal.r.b(this.f7022a, cVar.f7022a) && this.f7023b == cVar.f7023b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f7022a.hashCode() * 31) + Boolean.hashCode(this.f7023b);
        }
    }

    public /* synthetic */ d(NetworkType networkType, boolean z10, boolean z11, boolean z12, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? NetworkType.NOT_REQUIRED : networkType, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12);
    }

    public final long a() {
        return this.f7012g;
    }

    public final long b() {
        return this.f7011f;
    }

    public final Set<c> c() {
        return this.f7013h;
    }

    public final NetworkType d() {
        return this.f7006a;
    }

    public final boolean e() {
        if (!this.f7013h.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.r.b(d.class, obj.getClass())) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f7007b != dVar.f7007b || this.f7008c != dVar.f7008c || this.f7009d != dVar.f7009d || this.f7010e != dVar.f7010e || this.f7011f != dVar.f7011f || this.f7012g != dVar.f7012g || this.f7006a != dVar.f7006a) {
            return false;
        }
        return kotlin.jvm.internal.r.b(this.f7013h, dVar.f7013h);
    }

    public final boolean f() {
        return this.f7009d;
    }

    public final boolean g() {
        return this.f7007b;
    }

    public final boolean h() {
        return this.f7008c;
    }

    public int hashCode() {
        long j10 = this.f7011f;
        long j11 = this.f7012g;
        return (((((((((((((this.f7006a.hashCode() * 31) + (this.f7007b ? 1 : 0)) * 31) + (this.f7008c ? 1 : 0)) * 31) + (this.f7009d ? 1 : 0)) * 31) + (this.f7010e ? 1 : 0)) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f7013h.hashCode();
    }

    public final boolean i() {
        return this.f7010e;
    }

    public String toString() {
        return "Constraints{requiredNetworkType=" + this.f7006a + ", requiresCharging=" + this.f7007b + ", requiresDeviceIdle=" + this.f7008c + ", requiresBatteryNotLow=" + this.f7009d + ", requiresStorageNotLow=" + this.f7010e + ", contentTriggerUpdateDelayMillis=" + this.f7011f + ", contentTriggerMaxDelayMillis=" + this.f7012g + ", contentUriTriggers=" + this.f7013h + ", }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(NetworkType requiredNetworkType, boolean z10, boolean z11, boolean z12) {
        this(requiredNetworkType, z10, false, z11, z12);
        kotlin.jvm.internal.r.g(requiredNetworkType, "requiredNetworkType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(NetworkType requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13) {
        this(requiredNetworkType, z10, z11, z12, z13, -1L, 0L, null, 192, null);
        kotlin.jvm.internal.r.g(requiredNetworkType, "requiredNetworkType");
    }

    public /* synthetic */ d(NetworkType networkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set set, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? NetworkType.NOT_REQUIRED : networkType, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) == 0 ? z13 : false, (i10 & 32) != 0 ? -1L : j10, (i10 & 64) == 0 ? j11 : -1L, (i10 & 128) != 0 ? r0.d() : set);
    }

    public d(NetworkType requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set<c> contentUriTriggers) {
        kotlin.jvm.internal.r.g(requiredNetworkType, "requiredNetworkType");
        kotlin.jvm.internal.r.g(contentUriTriggers, "contentUriTriggers");
        this.f7006a = requiredNetworkType;
        this.f7007b = z10;
        this.f7008c = z11;
        this.f7009d = z12;
        this.f7010e = z13;
        this.f7011f = j10;
        this.f7012g = j11;
        this.f7013h = contentUriTriggers;
    }

    public d(d other) {
        kotlin.jvm.internal.r.g(other, "other");
        this.f7007b = other.f7007b;
        this.f7008c = other.f7008c;
        this.f7006a = other.f7006a;
        this.f7009d = other.f7009d;
        this.f7010e = other.f7010e;
        this.f7013h = other.f7013h;
        this.f7011f = other.f7011f;
        this.f7012g = other.f7012g;
    }
}
