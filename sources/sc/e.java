package sc;

import com.google.firebase.firestore.model.k;
import xc.w;
/* compiled from: IndexEntry.java */
/* loaded from: classes2.dex */
public abstract class e implements Comparable<e> {
    public static e b(int i10, k kVar, byte[] bArr, byte[] bArr2) {
        return new a(i10, kVar, bArr, bArr2);
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(e eVar) {
        int compare = Integer.compare(f(), eVar.f());
        if (compare != 0) {
            return compare;
        }
        int compareTo = e().compareTo(eVar.e());
        if (compareTo != 0) {
            return compareTo;
        }
        int h10 = w.h(c(), eVar.c());
        if (h10 != 0) {
            return h10;
        }
        return w.h(d(), eVar.d());
    }

    public abstract byte[] c();

    public abstract byte[] d();

    public abstract k e();

    public abstract int f();
}
