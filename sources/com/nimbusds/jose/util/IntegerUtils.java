package com.nimbusds.jose.util;

import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes2.dex */
public class IntegerUtils {
    private IntegerUtils() {
    }

    public static byte[] toBytes(int i10) {
        return new byte[]{(byte) (i10 >>> 24), (byte) ((i10 >>> 16) & LoaderCallbackInterface.INIT_FAILED), (byte) ((i10 >>> 8) & LoaderCallbackInterface.INIT_FAILED), (byte) (i10 & LoaderCallbackInterface.INIT_FAILED)};
    }
}
