package com.google.firebase.firestore;
/* compiled from: FirebaseFirestoreSettings.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final String f18825a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f18826b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f18827c;

    /* renamed from: d  reason: collision with root package name */
    private final long f18828d;

    /* compiled from: FirebaseFirestoreSettings.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private String f18829a = "firestore.googleapis.com";

        /* renamed from: b  reason: collision with root package name */
        private boolean f18830b = true;

        /* renamed from: c  reason: collision with root package name */
        private boolean f18831c = true;

        /* renamed from: d  reason: collision with root package name */
        private long f18832d = 104857600;

        public h e() {
            if (!this.f18830b && this.f18829a.equals("firestore.googleapis.com")) {
                throw new IllegalStateException("You can't set the 'sslEnabled' setting unless you also set a non-default 'host'.");
            }
            return new h(this);
        }
    }

    public long a() {
        return this.f18828d;
    }

    public String b() {
        return this.f18825a;
    }

    public boolean c() {
        return this.f18827c;
    }

    public boolean d() {
        return this.f18826b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f18825a.equals(hVar.f18825a) && this.f18826b == hVar.f18826b && this.f18827c == hVar.f18827c && this.f18828d == hVar.f18828d) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f18825a.hashCode() * 31) + (this.f18826b ? 1 : 0)) * 31) + (this.f18827c ? 1 : 0)) * 31) + ((int) this.f18828d);
    }

    public String toString() {
        return "FirebaseFirestoreSettings{host=" + this.f18825a + ", sslEnabled=" + this.f18826b + ", persistenceEnabled=" + this.f18827c + ", cacheSizeBytes=" + this.f18828d + "}";
    }

    private h(b bVar) {
        this.f18825a = bVar.f18829a;
        this.f18826b = bVar.f18830b;
        this.f18827c = bVar.f18831c;
        this.f18828d = bVar.f18832d;
    }
}
