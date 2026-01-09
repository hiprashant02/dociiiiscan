package qc;
/* compiled from: User.java */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: b  reason: collision with root package name */
    public static final j f51067b = new j(null);

    /* renamed from: a  reason: collision with root package name */
    private final String f51068a;

    public j(String str) {
        this.f51068a = str;
    }

    public String a() {
        return this.f51068a;
    }

    public boolean b() {
        if (this.f51068a != null) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        String str = this.f51068a;
        String str2 = ((j) obj).f51068a;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f51068a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "User(uid:" + this.f51068a + ")";
    }
}
