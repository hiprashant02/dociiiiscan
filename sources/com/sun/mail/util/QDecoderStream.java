package com.sun.mail.util;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes3.dex */
public class QDecoderStream extends QPDecoderStream {
    public QDecoderStream(InputStream inputStream) {
        super(inputStream);
    }

    @Override // com.sun.mail.util.QPDecoderStream, java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int read = ((FilterInputStream) this).in.read();
        if (read == 95) {
            return 32;
        }
        if (read == 61) {
            this.f40685ba[0] = (byte) ((FilterInputStream) this).in.read();
            this.f40685ba[1] = (byte) ((FilterInputStream) this).in.read();
            try {
                return ASCIIUtility.parseInt(this.f40685ba, 0, 2, 16);
            } catch (NumberFormatException e10) {
                throw new IOException("Error in QP stream " + e10.getMessage());
            }
        }
        return read;
    }
}
