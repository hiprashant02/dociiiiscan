package i2;
/* compiled from: WorkProgress.kt */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    private final String f44779a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.work.f f44780b;

    public q(String workSpecId, androidx.work.f progress) {
        kotlin.jvm.internal.r.g(workSpecId, "workSpecId");
        kotlin.jvm.internal.r.g(progress, "progress");
        this.f44779a = workSpecId;
        this.f44780b = progress;
    }

    public final androidx.work.f a() {
        return this.f44780b;
    }

    public final String b() {
        return this.f44779a;
    }
}
