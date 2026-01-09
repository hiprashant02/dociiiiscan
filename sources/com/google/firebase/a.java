package com.google.firebase;
/* compiled from: AutoValue_StartupTime.java */
/* loaded from: classes2.dex */
final class a extends l {

    /* renamed from: a  reason: collision with root package name */
    private final long f18441a;

    /* renamed from: b  reason: collision with root package name */
    private final long f18442b;

    /* renamed from: c  reason: collision with root package name */
    private final long f18443c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(long j10, long j11, long j12) {
        this.f18441a = j10;
        this.f18442b = j11;
        this.f18443c = j12;
    }

    @Override // com.google.firebase.l
    public long b() {
        return this.f18442b;
    }

    @Override // com.google.firebase.l
    public long c() {
        return this.f18441a;
    }

    @Override // com.google.firebase.l
    public long d() {
        return this.f18443c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f18441a == lVar.c() && this.f18442b == lVar.b() && this.f18443c == lVar.d()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f18441a;
        long j11 = this.f18442b;
        long j12 = this.f18443c;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f18441a + ", elapsedRealtime=" + this.f18442b + ", uptimeMillis=" + this.f18443c + "}";
    }
}
