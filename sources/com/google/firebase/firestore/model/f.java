package com.google.firebase.firestore.model;
/* compiled from: DatabaseId.java */
/* loaded from: classes2.dex */
public final class f implements Comparable<f> {

    /* renamed from: c  reason: collision with root package name */
    public static final f f19110c = b("", "");

    /* renamed from: a  reason: collision with root package name */
    private final String f19111a;

    /* renamed from: b  reason: collision with root package name */
    private final String f19112b;

    private f(String str, String str2) {
        this.f19111a = str;
        this.f19112b = str2;
    }

    public static f b(String str, String str2) {
        return new f(str, str2);
    }

    public static f c(String str) {
        boolean z10;
        r o10 = r.o(str);
        if (o10.j() > 3 && o10.g(0).equals("projects") && o10.g(2).equals("databases")) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Tried to parse an invalid resource name: %s", o10);
        return new f(o10.g(1), o10.g(3));
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(f fVar) {
        int compareTo = this.f19111a.compareTo(fVar.f19111a);
        if (compareTo == 0) {
            return this.f19112b.compareTo(fVar.f19112b);
        }
        return compareTo;
    }

    public String d() {
        return this.f19112b;
    }

    public String e() {
        return this.f19111a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f19111a.equals(fVar.f19111a) && this.f19112b.equals(fVar.f19112b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f19111a.hashCode() * 31) + this.f19112b.hashCode();
    }

    public String toString() {
        return "DatabaseId(" + this.f19111a + ", " + this.f19112b + ")";
    }
}
