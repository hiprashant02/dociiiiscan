package qe;
/* compiled from: ExpandedPair.java */
/* loaded from: classes2.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f51071a;

    /* renamed from: b  reason: collision with root package name */
    private final pe.b f51072b;

    /* renamed from: c  reason: collision with root package name */
    private final pe.b f51073c;

    /* renamed from: d  reason: collision with root package name */
    private final pe.c f51074d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(pe.b bVar, pe.b bVar2, pe.c cVar, boolean z10) {
        this.f51072b = bVar;
        this.f51073c = bVar2;
        this.f51074d = cVar;
        this.f51071a = z10;
    }

    private static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 == null) {
                return true;
            }
            return false;
        }
        return obj.equals(obj2);
    }

    private static int e(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public pe.c b() {
        return this.f51074d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public pe.b c() {
        return this.f51072b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public pe.b d() {
        return this.f51073c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!a(this.f51072b, bVar.f51072b) || !a(this.f51073c, bVar.f51073c) || !a(this.f51074d, bVar.f51074d)) {
            return false;
        }
        return true;
    }

    public boolean f() {
        if (this.f51073c == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (e(this.f51072b) ^ e(this.f51073c)) ^ e(this.f51074d);
    }

    public String toString() {
        Object valueOf;
        StringBuilder sb2 = new StringBuilder("[ ");
        sb2.append(this.f51072b);
        sb2.append(" , ");
        sb2.append(this.f51073c);
        sb2.append(" : ");
        pe.c cVar = this.f51074d;
        if (cVar == null) {
            valueOf = "null";
        } else {
            valueOf = Integer.valueOf(cVar.c());
        }
        sb2.append(valueOf);
        sb2.append(" ]");
        return sb2.toString();
    }
}
