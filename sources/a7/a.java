package a7;

import android.content.Context;
import com.cv.lufick.common.helper.c;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
/* compiled from: GDLOpenGLES.java */
/* loaded from: classes2.dex */
public class a {
    private static byte[] a(int i10, Context context) {
        InputStream openRawResource = context.getResources().openRawResource(i10);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int read = openRawResource.read(bArr, 0, 4096);
                if (read == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            } finally {
                openRawResource.close();
            }
        }
    }

    public static String b(int i10) {
        return new String(a(i10, c.d()), Charset.forName("UTF-8"));
    }
}
