package ga;
/* compiled from: Encoding.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f43754a;

    private b(String str) {
        if (str != null) {
            this.f43754a = str;
            return;
        }
        throw new NullPointerException("name is null");
    }

    public static b b(String str) {
        return new b(str);
    }

    public String a() {
        return this.f43754a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f43754a.equals(((b) obj).f43754a);
    }

    public int hashCode() {
        return this.f43754a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f43754a + "\"}";
    }
}
