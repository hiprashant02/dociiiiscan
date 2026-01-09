package com.google.firebase.installations;

import com.google.firebase.installations.f;
/* compiled from: AutoValue_InstallationTokenResult.java */
/* loaded from: classes2.dex */
final class a extends f {

    /* renamed from: a  reason: collision with root package name */
    private final String f19335a;

    /* renamed from: b  reason: collision with root package name */
    private final long f19336b;

    /* renamed from: c  reason: collision with root package name */
    private final long f19337c;

    /* compiled from: AutoValue_InstallationTokenResult.java */
    /* loaded from: classes2.dex */
    static final class b extends f.a {

        /* renamed from: a  reason: collision with root package name */
        private String f19338a;

        /* renamed from: b  reason: collision with root package name */
        private Long f19339b;

        /* renamed from: c  reason: collision with root package name */
        private Long f19340c;

        @Override // com.google.firebase.installations.f.a
        public f a() {
            String str = "";
            if (this.f19338a == null) {
                str = " token";
            }
            if (this.f19339b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f19340c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new a(this.f19338a, this.f19339b.longValue(), this.f19340c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.f.a
        public f.a b(String str) {
            if (str != null) {
                this.f19338a = str;
                return this;
            }
            throw new NullPointerException("Null token");
        }

        @Override // com.google.firebase.installations.f.a
        public f.a c(long j10) {
            this.f19340c = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.firebase.installations.f.a
        public f.a d(long j10) {
            this.f19339b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.firebase.installations.f
    public String b() {
        return this.f19335a;
    }

    @Override // com.google.firebase.installations.f
    public long c() {
        return this.f19337c;
    }

    @Override // com.google.firebase.installations.f
    public long d() {
        return this.f19336b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f19335a.equals(fVar.b()) && this.f19336b == fVar.d() && this.f19337c == fVar.c()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f19336b;
        long j11 = this.f19337c;
        return ((((this.f19335a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f19335a + ", tokenExpirationTimestamp=" + this.f19336b + ", tokenCreationTimestamp=" + this.f19337c + "}";
    }

    private a(String str, long j10, long j11) {
        this.f19335a = str;
        this.f19336b = j10;
        this.f19337c = j11;
    }
}
