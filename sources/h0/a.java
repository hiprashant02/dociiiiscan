package h0;

import h0.d;
/* compiled from: AutoValue_GraphicDeviceInfo.java */
/* loaded from: classes.dex */
final class a extends d {

    /* renamed from: a  reason: collision with root package name */
    private final String f44090a;

    /* renamed from: b  reason: collision with root package name */
    private final String f44091b;

    /* renamed from: c  reason: collision with root package name */
    private final String f44092c;

    /* renamed from: d  reason: collision with root package name */
    private final String f44093d;

    /* compiled from: AutoValue_GraphicDeviceInfo.java */
    /* loaded from: classes.dex */
    static final class b extends d.a {

        /* renamed from: a  reason: collision with root package name */
        private String f44094a;

        /* renamed from: b  reason: collision with root package name */
        private String f44095b;

        /* renamed from: c  reason: collision with root package name */
        private String f44096c;

        /* renamed from: d  reason: collision with root package name */
        private String f44097d;

        @Override // h0.d.a
        public d a() {
            String str = "";
            if (this.f44094a == null) {
                str = " glVersion";
            }
            if (this.f44095b == null) {
                str = str + " eglVersion";
            }
            if (this.f44096c == null) {
                str = str + " glExtensions";
            }
            if (this.f44097d == null) {
                str = str + " eglExtensions";
            }
            if (str.isEmpty()) {
                return new a(this.f44094a, this.f44095b, this.f44096c, this.f44097d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // h0.d.a
        public d.a b(String str) {
            if (str != null) {
                this.f44097d = str;
                return this;
            }
            throw new NullPointerException("Null eglExtensions");
        }

        @Override // h0.d.a
        public d.a c(String str) {
            if (str != null) {
                this.f44095b = str;
                return this;
            }
            throw new NullPointerException("Null eglVersion");
        }

        @Override // h0.d.a
        public d.a d(String str) {
            if (str != null) {
                this.f44096c = str;
                return this;
            }
            throw new NullPointerException("Null glExtensions");
        }

        @Override // h0.d.a
        public d.a e(String str) {
            if (str != null) {
                this.f44094a = str;
                return this;
            }
            throw new NullPointerException("Null glVersion");
        }
    }

    @Override // h0.d
    public String b() {
        return this.f44093d;
    }

    @Override // h0.d
    public String c() {
        return this.f44091b;
    }

    @Override // h0.d
    public String d() {
        return this.f44092c;
    }

    @Override // h0.d
    public String e() {
        return this.f44090a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f44090a.equals(dVar.e()) && this.f44091b.equals(dVar.c()) && this.f44092c.equals(dVar.d()) && this.f44093d.equals(dVar.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f44090a.hashCode() ^ 1000003) * 1000003) ^ this.f44091b.hashCode()) * 1000003) ^ this.f44092c.hashCode()) * 1000003) ^ this.f44093d.hashCode();
    }

    public String toString() {
        return "GraphicDeviceInfo{glVersion=" + this.f44090a + ", eglVersion=" + this.f44091b + ", glExtensions=" + this.f44092c + ", eglExtensions=" + this.f44093d + "}";
    }

    private a(String str, String str2, String str3, String str4) {
        this.f44090a = str;
        this.f44091b = str2;
        this.f44092c = str3;
        this.f44093d = str4;
    }
}
