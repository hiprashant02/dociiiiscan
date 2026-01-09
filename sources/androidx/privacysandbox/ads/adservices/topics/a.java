package androidx.privacysandbox.ads.adservices.topics;

import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: GetTopicsRequest.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f5982a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f5983b;

    /* compiled from: GetTopicsRequest.kt */
    /* renamed from: androidx.privacysandbox.ads.adservices.topics.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0089a {

        /* renamed from: a  reason: collision with root package name */
        private String f5984a = "";

        /* renamed from: b  reason: collision with root package name */
        private boolean f5985b = true;

        public final a a() {
            boolean z10;
            if (this.f5984a.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return new a(this.f5984a, this.f5985b);
            }
            throw new IllegalStateException("adsSdkName must be set".toString());
        }

        public final C0089a b(String adsSdkName) {
            r.g(adsSdkName, "adsSdkName");
            this.f5984a = adsSdkName;
            return this;
        }

        public final C0089a c(boolean z10) {
            this.f5985b = z10;
            return this;
        }
    }

    public a() {
        this(null, false, 3, null);
    }

    public final String a() {
        return this.f5982a;
    }

    public final boolean b() {
        return this.f5983b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (r.b(this.f5982a, aVar.f5982a) && this.f5983b == aVar.f5983b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f5982a.hashCode() * 31) + Boolean.hashCode(this.f5983b);
    }

    public String toString() {
        return "GetTopicsRequest: adsSdkName=" + this.f5982a + ", shouldRecordObservation=" + this.f5983b;
    }

    public a(String adsSdkName, boolean z10) {
        r.g(adsSdkName, "adsSdkName");
        this.f5982a = adsSdkName;
        this.f5983b = z10;
    }

    public /* synthetic */ a(String str, boolean z10, int i10, j jVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? false : z10);
    }
}
