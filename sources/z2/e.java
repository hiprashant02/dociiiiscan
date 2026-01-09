package z2;

import android.graphics.Bitmap;
import android.util.Log;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import org.opencv.android.LoaderCallbackInterface;
import z2.a;
/* compiled from: StandardGifDecoder.java */
/* loaded from: classes.dex */
public class e implements a {

    /* renamed from: u  reason: collision with root package name */
    private static final String f55674u = "e";

    /* renamed from: a  reason: collision with root package name */
    private int[] f55675a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f55676b;

    /* renamed from: c  reason: collision with root package name */
    private final a.InterfaceC0762a f55677c;

    /* renamed from: d  reason: collision with root package name */
    private ByteBuffer f55678d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f55679e;

    /* renamed from: f  reason: collision with root package name */
    private short[] f55680f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f55681g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f55682h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f55683i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f55684j;

    /* renamed from: k  reason: collision with root package name */
    private int f55685k;

    /* renamed from: l  reason: collision with root package name */
    private c f55686l;

    /* renamed from: m  reason: collision with root package name */
    private Bitmap f55687m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f55688n;

    /* renamed from: o  reason: collision with root package name */
    private int f55689o;

    /* renamed from: p  reason: collision with root package name */
    private int f55690p;

    /* renamed from: q  reason: collision with root package name */
    private int f55691q;

    /* renamed from: r  reason: collision with root package name */
    private int f55692r;

    /* renamed from: s  reason: collision with root package name */
    private Boolean f55693s;

    /* renamed from: t  reason: collision with root package name */
    private Bitmap.Config f55694t;

    public e(a.InterfaceC0762a interfaceC0762a, c cVar, ByteBuffer byteBuffer, int i10) {
        this(interfaceC0762a);
        q(cVar, byteBuffer, i10);
    }

