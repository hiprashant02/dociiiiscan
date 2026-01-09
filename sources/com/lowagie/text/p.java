package com.lowagie.text;

import java.io.InputStream;
import java.net.URL;
/* compiled from: ImageLoader.java */
/* loaded from: classes4.dex */
public class p {
    public static o a(URL url) {
        try {
            InputStream openStream = url.openStream();
            o b10 = jf.a.b(openStream, null, false);
            if (openStream != null) {
                openStream.close();
            }
            return b10;
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public static o b(URL url) {
        try {
            InputStream openStream = url.openStream();
            o b10 = jf.a.b(openStream, null, false);
            if (openStream != null) {
                openStream.close();
            }
            return b10;
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public static o c(URL url) {
        try {
            InputStream openStream = url.openStream();
            u uVar = new u(n0.j(openStream));
            if (openStream != null) {
                openStream.close();
            }
            return uVar;
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public static o d(URL url) {
        try {
            InputStream openStream = url.openStream();
            v vVar = new v(n0.j(openStream));
            if (openStream != null) {
                openStream.close();
            }
            return vVar;
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public static o e(URL url) {
        try {
            InputStream openStream = url.openStream();
            o b10 = jf.a.b(openStream, null, false);
            if (openStream != null) {
                openStream.close();
            }
            return b10;
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public static o f(URL url) {
        throw new RuntimeException("Unsupported image format: TIFF");
    }
}
