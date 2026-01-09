package t3;
/* compiled from: MultiClassKey.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private Class<?> f52823a;

    /* renamed from: b  reason: collision with root package name */
    private Class<?> f52824b;

    /* renamed from: c  reason: collision with root package name */
    private Class<?> f52825c;

    public j() {
    }

    public void a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f52823a = cls;
        this.f52824b = cls2;
        this.f52825c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f52823a.equals(jVar.f52823a) && this.f52824b.equals(jVar.f52824b) && l.e(this.f52825c, jVar.f52825c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int hashCode = ((this.f52823a.hashCode() * 31) + this.f52824b.hashCode()) * 31;
        Class<?> cls = this.f52825c;
        if (cls != null) {
            i10 = cls.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f52823a + ", second=" + this.f52824b + '}';
    }

    public j(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        a(cls, cls2, cls3);
    }
}
