package aj;
/* compiled from: ErrorResponseAdapter.java */
/* loaded from: classes5.dex */
public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private final String f519a;

    public b(String str) {
        this.f519a = str;
    }

    @Override // aj.a
    public boolean a() {
        return false;
    }

    @Override // aj.a
    public String b() {
        return "text/plain; charset=UTF8";
    }

    @Override // aj.a
    public boolean c() {
        return false;
    }

    @Override // aj.a
    public String d() {
        return this.f519a;
    }

    @Override // aj.a
    public String getReason() {
        return this.f519a;
    }

    @Override // aj.a
    public int getStatus() {
        return -1;
    }

    @Override // aj.a
    public String getUrl() {
        return "";
    }
}
