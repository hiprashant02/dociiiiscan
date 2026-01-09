package androidx.camera.core.impl;

import androidx.camera.core.impl.SessionConfig;
import java.util.List;
/* compiled from: AutoValue_SessionConfig_OutputConfig.java */
/* loaded from: classes.dex */
final class h extends SessionConfig.f {

    /* renamed from: a  reason: collision with root package name */
    private final DeferrableSurface f2956a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DeferrableSurface> f2957b;

    /* renamed from: c  reason: collision with root package name */
    private final String f2958c;

    /* renamed from: d  reason: collision with root package name */
    private final int f2959d;

    /* renamed from: e  reason: collision with root package name */
    private final int f2960e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.camera.core.b0 f2961f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AutoValue_SessionConfig_OutputConfig.java */
    /* loaded from: classes.dex */
    public static final class b extends SessionConfig.f.a {

        /* renamed from: a  reason: collision with root package name */
        private DeferrableSurface f2962a;

        /* renamed from: b  reason: collision with root package name */
        private List<DeferrableSurface> f2963b;

        /* renamed from: c  reason: collision with root package name */
        private String f2964c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f2965d;

        /* renamed from: e  reason: collision with root package name */
        private Integer f2966e;

        /* renamed from: f  reason: collision with root package name */
        private androidx.camera.core.b0 f2967f;

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f a() {
            String str = "";
            if (this.f2962a == null) {
                str = " surface";
            }
            if (this.f2963b == null) {
                str = str + " sharedSurfaces";
            }
            if (this.f2965d == null) {
                str = str + " mirrorMode";
            }
            if (this.f2966e == null) {
                str = str + " surfaceGroupId";
            }
            if (this.f2967f == null) {
                str = str + " dynamicRange";
            }
            if (str.isEmpty()) {
                return new h(this.f2962a, this.f2963b, this.f2964c, this.f2965d.intValue(), this.f2966e.intValue(), this.f2967f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f.a b(androidx.camera.core.b0 b0Var) {
            if (b0Var != null) {
                this.f2967f = b0Var;
                return this;
            }
            throw new NullPointerException("Null dynamicRange");
        }

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f.a c(int i10) {
            this.f2965d = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f.a d(String str) {
            this.f2964c = str;
            return this;
        }

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f.a e(List<DeferrableSurface> list) {
            if (list != null) {
                this.f2963b = list;
                return this;
            }
            throw new NullPointerException("Null sharedSurfaces");
        }

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f.a f(int i10) {
            this.f2966e = Integer.valueOf(i10);
            return this;
        }

        public SessionConfig.f.a g(DeferrableSurface deferrableSurface) {
            if (deferrableSurface != null) {
                this.f2962a = deferrableSurface;
                return this;
            }
            throw new NullPointerException("Null surface");
        }
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public androidx.camera.core.b0 b() {
        return this.f2961f;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public int c() {
        return this.f2959d;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public String d() {
        return this.f2958c;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public List<DeferrableSurface> e() {
        return this.f2957b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SessionConfig.f)) {
            return false;
        }
        SessionConfig.f fVar = (SessionConfig.f) obj;
        if (this.f2956a.equals(fVar.f()) && this.f2957b.equals(fVar.e()) && ((str = this.f2958c) != null ? str.equals(fVar.d()) : fVar.d() == null) && this.f2959d == fVar.c() && this.f2960e == fVar.g() && this.f2961f.equals(fVar.b())) {
            return true;
        }
        return false;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public DeferrableSurface f() {
        return this.f2956a;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public int g() {
        return this.f2960e;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (((this.f2956a.hashCode() ^ 1000003) * 1000003) ^ this.f2957b.hashCode()) * 1000003;
        String str = this.f2958c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return ((((((hashCode2 ^ hashCode) * 1000003) ^ this.f2959d) * 1000003) ^ this.f2960e) * 1000003) ^ this.f2961f.hashCode();
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f2956a + ", sharedSurfaces=" + this.f2957b + ", physicalCameraId=" + this.f2958c + ", mirrorMode=" + this.f2959d + ", surfaceGroupId=" + this.f2960e + ", dynamicRange=" + this.f2961f + "}";
    }

    private h(DeferrableSurface deferrableSurface, List<DeferrableSurface> list, String str, int i10, int i11, androidx.camera.core.b0 b0Var) {
        this.f2956a = deferrableSurface;
        this.f2957b = list;
        this.f2958c = str;
        this.f2959d = i10;
        this.f2960e = i11;
        this.f2961f = b0Var;
    }
}
