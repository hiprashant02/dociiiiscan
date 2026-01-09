package com.bytedance.sdk.component.adexpress.LbE;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.box.androidsdk.content.models.BoxRepresentation;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;
/* loaded from: classes.dex */
public class KN {
    private static final byte[] Ry = Ry("VP8X");

    private static void LbE(ImageView imageView, byte[] bArr, int i10, int i11) {
        Bitmap Ry2 = new com.bytedance.sdk.component.QlQ.zJ.tU.Ry(i10, i11, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i10, i11).Ry(bArr);
        if (Ry2 != null) {
            imageView.setImageBitmap(Ry2);
        }
    }

    private static byte[] Ry(String str) {
        try {
            return str.getBytes(AuthenticationConstants.ENCODING_ASCII_STRING);
        } catch (UnsupportedEncodingException unused) {
            return new byte[1];
        }
    }

    public static void tU(ImageView imageView, byte[] bArr, int i10, int i11) {
        if (TextUtils.equals(BoxRepresentation.TYPE_PNG, com.bytedance.sdk.component.utils.jC.Ry(Arrays.copyOfRange(bArr, 0, com.bytedance.sdk.component.utils.jC.Ry())))) {
            zJ(imageView, bArr, i10, i11);
        } else {
            Ry(imageView, bArr, i10, i11);
        }
    }

    private static void zJ(ImageView imageView, byte[] bArr, int i10, int i11) {
        LbE(imageView, bArr, i10, i11);
    }

    public static void Ry(ImageView imageView, byte[] bArr, int i10, int i11) {
        ImageDecoder.Source createSource;
        Drawable decodeDrawable;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT >= 28) {
            createSource = ImageDecoder.createSource(wrap);
            try {
                decodeDrawable = ImageDecoder.decodeDrawable(createSource);
                imageView.setImageDrawable(decodeDrawable);
                return;
            } catch (IOException unused) {
                return;
            }
        }
        LbE(imageView, bArr, i10, i11);
    }

    public static boolean Ry(byte[] bArr, int i10) {
        boolean Ry2;
        int i11;
        try {
            Ry2 = Ry(bArr, i10 + 12, Ry);
            i11 = i10 + 20;
        } catch (Throwable unused) {
        }
        if (bArr.length <= i11) {
            return false;
        }
        return Ry2 && ((bArr[i11] & 2) == 2);
    }

    private static boolean Ry(byte[] bArr, int i10, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i10 > bArr.length) {
            return false;
        }
        for (int i11 = 0; i11 < bArr2.length; i11++) {
            if (bArr[i11 + i10] != bArr2[i11]) {
                return false;
            }
        }
        return true;
    }
}
