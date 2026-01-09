package com.lowagie.text;

import com.lowagie.text.pdf.m3;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
/* compiled from: ImgWMF.java */
/* loaded from: classes4.dex */
public class t extends o {
    public t(URL url) {
        super(url);
        d1();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:18:0x0083
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    private void d1() {
        /*
            r8 = this;
            r0 = 35
            r8.f28974t = r0
            r0 = 6
            r8.T = r0
            r0 = 0
            byte[] r1 = r8.f28976v     // Catch: java.lang.Throwable -> L88
            if (r1 != 0) goto L19
            java.net.URL r1 = r8.f28975u     // Catch: java.lang.Throwable -> L88
            java.io.InputStream r0 = r1.openStream()     // Catch: java.lang.Throwable -> L88
            java.net.URL r1 = r8.f28975u     // Catch: java.lang.Throwable -> L88
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L88
            goto L25
        L19:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L88
            byte[] r2 = r8.f28976v     // Catch: java.lang.Throwable -> L88
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L88
            java.lang.String r0 = "Byte array"
            r7 = r1
            r1 = r0
            r0 = r7
        L25:
            lf.a r2 = new lf.a     // Catch: java.lang.Throwable -> L88
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L88
            int r3 = r2.d()     // Catch: java.lang.Throwable -> L88
            r4 = -1698247209(0xffffffff9ac6cdd7, float:-8.222343E-23)
            if (r3 != r4) goto L77
            r2.f()     // Catch: java.lang.Throwable -> L88
            int r1 = r2.e()     // Catch: java.lang.Throwable -> L88
            int r3 = r2.e()     // Catch: java.lang.Throwable -> L88
            int r4 = r2.e()     // Catch: java.lang.Throwable -> L88
            int r5 = r2.e()     // Catch: java.lang.Throwable -> L88
            int r2 = r2.f()     // Catch: java.lang.Throwable -> L88
            r6 = 72
            r8.W = r6     // Catch: java.lang.Throwable -> L88
            r8.X = r6     // Catch: java.lang.Throwable -> L88
            int r5 = r5 - r3
            float r3 = (float) r5     // Catch: java.lang.Throwable -> L88
            float r2 = (float) r2     // Catch: java.lang.Throwable -> L88
            float r3 = r3 / r2
            r5 = 1116733440(0x42900000, float:72.0)
            float r3 = r3 * r5
            r8.F = r3     // Catch: java.lang.Throwable -> L88
            r8.W(r3)     // Catch: java.lang.Throwable -> L88
            int r4 = r4 - r1
            float r1 = (float) r4     // Catch: java.lang.Throwable -> L88
            float r1 = r1 / r2
            float r1 = r1 * r5
            r8.E = r1     // Catch: java.lang.Throwable -> L88
            r8.V(r1)     // Catch: java.lang.Throwable -> L88
            if (r0 == 0) goto L6a
            r0.close()
        L6a:
            float r0 = r8.H()
            r8.C = r0
            float r0 = r8.y()
            r8.D = r0
            return
        L77:
            com.lowagie.text.BadElementException r2 = new com.lowagie.text.BadElementException     // Catch: java.lang.Throwable -> L88
            java.lang.String r3 = "1.is.not.a.valid.placeable.windows.metafile"
            java.lang.String r1 = p003if.a.c(r3, r1)     // Catch: java.lang.Throwable -> L88
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L88
            throw r2     // Catch: java.lang.Throwable -> L88
        L83:
            r0 = move-exception
            r7 = r1
            r1 = r0
            r0 = r7
            goto L89
        L88:
            r1 = move-exception
        L89:
            if (r0 == 0) goto L8e
            r0.close()
        L8e:
            float r0 = r8.H()
            r8.C = r0
            float r0 = r8.y()
            r8.D = r0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.t.d1():void");
    }

    public void e1(m3 m3Var) {
        Z0(m3Var);
        m3Var.s1(H());
        m3Var.q1(y());
        InputStream inputStream = null;
        try {
            if (this.f28976v == null) {
                inputStream = this.f28975u.openStream();
            } else {
                inputStream = new ByteArrayInputStream(this.f28976v);
            }
            new lf.c(inputStream, m3Var).d();
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }
}
