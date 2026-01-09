package sj;

import com.ironsource.b9;
import java.io.Serializable;
/* compiled from: Dimension.java */
/* loaded from: classes5.dex */
public class b extends uj.b implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public int f52516a;

    /* renamed from: b  reason: collision with root package name */
    public int f52517b;

    public b() {
        this(0, 0);
    }

    public void a(int i10, int i11) {
        this.f52516a = i10;
        this.f52517b = i11;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (bVar.f52516a == this.f52516a && bVar.f52517b == this.f52517b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        uj.c cVar = new uj.c();
        cVar.b(this.f52516a);
        cVar.b(this.f52517b);
        return cVar.hashCode();
    }

    public String toString() {
        return getClass().getName() + "[width=" + this.f52516a + ",height=" + this.f52517b + b9.i.f23668e;
    }

    public b(int i10, int i11) {
        a(i10, i11);
    }
}
