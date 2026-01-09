package com.google.firebase.installations.local;

import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.local.b;
/* compiled from: AutoValue_PersistedInstallationEntry.java */
/* loaded from: classes2.dex */
final class a extends com.google.firebase.installations.local.b {

    /* renamed from: b  reason: collision with root package name */
    private final String f19369b;

    /* renamed from: c  reason: collision with root package name */
    private final PersistedInstallation.RegistrationStatus f19370c;

    /* renamed from: d  reason: collision with root package name */
    private final String f19371d;

    /* renamed from: e  reason: collision with root package name */
    private final String f19372e;

    /* renamed from: f  reason: collision with root package name */
    private final long f19373f;

    /* renamed from: g  reason: collision with root package name */
    private final long f19374g;

    /* renamed from: h  reason: collision with root package name */
    private final String f19375h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AutoValue_PersistedInstallationEntry.java */
    /* loaded from: classes2.dex */
    public static final class b extends b.a {

        /* renamed from: a  reason: collision with root package name */
        private String f19376a;

        /* renamed from: b  reason: collision with root package name */
        private PersistedInstallation.RegistrationStatus f19377b;

        /* renamed from: c  reason: collision with root package name */
        private String f19378c;

        /* renamed from: d  reason: collision with root package name */
        private String f19379d;

        /* renamed from: e  reason: collision with root package name */
        private Long f19380e;

        /* renamed from: f  reason: collision with root package name */
        private Long f19381f;

        /* renamed from: g  reason: collision with root package name */
        private String f19382g;

        @Override // com.google.firebase.installations.local.b.a
        public com.google.firebase.installations.local.b a() {
            String str = "";
            if (this.f19377b == null) {
                str = " registrationStatus";
            }
            if (this.f19380e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f19381f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new a(this.f19376a, this.f19377b, this.f19378c, this.f19379d, this.f19380e.longValue(), this.f19381f.longValue(), this.f19382g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.local.b.a
        public b.a b(String str) {
            this.f19378c = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.b.a
        public b.a c(long j10) {
            this.f19380e = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.firebase.installations.local.b.a
        public b.a d(String str) {
            this.f19376a = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.b.a
        public b.a e(String str) {
            this.f19382g = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.b.a
        public b.a f(String str) {
            this.f19379d = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.b.a
        public b.a g(PersistedInstallation.RegistrationStatus registrationStatus) {
            if (registrationStatus != null) {
                this.f19377b = registrationStatus;
                return this;
            }
            throw new NullPointerException("Null registrationStatus");
        }

        @Override // com.google.firebase.installations.local.b.a
        public b.a h(long j10) {
            this.f19381f = Long.valueOf(j10);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b() {
        }

        private b(com.google.firebase.installations.local.b bVar) {
            this.f19376a = bVar.d();
            this.f19377b = bVar.g();
            this.f19378c = bVar.b();
            this.f19379d = bVar.f();
            this.f19380e = Long.valueOf(bVar.c());
            this.f19381f = Long.valueOf(bVar.h());
            this.f19382g = bVar.e();
        }
    }

    @Override // com.google.firebase.installations.local.b
    public String b() {
        return this.f19371d;
    }

    @Override // com.google.firebase.installations.local.b
    public long c() {
        return this.f19373f;
    }

    @Override // com.google.firebase.installations.local.b
    public String d() {
        return this.f19369b;
    }

    @Override // com.google.firebase.installations.local.b
    public String e() {
        return this.f19375h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.firebase.installations.local.b)) {
            return false;
        }
        com.google.firebase.installations.local.b bVar = (com.google.firebase.installations.local.b) obj;
        String str3 = this.f19369b;
        if (str3 != null ? str3.equals(bVar.d()) : bVar.d() == null) {
            if (this.f19370c.equals(bVar.g()) && ((str = this.f19371d) != null ? str.equals(bVar.b()) : bVar.b() == null) && ((str2 = this.f19372e) != null ? str2.equals(bVar.f()) : bVar.f() == null) && this.f19373f == bVar.c() && this.f19374g == bVar.h()) {
                String str4 = this.f19375h;
                if (str4 == null) {
                    if (bVar.e() == null) {
                        return true;
                    }
                } else if (str4.equals(bVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.local.b
    public String f() {
        return this.f19372e;
    }

    @Override // com.google.firebase.installations.local.b
    public PersistedInstallation.RegistrationStatus g() {
        return this.f19370c;
    }

    @Override // com.google.firebase.installations.local.b
    public long h() {
        return this.f19374g;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String str = this.f19369b;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode4 = (((hashCode ^ 1000003) * 1000003) ^ this.f19370c.hashCode()) * 1000003;
        String str2 = this.f19371d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (hashCode4 ^ hashCode2) * 1000003;
        String str3 = this.f19372e;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        long j10 = this.f19373f;
        long j11 = this.f19374g;
        int i12 = (((((i11 ^ hashCode3) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f19375h;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i12 ^ i10;
    }

    @Override // com.google.firebase.installations.local.b
    public b.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f19369b + ", registrationStatus=" + this.f19370c + ", authToken=" + this.f19371d + ", refreshToken=" + this.f19372e + ", expiresInSecs=" + this.f19373f + ", tokenCreationEpochInSecs=" + this.f19374g + ", fisError=" + this.f19375h + "}";
    }

    private a(String str, PersistedInstallation.RegistrationStatus registrationStatus, String str2, String str3, long j10, long j11, String str4) {
        this.f19369b = str;
        this.f19370c = registrationStatus;
        this.f19371d = str2;
        this.f19372e = str3;
        this.f19373f = j10;
        this.f19374g = j11;
        this.f19375h = str4;
    }
}
