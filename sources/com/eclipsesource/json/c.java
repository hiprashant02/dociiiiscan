package com.eclipsesource.json;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JsonNumber.java */
/* loaded from: classes2.dex */
public class c extends g {

    /* renamed from: d  reason: collision with root package name */
    private final String f15878d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(String str) {
        if (str != null) {
            this.f15878d = str;
            return;
        }
        throw new NullPointerException("string is null");
    }

    @Override // com.eclipsesource.json.g
    public double c() {
        return Double.parseDouble(this.f15878d);
    }

    @Override // com.eclipsesource.json.g
    public float d() {
        return Float.parseFloat(this.f15878d);
    }

    @Override // com.eclipsesource.json.g
    public int e() {
        return Integer.parseInt(this.f15878d, 10);
    }

    @Override // com.eclipsesource.json.g
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f15878d.equals(((c) obj).f15878d);
    }

    @Override // com.eclipsesource.json.g
    public long f() {
        return Long.parseLong(this.f15878d, 10);
    }

    @Override // com.eclipsesource.json.g
    public int hashCode() {
        return this.f15878d.hashCode();
    }

    @Override // com.eclipsesource.json.g
    public String toString() {
        return this.f15878d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.eclipsesource.json.g
    public void v(h hVar) {
        hVar.b(this.f15878d);
    }
}
