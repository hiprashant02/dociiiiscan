package androidx.work;

import java.util.Set;
import java.util.UUID;
/* compiled from: WorkInfo.kt */
/* loaded from: classes.dex */
public final class WorkInfo {

    /* renamed from: m  reason: collision with root package name */
    public static final a f6938m = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final UUID f6939a;

    /* renamed from: b  reason: collision with root package name */
    private final State f6940b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<String> f6941c;

    /* renamed from: d  reason: collision with root package name */
    private final f f6942d;

    /* renamed from: e  reason: collision with root package name */
    private final f f6943e;

    /* renamed from: f  reason: collision with root package name */
    private final int f6944f;

    /* renamed from: g  reason: collision with root package name */
    private final int f6945g;

    /* renamed from: h  reason: collision with root package name */
    private final d f6946h;

    /* renamed from: i  reason: collision with root package name */
    private final long f6947i;

    /* renamed from: j  reason: collision with root package name */
    private final b f6948j;

    /* renamed from: k  reason: collision with root package name */
    private final long f6949k;

    /* renamed from: l  reason: collision with root package name */
    private final int f6950l;

    /* compiled from: WorkInfo.kt */
    /* loaded from: classes.dex */
    public enum State {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public final boolean isFinished() {
            if (this != SUCCEEDED && this != FAILED && this != CANCELLED) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: WorkInfo.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: WorkInfo.kt */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final long f6951a;

        /* renamed from: b  reason: collision with root package name */
        private final long f6952b;

        public b(long j10, long j11) {
            this.f6951a = j10;
            this.f6952b = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !kotlin.jvm.internal.r.b(b.class, obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            if (bVar.f6951a == this.f6951a && bVar.f6952b == this.f6952b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (Long.hashCode(this.f6951a) * 31) + Long.hashCode(this.f6952b);
        }

        public String toString() {
            return "PeriodicityInfo{repeatIntervalMillis=" + this.f6951a + ", flexIntervalMillis=" + this.f6952b + '}';
        }
    }

    public WorkInfo(UUID id2, State state, Set<String> tags, f outputData, f progress, int i10, int i11, d constraints, long j10, b bVar, long j11, int i12) {
        kotlin.jvm.internal.r.g(id2, "id");
        kotlin.jvm.internal.r.g(state, "state");
        kotlin.jvm.internal.r.g(tags, "tags");
        kotlin.jvm.internal.r.g(outputData, "outputData");
        kotlin.jvm.internal.r.g(progress, "progress");
        kotlin.jvm.internal.r.g(constraints, "constraints");
        this.f6939a = id2;
        this.f6940b = state;
        this.f6941c = tags;
        this.f6942d = outputData;
        this.f6943e = progress;
        this.f6944f = i10;
        this.f6945g = i11;
        this.f6946h = constraints;
        this.f6947i = j10;
        this.f6948j = bVar;
        this.f6949k = j11;
        this.f6950l = i12;
    }

    public final f a() {
        return this.f6943e;
    }

    public final State b() {
        return this.f6940b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.r.b(WorkInfo.class, obj.getClass())) {
            return false;
        }
        WorkInfo workInfo = (WorkInfo) obj;
        if (this.f6944f != workInfo.f6944f || this.f6945g != workInfo.f6945g || !kotlin.jvm.internal.r.b(this.f6939a, workInfo.f6939a) || this.f6940b != workInfo.f6940b || !kotlin.jvm.internal.r.b(this.f6942d, workInfo.f6942d) || !kotlin.jvm.internal.r.b(this.f6946h, workInfo.f6946h) || this.f6947i != workInfo.f6947i || !kotlin.jvm.internal.r.b(this.f6948j, workInfo.f6948j) || this.f6949k != workInfo.f6949k || this.f6950l != workInfo.f6950l || !kotlin.jvm.internal.r.b(this.f6941c, workInfo.f6941c)) {
            return false;
        }
        return kotlin.jvm.internal.r.b(this.f6943e, workInfo.f6943e);
    }

    public int hashCode() {
        int i10;
        int hashCode = ((((((((((((((((this.f6939a.hashCode() * 31) + this.f6940b.hashCode()) * 31) + this.f6942d.hashCode()) * 31) + this.f6941c.hashCode()) * 31) + this.f6943e.hashCode()) * 31) + this.f6944f) * 31) + this.f6945g) * 31) + this.f6946h.hashCode()) * 31) + Long.hashCode(this.f6947i)) * 31;
        b bVar = this.f6948j;
        if (bVar != null) {
            i10 = bVar.hashCode();
        } else {
            i10 = 0;
        }
        return ((((hashCode + i10) * 31) + Long.hashCode(this.f6949k)) * 31) + Integer.hashCode(this.f6950l);
    }

    public String toString() {
        return "WorkInfo{id='" + this.f6939a + "', state=" + this.f6940b + ", outputData=" + this.f6942d + ", tags=" + this.f6941c + ", progress=" + this.f6943e + ", runAttemptCount=" + this.f6944f + ", generation=" + this.f6945g + ", constraints=" + this.f6946h + ", initialDelayMillis=" + this.f6947i + ", periodicityInfo=" + this.f6948j + ", nextScheduleTimeMillis=" + this.f6949k + "}, stopReason=" + this.f6950l;
    }
}
