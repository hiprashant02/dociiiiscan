package ja;

import android.content.Context;
/* compiled from: AutoValue_CreationContext.java */
/* loaded from: classes2.dex */
final class b extends f {

    /* renamed from: a  reason: collision with root package name */
    private final Context f47076a;

    /* renamed from: b  reason: collision with root package name */
    private final ra.a f47077b;

    /* renamed from: c  reason: collision with root package name */
    private final ra.a f47078c;

    /* renamed from: d  reason: collision with root package name */
    private final String f47079d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, ra.a aVar, ra.a aVar2, String str) {
        if (context != null) {
            this.f47076a = context;
            if (aVar != null) {
                this.f47077b = aVar;
                if (aVar2 != null) {
                    this.f47078c = aVar2;
                    if (str != null) {
                        this.f47079d = str;
                        return;
                    }
                    throw new NullPointerException("Null backendName");
                }
                throw new NullPointerException("Null monotonicClock");
            }
            throw new NullPointerException("Null wallClock");
        }
        throw new NullPointerException("Null applicationContext");
    }

    @Override // ja.f
    public Context b() {
        return this.f47076a;
    }

    @Override // ja.f
    public String c() {
        return this.f47079d;
    }

    @Override // ja.f
    public ra.a d() {
        return this.f47078c;
    }

    @Override // ja.f
    public ra.a e() {
        return this.f47077b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f47076a.equals(fVar.b()) && this.f47077b.equals(fVar.e()) && this.f47078c.equals(fVar.d()) && this.f47079d.equals(fVar.c())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f47076a.hashCode() ^ 1000003) * 1000003) ^ this.f47077b.hashCode()) * 1000003) ^ this.f47078c.hashCode()) * 1000003) ^ this.f47079d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f47076a + ", wallClock=" + this.f47077b + ", monotonicClock=" + this.f47078c + ", backendName=" + this.f47079d + "}";
    }
}
