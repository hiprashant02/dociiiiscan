package com.sun.mail.util;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.OutputStream;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes3.dex */
public class QEncoderStream extends QPEncoderStream {
    private static String TEXT_SPECIALS = "=_?";
    private static String WORD_SPECIALS = "=_?\"#$%&'(),.:;<>@[\\]^`{|}~";
    private String specials;

    public QEncoderStream(OutputStream outputStream, boolean z10) {
        super(outputStream, Integer.MAX_VALUE);
        String str;
        if (z10) {
            str = WORD_SPECIALS;
        } else {
            str = TEXT_SPECIALS;
        }
        this.specials = str;
    }

    public static int encodedLength(byte[] bArr, boolean z10) {
        String str;
        if (z10) {
            str = WORD_SPECIALS;
        } else {
            str = TEXT_SPECIALS;
        }
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i11 >= 32 && i11 < 127 && str.indexOf(i11) < 0) {
                i10++;
            } else {
                i10 += 3;
            }
        }
        return i10;
    }

    @Override // com.sun.mail.util.QPEncoderStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) {
        int i11 = i10 & LoaderCallbackInterface.INIT_FAILED;
        if (i11 == 32) {
            output(95, false);
        } else if (i11 >= 32 && i11 < 127 && this.specials.indexOf(i11) < 0) {
            output(i11, false);
        } else {
            output(i11, true);
        }
    }
}