    private int i(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.f55690p + i10; i18++) {
            byte[] bArr = this.f55683i;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.f55675a[bArr[i18] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
            if (i19 != 0) {
                i13 += (i19 >> 24) & LoaderCallbackInterface.INIT_FAILED;
                i14 += (i19 >> 16) & LoaderCallbackInterface.INIT_FAILED;
                i15 += (i19 >> 8) & LoaderCallbackInterface.INIT_FAILED;
                i16 += i19 & LoaderCallbackInterface.INIT_FAILED;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.f55690p + i20; i21++) {
            byte[] bArr2 = this.f55683i;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.f55675a[bArr2[i21] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
            if (i22 != 0) {
                i13 += (i22 >> 24) & LoaderCallbackInterface.INIT_FAILED;
                i14 += (i22 >> 16) & LoaderCallbackInterface.INIT_FAILED;
                i15 += (i22 >> 8) & LoaderCallbackInterface.INIT_FAILED;
                i16 += i22 & LoaderCallbackInterface.INIT_FAILED;
                i17++;
            }
        }
        if (i17 == 0) {
            return 0;
        }
        return ((i13 / i17) << 24) | ((i14 / i17) << 16) | ((i15 / i17) << 8) | (i16 / i17);
    }

    private void j(b bVar) {
        boolean z10;
        boolean booleanValue;
        int i10;
        int i11;
        boolean z11;
        int i12;
        int i13;
        int i14;
        int[] iArr = this.f55684j;
        int i15 = bVar.f55649d;
        int i16 = this.f55690p;
        int i17 = i15 / i16;
        int i18 = bVar.f55647b / i16;
        int i19 = bVar.f55648c / i16;
        int i20 = bVar.f55646a / i16;
        if (this.f55685k == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i21 = this.f55692r;
        int i22 = this.f55691q;
        byte[] bArr = this.f55683i;
        int[] iArr2 = this.f55675a;
        Boolean bool = this.f55693s;
        int i23 = 8;
        int i24 = 0;
        int i25 = 0;
        int i26 = 1;
        while (i25 < i17) {
            Boolean bool2 = bool;
            if (bVar.f55650e) {
                if (i24 >= i17) {
                    int i27 = i26 + 1;
                    i10 = i17;
                    if (i27 != 2) {
                        if (i27 != 3) {
                            if (i27 == 4) {
                                i26 = i27;
                                i24 = 1;
                                i23 = 2;
                            }
                        } else {
                            i23 = 4;
                            i26 = i27;
                            i24 = 2;
                        }
                    } else {
                        i24 = 4;
                    }
                    i26 = i27;
                } else {
                    i10 = i17;
                }
                i11 = i24 + i23;
            } else {
                i10 = i17;
                i11 = i24;
                i24 = i25;
            }
            int i28 = i24 + i18;
            if (i16 == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (i28 < i22) {
                int i29 = i28 * i21;
                int i30 = i29 + i20;
                int i31 = i30 + i19;
                int i32 = i29 + i21;
                if (i32 < i31) {
                    i31 = i32;
                }
                i12 = i11;
                int i33 = i25 * i16 * bVar.f55648c;
                if (z11) {
                    int i34 = i30;
                    while (i34 < i31) {
                        int i35 = i18;
                        int i36 = iArr2[bArr[i33] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
                        if (i36 != 0) {
                            iArr[i34] = i36;
                        } else if (z10 && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i33 += i16;
                        i34++;
                        i18 = i35;
                    }
                } else {
                    i14 = i18;
                    int i37 = ((i31 - i30) * i16) + i33;
                    int i38 = i30;
                    while (true) {
                        i13 = i19;
                        if (i38 < i31) {
                            int i39 = i(i33, i37, bVar.f55648c);
                            if (i39 != 0) {
                                iArr[i38] = i39;
                            } else if (z10 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i33 += i16;
                            i38++;
                            i19 = i13;
                        }
                    }
                    bool = bool2;
                    i25++;
                    i18 = i14;
                    i17 = i10;
                    i19 = i13;
                    i24 = i12;
                }
            } else {
                i12 = i11;
            }
            i14 = i18;
            i13 = i19;
            bool = bool2;
            i25++;
            i18 = i14;
            i17 = i10;
            i19 = i13;
            i24 = i12;
        }
        Boolean bool3 = bool;
        if (this.f55693s == null) {
            if (bool3 == null) {
                booleanValue = false;
            } else {
                booleanValue = bool3.booleanValue();
            }
            this.f55693s = Boolean.valueOf(booleanValue);
        }
    }

    private void k(b bVar) {
        boolean z10;
        boolean z11;
        b bVar2 = bVar;
        int[] iArr = this.f55684j;
        int i10 = bVar2.f55649d;
        int i11 = bVar2.f55647b;
        int i12 = bVar2.f55648c;
        int i13 = bVar2.f55646a;
        if (this.f55685k == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i14 = this.f55692r;
        byte[] bArr = this.f55683i;
        int[] iArr2 = this.f55675a;
        int i15 = 0;
        byte b10 = -1;
        while (i15 < i10) {
            int i16 = (i15 + i11) * i14;
            int i17 = i16 + i13;
            int i18 = i17 + i12;
            int i19 = i16 + i14;
            if (i19 < i18) {
                i18 = i19;
            }
            int i20 = bVar2.f55648c * i15;
            int i21 = i17;
            while (i21 < i18) {
                byte b11 = bArr[i20];
                int i22 = i10;
                int i23 = b11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (i23 != b10) {
                    int i24 = iArr2[i23];
                    if (i24 != 0) {
                        iArr[i21] = i24;
                    } else {
                        b10 = b11;
                    }
                }
                i20++;
                i21++;
                i10 = i22;
            }
            i15++;
            bVar2 = bVar;
        }
        Boolean bool = this.f55693s;
        if ((bool != null && bool.booleanValue()) || (this.f55693s == null && z10 && b10 != -1)) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f55693s = Boolean.valueOf(z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l(b bVar) {
        int i10;
        int i11;
        short s10;
        e eVar = this;
        if (bVar != null) {
            eVar.f55678d.position(bVar.f55655j);
        }
        if (bVar == null) {
            c cVar = eVar.f55686l;
            i10 = cVar.f55662f;
            i11 = cVar.f55663g;
        } else {
            i10 = bVar.f55648c;
            i11 = bVar.f55649d;
        }
        int i12 = i10 * i11;
        byte[] bArr = eVar.f55683i;
        if (bArr == null || bArr.length < i12) {
            eVar.f55683i = eVar.f55677c.b(i12);
        }
        byte[] bArr2 = eVar.f55683i;
        if (eVar.f55680f == null) {
            eVar.f55680f = new short[4096];
        }
        short[] sArr = eVar.f55680f;
        if (eVar.f55681g == null) {
            eVar.f55681g = new byte[4096];
        }
        byte[] bArr3 = eVar.f55681g;
        if (eVar.f55682h == null) {
            eVar.f55682h = new byte[4097];
        }
        byte[] bArr4 = eVar.f55682h;
        int p10 = p();
        int i13 = 1 << p10;
        int i14 = i13 + 1;
        int i15 = i13 + 2;
        int i16 = p10 + 1;
        int i17 = (1 << i16) - 1;
        int i18 = 0;
        for (int i19 = 0; i19 < i13; i19++) {
            sArr[i19] = 0;
            bArr3[i19] = (byte) i19;
        }
        byte[] bArr5 = eVar.f55679e;
        int i20 = i16;
        int i21 = i15;
        int i22 = i17;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i30 = -1;
        while (true) {
            if (i18 >= i12) {
                break;
            }
            if (i23 == 0) {
                i23 = o();
                if (i23 <= 0) {
                    eVar.f55689o = 3;
                    break;
                }
                i24 = 0;
            }
            i26 += (bArr5[i24] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i25;
            i24++;
            i23--;
            int i31 = i25 + 8;
            int i32 = i21;
            int i33 = i20;
            int i34 = i30;
            int i35 = i16;
            int i36 = i28;
            while (true) {
                if (i31 >= i33) {
                    int i37 = i15;
                    int i38 = i26 & i22;
                    i26 >>= i33;
                    i31 -= i33;
                    if (i38 == i13) {
                        i22 = i17;
                        i33 = i35;
                        i32 = i37;
                        i15 = i32;
                        i34 = -1;
                    } else if (i38 == i14) {
                        i25 = i31;
                        i28 = i36;
                        i21 = i32;
                        i16 = i35;
                        i15 = i37;
                        i30 = i34;
                        i20 = i33;
                        eVar = this;
                        break;
                    } else if (i34 == -1) {
                        bArr2[i27] = bArr3[i38];
                        i27++;
                        i18++;
                        i34 = i38;
                        i36 = i34;
                        i15 = i37;
                        i31 = i31;
                    } else {
                        if (i38 >= i32) {
                            bArr4[i29] = (byte) i36;
                            i29++;
                            s10 = i34;
                        } else {
                            s10 = i38;
                        }
                        while (s10 >= i13) {
                            bArr4[i29] = bArr3[s10];
                            i29++;
                            s10 = sArr[s10];
                        }
                        i36 = bArr3[s10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        byte b10 = (byte) i36;
                        bArr2[i27] = b10;
                        while (true) {
                            i27++;
                            i18++;
                            if (i29 <= 0) {
                                break;
                            }
                            i29--;
                            bArr2[i27] = bArr4[i29];
                        }
                        byte[] bArr6 = bArr4;
                        if (i32 < 4096) {
                            sArr[i32] = (short) i34;
                            bArr3[i32] = b10;
                            i32++;
                            if ((i32 & i22) == 0 && i32 < 4096) {
                                i33++;
                                i22 += i32;
                            }
                        }
                        i34 = i38;
                        i15 = i37;
                        i31 = i31;
                        bArr4 = bArr6;
                    }
                } else {
                    i30 = i34;
                    i21 = i32;
                    i25 = i31;
                    eVar = this;
                    i28 = i36;
                    i16 = i35;
                    i20 = i33;
                    break;
                }
            }
        }
        Arrays.fill(bArr2, i27, i12, (byte) 0);
    }

    private Bitmap n() {
        Bitmap.Config config;
        Boolean bool = this.f55693s;
        if (bool != null && !bool.booleanValue()) {
            config = this.f55694t;
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap c10 = this.f55677c.c(this.f55692r, this.f55691q, config);
        c10.setHasAlpha(true);
        return c10;
    }

    private int o() {
        int p10 = p();
        if (p10 <= 0) {
            return p10;
        }
        ByteBuffer byteBuffer = this.f55678d;
        byteBuffer.get(this.f55679e, 0, Math.min(p10, byteBuffer.remaining()));
        return p10;
    }

    private int p() {
        return this.f55678d.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private Bitmap r(b bVar, b bVar2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.f55684j;
        int i12 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f55687m;
            if (bitmap2 != null) {
                this.f55677c.a(bitmap2);
            }
            this.f55687m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f55652g == 3 && this.f55687m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i11 = bVar2.f55652g) > 0) {
            if (i11 == 2) {
                if (!bVar.f55651f) {
                    c cVar = this.f55686l;
                    int i13 = cVar.f55668l;
                    if (bVar.f55656k == null || cVar.f55666j != bVar.f55653h) {
                        i12 = i13;
                    }
                }
                int i14 = bVar2.f55649d;
                int i15 = this.f55690p;
                int i16 = i14 / i15;
                int i17 = bVar2.f55647b / i15;
                int i18 = bVar2.f55648c / i15;
                int i19 = bVar2.f55646a / i15;
                int i20 = this.f55692r;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.f55692r;
                }
            } else if (i11 == 3 && (bitmap = this.f55687m) != null) {
                int i25 = this.f55692r;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.f55691q);
            }
        }
        l(bVar);
        if (!bVar.f55650e && this.f55690p == 1) {
            k(bVar);
        } else {
            j(bVar);
        }
        if (this.f55688n && ((i10 = bVar.f55652g) == 0 || i10 == 1)) {
            if (this.f55687m == null) {
                this.f55687m = n();
            }
            Bitmap bitmap3 = this.f55687m;
            int i26 = this.f55692r;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.f55691q);
        }
        Bitmap n10 = n();
        int i27 = this.f55692r;
        n10.setPixels(iArr, 0, i27, 0, 0, i27, this.f55691q);
        return n10;
    }

    @Override // z2.a
    public int a() {
        return this.f55678d.limit() + this.f55683i.length + (this.f55684j.length * 4);
    }

    @Override // z2.a
    public synchronized Bitmap b() {
        b bVar;
        if (this.f55686l.f55659c <= 0 || this.f55685k < 0) {
            String str = f55674u;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.f55686l.f55659c + ", framePointer=" + this.f55685k);
            }
            this.f55689o = 1;
        }
        int i10 = this.f55689o;
        if (i10 != 1 && i10 != 2) {
            this.f55689o = 0;
            if (this.f55679e == null) {
                this.f55679e = this.f55677c.b(LoaderCallbackInterface.INIT_FAILED);
            }
            b bVar2 = this.f55686l.f55661e.get(this.f55685k);
            int i11 = this.f55685k - 1;
            if (i11 >= 0) {
                bVar = this.f55686l.f55661e.get(i11);
            } else {
                bVar = null;
            }
            int[] iArr = bVar2.f55656k;
            if (iArr == null) {
                iArr = this.f55686l.f55657a;
            }
            this.f55675a = iArr;
            if (iArr == null) {
                String str2 = f55674u;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.f55685k);
                }
                this.f55689o = 1;
                return null;
            }
            if (bVar2.f55651f) {
                System.arraycopy(iArr, 0, this.f55676b, 0, iArr.length);
                int[] iArr2 = this.f55676b;
                this.f55675a = iArr2;
                iArr2[bVar2.f55653h] = 0;
                if (bVar2.f55652g == 2 && this.f55685k == 0) {
                    this.f55693s = Boolean.TRUE;
                }
            }
            return r(bVar2, bVar);
        }
        String str3 = f55674u;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.f55689o);
        }
        return null;
    }

    @Override // z2.a
    public void c() {
        this.f55685k = (this.f55685k + 1) % this.f55686l.f55659c;
    }

    @Override // z2.a
    public void clear() {
        this.f55686l = null;
        byte[] bArr = this.f55683i;
        if (bArr != null) {
            this.f55677c.e(bArr);
        }
        int[] iArr = this.f55684j;
        if (iArr != null) {
            this.f55677c.f(iArr);
        }
        Bitmap bitmap = this.f55687m;
        if (bitmap != null) {
            this.f55677c.a(bitmap);
        }
        this.f55687m = null;
        this.f55678d = null;
        this.f55693s = null;
        byte[] bArr2 = this.f55679e;
        if (bArr2 != null) {
            this.f55677c.e(bArr2);
        }
    }

    @Override // z2.a
    public int d() {
        return this.f55686l.f55659c;
    }

    @Override // z2.a
    public void e(Bitmap.Config config) {
        if (config != Bitmap.Config.ARGB_8888 && config != Bitmap.Config.RGB_565) {
            throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
        }
        this.f55694t = config;
    }

    @Override // z2.a
    public int f() {
        int i10;
        if (this.f55686l.f55659c > 0 && (i10 = this.f55685k) >= 0) {
            return m(i10);
        }
        return 0;
    }

    @Override // z2.a
    public void g() {
        this.f55685k = -1;
    }

    @Override // z2.a
    public ByteBuffer getData() {
        return this.f55678d;
    }

    @Override // z2.a
    public int h() {
        return this.f55685k;
    }

    public int m(int i10) {
        if (i10 >= 0) {
            c cVar = this.f55686l;
            if (i10 < cVar.f55659c) {
                return cVar.f55661e.get(i10).f55654i;
            }
        }
        return -1;
    }

    public synchronized void q(c cVar, ByteBuffer byteBuffer, int i10) {
        if (i10 > 0) {
            int highestOneBit = Integer.highestOneBit(i10);
            this.f55689o = 0;
            this.f55686l = cVar;
            this.f55685k = -1;
            ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f55678d = asReadOnlyBuffer;
            asReadOnlyBuffer.position(0);
            this.f55678d.order(ByteOrder.LITTLE_ENDIAN);
            this.f55688n = false;
            Iterator<b> it2 = cVar.f55661e.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (it2.next().f55652g == 3) {
                    this.f55688n = true;
                    break;
                }
            }
            this.f55690p = highestOneBit;
            int i11 = cVar.f55662f;
            this.f55692r = i11 / highestOneBit;
            int i12 = cVar.f55663g;
            this.f55691q = i12 / highestOneBit;
            this.f55683i = this.f55677c.b(i11 * i12);
            this.f55684j = this.f55677c.d(this.f55692r * this.f55691q);
        } else {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
        }
    }

    public e(a.InterfaceC0762a interfaceC0762a) {
        this.f55676b = new int[256];
        this.f55694t = Bitmap.Config.ARGB_8888;
        this.f55677c = interfaceC0762a;
        this.f55686l = new c();
    }
}
