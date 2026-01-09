package pe;
/* compiled from: DataCharacter.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f50255a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50256b;

    public b(int i10, int i11) {
        this.f50255a = i10;
        this.f50256b = i11;
    }

    public final int a() {
        return this.f50256b;
    }

    public final int b() {
        return this.f50255a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f50255a != bVar.f50255a || this.f50256b != bVar.f50256b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f50255a ^ this.f50256b;
    }

    public final String toString() {
        return this.f50255a + "(" + this.f50256b + ')';
    }
}
