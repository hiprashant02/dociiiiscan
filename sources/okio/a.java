package okio;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import okio.h;
/* compiled from: Base64.kt */
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f49588a;

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f49589b;

    static {
        h.a aVar = h.f49610d;
        f49588a = aVar.d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").f();
        f49589b = aVar.d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").f();
    }

    public static final byte[] a(String str) {
        boolean z10;
        boolean z11;
        int i10;
        char charAt;
        kotlin.jvm.internal.r.g(str, "<this>");
        int length = str.length();
        while (length > 0 && ((charAt = str.charAt(length - 1)) == '=' || charAt == '\n' || charAt == '\r' || charAt == ' ' || charAt == '\t')) {
            length--;
        }
        int i11 = (int) ((length * 6) / 8);
        byte[] bArr = new byte[i11];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            boolean z12 = true;
            if (i12 < length) {
                char charAt2 = str.charAt(i12);
                if ('A' <= charAt2 && charAt2 < '[') {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i10 = charAt2 - 'A';
                } else {
                    if ('a' <= charAt2 && charAt2 < '{') {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        i10 = charAt2 - 'G';
                    } else {
                        if (('0' > charAt2 || charAt2 >= ':') ? false : false) {
                            i10 = charAt2 + 4;
                        } else if (charAt2 != '+' && charAt2 != '-') {
                            if (charAt2 != '/' && charAt2 != '_') {
                                if (charAt2 != '\n' && charAt2 != '\r' && charAt2 != ' ' && charAt2 != '\t') {
                                    return null;
                                }
                                i12++;
                            } else {
                                i10 = 63;
                            }
                        } else {
                            i10 = 62;
                        }
                    }
                }
                i14 = (i14 << 6) | i10;
                i13++;
                if (i13 % 4 == 0) {
                    int i16 = i15 + 1;
                    bArr[i15] = (byte) (i14 >> 16);
                    int i17 = i16 + 1;
                    bArr[i16] = (byte) (i14 >> 8);
                    bArr[i17] = (byte) i14;
                    i15 = i17 + 1;
                }
                i12++;
            } else {
                int i18 = i13 % 4;
                if (i18 == 1) {
                    return null;
                }
                if (i18 != 2) {
                    if (i18 == 3) {
                        int i19 = i14 << 6;
                        int i20 = i15 + 1;
                        bArr[i15] = (byte) (i19 >> 16);
                        i15 = i20 + 1;
                        bArr[i20] = (byte) (i19 >> 8);
                    }
                } else {
                    bArr[i15] = (byte) ((i14 << 12) >> 16);
                    i15++;
                }
                if (i15 == i11) {
                    return bArr;
                }
                byte[] copyOf = Arrays.copyOf(bArr, i15);
                kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
                return copyOf;
            }
        }
    }

    public static final String b(byte[] bArr, byte[] map) {
        kotlin.jvm.internal.r.g(bArr, "<this>");
        kotlin.jvm.internal.r.g(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            int i13 = i12 + 1;
            byte b11 = bArr[i12];
            int i14 = i13 + 1;
            byte b12 = bArr[i13];
            int i15 = i11 + 1;
            bArr2[i11] = map[(b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2];
            int i16 = i15 + 1;
            bArr2[i15] = map[((b10 & 3) << 4) | ((b11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4)];
            int i17 = i16 + 1;
            bArr2[i16] = map[((b11 & 15) << 2) | ((b12 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 6)];
            i11 = i17 + 1;
            bArr2[i17] = map[b12 & 63];
            i10 = i14;
        }
        int length2 = bArr.length - length;
        if (length2 != 1) {
            if (length2 == 2) {
                int i18 = i10 + 1;
                byte b13 = bArr[i10];
                byte b14 = bArr[i18];
                int i19 = i11 + 1;
                bArr2[i11] = map[(b13 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2];
                int i20 = i19 + 1;
                bArr2[i19] = map[((b13 & 3) << 4) | ((b14 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4)];
                bArr2[i20] = map[(b14 & 15) << 2];
                bArr2[i20 + 1] = 61;
            }
        } else {
            byte b15 = bArr[i10];
            int i21 = i11 + 1;
            bArr2[i11] = map[(b15 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2];
            int i22 = i21 + 1;
            bArr2[i21] = map[(b15 & 3) << 4];
            bArr2[i22] = 61;
            bArr2[i22 + 1] = 61;
        }
        return g0.b(bArr2);
    }

    public static /* synthetic */ String c(byte[] bArr, byte[] bArr2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bArr2 = f49588a;
        }
        return b(bArr, bArr2);
    }
}
