package rn;

import com.facebook.spectrum.image.ImageSize;
import org.bouncycastle.crypto.h;
import rm.k;
import rn.c;
/* loaded from: classes5.dex */
public class d implements org.bouncycastle.crypto.c {

    /* renamed from: j  reason: collision with root package name */
    private static final short[] f52111j;

    /* renamed from: k  reason: collision with root package name */
    private static final short[] f52112k;

    /* renamed from: l  reason: collision with root package name */
    private static final short[] f52113l;

    /* renamed from: m  reason: collision with root package name */
    public static final d f52114m;

    /* renamed from: n  reason: collision with root package name */
    public static final d f52115n;

    /* renamed from: o  reason: collision with root package name */
    public static final d f52116o;

    /* renamed from: p  reason: collision with root package name */
    public static final d f52117p;

    /* renamed from: q  reason: collision with root package name */
    public static final d f52118q;

    /* renamed from: r  reason: collision with root package name */
    public static final d f52119r;

    /* renamed from: a  reason: collision with root package name */
    private final String f52120a;

    /* renamed from: b  reason: collision with root package name */
    private final int f52121b;

    /* renamed from: c  reason: collision with root package name */
    private final int f52122c;

    /* renamed from: d  reason: collision with root package name */
    private final int f52123d;

    /* renamed from: e  reason: collision with root package name */
    private final short[] f52124e;

    /* renamed from: f  reason: collision with root package name */
    private final h f52125f;

    /* renamed from: g  reason: collision with root package name */
    private final c f52126g;

    /* renamed from: h  reason: collision with root package name */
    private final int f52127h;

    /* renamed from: i  reason: collision with root package name */
    private final a f52128i;

    static {
        short[] sArr = {4643, 13363, 20579, 25843, 29227, 31145, 32103, 32525, 32689, 32745, 32762, 32766, Short.MAX_VALUE};
        f52111j = sArr;
        short[] sArr2 = {5638, 15915, 23689, 28571, 31116, 32217, 32613, 32731, 32760, 32766, Short.MAX_VALUE};
        f52112k = sArr2;
        short[] sArr3 = {9142, 23462, 30338, 32361, 32725, 32765, Short.MAX_VALUE};
        f52113l = sArr3;
        f52114m = new d("frodokem19888", 640, 15, 2, sArr, new k(128), new c.a(640, 32768), 64);
        f52115n = new d("frodokem19888shake", 640, 15, 2, sArr, new k(128), new c.b(640, 32768), 64);
        f52116o = new d("frodokem31296", 976, 16, 3, sArr2, new k(256), new c.a(976, ImageSize.MAX_IMAGE_SIDE_DIMENSION), 96);
        f52117p = new d("frodokem31296shake", 976, 16, 3, sArr2, new k(256), new c.b(976, ImageSize.MAX_IMAGE_SIDE_DIMENSION), 96);
        f52118q = new d("frodokem43088", 1344, 16, 4, sArr3, new k(256), new c.a(1344, ImageSize.MAX_IMAGE_SIDE_DIMENSION), 128);
        f52119r = new d("frodokem43088shake", 1344, 16, 4, sArr3, new k(256), new c.b(1344, ImageSize.MAX_IMAGE_SIDE_DIMENSION), 128);
    }

    public d(String str, int i10, int i11, int i12, short[] sArr, h hVar, c cVar, int i13) {
        this.f52120a = str;
        this.f52121b = i10;
        this.f52122c = i11;
        this.f52123d = i12;
        this.f52124e = sArr;
        this.f52125f = hVar;
        this.f52126g = cVar;
        this.f52127h = i13;
        this.f52128i = new a(i10, i11, i12, sArr, hVar, cVar);
    }
}
