package com.lowagie.text.pdf;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.StringTokenizer;
/* compiled from: GlyphList.java */
/* loaded from: classes4.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private static HashMap<Integer, String> f29972a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private static HashMap<String, int[]> f29973b = new HashMap<>();

    static {
        InputStream A;
        InputStream inputStream = null;
        try {
            try {
                A = c.A("com/lowagie/text/pdf/fonts/glyphlist.txt", pf.a.class.getClassLoader());
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (A != null) {
                byte[] bArr = new byte[1024];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int read = A.read(bArr);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                A.close();
                StringTokenizer stringTokenizer = new StringTokenizer(h1.d(byteArrayOutputStream.toByteArray(), null), "\r\n");
                while (stringTokenizer.hasMoreTokens()) {
                    String nextToken = stringTokenizer.nextToken();
                    if (!nextToken.startsWith("#")) {
                        StringTokenizer stringTokenizer2 = new StringTokenizer(nextToken, " ;\r\n\t\f");
                        if (stringTokenizer2.hasMoreTokens()) {
                            String nextToken2 = stringTokenizer2.nextToken();
                            if (stringTokenizer2.hasMoreTokens()) {
                                Integer valueOf = Integer.valueOf(stringTokenizer2.nextToken(), 16);
                                f29972a.put(valueOf, nextToken2);
                                f29973b.put(nextToken2, new int[]{valueOf.intValue()});
                            }
                        }
                    }
                }
                return;
            }
            throw new Exception("glyphlist.txt not found as resource. (It must exist as resource in the package com.lowagie.text.pdf.fonts)");
        } catch (Exception e11) {
            e = e11;
            inputStream = A;
            System.err.println("glyphlist.txt loading error: " + e.getMessage());
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = A;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    public static int[] a(String str) {
        return f29973b.get(str);
    }

    public static String b(int i10) {
        return f29972a.get(Integer.valueOf(i10));
    }
}
