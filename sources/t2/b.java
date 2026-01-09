package t2;

import android.text.TextUtils;
import com.ironsource.b9;
/* compiled from: Header.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f52791a;

    /* renamed from: b  reason: collision with root package name */
    private final String f52792b;

    public b(String str, String str2) {
        this.f52791a = str;
        this.f52792b = str2;
    }

    public final String a() {
        return this.f52791a;
    }

    public final String b() {
        return this.f52792b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (TextUtils.equals(this.f52791a, bVar.f52791a) && TextUtils.equals(this.f52792b, bVar.f52792b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f52791a.hashCode() * 31) + this.f52792b.hashCode();
    }

    public String toString() {
        return "Header[name=" + this.f52791a + ",value=" + this.f52792b + b9.i.f23668e;
    }
}
