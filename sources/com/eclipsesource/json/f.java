package com.eclipsesource.json;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JsonString.java */
/* loaded from: classes2.dex */
public class f extends g {

    /* renamed from: d  reason: collision with root package name */
    private final String f15898d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(String str) {
        if (str != null) {
            this.f15898d = str;
            return;
        }
        throw new NullPointerException("string is null");
    }

    @Override // com.eclipsesource.json.g
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f15898d.equals(((f) obj).f15898d);
    }

    @Override // com.eclipsesource.json.g
    public String h() {
        return this.f15898d;
    }

    @Override // com.eclipsesource.json.g
    public int hashCode() {
        return this.f15898d.hashCode();
    }

    @Override // com.eclipsesource.json.g
    public boolean m() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.eclipsesource.json.g
    public void v(h hVar) {
        hVar.l(this.f15898d);
    }
}
