package com.eclipsesource.json;
/* compiled from: JsonLiteral.java */
/* loaded from: classes2.dex */
class b extends g {

    /* renamed from: d  reason: collision with root package name */
    private final String f15877d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(String str) {
        this.f15877d = str;
    }

    @Override // com.eclipsesource.json.g
    public boolean b() {
        if (x()) {
            return y();
        }
        return super.b();
    }

    @Override // com.eclipsesource.json.g
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f15877d.equals(((b) obj).f15877d);
    }

    @Override // com.eclipsesource.json.g
    public int hashCode() {
        return this.f15877d.hashCode();
    }

    @Override // com.eclipsesource.json.g
    public boolean k() {
        if (this == g.f15901c) {
            return true;
        }
        return false;
    }

    @Override // com.eclipsesource.json.g
    public String toString() {
        return this.f15877d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.eclipsesource.json.g
    public void v(h hVar) {
        hVar.b(this.f15877d);
    }

    public boolean x() {
        if (this != g.f15899a && this != g.f15900b) {
            return false;
        }
        return true;
    }

    public boolean y() {
        if (this == g.f15899a) {
            return true;
        }
        return false;
    }
}
