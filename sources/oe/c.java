package oe;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.inmobi.commons.core.configs.AdConfig;
import he.d;
import java.util.Map;
/* compiled from: Decoder.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final je.c f49541a = new je.c(je.a.f47137o);

    private void a(byte[] bArr, int i10, int i11, int i12, int i13) {
        int i14;
        int i15 = i11 + i12;
        if (i13 == 0) {
            i14 = 1;
        } else {
            i14 = 2;
        }
        int[] iArr = new int[i15 / i14];
        for (int i16 = 0; i16 < i15; i16++) {
            if (i13 == 0 || i16 % 2 == i13 - 1) {
                iArr[i16 / i14] = bArr[i16 + i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            }
        }
        try {
            this.f49541a.a(iArr, i12 / i14);
            for (int i17 = 0; i17 < i11; i17++) {
                if (i13 == 0 || i17 % 2 == i13 - 1) {
                    bArr[i17 + i10] = (byte) iArr[i17 / i14];
                }
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.a();
        }
    }

    public d b(he.b bVar, Map<DecodeHintType, ?> map) {
        byte[] bArr;
        byte[] a10 = new a(bVar).a();
        a(a10, 0, 10, 10, 0);
        int i10 = a10[0] & 15;
        if (i10 != 2 && i10 != 3 && i10 != 4) {
            if (i10 == 5) {
                a(a10, 20, 68, 56, 1);
                a(a10, 20, 68, 56, 2);
                bArr = new byte[78];
            } else {
                throw FormatException.a();
            }
        } else {
            a(a10, 20, 84, 40, 1);
            a(a10, 20, 84, 40, 2);
            bArr = new byte[94];
        }
        System.arraycopy(a10, 0, bArr, 0, 10);
        System.arraycopy(a10, 20, bArr, 10, bArr.length - 10);
        return b.a(bArr, i10);
    }
}
