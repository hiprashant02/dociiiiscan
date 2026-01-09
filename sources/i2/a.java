package i2;
/* compiled from: Dependency.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f44742a;

    /* renamed from: b  reason: collision with root package name */
    private final String f44743b;

    public a(String workSpecId, String prerequisiteId) {
        kotlin.jvm.internal.r.g(workSpecId, "workSpecId");
        kotlin.jvm.internal.r.g(prerequisiteId, "prerequisiteId");
        this.f44742a = workSpecId;
        this.f44743b = prerequisiteId;
    }

    public final String a() {
        return this.f44743b;
    }

    public final String b() {
        return this.f44742a;
    }
}
