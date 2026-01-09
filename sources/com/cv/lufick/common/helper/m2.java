package com.cv.lufick.common.helper;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.cv.lufick.common.exceptions.DSException;
import java.io.File;
import java.io.InputStream;
/* compiled from: ImageValidator.java */
/* loaded from: classes2.dex */
public class m2 {
    public static String a(Uri uri) {
        InputStream openInputStream = c.d().getContentResolver().openInputStream(uri);
        if (openInputStream != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options);
                if (options.outWidth > 0 && options.outHeight > 0) {
                    e0.T(decodeStream);
                    return options.outMimeType;
                }
                throw DSException.m(false);
            } finally {
                w4.q(openInputStream);
            }
        }
        throw DSException.g(null);
    }

    public static boolean b(File file) {
        Bitmap bitmap = null;
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                bitmap = BitmapFactory.decodeFile(file.getPath(), options);
                if (w4.L(options.outMimeType, "image/png")) {
                    return true;
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            e0.T(bitmap);
            return false;
        } finally {
            e0.T(bitmap);
        }
    }
}
