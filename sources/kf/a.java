package kf;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.lowagie.text.pdf.e;
import com.nimbusds.jose.shaded.json.parser.JSONParser;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: CCITTG4Encoder.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: p  reason: collision with root package name */
    private static byte[] f47725p = {8, 7, 6, 6, 5, 5, 5, 5, 4, 4, 4, 4, 4, 4, 4, 4, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: q  reason: collision with root package name */
    private static byte[] f47726q = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 7, 8};

    /* renamed from: a  reason: collision with root package name */
    private int f47727a;

    /* renamed from: b  reason: collision with root package name */
    private int f47728b;

    /* renamed from: d  reason: collision with root package name */
    private int f47730d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f47731e;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f47733g;

    /* renamed from: h  reason: collision with root package name */
    private int f47734h;

    /* renamed from: i  reason: collision with root package name */
    private int f47735i;

    /* renamed from: c  reason: collision with root package name */
    private int f47729c = 8;

    /* renamed from: f  reason: collision with root package name */
    private e f47732f = new e(1024);

    /* renamed from: j  reason: collision with root package name */
    private int[][] f47736j = {new int[]{8, 53, 0}, new int[]{6, 7, 1}, new int[]{4, 7, 2}, new int[]{4, 8, 3}, new int[]{4, 11, 4}, new int[]{4, 12, 5}, new int[]{4, 14, 6}, new int[]{4, 15, 7}, new int[]{5, 19, 8}, new int[]{5, 20, 9}, new int[]{5, 7, 10}, new int[]{5, 8, 11}, new int[]{6, 8, 12}, new int[]{6, 3, 13}, new int[]{6, 52, 14}, new int[]{6, 53, 15}, new int[]{6, 42, 16}, new int[]{6, 43, 17}, new int[]{7, 39, 18}, new int[]{7, 12, 19}, new int[]{7, 8, 20}, new int[]{7, 23, 21}, new int[]{7, 3, 22}, new int[]{7, 4, 23}, new int[]{7, 40, 24}, new int[]{7, 43, 25}, new int[]{7, 19, 26}, new int[]{7, 36, 27}, new int[]{7, 24, 28}, new int[]{8, 2, 29}, new int[]{8, 3, 30}, new int[]{8, 26, 31}, new int[]{8, 27, 32}, new int[]{8, 18, 33}, new int[]{8, 19, 34}, new int[]{8, 20, 35}, new int[]{8, 21, 36}, new int[]{8, 22, 37}, new int[]{8, 23, 38}, new int[]{8, 40, 39}, new int[]{8, 41, 40}, new int[]{8, 42, 41}, new int[]{8, 43, 42}, new int[]{8, 44, 43}, new int[]{8, 45, 44}, new int[]{8, 4, 45}, new int[]{8, 5, 46}, new int[]{8, 10, 47}, new int[]{8, 11, 48}, new int[]{8, 82, 49}, new int[]{8, 83, 50}, new int[]{8, 84, 51}, new int[]{8, 85, 52}, new int[]{8, 36, 53}, new int[]{8, 37, 54}, new int[]{8, 88, 55}, new int[]{8, 89, 56}, new int[]{8, 90, 57}, new int[]{8, 91, 58}, new int[]{8, 74, 59}, new int[]{8, 75, 60}, new int[]{8, 50, 61}, new int[]{8, 51, 62}, new int[]{8, 52, 63}, new int[]{5, 27, 64}, new int[]{5, 18, 128}, new int[]{6, 23, 192}, new int[]{7, 55, 256}, new int[]{8, 54, Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE}, new int[]{8, 55, 384}, new int[]{8, 100, 448}, new int[]{8, 101, 512}, new int[]{8, 104, 576}, new int[]{8, 103, 640}, new int[]{9, 204, IronSourceError.ERROR_NT_LOAD_PLACEMENT_CAPPED}, new int[]{9, 205, 768}, new int[]{9, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, 832}, new int[]{9, 211, 896}, new int[]{9, Sdk$SDKError.Reason.PLACEMENT_SLEEP_VALUE, JSONParser.MODE_JSON_SIMPLE}, new int[]{9, Sdk$SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 1024}, new int[]{9, Sdk$SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 1088}, new int[]{9, Sdk$SDKError.Reason.AD_RESPONSE_EMPTY_VALUE, 1152}, new int[]{9, Sdk$SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 1216}, new int[]{9, Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 1280}, new int[]{9, Sdk$SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 1344}, new int[]{9, Sdk$SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 1408}, new int[]{9, 152, 1472}, new int[]{9, 153, 1536}, new int[]{9, 154, IronSourceConstants.RV_OPERATIONAL_LOAD_AD}, new int[]{6, 24, 1664}, new int[]{9, 155, 1728}, new int[]{11, 8, 1792}, new int[]{11, 12, 1856}, new int[]{11, 13, 1920}, new int[]{12, 18, 1984}, new int[]{12, 19, 2048}, new int[]{12, 20, IronSourceConstants.IS_CALLBACK_AD_DISPLAYED}, new int[]{12, 21, 2176}, new int[]{12, 22, 2240}, new int[]{12, 23, IronSourceConstants.IS_AD_UNIT_CAPPED}, new int[]{12, 28, 2368}, new int[]{12, 29, 2432}, new int[]{12, 30, 2496}, new int[]{12, 31, 2560}, new int[]{12, 1, -1}, new int[]{9, 1, -2}, new int[]{10, 1, -2}, new int[]{11, 1, -2}, new int[]{12, 0, -2}};

    /* renamed from: k  reason: collision with root package name */
    private int[][] f47737k = {new int[]{10, 55, 0}, new int[]{3, 2, 1}, new int[]{2, 3, 2}, new int[]{2, 2, 3}, new int[]{3, 3, 4}, new int[]{4, 3, 5}, new int[]{4, 2, 6}, new int[]{5, 3, 7}, new int[]{6, 5, 8}, new int[]{6, 4, 9}, new int[]{7, 4, 10}, new int[]{7, 5, 11}, new int[]{7, 7, 12}, new int[]{8, 4, 13}, new int[]{8, 7, 14}, new int[]{9, 24, 15}, new int[]{10, 23, 16}, new int[]{10, 24, 17}, new int[]{10, 8, 18}, new int[]{11, 103, 19}, new int[]{11, 104, 20}, new int[]{11, 108, 21}, new int[]{11, 55, 22}, new int[]{11, 40, 23}, new int[]{11, 23, 24}, new int[]{11, 24, 25}, new int[]{12, 202, 26}, new int[]{12, 203, 27}, new int[]{12, 204, 28}, new int[]{12, 205, 29}, new int[]{12, 104, 30}, new int[]{12, 105, 31}, new int[]{12, 106, 32}, new int[]{12, 107, 33}, new int[]{12, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, 34}, new int[]{12, 211, 35}, new int[]{12, Sdk$SDKError.Reason.PLACEMENT_SLEEP_VALUE, 36}, new int[]{12, Sdk$SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 37}, new int[]{12, Sdk$SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 38}, new int[]{12, Sdk$SDKError.Reason.AD_RESPONSE_EMPTY_VALUE, 39}, new int[]{12, 108, 40}, new int[]{12, 109, 41}, new int[]{12, Sdk$SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 42}, new int[]{12, Sdk$SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 43}, new int[]{12, 84, 44}, new int[]{12, 85, 45}, new int[]{12, 86, 46}, new int[]{12, 87, 47}, new int[]{12, 100, 48}, new int[]{12, 101, 49}, new int[]{12, 82, 50}, new int[]{12, 83, 51}, new int[]{12, 36, 52}, new int[]{12, 55, 53}, new int[]{12, 56, 54}, new int[]{12, 39, 55}, new int[]{12, 40, 56}, new int[]{12, 88, 57}, new int[]{12, 89, 58}, new int[]{12, 43, 59}, new int[]{12, 44, 60}, new int[]{12, 90, 61}, new int[]{12, 102, 62}, new int[]{12, 103, 63}, new int[]{10, 15, 64}, new int[]{12, 200, 128}, new int[]{12, 201, 192}, new int[]{12, 91, 256}, new int[]{12, 51, Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE}, new int[]{12, 52, 384}, new int[]{12, 53, 448}, new int[]{13, 108, 512}, new int[]{13, 109, 576}, new int[]{13, 74, 640}, new int[]{13, 75, IronSourceError.ERROR_NT_LOAD_PLACEMENT_CAPPED}, new int[]{13, 76, 768}, new int[]{13, 77, 832}, new int[]{13, 114, 896}, new int[]{13, 115, JSONParser.MODE_JSON_SIMPLE}, new int[]{13, 116, 1024}, new int[]{13, 117, 1088}, new int[]{13, 118, 1152}, new int[]{13, 119, 1216}, new int[]{13, 82, 1280}, new int[]{13, 83, 1344}, new int[]{13, 84, 1408}, new int[]{13, 85, 1472}, new int[]{13, 90, 1536}, new int[]{13, 91, IronSourceConstants.RV_OPERATIONAL_LOAD_AD}, new int[]{13, 100, 1664}, new int[]{13, 101, 1728}, new int[]{11, 8, 1792}, new int[]{11, 12, 1856}, new int[]{11, 13, 1920}, new int[]{12, 18, 1984}, new int[]{12, 19, 2048}, new int[]{12, 20, IronSourceConstants.IS_CALLBACK_AD_DISPLAYED}, new int[]{12, 21, 2176}, new int[]{12, 22, 2240}, new int[]{12, 23, IronSourceConstants.IS_AD_UNIT_CAPPED}, new int[]{12, 28, 2368}, new int[]{12, 29, 2432}, new int[]{12, 30, 2496}, new int[]{12, 31, 2560}, new int[]{12, 1, -1}, new int[]{9, 1, -2}, new int[]{10, 1, -2}, new int[]{11, 1, -2}, new int[]{12, 0, -2}};

    /* renamed from: l  reason: collision with root package name */
    private int[] f47738l = {3, 1, 0};

    /* renamed from: m  reason: collision with root package name */
    private int[] f47739m = {4, 1, 0};

    /* renamed from: n  reason: collision with root package name */
    private int[][] f47740n = {new int[]{7, 3, 0}, new int[]{6, 3, 0}, new int[]{3, 3, 0}, new int[]{1, 1, 0}, new int[]{3, 2, 0}, new int[]{6, 2, 0}, new int[]{7, 2, 0}};

    /* renamed from: o  reason: collision with root package name */
    private int[] f47741o = {0, 1, 3, 7, 15, 31, 63, 127, LoaderCallbackInterface.INIT_FAILED};

    public a(int i10) {
        this.f47728b = i10;
        int i11 = (i10 + 7) / 8;
        this.f47727a = i11;
        this.f47731e = new byte[i11];
    }

    private void a() {
        int h10;
        int h11;
        if (j(this.f47733g, this.f47734h, 0) != 0) {
            h10 = 0;
        } else {
            h10 = h(this.f47733g, this.f47734h, 0, this.f47728b, 0);
        }
        if (j(this.f47731e, 0, 0) != 0) {
            h11 = 0;
        } else {
            h11 = h(this.f47731e, 0, 0, this.f47728b, 0);
        }
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f47731e;
            int i11 = i(bArr, 0, h11, this.f47728b, j(bArr, 0, h11));
            if (i11 >= h10) {
                int i12 = h11 - h10;
                if (-3 <= i12 && i12 <= 3) {
                    l(this.f47740n[i12 + 3]);
                } else {
                    byte[] bArr2 = this.f47733g;
                    int i13 = this.f47734h;
                    int i14 = i(bArr2, i13, h10, this.f47728b, j(bArr2, i13, h10));
                    l(this.f47738l);
                    if (i10 + h10 != 0 && j(this.f47733g, this.f47734h, i10) != 0) {
                        m(h10 - i10, this.f47737k);
                        m(i14 - h10, this.f47736j);
                    } else {
                        m(h10 - i10, this.f47736j);
                        m(i14 - h10, this.f47737k);
                    }
                    h10 = i14;
                }
                i10 = h10;
            } else {
                l(this.f47739m);
                i10 = i11;
            }
            int i15 = this.f47728b;
            if (i10 >= i15) {
                return;
            }
            byte[] bArr3 = this.f47733g;
            int i16 = this.f47734h;
            h10 = h(bArr3, i16, i10, i15, j(bArr3, i16, i10));
            h11 = h(this.f47731e, 0, h(this.f47731e, 0, i10, this.f47728b, j(this.f47733g, this.f47734h, i10) ^ 1), this.f47728b, j(this.f47733g, this.f47734h, i10));
        }
    }

    private void b() {
        k(1, 12);
        k(1, 12);
        if (this.f47729c != 8) {
            this.f47732f.b((byte) this.f47730d);
            this.f47730d = 0;
            this.f47729c = 8;
        }
    }

    public static byte[] d(byte[] bArr, int i10, int i11) {
        a aVar = new a(i10);
        aVar.e(bArr, 0, aVar.f47727a * i11);
        return aVar.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0032 -> B:22:0x0036). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int f(byte[] r3, int r4, int r5, int r6) {
        /*
            int r6 = r6 - r5
            int r0 = r5 >> 3
            int r4 = r4 + r0
            r0 = 8
            if (r6 <= 0) goto L23
            r5 = r5 & 7
            if (r5 == 0) goto L23
            byte[] r1 = kf.a.f47725p
            r2 = r3[r4]
            int r2 = r2 << r5
            r2 = r2 & 255(0xff, float:3.57E-43)
            r1 = r1[r2]
            int r2 = 8 - r5
            if (r1 <= r2) goto L1a
            r1 = r2
        L1a:
            if (r1 <= r6) goto L1d
            r1 = r6
        L1d:
            int r5 = r5 + r1
            if (r5 >= r0) goto L21
            return r1
        L21:
            int r6 = r6 - r1
            goto L36
        L23:
            r1 = 0
        L24:
            if (r6 < r0) goto L39
            r5 = r3[r4]
            if (r5 == 0) goto L32
            byte[] r3 = kf.a.f47725p
            r4 = r5 & 255(0xff, float:3.57E-43)
            r3 = r3[r4]
            int r1 = r1 + r3
            return r1
        L32:
            int r1 = r1 + 8
            int r6 = r6 + (-8)
        L36:
            int r4 = r4 + 1
            goto L24
        L39:
            if (r6 <= 0) goto L48
            byte[] r5 = kf.a.f47725p
            r3 = r3[r4]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r3 = r5[r3]
            if (r3 <= r6) goto L46
            goto L47
        L46:
            r6 = r3
        L47:
            int r1 = r1 + r6
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kf.a.f(byte[], int, int, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0033 -> B:22:0x0037). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int g(byte[] r3, int r4, int r5, int r6) {
        /*
            int r6 = r6 - r5
            int r0 = r5 >> 3
            int r4 = r4 + r0
            r0 = 8
            if (r6 <= 0) goto L23
            r5 = r5 & 7
            if (r5 == 0) goto L23
            byte[] r1 = kf.a.f47726q
            r2 = r3[r4]
            int r2 = r2 << r5
            r2 = r2 & 255(0xff, float:3.57E-43)
            r1 = r1[r2]
            int r2 = 8 - r5
            if (r1 <= r2) goto L1a
            r1 = r2
        L1a:
            if (r1 <= r6) goto L1d
            r1 = r6
        L1d:
            int r5 = r5 + r1
            if (r5 >= r0) goto L21
            return r1
        L21:
            int r6 = r6 - r1
            goto L37
        L23:
            r1 = 0
        L24:
            if (r6 < r0) goto L3a
            r5 = r3[r4]
            r2 = -1
            if (r5 == r2) goto L33
            byte[] r3 = kf.a.f47726q
            r4 = r5 & 255(0xff, float:3.57E-43)
            r3 = r3[r4]
            int r1 = r1 + r3
            return r1
        L33:
            int r1 = r1 + 8
            int r6 = r6 + (-8)
        L37:
            int r4 = r4 + 1
            goto L24
        L3a:
            if (r6 <= 0) goto L49
            byte[] r5 = kf.a.f47726q
            r3 = r3[r4]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r3 = r5[r3]
            if (r3 <= r6) goto L47
            goto L48
        L47:
            r6 = r3
        L48:
            int r1 = r1 + r6
        L49:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kf.a.g(byte[], int, int, int):int");
    }

    private static int h(byte[] bArr, int i10, int i11, int i12, int i13) {
        int f10;
        if (i13 != 0) {
            f10 = g(bArr, i10, i11, i12);
        } else {
            f10 = f(bArr, i10, i11, i12);
        }
        return i11 + f10;
    }

    private static int i(byte[] bArr, int i10, int i11, int i12, int i13) {
        if (i11 < i12) {
            return h(bArr, i10, i11, i12, i13);
        }
        return i12;
    }

    private int j(byte[] bArr, int i10, int i11) {
        if (i11 >= this.f47728b) {
            return 0;
        }
        return ((bArr[i10 + (i11 >> 3)] & LoaderCallbackInterface.INIT_FAILED) >> (7 - (i11 & 7))) & 1;
    }

    private void k(int i10, int i11) {
        int i12;
        while (true) {
            i12 = this.f47729c;
            if (i11 <= i12) {
                break;
            }
            int i13 = this.f47730d | (i10 >> (i11 - i12));
            this.f47730d = i13;
            i11 -= i12;
            this.f47732f.b((byte) i13);
            this.f47730d = 0;
            this.f47729c = 8;
        }
        int i14 = ((i10 & this.f47741o[i11]) << (i12 - i11)) | this.f47730d;
        this.f47730d = i14;
        int i15 = i12 - i11;
        this.f47729c = i15;
        if (i15 == 0) {
            this.f47732f.b((byte) i14);
            this.f47730d = 0;
            this.f47729c = 8;
        }
    }

    private void l(int[] iArr) {
        k(iArr[1], iArr[0]);
    }

    private void m(int i10, int[][] iArr) {
        while (i10 >= 2624) {
            int[] iArr2 = iArr[103];
            k(iArr2[1], iArr2[0]);
            i10 -= iArr2[2];
        }
        if (i10 >= 64) {
            int[] iArr3 = iArr[(i10 >> 6) + 63];
            k(iArr3[1], iArr3[0]);
            i10 -= iArr3[2];
        }
        int[] iArr4 = iArr[i10];
        k(iArr4[1], iArr4[0]);
    }

    public byte[] c() {
        b();
        return this.f47732f.V();
    }

    public void e(byte[] bArr, int i10, int i11) {
        this.f47733g = bArr;
        this.f47734h = i10;
        this.f47735i = i11;
        while (this.f47735i > 0) {
            a();
            System.arraycopy(this.f47733g, this.f47734h, this.f47731e, 0, this.f47727a);
            int i12 = this.f47734h;
            int i13 = this.f47727a;
            this.f47734h = i12 + i13;
            this.f47735i -= i13;
        }
    }
}
