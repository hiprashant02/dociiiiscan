package androidx.work;

import java.util.Set;
import java.util.UUID;
import yj.r0;
/* compiled from: WorkRequest.kt */
/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: d  reason: collision with root package name */
    public static final b f7332d = new b(null);

    /* renamed from: a  reason: collision with root package name */
    private final UUID f7333a;

    /* renamed from: b  reason: collision with root package name */
    private final i2.u f7334b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<String> f7335c;

    /* compiled from: WorkRequest.kt */
    /* loaded from: classes.dex */
    public static abstract class a<B extends a<B, ?>, W extends w> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<? extends m> f7336a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f7337b;

        /* renamed from: c  reason: collision with root package name */
        private UUID f7338c;

        /* renamed from: d  reason: collision with root package name */
        private i2.u f7339d;

        /* renamed from: e  reason: collision with root package name */
        private final Set<String> f7340e;

        public a(Class<? extends m> workerClass) {
            Set<String> e10;
            kotlin.jvm.internal.r.g(workerClass, "workerClass");
            this.f7336a = workerClass;
            UUID randomUUID = UUID.randomUUID();
            kotlin.jvm.internal.r.f(randomUUID, "randomUUID()");
            this.f7338c = randomUUID;
            String uuid = this.f7338c.toString();
            kotlin.jvm.internal.r.f(uuid, "id.toString()");
            String name = workerClass.getName();
            kotlin.jvm.internal.r.f(name, "workerClass.name");
            this.f7339d = new i2.u(uuid, name);
            String name2 = workerClass.getName();
            kotlin.jvm.internal.r.f(name2, "workerClass.name");
            e10 = r0.e(name2);
            this.f7340e = e10;
        }

        public final B a(String tag) {
            kotlin.jvm.internal.r.g(tag, "tag");
            this.f7340e.add(tag);
            return g();
        }

        public final W b() {
            boolean z10;
            W c10 = c();
            d dVar = this.f7339d.f44800j;
            boolean z11 = false;
            if (!dVar.e() && !dVar.f() && !dVar.g() && !dVar.h()) {
                z10 = false;
            } else {
                z10 = true;
            }
            i2.u uVar = this.f7339d;
            if (uVar.f44807q) {
                if (!z10) {
                    if (uVar.f44797g <= 0) {
                        z11 = true;
                    }
                    if (!z11) {
                        throw new IllegalArgumentException("Expedited jobs cannot be delayed".toString());
                    }
                } else {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints".toString());
                }
            }
            UUID randomUUID = UUID.randomUUID();
            kotlin.jvm.internal.r.f(randomUUID, "randomUUID()");
            j(randomUUID);
            return c10;
        }

        public abstract W c();

        public final boolean d() {
            return this.f7337b;
        }

        public final UUID e() {
            return this.f7338c;
        }

        public final Set<String> f() {
            return this.f7340e;
        }

        public abstract B g();

        public final i2.u h() {
            return this.f7339d;
        }

        public final B i(d constraints) {
            kotlin.jvm.internal.r.g(constraints, "constraints");
            this.f7339d.f44800j = constraints;
            return g();
        }

        public final B j(UUID id2) {
            kotlin.jvm.internal.r.g(id2, "id");
            this.f7338c = id2;
            String uuid = id2.toString();
            kotlin.jvm.internal.r.f(uuid, "id.toString()");
            this.f7339d = new i2.u(uuid, this.f7339d);
            return g();
        }

        public final B k(f inputData) {
            kotlin.jvm.internal.r.g(inputData, "inputData");
            this.f7339d.f44795e = inputData;
            return g();
        }
    }

    /* compiled from: WorkRequest.kt */
    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public w(UUID id2, i2.u workSpec, Set<String> tags) {
        kotlin.jvm.internal.r.g(id2, "id");
        kotlin.jvm.internal.r.g(workSpec, "workSpec");
        kotlin.jvm.internal.r.g(tags, "tags");
        this.f7333a = id2;
        this.f7334b = workSpec;
        this.f7335c = tags;
    }

    public UUID a() {
        return this.f7333a;
    }

    public final String b() {
        String uuid = a().toString();
        kotlin.jvm.internal.r.f(uuid, "id.toString()");
        return uuid;
    }

    public final Set<String> c() {
        return this.f7335c;
    }

    public final i2.u d() {
        return this.f7334b;
    }
}
