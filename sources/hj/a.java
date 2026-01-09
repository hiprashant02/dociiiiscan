package hj;

import com.ironsource.b9;
import java.io.Serializable;
/* compiled from: BasicNameValuePair.java */
/* loaded from: classes5.dex */
public class a implements dj.b, Cloneable, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final String f44539a;

    /* renamed from: b  reason: collision with root package name */
    private final String f44540b;

    public a(String str, String str2) {
        this.f44539a = (String) ij.a.b(str, "Name");
        this.f44540b = str2;
    }

    public Object clone() {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dj.b)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f44539a.equals(aVar.f44539a) && ij.c.a(this.f44540b, aVar.f44540b)) {
            return true;
        }
        return false;
    }

    @Override // dj.b
    public String getName() {
        return this.f44539a;
    }

    @Override // dj.b
    public String getValue() {
        return this.f44540b;
    }

    public int hashCode() {
        return ij.c.c(ij.c.c(17, this.f44539a), this.f44540b);
    }

    public String toString() {
        if (this.f44540b == null) {
            return this.f44539a;
        }
        StringBuilder sb2 = new StringBuilder(this.f44539a.length() + 1 + this.f44540b.length());
        sb2.append(this.f44539a);
        sb2.append(b9.i.f23662b);
        sb2.append(this.f44540b);
        return sb2.toString();
    }
}
