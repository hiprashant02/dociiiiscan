package i2;
/* compiled from: Preference.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final String f44757a;

    /* renamed from: b  reason: collision with root package name */
    private final Long f44758b;

    public d(String key, Long l10) {
        kotlin.jvm.internal.r.g(key, "key");
        this.f44757a = key;
        this.f44758b = l10;
    }

    public final String a() {
        return this.f44757a;
    }

    public final Long b() {
        return this.f44758b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (kotlin.jvm.internal.r.b(this.f44757a, dVar.f44757a) && kotlin.jvm.internal.r.b(this.f44758b, dVar.f44758b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.f44757a.hashCode() * 31;
        Long l10 = this.f44758b;
        if (l10 == null) {
            hashCode = 0;
        } else {
            hashCode = l10.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        return "Preference(key=" + this.f44757a + ", value=" + this.f44758b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(String key, boolean z10) {
        this(key, Long.valueOf(z10 ? 1L : 0L));
        kotlin.jvm.internal.r.g(key, "key");
    }
}
