package ro;
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f52131a;

    /* renamed from: b  reason: collision with root package name */
    private String f52132b;

    public a(String str, String str2) {
        this.f52131a = str;
        this.f52132b = str2;
    }

    private int a(String str) {
        if (str == null) {
            return 1;
        }
        return str.hashCode();
    }

    private boolean d(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str != null && str2 != null) {
            return str.equals(str2);
        }
        return false;
    }

    public String b() {
        return this.f52131a;
    }

    public String c() {
        return this.f52132b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (aVar != this && (!d(this.f52131a, aVar.f52131a) || !d(this.f52132b, aVar.f52132b))) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return a(this.f52131a) + (a(this.f52132b) * 31);
    }
}
