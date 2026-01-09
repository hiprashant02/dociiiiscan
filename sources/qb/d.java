package qb;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public final class d implements f {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f51026c = new Object();

    /* renamed from: a  reason: collision with root package name */
    private volatile f f51027a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f51028b = f51026c;

    private d(f fVar) {
        this.f51027a = fVar;
    }

    public static f a(f fVar) {
        fVar.getClass();
        if (fVar instanceof d) {
            return fVar;
        }
        return new d(fVar);
    }

    @Override // qb.f
    public final Object zza() {
        Object obj = this.f51028b;
        Object obj2 = f51026c;
        if (obj == obj2) {
            synchronized (this) {
                obj = this.f51028b;
                if (obj == obj2) {
                    obj = this.f51027a.zza();
                    Object obj3 = this.f51028b;
                    if (obj3 != obj2 && obj3 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f51028b = obj;
                    this.f51027a = null;
                }
            }
        }
        return obj;
    }
}
