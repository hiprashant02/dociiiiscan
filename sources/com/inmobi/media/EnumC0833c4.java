package com.inmobi.media;

import android.util.SparseArray;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.inmobi.media.c4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC0833c4 {
    public static final /* synthetic */ EnumC0833c4[] A;

    /* renamed from: b  reason: collision with root package name */
    public static final C0818b4 f22306b;

    /* renamed from: c  reason: collision with root package name */
    public static final SparseArray f22307c;

    /* renamed from: d  reason: collision with root package name */
    public static final EnumC0833c4 f22308d;

    /* renamed from: e  reason: collision with root package name */
    public static final EnumC0833c4 f22309e;

    /* renamed from: f  reason: collision with root package name */
    public static final EnumC0833c4 f22310f;

    /* renamed from: g  reason: collision with root package name */
    public static final EnumC0833c4 f22311g;

    /* renamed from: h  reason: collision with root package name */
    public static final EnumC0833c4 f22312h;

    /* renamed from: i  reason: collision with root package name */
    public static final EnumC0833c4 f22313i;

    /* renamed from: j  reason: collision with root package name */
    public static final EnumC0833c4 f22314j;

    /* renamed from: k  reason: collision with root package name */
    public static final EnumC0833c4 f22315k;

    /* renamed from: l  reason: collision with root package name */
    public static final EnumC0833c4 f22316l;

    /* renamed from: m  reason: collision with root package name */
    public static final EnumC0833c4 f22317m;

    /* renamed from: n  reason: collision with root package name */
    public static final EnumC0833c4 f22318n;

    /* renamed from: o  reason: collision with root package name */
    public static final EnumC0833c4 f22319o;

    /* renamed from: p  reason: collision with root package name */
    public static final EnumC0833c4 f22320p;

    /* renamed from: q  reason: collision with root package name */
    public static final EnumC0833c4 f22321q;

    /* renamed from: r  reason: collision with root package name */
    public static final EnumC0833c4 f22322r;

    /* renamed from: s  reason: collision with root package name */
    public static final EnumC0833c4 f22323s;

    /* renamed from: t  reason: collision with root package name */
    public static final EnumC0833c4 f22324t;

    /* renamed from: u  reason: collision with root package name */
    public static final EnumC0833c4 f22325u;

    /* renamed from: v  reason: collision with root package name */
    public static final EnumC0833c4 f22326v;

    /* renamed from: w  reason: collision with root package name */
    public static final EnumC0833c4 f22327w;

    /* renamed from: x  reason: collision with root package name */
    public static final EnumC0833c4 f22328x;

    /* renamed from: y  reason: collision with root package name */
    public static final EnumC0833c4 f22329y;

    /* renamed from: z  reason: collision with root package name */
    public static final EnumC0833c4 f22330z;

    /* renamed from: a  reason: collision with root package name */
    public final int f22331a;

    static {
        EnumC0833c4[] values;
        EnumC0833c4 enumC0833c4 = new EnumC0833c4(0, 0, "NETWORK_UNAVAILABLE_ERROR");
        f22308d = enumC0833c4;
        EnumC0833c4 enumC0833c42 = new EnumC0833c4(1, -1, "UNKNOWN_ERROR");
        f22309e = enumC0833c42;
        EnumC0833c4 enumC0833c43 = new EnumC0833c4(2, -2, "NETWORK_IO_ERROR");
        f22310f = enumC0833c43;
        EnumC0833c4 enumC0833c44 = new EnumC0833c4(3, -3, "OUT_OF_MEMORY_ERROR");
        f22311g = enumC0833c44;
        EnumC0833c4 enumC0833c45 = new EnumC0833c4(4, -4, "INVALID_ENCRYPTED_RESPONSE_RECEIVED");
        EnumC0833c4 enumC0833c46 = new EnumC0833c4(5, -5, "RESPONSE_EXCEEDS_SPECIFIED_SIZE_LIMIT");
        EnumC0833c4 enumC0833c47 = new EnumC0833c4(6, -6, "GZIP_DECOMPRESSION_FAILED");
        f22312h = enumC0833c47;
        EnumC0833c4 enumC0833c48 = new EnumC0833c4(7, -7, "BAD_REQUEST");
        f22313i = enumC0833c48;
        EnumC0833c4 enumC0833c49 = new EnumC0833c4(8, -8, "GDPR_COMPLIANCE_ENFORCED");
        f22314j = enumC0833c49;
        EnumC0833c4 enumC0833c410 = new EnumC0833c4(9, -9, "GENERIC_HTTP_2XX");
        f22315k = enumC0833c410;
        EnumC0833c4 enumC0833c411 = new EnumC0833c4(10, -10, "RESPONSE_PARSING_ERROR");
        f22316l = enumC0833c411;
        EnumC0833c4 enumC0833c412 = new EnumC0833c4(11, -11, "RETRY_ATTEMPTED");
        f22317m = enumC0833c412;
        EnumC0833c4 enumC0833c413 = new EnumC0833c4(12, -12, "NETWORK_UNAVAILABLE_CONTEXT_LOSS");
        f22318n = enumC0833c413;
        EnumC0833c4 enumC0833c414 = new EnumC0833c4(13, -13, "NETWORK_UNAVAILABLE_IDLE_MODE");
        f22319o = enumC0833c414;
        EnumC0833c4 enumC0833c415 = new EnumC0833c4(14, -14, "NETWORK_UNAVAILABLE_NO_CONNECTION_M_OR_ABOVE");
        f22320p = enumC0833c415;
        EnumC0833c4 enumC0833c416 = new EnumC0833c4(15, -15, "NETWORK_UNAVAILABLE_NO_CONNECTION_BELOW_M");
        f22321q = enumC0833c416;
        EnumC0833c4 enumC0833c417 = new EnumC0833c4(16, -16, "NETWORK_UNAVAILABLE_EXCEPTION");
        f22322r = enumC0833c417;
        EnumC0833c4 enumC0833c418 = new EnumC0833c4(17, -17, "NETWORK_PREPARE_FAIL");
        f22323s = enumC0833c418;
        EnumC0833c4 enumC0833c419 = new EnumC0833c4(18, -18, "NETWORK_UNAVAILABLE_CUSTOM_VALIDATOR");
        f22324t = enumC0833c419;
        EnumC0833c4 enumC0833c420 = new EnumC0833c4(19, 204, "HTTP_NO_CONTENT");
        EnumC0833c4 enumC0833c421 = new EnumC0833c4(20, 304, "HTTP_NOT_MODIFIED");
        EnumC0833c4 enumC0833c422 = new EnumC0833c4(21, 303, "HTTP_SEE_OTHER");
        f22325u = enumC0833c422;
        EnumC0833c4 enumC0833c423 = new EnumC0833c4(22, 404, "HTTP_SERVER_NOT_FOUND");
        f22326v = enumC0833c423;
        EnumC0833c4 enumC0833c424 = new EnumC0833c4(23, 302, "HTTP_MOVED_TEMP");
        f22327w = enumC0833c424;
        EnumC0833c4 enumC0833c425 = new EnumC0833c4(24, 500, "HTTP_INTERNAL_SERVER_ERROR");
        EnumC0833c4 enumC0833c426 = new EnumC0833c4(25, 501, "HTTP_NOT_IMPLEMENTED");
        EnumC0833c4 enumC0833c427 = new EnumC0833c4(26, 502, "HTTP_BAD_GATEWAY");
        f22328x = enumC0833c427;
        EnumC0833c4 enumC0833c428 = new EnumC0833c4(27, 503, "HTTP_SERVER_NOT_AVAILABLE");
        f22329y = enumC0833c428;
        EnumC0833c4 enumC0833c429 = new EnumC0833c4(28, PglCryptUtils.BASE64_FAILED, "HTTP_GATEWAY_TIMEOUT");
        f22330z = enumC0833c429;
        EnumC0833c4[] enumC0833c4Arr = {enumC0833c4, enumC0833c42, enumC0833c43, enumC0833c44, enumC0833c45, enumC0833c46, enumC0833c47, enumC0833c48, enumC0833c49, enumC0833c410, enumC0833c411, enumC0833c412, enumC0833c413, enumC0833c414, enumC0833c415, enumC0833c416, enumC0833c417, enumC0833c418, enumC0833c419, enumC0833c420, enumC0833c421, enumC0833c422, enumC0833c423, enumC0833c424, enumC0833c425, enumC0833c426, enumC0833c427, enumC0833c428, enumC0833c429, new EnumC0833c4(29, 505, "HTTP_VERSION_NOT_SUPPORTED")};
        A = enumC0833c4Arr;
        dk.b.a(enumC0833c4Arr);
        f22306b = new C0818b4();
        f22307c = new SparseArray();
        for (EnumC0833c4 enumC0833c430 : values()) {
            f22307c.put(enumC0833c430.f22331a, enumC0833c430);
        }
    }

    public EnumC0833c4(int i10, int i11, String str) {
        this.f22331a = i11;
    }

    public static EnumC0833c4 valueOf(String str) {
        return (EnumC0833c4) Enum.valueOf(EnumC0833c4.class, str);
    }

    public static EnumC0833c4[] values() {
        return (EnumC0833c4[]) A.clone();
    }
}
