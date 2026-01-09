package com.bytedance.sdk.component.utils;

import com.box.androidsdk.content.models.BoxRepresentation;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.nimbusds.jose.shaded.json.parser.JSONParserBase;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Collections;
/* loaded from: classes.dex */
public class jC {
    private static final int ISU;
    private static final byte[] KN;
    private static final byte[] LbE;
    private static final byte[] QlQ;
    private static final byte[] Ry;
    private static final byte[] tU;
    private static final byte[] zJ;

    static {
        byte[] bArr = {-1, -40, -1};
        Ry = bArr;
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, JSONParserBase.EOI, 10};
        tU = bArr2;
        byte[] bArr3 = {0, 0, 1, 0};
        zJ = bArr3;
        byte[] Ry2 = Ry("BM");
        LbE = Ry2;
        QlQ = Ry("GIF87a");
        KN = Ry("GIF89a");
        ISU = ((Integer) Collections.max(Arrays.asList(Integer.valueOf(bArr.length), Integer.valueOf(bArr2.length), Integer.valueOf(bArr3.length), Integer.valueOf(Ry2.length), 6))).intValue();
    }

    private static boolean KN(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = zJ;
        if (length >= bArr2.length && Ry(bArr, bArr2)) {
            return true;
        }
        return false;
    }

    private static boolean LbE(byte[] bArr) {
        if ((bArr.length >= 6 && Ry(bArr, QlQ)) || Ry(bArr, KN)) {
            return true;
        }
        return false;
    }

    private static boolean QlQ(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = LbE;
        if (length >= bArr2.length && Ry(bArr, bArr2)) {
            return true;
        }
        return false;
    }

    public static int Ry() {
        return ISU;
    }

    private static boolean tU(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = Ry;
        if (length >= bArr2.length && Ry(bArr, bArr2)) {
            return true;
        }
        return false;
    }

    private static boolean zJ(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = tU;
        if (length >= bArr2.length && Ry(bArr, bArr2)) {
            return true;
        }
        return false;
    }

    public static final String Ry(byte[] bArr) {
        return tU(bArr) ? "jpeg" : zJ(bArr) ? BoxRepresentation.TYPE_PNG : LbE(bArr) ? "gif" : QlQ(bArr) ? "bmp" : KN(bArr) ? "ico" : "other";
    }

    private static boolean Ry(byte[] bArr, byte[] bArr2) {
        return Ry(bArr, bArr2, 0);
    }

    private static boolean Ry(byte[] bArr, byte[] bArr2, int i10) {
        if (bArr2.length + i10 > bArr.length) {
            return false;
        }
        for (int i11 = 0; i11 < bArr2.length; i11++) {
            if (bArr[i10 + i11] != bArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    private static byte[] Ry(String str) {
        try {
            return str.getBytes(AuthenticationConstants.ENCODING_ASCII_STRING);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("ASCII not found!", e10);
        }
    }
}
