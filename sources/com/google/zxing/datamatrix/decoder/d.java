package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.nimbusds.jose.shaded.json.parser.JSONParser;
import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: Version.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: h  reason: collision with root package name */
    private static final d[] f20362h = a();

    /* renamed from: a  reason: collision with root package name */
    private final int f20363a;

    /* renamed from: b  reason: collision with root package name */
    private final int f20364b;

    /* renamed from: c  reason: collision with root package name */
    private final int f20365c;

    /* renamed from: d  reason: collision with root package name */
    private final int f20366d;

    /* renamed from: e  reason: collision with root package name */
    private final int f20367e;

    /* renamed from: f  reason: collision with root package name */
    private final c f20368f;

    /* renamed from: g  reason: collision with root package name */
    private final int f20369g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Version.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f20370a;

        /* renamed from: b  reason: collision with root package name */
        private final int f20371b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public int a() {
            return this.f20370a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int b() {
            return this.f20371b;
        }

        private b(int i10, int i11) {
            this.f20370a = i10;
            this.f20371b = i11;
        }
    }

    private d(int i10, int i11, int i12, int i13, int i14, c cVar) {
        b[] a10;
        this.f20363a = i10;
        this.f20364b = i11;
        this.f20365c = i12;
        this.f20366d = i13;
        this.f20367e = i14;
        this.f20368f = cVar;
        int b10 = cVar.b();
        int i15 = 0;
        for (b bVar : cVar.a()) {
            i15 += bVar.a() * (bVar.b() + b10);
        }
        this.f20369g = i15;
    }

    private static d[] a() {
        return new d[]{new d(1, 10, 10, 8, 8, new c(5, new b(1, 3))), new d(2, 12, 12, 10, 10, new c(7, new b(1, 5))), new d(3, 14, 14, 12, 12, new c(10, new b(1, 8))), new d(4, 16, 16, 14, 14, new c(12, new b(1, 12))), new d(5, 18, 18, 16, 16, new c(14, new b(1, 18))), new d(6, 20, 20, 18, 18, new c(18, new b(1, 22))), new d(7, 22, 22, 20, 20, new c(20, new b(1, 30))), new d(8, 24, 24, 22, 22, new c(24, new b(1, 36))), new d(9, 26, 26, 24, 24, new c(28, new b(1, 44))), new d(10, 32, 32, 14, 14, new c(36, new b(1, 62))), new d(11, 36, 36, 16, 16, new c(42, new b(1, 86))), new d(12, 40, 40, 18, 18, new c(48, new b(1, 114))), new d(13, 44, 44, 20, 20, new c(56, new b(1, JSONParser.MODE_STRICTEST))), new d(14, 48, 48, 22, 22, new c(68, new b(1, 174))), new d(15, 52, 52, 24, 24, new c(42, new b(2, 102))), new d(16, 64, 64, 14, 14, new c(56, new b(2, IronSourceConstants.USING_CACHE_FOR_INIT_EVENT))), new d(17, 72, 72, 16, 16, new c(36, new b(4, 92))), new d(18, 80, 80, 18, 18, new c(48, new b(4, 114))), new d(19, 88, 88, 20, 20, new c(56, new b(4, JSONParser.MODE_STRICTEST))), new d(20, 96, 96, 22, 22, new c(68, new b(4, 174))), new d(21, 104, 104, 24, 24, new c(56, new b(6, Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE))), new d(22, 120, 120, 18, 18, new c(68, new b(6, 175))), new d(23, Sdk$SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, Sdk$SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 20, 20, new c(62, new b(8, 163))), new d(24, JSONParser.MODE_STRICTEST, JSONParser.MODE_STRICTEST, 22, 22, new c(62, new b(8, 156), new b(2, 155))), new d(25, 8, 18, 6, 16, new c(7, new b(1, 5))), new d(26, 8, 32, 6, 14, new c(11, new b(1, 10))), new d(27, 12, 26, 10, 24, new c(14, new b(1, 16))), new d(28, 12, 36, 10, 16, new c(18, new b(1, 22))), new d(29, 16, 36, 14, 16, new c(24, new b(1, 32))), new d(30, 16, 48, 14, 22, new c(28, new b(1, 49)))};
    }

    public static d h(int i10, int i11) {
        d[] dVarArr;
        if ((i10 & 1) == 0 && (i11 & 1) == 0) {
            for (d dVar : f20362h) {
                if (dVar.f20364b == i10 && dVar.f20365c == i11) {
                    return dVar;
                }
            }
            throw FormatException.a();
        }
        throw FormatException.a();
    }

    public int b() {
        return this.f20367e;
    }

    public int c() {
        return this.f20366d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c d() {
        return this.f20368f;
    }

    public int e() {
        return this.f20365c;
    }

    public int f() {
        return this.f20364b;
    }

    public int g() {
        return this.f20369g;
    }

    public int i() {
        return this.f20363a;
    }

    public String toString() {
        return String.valueOf(this.f20363a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Version.java */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final int f20372a;

        /* renamed from: b  reason: collision with root package name */
        private final b[] f20373b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b[] a() {
            return this.f20373b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int b() {
            return this.f20372a;
        }

        private c(int i10, b bVar) {
            this.f20372a = i10;
            this.f20373b = new b[]{bVar};
        }

        private c(int i10, b bVar, b bVar2) {
            this.f20372a = i10;
            this.f20373b = new b[]{bVar, bVar2};
        }
    }
}
