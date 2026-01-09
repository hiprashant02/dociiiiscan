package com.lowagie.text;

import com.inmobi.commons.core.configs.AdConfig;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: Jpeg.java */
/* loaded from: classes4.dex */
public class v extends o {

    /* renamed from: k0  reason: collision with root package name */
    public static final int[] f30191k0 = {192, 193, 194};

    /* renamed from: l0  reason: collision with root package name */
    public static final int[] f30192l0 = {195, 197, 198, 199, 200, 201, 202, 203, 205, 206, 207};

    /* renamed from: m0  reason: collision with root package name */
    public static final int[] f30193m0 = {Sdk$SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, Sdk$SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, 211, Sdk$SDKError.Reason.PLACEMENT_SLEEP_VALUE, Sdk$SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, Sdk$SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, Sdk$SDKError.Reason.AD_RESPONSE_EMPTY_VALUE, Sdk$SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 1};

    /* renamed from: n0  reason: collision with root package name */
    public static final byte[] f30194n0 = {74, 70, 73, 70, 0};

    /* renamed from: j0  reason: collision with root package name */
    private byte[][] f30195j0;

    public v(byte[] bArr) {
        super((URL) null);
        this.f28976v = bArr;
        this.U = bArr;
        f1();
    }

    private static int d1(InputStream inputStream) {
        return (inputStream.read() << 8) + inputStream.read();
    }

    private static int e1(int i10) {
        for (int i11 : f30191k0) {
            if (i10 == i11) {
                return 0;
            }
        }
        for (int i12 : f30193m0) {
            if (i10 == i12) {
                return 2;
            }
        }
        for (int i13 : f30192l0) {
            if (i10 == i13) {
                return 1;
            }
        }
        return -1;
    }

    private void f1() {
        InputStream byteArrayInputStream;
        String str;
        boolean z10;
        this.f28974t = 32;
        this.T = 1;
        InputStream inputStream = null;
        try {
            if (this.f28976v == null) {
                byteArrayInputStream = this.f28975u.openStream();
                try {
                    str = this.f28975u.toString();
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = byteArrayInputStream;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } else {
                byteArrayInputStream = new ByteArrayInputStream(this.f28976v);
                str = "Byte array";
            }
            if (byteArrayInputStream.read() == 255 && byteArrayInputStream.read() == 216) {
                boolean z11 = true;
                while (true) {
                    int read = byteArrayInputStream.read();
                    if (read >= 0) {
                        if (read == 255) {
                            int read2 = byteArrayInputStream.read();
                            if (z11 && read2 == 224) {
                                int d12 = d1(byteArrayInputStream);
                                if (d12 < 16) {
                                    n0.i(byteArrayInputStream, d12 - 2);
                                } else {
                                    int length = f30194n0.length;
                                    byte[] bArr = new byte[length];
                                    if (byteArrayInputStream.read(bArr) == length) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 < length) {
                                                if (bArr[i10] != f30194n0[i10]) {
                                                    z10 = false;
                                                    break;
                                                }
                                                i10++;
                                            } else {
                                                z10 = true;
                                                break;
                                            }
                                        }
                                        if (!z10) {
                                            n0.i(byteArrayInputStream, (d12 - 2) - length);
                                        } else {
                                            n0.i(byteArrayInputStream, 2);
                                            int read3 = byteArrayInputStream.read();
                                            int d13 = d1(byteArrayInputStream);
                                            int d14 = d1(byteArrayInputStream);
                                            if (read3 == 1) {
                                                this.W = d13;
                                                this.X = d14;
                                            } else if (read3 == 2) {
                                                this.W = (int) ((d13 * 2.54f) + 0.5f);
                                                this.X = (int) ((d14 * 2.54f) + 0.5f);
                                            }
                                            n0.i(byteArrayInputStream, ((d12 - 2) - length) - 7);
                                        }
                                    } else {
                                        throw new BadElementException(p003if.a.c("1.corrupted.jfif.marker", str));
                                    }
                                }
                            } else if (read2 == 238) {
                                int d15 = d1(byteArrayInputStream) - 2;
                                byte[] bArr2 = new byte[d15];
                                for (int i11 = 0; i11 < d15; i11++) {
                                    bArr2[i11] = (byte) byteArrayInputStream.read();
                                }
                                if (d15 >= 12 && new String(bArr2, 0, 5, StandardCharsets.ISO_8859_1).equals("Adobe")) {
                                    this.f28967a0 = true;
                                }
                            } else if (read2 == 226) {
                                int d16 = d1(byteArrayInputStream) - 2;
                                byte[] bArr3 = new byte[d16];
                                for (int i12 = 0; i12 < d16; i12++) {
                                    bArr3[i12] = (byte) byteArrayInputStream.read();
                                }
                                if (d16 >= 14 && new String(bArr3, 0, 11, StandardCharsets.ISO_8859_1).equals("ICC_PROFILE")) {
                                    int i13 = bArr3[12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                    int i14 = bArr3[13] & LoaderCallbackInterface.INIT_FAILED;
                                    if (i13 < 1) {
                                        i13 = 1;
                                    }
                                    if (i14 < 1) {
                                        i14 = 1;
                                    }
                                    if (this.f30195j0 == null) {
                                        this.f30195j0 = new byte[i14];
                                    }
                                    this.f30195j0[i13 - 1] = bArr3;
                                }
                            } else {
                                int e12 = e1(read2);
                                if (e12 == 0) {
                                    n0.i(byteArrayInputStream, 2);
                                    if (byteArrayInputStream.read() == 8) {
                                        float d17 = d1(byteArrayInputStream);
                                        this.F = d17;
                                        W(d17);
                                        float d18 = d1(byteArrayInputStream);
                                        this.E = d18;
                                        V(d18);
                                        this.Z = byteArrayInputStream.read();
                                        this.f28977w = 8;
                                        byteArrayInputStream.close();
                                        this.C = H();
                                        this.D = y();
                                        if (this.f30195j0 != null) {
                                            int i15 = 0;
                                            int i16 = 0;
                                            while (true) {
                                                byte[][] bArr4 = this.f30195j0;
                                                if (i15 < bArr4.length) {
                                                    byte[] bArr5 = bArr4[i15];
                                                    if (bArr5 == null) {
                                                        this.f30195j0 = null;
                                                        return;
                                                    } else {
                                                        i16 += bArr5.length - 14;
                                                        i15++;
                                                    }
                                                } else {
                                                    byte[] bArr6 = new byte[i16];
                                                    int i17 = 0;
                                                    for (byte[] bArr7 : bArr4) {
                                                        System.arraycopy(bArr7, 14, bArr6, i17, bArr7.length - 14);
                                                        i17 += bArr7.length - 14;
                                                    }
                                                    try {
                                                        c1(tj.a.b(bArr6));
                                                    } catch (Exception unused) {
                                                    }
                                                    this.f30195j0 = null;
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    } else {
                                        throw new BadElementException(p003if.a.c("1.must.have.8.bits.per.component", str));
                                    }
                                } else if (e12 != 1) {
                                    if (e12 != 2) {
                                        n0.i(byteArrayInputStream, d1(byteArrayInputStream) - 2);
                                    }
                                } else {
                                    throw new BadElementException(p003if.a.d("1.unsupported.jpeg.marker.2", str, String.valueOf(read2)));
                                }
                            }
                            z11 = false;
                        }
                    } else {
                        throw new IOException(p003if.a.a("premature.eof.while.reading.jpg"));
                    }
                }
            } else {
                throw new BadElementException(p003if.a.c("1.is.not.a.valid.jpeg.file", str));
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
