package uf;

import com.lowagie.text.i;
/* compiled from: PdfSchema.java */
/* loaded from: classes4.dex */
public class b extends g {
    public b() {
        super("xmlns:pdf=\"http://ns.adobe.com/pdf/1.3/\"");
        h(i.T());
    }

    public void g(String str) {
        setProperty("pdf:keywords", str);
    }

    public void h(String str) {
        setProperty("pdf:Producer", str);
    }
}
