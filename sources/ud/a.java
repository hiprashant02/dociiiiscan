package ud;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.List;
/* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final vd.a f53641a;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f53642b;

    /* renamed from: c  reason: collision with root package name */
    private final Point[] f53643c;

    /* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
    /* renamed from: ud.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0722a {

        /* renamed from: a  reason: collision with root package name */
        private final int f53644a;

        /* renamed from: b  reason: collision with root package name */
        private final String[] f53645b;

        @KeepForSdk
        public C0722a(int i10, String[] strArr) {
            this.f53644a = i10;
            this.f53645b = strArr;
        }

        public String[] a() {
            return this.f53645b;
        }

        public int b() {
            return this.f53644a;
        }
    }

    /* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f53646a;

        /* renamed from: b  reason: collision with root package name */
        private final int f53647b;

        /* renamed from: c  reason: collision with root package name */
        private final int f53648c;

        /* renamed from: d  reason: collision with root package name */
        private final int f53649d;

        /* renamed from: e  reason: collision with root package name */
        private final int f53650e;

        /* renamed from: f  reason: collision with root package name */
        private final int f53651f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f53652g;

        /* renamed from: h  reason: collision with root package name */
        private final String f53653h;

        @KeepForSdk
        public b(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str) {
            this.f53646a = i10;
            this.f53647b = i11;
            this.f53648c = i12;
            this.f53649d = i13;
            this.f53650e = i14;
            this.f53651f = i15;
            this.f53652g = z10;
            this.f53653h = str;
        }

        public int a() {
            return this.f53648c;
        }

        public int b() {
            return this.f53649d;
        }

        public int c() {
            return this.f53647b;
        }

        public String d() {
            return this.f53653h;
        }

        public int e() {
            return this.f53651f;
        }

        public int f() {
            return this.f53646a;
        }
    }

    /* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final String f53654a;

        /* renamed from: b  reason: collision with root package name */
        private final String f53655b;

        /* renamed from: c  reason: collision with root package name */
        private final String f53656c;

        /* renamed from: d  reason: collision with root package name */
        private final String f53657d;

        /* renamed from: e  reason: collision with root package name */
        private final String f53658e;

        /* renamed from: f  reason: collision with root package name */
        private final b f53659f;

        /* renamed from: g  reason: collision with root package name */
        private final b f53660g;

        @KeepForSdk
        public c(String str, String str2, String str3, String str4, String str5, b bVar, b bVar2) {
            this.f53654a = str;
            this.f53655b = str2;
            this.f53656c = str3;
            this.f53657d = str4;
            this.f53658e = str5;
            this.f53659f = bVar;
            this.f53660g = bVar2;
        }

        public String a() {
            return this.f53655b;
        }

        public b b() {
            return this.f53660g;
        }

        public String c() {
            return this.f53656c;
        }

        public String d() {
            return this.f53657d;
        }

        public b e() {
            return this.f53659f;
        }

        public String f() {
            return this.f53658e;
        }

        public String g() {
            return this.f53654a;
        }
    }

    /* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final h f53661a;

        /* renamed from: b  reason: collision with root package name */
        private final String f53662b;

        /* renamed from: c  reason: collision with root package name */
        private final String f53663c;

        /* renamed from: d  reason: collision with root package name */
        private final List f53664d;

        /* renamed from: e  reason: collision with root package name */
        private final List f53665e;

        /* renamed from: f  reason: collision with root package name */
        private final List f53666f;

        /* renamed from: g  reason: collision with root package name */
        private final List f53667g;

        @KeepForSdk
        public d(h hVar, String str, String str2, List<i> list, List<f> list2, List<String> list3, List<C0722a> list4) {
            this.f53661a = hVar;
            this.f53662b = str;
            this.f53663c = str2;
            this.f53664d = list;
            this.f53665e = list2;
            this.f53666f = list3;
            this.f53667g = list4;
        }

        public List<C0722a> a() {
            return this.f53667g;
        }

        public List<f> b() {
            return this.f53665e;
        }

        public h c() {
            return this.f53661a;
        }

        public String d() {
            return this.f53662b;
        }

        public List<i> e() {
            return this.f53664d;
        }

        public String f() {
            return this.f53663c;
        }

        public List<String> g() {
            return this.f53666f;
        }
    }

    /* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
    /* loaded from: classes2.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final String f53668a;

        /* renamed from: b  reason: collision with root package name */
        private final String f53669b;

        /* renamed from: c  reason: collision with root package name */
        private final String f53670c;

        /* renamed from: d  reason: collision with root package name */
        private final String f53671d;

        /* renamed from: e  reason: collision with root package name */
        private final String f53672e;

        /* renamed from: f  reason: collision with root package name */
        private final String f53673f;

        /* renamed from: g  reason: collision with root package name */
        private final String f53674g;

        /* renamed from: h  reason: collision with root package name */
        private final String f53675h;

        /* renamed from: i  reason: collision with root package name */
        private final String f53676i;

        /* renamed from: j  reason: collision with root package name */
        private final String f53677j;

        /* renamed from: k  reason: collision with root package name */
        private final String f53678k;

        /* renamed from: l  reason: collision with root package name */
        private final String f53679l;

        /* renamed from: m  reason: collision with root package name */
        private final String f53680m;

        /* renamed from: n  reason: collision with root package name */
        private final String f53681n;

        @KeepForSdk
        public e(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
            this.f53668a = str;
            this.f53669b = str2;
            this.f53670c = str3;
            this.f53671d = str4;
            this.f53672e = str5;
            this.f53673f = str6;
            this.f53674g = str7;
            this.f53675h = str8;
            this.f53676i = str9;
            this.f53677j = str10;
            this.f53678k = str11;
            this.f53679l = str12;
            this.f53680m = str13;
            this.f53681n = str14;
        }

        public String a() {
            return this.f53674g;
        }

        public String b() {
            return this.f53675h;
        }

        public String c() {
            return this.f53673f;
        }

        public String d() {
            return this.f53676i;
        }

        public String e() {
            return this.f53680m;
        }

        public String f() {
            return this.f53679l;
        }

        public String g() {
            return this.f53669b;
        }

        public String h() {
            return this.f53672e;
        }

        public String i() {
            return this.f53678k;
        }

        public String j() {
            return this.f53671d;
        }

        public String k() {
            return this.f53670c;
        }
    }

    /* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
    /* loaded from: classes2.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private final int f53682a;

        /* renamed from: b  reason: collision with root package name */
        private final String f53683b;

        /* renamed from: c  reason: collision with root package name */
        private final String f53684c;

        /* renamed from: d  reason: collision with root package name */
        private final String f53685d;

        @KeepForSdk
        public f(int i10, String str, String str2, String str3) {
            this.f53682a = i10;
            this.f53683b = str;
            this.f53684c = str2;
            this.f53685d = str3;
        }

        public String a() {
            return this.f53683b;
        }

        public String b() {
            return this.f53685d;
        }

        public String c() {
            return this.f53684c;
        }

        public int d() {
            return this.f53682a;
        }
    }

    /* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
    /* loaded from: classes2.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        private final double f53686a;

        /* renamed from: b  reason: collision with root package name */
        private final double f53687b;

        @KeepForSdk
        public g(double d10, double d11) {
            this.f53686a = d10;
            this.f53687b = d11;
        }

        public double a() {
            return this.f53686a;
        }

        public double b() {
            return this.f53687b;
        }
    }

    /* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
    /* loaded from: classes2.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        private final String f53688a;

        /* renamed from: b  reason: collision with root package name */
        private final String f53689b;

        /* renamed from: c  reason: collision with root package name */
        private final String f53690c;

        /* renamed from: d  reason: collision with root package name */
        private final String f53691d;

        /* renamed from: e  reason: collision with root package name */
        private final String f53692e;

        /* renamed from: f  reason: collision with root package name */
        private final String f53693f;

        /* renamed from: g  reason: collision with root package name */
        private final String f53694g;

        @KeepForSdk
        public h(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.f53688a = str;
            this.f53689b = str2;
            this.f53690c = str3;
            this.f53691d = str4;
            this.f53692e = str5;
            this.f53693f = str6;
            this.f53694g = str7;
        }

        public String a() {
            return this.f53691d;
        }

        public String b() {
            return this.f53693f;
        }

        public String c() {
            return this.f53692e;
        }
    }

    /* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
    /* loaded from: classes2.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        private final String f53695a;

        /* renamed from: b  reason: collision with root package name */
        private final int f53696b;

        @KeepForSdk
        public i(String str, int i10) {
            this.f53695a = str;
            this.f53696b = i10;
        }

        public String a() {
            return this.f53695a;
        }

        public int b() {
            return this.f53696b;
        }
    }

    /* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
    /* loaded from: classes2.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        private final String f53697a;

        /* renamed from: b  reason: collision with root package name */
        private final String f53698b;

        @KeepForSdk
        public j(String str, String str2) {
            this.f53697a = str;
            this.f53698b = str2;
        }

        public String a() {
            return this.f53697a;
        }

        public String b() {
            return this.f53698b;
        }
    }

    /* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
    /* loaded from: classes2.dex */
    public static class k {

        /* renamed from: a  reason: collision with root package name */
        private final String f53699a;

        /* renamed from: b  reason: collision with root package name */
        private final String f53700b;

        @KeepForSdk
        public k(String str, String str2) {
            this.f53699a = str;
            this.f53700b = str2;
        }

        public String a() {
            return this.f53699a;
        }

        public String b() {
            return this.f53700b;
        }
    }

    /* compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
    /* loaded from: classes2.dex */
    public static class l {

        /* renamed from: a  reason: collision with root package name */
        private final String f53701a;

        /* renamed from: b  reason: collision with root package name */
        private final String f53702b;

        /* renamed from: c  reason: collision with root package name */
        private final int f53703c;

        @KeepForSdk
        public l(String str, String str2, int i10) {
            this.f53701a = str;
            this.f53702b = str2;
            this.f53703c = i10;
        }

        public String a() {
            return this.f53702b;
        }

        public String b() {
            return this.f53701a;
        }
    }

    @KeepForSdk
    public a(vd.a aVar, Matrix matrix) {
        this.f53641a = (vd.a) Preconditions.checkNotNull(aVar);
        Rect e10 = aVar.e();
        if (e10 != null && matrix != null) {
            yd.b.c(e10, matrix);
        }
        this.f53642b = e10;
        Point[] i10 = aVar.i();
        if (i10 != null && matrix != null) {
            yd.b.b(i10, matrix);
        }
        this.f53643c = i10;
    }

    public c a() {
        return this.f53641a.a();
    }

    public d b() {
        return this.f53641a.h();
    }

    public String c() {
        return this.f53641a.b();
    }

    public e d() {
        return this.f53641a.d();
    }

    public f e() {
        return this.f53641a.j();
    }

    public int f() {
        int format = this.f53641a.getFormat();
        if (format > 4096 || format == 0) {
            return -1;
        }
        return format;
    }

    public g g() {
        return this.f53641a.k();
    }

    public i h() {
        return this.f53641a.c();
    }

    public j i() {
        return this.f53641a.g();
    }

    public k j() {
        return this.f53641a.getUrl();
    }

    public int k() {
        return this.f53641a.f();
    }

    public l l() {
        return this.f53641a.l();
    }
}
