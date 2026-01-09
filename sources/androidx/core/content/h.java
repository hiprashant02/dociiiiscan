package androidx.core.content;

import android.content.LocusId;
import android.os.Build;
import com.ironsource.b9;
/* compiled from: LocusIdCompat.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final String f4548a;

    /* renamed from: b  reason: collision with root package name */
    private final LocusId f4549b;

    /* compiled from: LocusIdCompat.java */
    /* loaded from: classes.dex */
    private static class a {
        static LocusId a(String str) {
            g.a();
            return f.a(str);
        }
    }

    public h(String str) {
        this.f4548a = (String) androidx.core.util.i.k(str, "id cannot be empty");
        if (Build.VERSION.SDK_INT >= 29) {
            this.f4549b = a.a(str);
        } else {
            this.f4549b = null;
        }
    }

    private String b() {
        int length = this.f4548a.length();
        return length + "_chars";
    }

    public String a() {
        return this.f4548a;
    }

    public LocusId c() {
        return this.f4549b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        String str = this.f4548a;
        if (str == null) {
            if (hVar.f4548a == null) {
                return true;
            }
            return false;
        }
        return str.equals(hVar.f4548a);
    }

    public int hashCode() {
        int hashCode;
        String str = this.f4548a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return 31 + hashCode;
    }

    public String toString() {
        return "LocusIdCompat[" + b() + b9.i.f23668e;
    }
}
