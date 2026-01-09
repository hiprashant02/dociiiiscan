package com.sun.mail.util;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes3.dex */
public class UUDecoderStream extends FilterInputStream {
    private byte[] buffer;
    private int bufsize;
    private boolean gotEnd;
    private boolean gotPrefix;
    private int index;
    private LineInputStream lin;
    private int mode;
    private String name;

    public UUDecoderStream(InputStream inputStream) {
        super(inputStream);
        this.bufsize = 0;
        this.index = 0;
        this.gotPrefix = false;
        this.gotEnd = false;
        this.lin = new LineInputStream(inputStream);
        this.buffer = new byte[45];
    }

    private boolean decode() {
        String readLine;
        if (this.gotEnd) {
            return false;
        }
        this.bufsize = 0;
        do {
            readLine = this.lin.readLine();
            if (readLine != null) {
                if (readLine.regionMatches(true, 0, "end", 0, 3)) {
                    this.gotEnd = true;
                    return false;
                }
            } else {
                throw new IOException("Missing End");
            }
        } while (readLine.length() == 0);
        char charAt = readLine.charAt(0);
        if (charAt >= ' ') {
            int i10 = (charAt - ' ') & 63;
            if (i10 == 0) {
                String readLine2 = this.lin.readLine();
                if (readLine2 != null && readLine2.regionMatches(true, 0, "end", 0, 3)) {
                    this.gotEnd = true;
                    return false;
                }
                throw new IOException("Missing End");
            } else if (readLine.length() >= (((i10 * 8) + 5) / 6) + 1) {
                int i11 = 1;
                while (this.bufsize < i10) {
                    int i12 = i11 + 1;
                    int i13 = i12 + 1;
                    byte charAt2 = (byte) ((readLine.charAt(i12) - ' ') & 63);
                    byte[] bArr = this.buffer;
                    int i14 = this.bufsize;
                    int i15 = i14 + 1;
                    this.bufsize = i15;
                    bArr[i14] = (byte) (((((byte) ((readLine.charAt(i11) - ' ') & 63)) << 2) & 252) | ((charAt2 >>> 4) & 3));
                    if (i15 < i10) {
                        i11 = i13 + 1;
                        byte charAt3 = (byte) ((readLine.charAt(i13) - ' ') & 63);
                        byte[] bArr2 = this.buffer;
                        int i16 = this.bufsize;
                        this.bufsize = i16 + 1;
                        bArr2[i16] = (byte) (((charAt2 << 4) & 240) | ((charAt3 >>> 2) & 15));
                        charAt2 = charAt3;
                    } else {
                        i11 = i13;
                    }
                    if (this.bufsize < i10) {
                        byte[] bArr3 = this.buffer;
                        int i17 = this.bufsize;
                        this.bufsize = i17 + 1;
                        bArr3[i17] = (byte) ((((byte) ((readLine.charAt(i11) - ' ') & 63)) & 63) | ((charAt2 << 6) & 192));
                        i11++;
                    }
                }
                return true;
            } else {
                throw new IOException("Short buffer error");
            }
        }
        throw new IOException("Buffer format error");
    }

    private void readPrefix() {
        String readLine;
        if (this.gotPrefix) {
            return;
        }
        do {
            readLine = this.lin.readLine();
            if (readLine == null) {
                throw new IOException("UUDecoder error: No Begin");
            }
        } while (!readLine.regionMatches(true, 0, "begin", 0, 5));
        try {
            this.mode = Integer.parseInt(readLine.substring(6, 9));
            this.name = readLine.substring(10);
            this.gotPrefix = true;
        } catch (NumberFormatException e10) {
            throw new IOException("UUDecoder error: " + e10.toString());
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return ((((FilterInputStream) this).in.available() * 3) / 4) + (this.bufsize - this.index);
    }

    public int getMode() {
        readPrefix();
        return this.mode;
    }

    public String getName() {
        readPrefix();
        return this.name;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (this.index >= this.bufsize) {
            readPrefix();
            if (!decode()) {
                return -1;
            }
            this.index = 0;
        }
        byte[] bArr = this.buffer;
        int i10 = this.index;
        this.index = i10 + 1;
        return bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        while (i12 < i11) {
            int read = read();
            if (read == -1) {
                if (i12 == 0) {
                    return -1;
                }
                return i12;
            }
            bArr[i10 + i12] = (byte) read;
            i12++;
        }
        return i12;
    }
}
