package com.sun.mail.util;

import java.io.FilterOutputStream;
import java.io.OutputStream;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes3.dex */
public class TraceOutputStream extends FilterOutputStream {
    private boolean quote;
    private boolean trace;
    private OutputStream traceOut;

    public TraceOutputStream(OutputStream outputStream, OutputStream outputStream2) {
        super(outputStream);
        this.trace = false;
        this.quote = false;
        this.traceOut = outputStream2;
    }

    private final void writeByte(int i10) {
        int i11 = i10 & LoaderCallbackInterface.INIT_FAILED;
        if (i11 > 127) {
            this.traceOut.write(77);
            this.traceOut.write(45);
            i11 &= 127;
        }
        if (i11 == 13) {
            this.traceOut.write(92);
            this.traceOut.write(114);
        } else if (i11 == 10) {
            this.traceOut.write(92);
            this.traceOut.write(110);
            this.traceOut.write(10);
        } else if (i11 == 9) {
            this.traceOut.write(92);
            this.traceOut.write(116);
        } else if (i11 < 32) {
            this.traceOut.write(94);
            this.traceOut.write(i11 + 64);
        } else {
            this.traceOut.write(i11);
        }
    }

    public void setQuote(boolean z10) {
        this.quote = z10;
    }

    public void setTrace(boolean z10) {
        this.trace = z10;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) {
        if (this.trace) {
            if (this.quote) {
                writeByte(i10);
            } else {
                this.traceOut.write(i10);
            }
        }
        ((FilterOutputStream) this).out.write(i10);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        if (this.trace) {
            if (this.quote) {
                for (int i12 = 0; i12 < i11; i12++) {
                    writeByte(bArr[i10 + i12]);
                }
            } else {
                this.traceOut.write(bArr, i10, i11);
            }
        }
        ((FilterOutputStream) this).out.write(bArr, i10, i11);
    }
}
