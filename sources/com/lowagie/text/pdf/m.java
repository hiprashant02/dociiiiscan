package com.lowagie.text.pdf;
/* compiled from: DefaultSplitCharacter.java */
/* loaded from: classes4.dex */
public class m implements com.lowagie.text.k0 {

    /* renamed from: a  reason: collision with root package name */
    public static final com.lowagie.text.k0 f29758a = new m();

    @Override // com.lowagie.text.k0
    public boolean a(int i10, int i11, int i12, char[] cArr, u0[] u0VarArr) {
        char b10 = b(i11, cArr, u0VarArr);
        if (b10 <= ' ' || b10 == '-' || b10 == 8208) {
            return true;
        }
        if (b10 < 8194) {
            return false;
        }
        if (b10 <= 8203) {
            return true;
        }
        if (b10 >= 11904 && b10 < 55200) {
            return true;
        }
        if (b10 >= 63744 && b10 < 64256) {
            return true;
        }
        if (b10 >= 65072 && b10 < 65104) {
            return true;
        }
        if (b10 >= 65377 && b10 < 65440) {
            return true;
        }
        return false;
    }

    protected char b(int i10, char[] cArr, u0[] u0VarArr) {
        if (u0VarArr == null) {
            return cArr[i10];
        }
        return (char) u0VarArr[Math.min(i10, u0VarArr.length - 1)].k(cArr[i10]);
    }
}
