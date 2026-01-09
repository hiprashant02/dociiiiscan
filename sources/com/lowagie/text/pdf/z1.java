package com.lowagie.text.pdf;
/* compiled from: PdfMediaClipData.java */
/* loaded from: classes4.dex */
public class z1 extends d1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public z1(String str, k1 k1Var, String str2) {
        D(a2.Tb, new a2("MediaClip"));
        D(a2.f29094ha, new a2("MCD"));
        a2 a2Var = a2.f29307z7;
        D(a2Var, new i3("Media clip for " + str));
        D(new a2("CT"), new i3(str2));
        d1 d1Var = new d1();
        d1Var.D(new a2("TF"), new i3("TEMPACCESS"));
        D(new a2("P"), d1Var);
        D(a2.f29171o3, k1Var.M());
    }
}
