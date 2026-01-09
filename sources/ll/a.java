package ll;

import com.inmobi.commons.core.configs.AdConfig;
import kotlin.jvm.internal.r;
import okio.e;
import okio.g0;
import okio.t;
import okio.y;
/* compiled from: Buffer.kt */
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a */
    private static final byte[] f48570a = g0.a("0123456789abcdef");

    public static final e.a a(e eVar, e.a unsafeCursor) {
        boolean z10;
        r.g(eVar, "<this>");
        r.g(unsafeCursor, "unsafeCursor");
        e.a g10 = okio.b.g(unsafeCursor);
        if (g10.f49601a == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            g10.f49601a = eVar;
            g10.f49602b = true;
            return g10;
        }
        throw new IllegalStateException("already attached to a buffer".toString());
    }

    public static final byte[] b() {
        return f48570a;
    }

    public static final boolean c(y segment, int i10, byte[] bytes, int i11, int i12) {
        r.g(segment, "segment");
        r.g(bytes, "bytes");
        int i13 = segment.f49658c;
        byte[] bArr = segment.f49656a;
        while (i11 < i12) {
            if (i10 == i13) {
                segment = segment.f49661f;
                r.d(segment);
                byte[] bArr2 = segment.f49656a;
                bArr = bArr2;
                i10 = segment.f49657b;
                i13 = segment.f49658c;
            }
            if (bArr[i10] != bytes[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public static final String d(e eVar, long j10) {
        r.g(eVar, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (eVar.u(j11) == 13) {
                String s02 = eVar.s0(j11);
                eVar.skip(2L);
                return s02;
            }
        }
        String s03 = eVar.s0(j10);
        eVar.skip(1L);
        return s03;
    }

    public static final int e(e eVar, t options, boolean z10) {
        int i10;
        int i11;
        boolean z11;
        int i12;
        int i13;
        y yVar;
        r.g(eVar, "<this>");
        r.g(options, "options");
        y yVar2 = eVar.f49599a;
        if (yVar2 == null) {
            if (z10) {
                return -2;
            }
            return -1;
        }
        byte[] bArr = yVar2.f49656a;
        int i14 = yVar2.f49657b;
        int i15 = yVar2.f49658c;
        int[] h10 = options.h();
        y yVar3 = yVar2;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int i19 = h10[i17];
            int i20 = i18 + 1;
            int i21 = h10[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (yVar3 == null) {
                break;
            }
            if (i19 < 0) {
                int i22 = i20 + (i19 * (-1));
                while (true) {
                    int i23 = i14 + 1;
                    int i24 = i20 + 1;
                    if ((bArr[i14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != h10[i20]) {
                        return i16;
                    }
                    if (i24 == i22) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i23 == i15) {
                        r.d(yVar3);
                        y yVar4 = yVar3.f49661f;
                        r.d(yVar4);
                        i13 = yVar4.f49657b;
                        byte[] bArr2 = yVar4.f49656a;
                        i12 = yVar4.f49658c;
                        if (yVar4 == yVar2) {
                            if (!z11) {
                                break loop0;
                            }
                            bArr = bArr2;
                            yVar = null;
                        } else {
                            yVar = yVar4;
                            bArr = bArr2;
                        }
                    } else {
                        y yVar5 = yVar3;
                        i12 = i15;
                        i13 = i23;
                        yVar = yVar5;
                    }
                    if (z11) {
                        i11 = h10[i24];
                        i10 = i13;
                        i15 = i12;
                        yVar3 = yVar;
                        break;
                    }
                    i14 = i13;
                    i15 = i12;
                    i20 = i24;
                    yVar3 = yVar;
                }
            } else {
                i10 = i14 + 1;
                int i25 = bArr[i14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                int i26 = i20 + i19;
                while (i20 != i26) {
                    if (i25 == h10[i20]) {
                        i11 = h10[i20 + i19];
                        if (i10 == i15) {
                            yVar3 = yVar3.f49661f;
                            r.d(yVar3);
                            i10 = yVar3.f49657b;
                            bArr = yVar3.f49656a;
                            i15 = yVar3.f49658c;
                            if (yVar3 == yVar2) {
                                yVar3 = null;
                            }
                        }
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            if (i11 >= 0) {
                return i11;
            }
            i17 = -i11;
            i14 = i10;
        }
        if (z10) {
            return -2;
        }
        return i16;
    }

    public static /* synthetic */ int f(e eVar, t tVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return e(eVar, tVar, z10);
    }
}
