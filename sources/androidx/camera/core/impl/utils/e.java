package androidx.camera.core.impl.utils;
/* compiled from: LongRational.java */
/* loaded from: classes.dex */
final class e {

    /* renamed from: a  reason: collision with root package name */
    private final long f3090a;

    /* renamed from: b  reason: collision with root package name */
    private final long f3091b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(long j10, long j11) {
        this.f3090a = j10;
        this.f3091b = j11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long a() {
        return this.f3091b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long b() {
        return this.f3090a;
    }

    public String toString() {
        return this.f3090a + "/" + this.f3091b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(double d10) {
        this((long) (d10 * 10000.0d), 10000L);
    }
}
