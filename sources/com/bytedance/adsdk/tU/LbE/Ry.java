package com.bytedance.adsdk.tU.LbE;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class Ry implements LbE {
    private final HttpURLConnection Ry;

    public Ry(HttpURLConnection httpURLConnection) {
        this.Ry = httpURLConnection;
    }

    @Override // com.bytedance.adsdk.tU.LbE.LbE
    public String LbE() {
        try {
            if (Ry()) {
                return null;
            }
            return "Unable to fetch " + this.Ry.getURL() + ". Failed with " + this.Ry.getResponseCode() + "\n" + Ry(this.Ry);
        } catch (IOException e10) {
            return e10.getMessage();
        }
    }

    @Override // com.bytedance.adsdk.tU.LbE.LbE
    public boolean Ry() {
        try {
            return this.Ry.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.Ry.disconnect();
    }

    @Override // com.bytedance.adsdk.tU.LbE.LbE
    public InputStream tU() {
        return this.Ry.getInputStream();
    }

    @Override // com.bytedance.adsdk.tU.LbE.LbE
    public String zJ() {
        return this.Ry.getContentType();
    }

    private String Ry(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb2.append(readLine);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb2.toString();
    }
}
