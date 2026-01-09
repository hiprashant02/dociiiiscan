package k0;
/* compiled from: ClientVersion.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private static b f47329b = new b("1.4.0");

    /* renamed from: a  reason: collision with root package name */
    private final e f47330a;

    public b(String str) {
        this.f47330a = e.i(str);
    }

    public static b a() {
        return f47329b;
    }

    public static boolean c(e eVar) {
        if (a().f47330a.a(eVar.f(), eVar.g()) >= 0) {
            return true;
        }
        return false;
    }

    public e b() {
        return this.f47330a;
    }

    public String d() {
        return this.f47330a.toString();
    }
}
