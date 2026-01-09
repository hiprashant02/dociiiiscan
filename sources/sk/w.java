package sk;
/* compiled from: CancellableContinuationImpl.kt */
/* loaded from: classes5.dex */
final class w {

    /* renamed from: a  reason: collision with root package name */
    public final Object f52590a;

    /* renamed from: b  reason: collision with root package name */
    public final k f52591b;

    /* renamed from: c  reason: collision with root package name */
    public final jk.l<Throwable, xj.e0> f52592c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f52593d;

    /* renamed from: e  reason: collision with root package name */
    public final Throwable f52594e;

    /* JADX WARN: Multi-variable type inference failed */
    public w(Object obj, k kVar, jk.l<? super Throwable, xj.e0> lVar, Object obj2, Throwable th2) {
        this.f52590a = obj;
        this.f52591b = kVar;
        this.f52592c = lVar;
        this.f52593d = obj2;
        this.f52594e = th2;
    }

    public static /* synthetic */ w b(w wVar, Object obj, k kVar, jk.l lVar, Object obj2, Throwable th2, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = wVar.f52590a;
        }
        if ((i10 & 2) != 0) {
            kVar = wVar.f52591b;
        }
        k kVar2 = kVar;
        jk.l<Throwable, xj.e0> lVar2 = lVar;
        if ((i10 & 4) != 0) {
            lVar2 = wVar.f52592c;
        }
        jk.l lVar3 = lVar2;
        if ((i10 & 8) != 0) {
            obj2 = wVar.f52593d;
        }
        Object obj4 = obj2;
        if ((i10 & 16) != 0) {
            th2 = wVar.f52594e;
        }
        return wVar.a(obj, kVar2, lVar3, obj4, th2);
    }

    public final w a(Object obj, k kVar, jk.l<? super Throwable, xj.e0> lVar, Object obj2, Throwable th2) {
        return new w(obj, kVar, lVar, obj2, th2);
    }

    public final boolean c() {
        if (this.f52594e != null) {
            return true;
        }
        return false;
    }

    public final void d(n<?> nVar, Throwable th2) {
        k kVar = this.f52591b;
        if (kVar != null) {
            nVar.i(kVar, th2);
        }
        jk.l<Throwable, xj.e0> lVar = this.f52592c;
        if (lVar != null) {
            nVar.k(lVar, th2);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (kotlin.jvm.internal.r.b(this.f52590a, wVar.f52590a) && kotlin.jvm.internal.r.b(this.f52591b, wVar.f52591b) && kotlin.jvm.internal.r.b(this.f52592c, wVar.f52592c) && kotlin.jvm.internal.r.b(this.f52593d, wVar.f52593d) && kotlin.jvm.internal.r.b(this.f52594e, wVar.f52594e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        Object obj = this.f52590a;
        int i10 = 0;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i11 = hashCode * 31;
        k kVar = this.f52591b;
        if (kVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = kVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        jk.l<Throwable, xj.e0> lVar = this.f52592c;
        if (lVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = lVar.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Object obj2 = this.f52593d;
        if (obj2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj2.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Throwable th2 = this.f52594e;
        if (th2 != null) {
            i10 = th2.hashCode();
        }
        return i14 + i10;
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f52590a + ", cancelHandler=" + this.f52591b + ", onCancellation=" + this.f52592c + ", idempotentResume=" + this.f52593d + ", cancelCause=" + this.f52594e + ')';
    }

    public /* synthetic */ w(Object obj, k kVar, jk.l lVar, Object obj2, Throwable th2, int i10, kotlin.jvm.internal.j jVar) {
        this(obj, (i10 & 2) != 0 ? null : kVar, (i10 & 4) != 0 ? null : lVar, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th2);
    }
}
