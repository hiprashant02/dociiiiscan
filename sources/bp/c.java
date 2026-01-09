package bp;

import android.app.Activity;
import java.util.Arrays;
import pub.devrel.easypermissions.R$string;
/* compiled from: PermissionRequest.java */
/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final cp.d f7787a;

    /* renamed from: b  reason: collision with root package name */
    private final String[] f7788b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7789c;

    /* renamed from: d  reason: collision with root package name */
    private final String f7790d;

    /* renamed from: e  reason: collision with root package name */
    private final String f7791e;

    /* renamed from: f  reason: collision with root package name */
    private final String f7792f;

    /* renamed from: g  reason: collision with root package name */
    private final int f7793g;

    /* compiled from: PermissionRequest.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final cp.d f7794a;

        /* renamed from: b  reason: collision with root package name */
        private final int f7795b;

        /* renamed from: c  reason: collision with root package name */
        private final String[] f7796c;

        /* renamed from: d  reason: collision with root package name */
        private String f7797d;

        /* renamed from: e  reason: collision with root package name */
        private String f7798e;

        /* renamed from: f  reason: collision with root package name */
        private String f7799f;

        /* renamed from: g  reason: collision with root package name */
        private int f7800g = -1;

        public b(Activity activity, int i10, String... strArr) {
            this.f7794a = cp.d.d(activity);
            this.f7795b = i10;
            this.f7796c = strArr;
        }

        public c a() {
            if (this.f7797d == null) {
                this.f7797d = this.f7794a.b().getString(R$string.rationale_ask);
            }
            if (this.f7798e == null) {
                this.f7798e = this.f7794a.b().getString(17039370);
            }
            if (this.f7799f == null) {
                this.f7799f = this.f7794a.b().getString(17039360);
            }
            return new c(this.f7794a, this.f7796c, this.f7795b, this.f7797d, this.f7798e, this.f7799f, this.f7800g);
        }

        public b b(int i10) {
            this.f7797d = this.f7794a.b().getString(i10);
            return this;
        }

        public b c(String str) {
            this.f7797d = str;
            return this;
        }
    }

    public cp.d a() {
        return this.f7787a;
    }

    public String b() {
        return this.f7792f;
    }

    public String[] c() {
        return (String[]) this.f7788b.clone();
    }

    public String d() {
        return this.f7791e;
    }

    public String e() {
        return this.f7790d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (Arrays.equals(this.f7788b, cVar.f7788b) && this.f7789c == cVar.f7789c) {
            return true;
        }
        return false;
    }

    public int f() {
        return this.f7789c;
    }

    public int g() {
        return this.f7793g;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f7788b) * 31) + this.f7789c;
    }

    public String toString() {
        return "PermissionRequest{mHelper=" + this.f7787a + ", mPerms=" + Arrays.toString(this.f7788b) + ", mRequestCode=" + this.f7789c + ", mRationale='" + this.f7790d + "', mPositiveButtonText='" + this.f7791e + "', mNegativeButtonText='" + this.f7792f + "', mTheme=" + this.f7793g + '}';
    }

    private c(cp.d dVar, String[] strArr, int i10, String str, String str2, String str3, int i11) {
        this.f7787a = dVar;
        this.f7788b = (String[]) strArr.clone();
        this.f7789c = i10;
        this.f7790d = str;
        this.f7791e = str2;
        this.f7792f = str3;
        this.f7793g = i11;
    }
}
