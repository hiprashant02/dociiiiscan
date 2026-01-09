package com.bytedance.sdk.component.tU.Ry.Ry.Ry;

import com.bytedance.sdk.component.tU.Ry.pjf;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
/* loaded from: classes.dex */
public class jC extends pjf {
    HttpURLConnection Ry;
    InputStream tU;

    /* JADX INFO: Access modifiers changed from: package-private */
    public jC(HttpURLConnection httpURLConnection) {
        this.Ry = httpURLConnection;
        this.tU = new KN(httpURLConnection.getInputStream(), httpURLConnection);
    }

    @Override // com.bytedance.sdk.component.tU.Ry.pjf
    public byte[] LbE() {
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int read = this.tU.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    @Override // com.bytedance.sdk.component.tU.Ry.pjf
    public com.bytedance.sdk.component.tU.Ry.QM QlQ() {
        if (this.Ry.getContentType() != null) {
            return com.bytedance.sdk.component.tU.Ry.QM.Ry(this.Ry.getContentType());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.pjf
    public long Ry() {
        try {
            return this.Ry.getContentLength();
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.component.tU.Ry.pjf, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.tU.close();
            this.Ry.disconnect();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.tU.Ry.pjf
    public String tU() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.tU));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    stringBuffer.append(readLine + "\n");
                } else {
                    String stringBuffer2 = stringBuffer.toString();
                    close();
                    return stringBuffer2;
                }
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.tU.Ry.pjf
    public InputStream zJ() {
        return this.tU;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public jC(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.Ry = httpURLConnection;
        this.tU = new KN(inputStream, httpURLConnection);
    }
}
