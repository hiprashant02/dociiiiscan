package com.lowagie.text.pdf;

import java.io.InputStream;
import java.io.OutputStream;
/* compiled from: PdfImage.java */
/* loaded from: classes4.dex */
public class r1 extends h3 {

    /* renamed from: v  reason: collision with root package name */
    protected a2 f29909v;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:140:0x037d
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    public r1(com.lowagie.text.o r13, java.lang.String r14, com.lowagie.text.pdf.u1 r15) {
        /*
            Method dump skipped, instructions count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.r1.<init>(com.lowagie.text.o, java.lang.String, com.lowagie.text.pdf.u1):void");
    }

    static void O(InputStream inputStream, OutputStream outputStream, int i10) {
        byte[] bArr = new byte[4096];
        if (i10 < 0) {
            i10 = 2147418112;
        }
        while (i10 != 0) {
            int read = inputStream.read(bArr, 0, Math.min(i10, 4096));
            if (read < 0) {
                return;
            }
            outputStream.write(bArr, 0, read);
            i10 -= read;
        }
    }

    public a2 N() {
        return this.f29909v;
    }
}
