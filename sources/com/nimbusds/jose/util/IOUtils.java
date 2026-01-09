package com.nimbusds.jose.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
/* loaded from: classes2.dex */
public class IOUtils {
    private IOUtils() {
    }

    public static String readFileToString(File file) {
        return readInputStreamToString(new FileInputStream(file));
    }

    public static String readInputStreamToString(InputStream inputStream) {
        return readInputStreamToString(inputStream, StandardCharset.UTF_8);
    }

    public static String readFileToString(File file, Charset charset) {
        return readInputStreamToString(new FileInputStream(file), charset);
    }

    public static String readInputStreamToString(InputStream inputStream, Charset charset) {
        char[] cArr = new char[1024];
        StringBuilder sb2 = new StringBuilder();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, charset);
        while (true) {
            try {
                int read = inputStreamReader.read(cArr, 0, 1024);
                if (read < 0) {
                    String sb3 = sb2.toString();
                    inputStreamReader.close();
                    return sb3;
                }
                sb2.append(cArr, 0, read);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        inputStreamReader.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        }
    }
}
