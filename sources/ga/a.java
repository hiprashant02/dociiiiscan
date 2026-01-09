package ga;

import com.google.android.datatransport.Priority;
/* compiled from: AutoValue_Event.java */
/* loaded from: classes2.dex */
final class a<T> extends c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Integer f43751a;

    /* renamed from: b  reason: collision with root package name */
    private final T f43752b;

    /* renamed from: c  reason: collision with root package name */
    private final Priority f43753c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Integer num, T t10, Priority priority) {
        this.f43751a = num;
        if (t10 != null) {
            this.f43752b = t10;
            if (priority != null) {
                this.f43753c = priority;
                return;
            }
            throw new NullPointerException("Null priority");
        }
        throw new NullPointerException("Null payload");
    }

    @Override // ga.c
    public Integer a() {
        return this.f43751a;
    }

    @Override // ga.c
    public T b() {
        return this.f43752b;
    }

    @Override // ga.c
    public Priority c() {
        return this.f43753c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Integer num = this.f43751a;
        if (num != null ? num.equals(cVar.a()) : cVar.a() == null) {
            if (this.f43752b.equals(cVar.b()) && this.f43753c.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        Integer num = this.f43751a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return ((((hashCode ^ 1000003) * 1000003) ^ this.f43752b.hashCode()) * 1000003) ^ this.f43753c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.f43751a + ", payload=" + this.f43752b + ", priority=" + this.f43753c + "}";
    }
}
