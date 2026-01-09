package he;

import com.inmobi.commons.core.configs.AdConfig;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: BitSource.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f44480a;

    /* renamed from: b  reason: collision with root package name */
    private int f44481b;

    /* renamed from: c  reason: collision with root package name */
    private int f44482c;

    public c(byte[] bArr) {
        this.f44480a = bArr;
    }

    public int a() {
        return ((this.f44480a.length - this.f44481b) * 8) - this.f44482c;
    }

    public int b() {
        return this.f44482c;
    }

    public int c() {
        return this.f44481b;
    }

    public int d(int i10) {
        int i11;
        if (i10 > 0 && i10 <= 32 && i10 <= a()) {
            int i12 = this.f44482c;
            int i13 = 0;
            if (i12 > 0) {
                int i14 = 8 - i12;
                if (i10 < i14) {
                    i11 = i10;
                } else {
                    i11 = i14;
                }
                int i15 = i14 - i11;
                byte[] bArr = this.f44480a;
                int i16 = this.f44481b;
                int i17 = (((LoaderCallbackInterface.INIT_FAILED >> (8 - i11)) << i15) & bArr[i16]) >> i15;
                i10 -= i11;
                int i18 = i12 + i11;
                this.f44482c = i18;
                if (i18 == 8) {
                    this.f44482c = 0;
                    this.f44481b = i16 + 1;
                }
                i13 = i17;
            }
            if (i10 > 0) {
                while (i10 >= 8) {
                    int i19 = i13 << 8;
                    byte[] bArr2 = this.f44480a;
                    int i20 = this.f44481b;
                    i13 = (bArr2[i20] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i19;
                    this.f44481b = i20 + 1;
                    i10 -= 8;
                }
                if (i10 > 0) {
                    int i21 = 8 - i10;
                    int i22 = (i13 << i10) | ((((LoaderCallbackInterface.INIT_FAILED >> i21) << i21) & this.f44480a[this.f44481b]) >> i21);
                    this.f44482c += i10;
                    return i22;
                }
                return i13;
            }
            return i13;
        }
        throw new IllegalArgumentException(String.valueOf(i10));
    }
}
