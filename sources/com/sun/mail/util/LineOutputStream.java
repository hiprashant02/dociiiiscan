package com.sun.mail.util;

import java.io.FilterOutputStream;
import java.io.OutputStream;
import javax.mail.MessagingException;
/* loaded from: classes3.dex */
public class LineOutputStream extends FilterOutputStream {
    private static byte[] newline;

    static {
        newline = r0;
        byte[] bArr = {13, 10};
    }

    public LineOutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    public void writeln(String str) {
        try {
            ((FilterOutputStream) this).out.write(ASCIIUtility.getBytes(str));
            ((FilterOutputStream) this).out.write(newline);
        } catch (Exception e10) {
            throw new MessagingException("IOException", e10);
        }
    }

    public void writeln() {
        try {
            ((FilterOutputStream) this).out.write(newline);
        } catch (Exception e10) {
            throw new MessagingException("IOException", e10);
        }
    }
}
