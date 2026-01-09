package jf;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.lowagie.text.o;
import java.io.FileInputStream;
import java.io.InputStream;
/* compiled from: BitmapImageDecoder.java */
/* loaded from: classes4.dex */
public class a {
    /* JADX WARN: Removed duplicated region for block: B:109:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.lowagie.text.o a(android.graphics.Bitmap r18, sj.a r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jf.a.a(android.graphics.Bitmap, sj.a, boolean):com.lowagie.text.o");
    }

    public static o b(InputStream inputStream, sj.a aVar, boolean z10) {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeStream(inputStream);
        } catch (Throwable th2) {
            th = th2;
            bitmap = null;
        }
        try {
            o a10 = a(bitmap, aVar, z10);
            if (bitmap != null) {
                bitmap.recycle();
            }
            return a10;
        } catch (Throwable th3) {
            th = th3;
            if (bitmap != null) {
                bitmap.recycle();
            }
            throw th;
        }
    }

    public static o c(String str, sj.a aVar, boolean z10) {
        Bitmap bitmap = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            bitmap = BitmapFactory.decodeStream(fileInputStream);
            o a10 = a(bitmap, aVar, z10);
            fileInputStream.close();
            return a10;
        } finally {
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
