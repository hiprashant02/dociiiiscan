package me;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.nimbusds.jose.shaded.json.parser.JSONParser;
import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: SymbolInfo.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: i  reason: collision with root package name */
    static final k[] f48857i;

    /* renamed from: j  reason: collision with root package name */
    private static k[] f48858j;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f48859a;

    /* renamed from: b  reason: collision with root package name */
    private final int f48860b;

    /* renamed from: c  reason: collision with root package name */
    private final int f48861c;

    /* renamed from: d  reason: collision with root package name */
    public final int f48862d;

    /* renamed from: e  reason: collision with root package name */
    public final int f48863e;

    /* renamed from: f  reason: collision with root package name */
    private final int f48864f;

    /* renamed from: g  reason: collision with root package name */
    private final int f48865g;

    /* renamed from: h  reason: collision with root package name */
    private final int f48866h;

    static {
        k[] kVarArr = {new k(false, 3, 5, 8, 8, 1), new k(false, 5, 7, 10, 10, 1), new k(true, 5, 7, 16, 6, 1), new k(false, 8, 10, 12, 12, 1), new k(true, 10, 11, 14, 6, 2), new k(false, 12, 12, 14, 14, 1), new k(true, 16, 14, 24, 10, 1), new k(false, 18, 14, 16, 16, 1), new k(false, 22, 18, 18, 18, 1), new k(true, 22, 18, 16, 10, 2), new k(false, 30, 20, 20, 20, 1), new k(true, 32, 24, 16, 14, 2), new k(false, 36, 24, 22, 22, 1), new k(false, 44, 28, 24, 24, 1), new k(true, 49, 28, 22, 14, 2), new k(false, 62, 36, 14, 14, 4), new k(false, 86, 42, 16, 16, 4), new k(false, 114, 48, 18, 18, 4), new k(false, JSONParser.MODE_STRICTEST, 56, 20, 20, 4), new k(false, 174, 68, 22, 22, 4), new k(false, 204, 84, 24, 24, 4, 102, 42), new k(false, 280, 112, 14, 14, 16, IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 56), new k(false, 368, JSONParser.MODE_STRICTEST, 16, 16, 16, 92, 36), new k(false, 456, 192, 18, 18, 16, 114, 48), new k(false, 576, 224, 20, 20, 16, JSONParser.MODE_STRICTEST, 56), new k(false, 696, 272, 22, 22, 16, 174, 68), new k(false, 816, 336, 24, 24, 16, Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 56), new k(false, 1050, 408, 18, 18, 36, 175, 68), new k(false, 1304, 496, 20, 20, 36, 163, 62), new d()};
        f48857i = kVarArr;
        f48858j = kVarArr;
    }

    public k(boolean z10, int i10, int i11, int i12, int i13, int i14) {
        this(z10, i10, i11, i12, i13, i14, i10, i11);
    }

    private int e() {
        int i10 = this.f48864f;
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 4) {
                if (i10 == 16) {
                    return 4;
                }
                if (i10 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i11;
    }

    private int k() {
        int i10 = this.f48864f;
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public static k l(int i10, SymbolShapeHint symbolShapeHint, com.google.zxing.c cVar, com.google.zxing.c cVar2, boolean z10) {
        k[] kVarArr;
        for (k kVar : f48858j) {
            if ((symbolShapeHint != SymbolShapeHint.FORCE_SQUARE || !kVar.f48859a) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || kVar.f48859a) && ((cVar == null || (kVar.j() >= cVar.b() && kVar.i() >= cVar.a())) && ((cVar2 == null || (kVar.j() <= cVar2.b() && kVar.i() <= cVar2.a())) && i10 <= kVar.f48860b)))) {
                return kVar;
            }
        }
        if (!z10) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i10)));
    }

    public final int a() {
        return this.f48860b;
    }

    public int b(int i10) {
        return this.f48865g;
    }

    public final int c() {
        return this.f48861c;
    }

    public final int d(int i10) {
        return this.f48866h;
    }

    public int f() {
        return this.f48860b / this.f48865g;
    }

    public final int g() {
        return k() * this.f48863e;
    }

    public final int h() {
        return e() * this.f48862d;
    }

    public final int i() {
        return g() + (k() << 1);
    }

    public final int j() {
        return h() + (e() << 1);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.f48859a) {
            str = "Rectangular Symbol:";
        } else {
            str = "Square Symbol:";
        }
        sb2.append(str);
        sb2.append(" data region ");
        sb2.append(this.f48862d);
        sb2.append('x');
        sb2.append(this.f48863e);
        sb2.append(", symbol size ");
        sb2.append(j());
        sb2.append('x');
        sb2.append(i());
        sb2.append(", symbol data size ");
        sb2.append(h());
        sb2.append('x');
        sb2.append(g());
        sb2.append(", codewords ");
        sb2.append(this.f48860b);
        sb2.append('+');
        sb2.append(this.f48861c);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f48859a = z10;
        this.f48860b = i10;
        this.f48861c = i11;
        this.f48862d = i12;
        this.f48863e = i13;
        this.f48864f = i14;
        this.f48865g = i15;
        this.f48866h = i16;
    }
}
