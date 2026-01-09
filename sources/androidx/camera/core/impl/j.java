package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.f2;
/* compiled from: AutoValue_StreamSpec.java */
/* loaded from: classes.dex */
final class j extends f2 {

    /* renamed from: b  reason: collision with root package name */
    private final Size f2976b;

    /* renamed from: c  reason: collision with root package name */
    private final androidx.camera.core.b0 f2977c;

    /* renamed from: d  reason: collision with root package name */
    private final Range<Integer> f2978d;

    /* renamed from: e  reason: collision with root package name */
    private final Config f2979e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f2980f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AutoValue_StreamSpec.java */
    /* loaded from: classes.dex */
    public static final class b extends f2.a {

        /* renamed from: a  reason: collision with root package name */
        private Size f2981a;

        /* renamed from: b  reason: collision with root package name */
        private androidx.camera.core.b0 f2982b;

        /* renamed from: c  reason: collision with root package name */
        private Range<Integer> f2983c;

        /* renamed from: d  reason: collision with root package name */
        private Config f2984d;

        /* renamed from: e  reason: collision with root package name */
        private Boolean f2985e;

        @Override // androidx.camera.core.impl.f2.a
        public f2 a() {
            String str = "";
            if (this.f2981a == null) {
                str = " resolution";
            }
            if (this.f2982b == null) {
                str = str + " dynamicRange";
            }
            if (this.f2983c == null) {
                str = str + " expectedFrameRateRange";
            }
            if (this.f2985e == null) {
                str = str + " zslDisabled";
            }
            if (str.isEmpty()) {
                return new j(this.f2981a, this.f2982b, this.f2983c, this.f2984d, this.f2985e.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.f2.a
        public f2.a b(androidx.camera.core.b0 b0Var) {
            if (b0Var != null) {
                this.f2982b = b0Var;
                return this;
            }
            throw new NullPointerException("Null dynamicRange");
        }

        @Override // androidx.camera.core.impl.f2.a
        public f2.a c(Range<Integer> range) {
            if (range != null) {
                this.f2983c = range;
                return this;
            }
            throw new NullPointerException("Null expectedFrameRateRange");
        }

        @Override // androidx.camera.core.impl.f2.a
        public f2.a d(Config config) {
            this.f2984d = config;
            return this;
        }

        @Override // androidx.camera.core.impl.f2.a
        public f2.a e(Size size) {
            if (size != null) {
                this.f2981a = size;
                return this;
            }
            throw new NullPointerException("Null resolution");
        }

        @Override // androidx.camera.core.impl.f2.a
        public f2.a f(boolean z10) {
            this.f2985e = Boolean.valueOf(z10);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b() {
        }

        private b(f2 f2Var) {
            this.f2981a = f2Var.e();
            this.f2982b = f2Var.b();
            this.f2983c = f2Var.c();
            this.f2984d = f2Var.d();
            this.f2985e = Boolean.valueOf(f2Var.f());
        }
    }

    @Override // androidx.camera.core.impl.f2
    public androidx.camera.core.b0 b() {
        return this.f2977c;
    }

    @Override // androidx.camera.core.impl.f2
    public Range<Integer> c() {
        return this.f2978d;
    }

    @Override // androidx.camera.core.impl.f2
    public Config d() {
        return this.f2979e;
    }

    @Override // androidx.camera.core.impl.f2
    public Size e() {
        return this.f2976b;
    }

    public boolean equals(Object obj) {
        Config config;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        if (this.f2976b.equals(f2Var.e()) && this.f2977c.equals(f2Var.b()) && this.f2978d.equals(f2Var.c()) && ((config = this.f2979e) != null ? config.equals(f2Var.d()) : f2Var.d() == null) && this.f2980f == f2Var.f()) {
            return true;
        }
        return false;
    }

    @Override // androidx.camera.core.impl.f2
    public boolean f() {
        return this.f2980f;
    }

    @Override // androidx.camera.core.impl.f2
    public f2.a g() {
        return new b(this);
    }

    public int hashCode() {
        int hashCode;
        int i10;
        int hashCode2 = (((((this.f2976b.hashCode() ^ 1000003) * 1000003) ^ this.f2977c.hashCode()) * 1000003) ^ this.f2978d.hashCode()) * 1000003;
        Config config = this.f2979e;
        if (config == null) {
            hashCode = 0;
        } else {
            hashCode = config.hashCode();
        }
        int i11 = (hashCode2 ^ hashCode) * 1000003;
        if (this.f2980f) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return i11 ^ i10;
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.f2976b + ", dynamicRange=" + this.f2977c + ", expectedFrameRateRange=" + this.f2978d + ", implementationOptions=" + this.f2979e + ", zslDisabled=" + this.f2980f + "}";
    }

    private j(Size size, androidx.camera.core.b0 b0Var, Range<Integer> range, Config config, boolean z10) {
        this.f2976b = size;
        this.f2977c = b0Var;
        this.f2978d = range;
        this.f2979e = config;
        this.f2980f = z10;
    }
}
