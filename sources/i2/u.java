package i2;

import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import com.facebook.spectrum.image.ImageSize;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import okhttp3.internal.http2.Http2;
/* compiled from: WorkSpec.kt */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: x */
    public static final a f44788x = new a(null);

    /* renamed from: y */
    private static final String f44789y;

    /* renamed from: z */
    public static final m.a<List<c>, List<WorkInfo>> f44790z;

    /* renamed from: a */
    public final String f44791a;

    /* renamed from: b */
    public WorkInfo.State f44792b;

    /* renamed from: c */
    public String f44793c;

    /* renamed from: d */
    public String f44794d;

    /* renamed from: e */
    public androidx.work.f f44795e;

    /* renamed from: f */
    public androidx.work.f f44796f;

    /* renamed from: g */
    public long f44797g;

    /* renamed from: h */
    public long f44798h;

    /* renamed from: i */
    public long f44799i;

    /* renamed from: j */
    public androidx.work.d f44800j;

    /* renamed from: k */
    public int f44801k;

    /* renamed from: l */
    public BackoffPolicy f44802l;

    /* renamed from: m */
    public long f44803m;

    /* renamed from: n */
    public long f44804n;

    /* renamed from: o */
    public long f44805o;

    /* renamed from: p */
    public long f44806p;

    /* renamed from: q */
    public boolean f44807q;

    /* renamed from: r */
    public OutOfQuotaPolicy f44808r;

    /* renamed from: s */
    private int f44809s;

    /* renamed from: t */
    private final int f44810t;

    /* renamed from: u */
    private long f44811u;

    /* renamed from: v */
    private int f44812v;

    /* renamed from: w */
    private final int f44813w;

    /* compiled from: WorkSpec.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final long a(boolean z10, int i10, BackoffPolicy backoffPolicy, long j10, long j11, int i11, boolean z11, long j12, long j13, long j14, long j15) {
            long e10;
            long c10;
            kotlin.jvm.internal.r.g(backoffPolicy, "backoffPolicy");
            if (j15 != Long.MAX_VALUE && z11) {
                if (i11 == 0) {
                    return j15;
                }
                c10 = ok.g.c(j15, 900000 + j11);
                return c10;
            }
            if (z10) {
                e10 = ok.g.e(backoffPolicy == BackoffPolicy.LINEAR ? i10 * j10 : Math.scalb((float) j10, i10 - 1), 18000000L);
                return j11 + e10;
            } else if (!z11) {
                if (j11 == -1) {
                    return Long.MAX_VALUE;
                }
                return j11 + j12;
            } else {
                long j16 = i11 == 0 ? j11 + j12 : j11 + j14;
                if ((j13 != j14) && i11 == 0) {
                    j16 += j14 - j13;
                }
                return j16;
            }
        }
    }

    /* compiled from: WorkSpec.kt */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a */
        public String f44814a;

        /* renamed from: b */
        public WorkInfo.State f44815b;

        public b(String id2, WorkInfo.State state) {
            kotlin.jvm.internal.r.g(id2, "id");
            kotlin.jvm.internal.r.g(state, "state");
            this.f44814a = id2;
            this.f44815b = state;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (kotlin.jvm.internal.r.b(this.f44814a, bVar.f44814a) && this.f44815b == bVar.f44815b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f44814a.hashCode() * 31) + this.f44815b.hashCode();
        }

        public String toString() {
            return "IdAndState(id=" + this.f44814a + ", state=" + this.f44815b + ')';
        }
    }

    /* compiled from: WorkSpec.kt */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a */
        private final String f44816a;

        /* renamed from: b */
        private final WorkInfo.State f44817b;

        /* renamed from: c */
        private final androidx.work.f f44818c;

        /* renamed from: d */
        private final long f44819d;

        /* renamed from: e */
        private final long f44820e;

        /* renamed from: f */
        private final long f44821f;

        /* renamed from: g */
        private final androidx.work.d f44822g;

        /* renamed from: h */
        private final int f44823h;

        /* renamed from: i */
        private BackoffPolicy f44824i;

        /* renamed from: j */
        private long f44825j;

        /* renamed from: k */
        private long f44826k;

        /* renamed from: l */
        private int f44827l;

        /* renamed from: m */
        private final int f44828m;

        /* renamed from: n */
        private final long f44829n;

        /* renamed from: o */
        private final int f44830o;

        /* renamed from: p */
        private final List<String> f44831p;

        /* renamed from: q */
        private final List<androidx.work.f> f44832q;

        public c(String id2, WorkInfo.State state, androidx.work.f output, long j10, long j11, long j12, androidx.work.d constraints, int i10, BackoffPolicy backoffPolicy, long j13, long j14, int i11, int i12, long j15, int i13, List<String> tags, List<androidx.work.f> progress) {
            kotlin.jvm.internal.r.g(id2, "id");
            kotlin.jvm.internal.r.g(state, "state");
            kotlin.jvm.internal.r.g(output, "output");
            kotlin.jvm.internal.r.g(constraints, "constraints");
            kotlin.jvm.internal.r.g(backoffPolicy, "backoffPolicy");
            kotlin.jvm.internal.r.g(tags, "tags");
            kotlin.jvm.internal.r.g(progress, "progress");
            this.f44816a = id2;
            this.f44817b = state;
            this.f44818c = output;
            this.f44819d = j10;
            this.f44820e = j11;
            this.f44821f = j12;
            this.f44822g = constraints;
            this.f44823h = i10;
            this.f44824i = backoffPolicy;
            this.f44825j = j13;
            this.f44826k = j14;
            this.f44827l = i11;
            this.f44828m = i12;
            this.f44829n = j15;
            this.f44830o = i13;
            this.f44831p = tags;
            this.f44832q = progress;
        }

        private final long a() {
            if (this.f44817b == WorkInfo.State.ENQUEUED) {
                return u.f44788x.a(c(), this.f44823h, this.f44824i, this.f44825j, this.f44826k, this.f44827l, d(), this.f44819d, this.f44821f, this.f44820e, this.f44829n);
            }
            return Long.MAX_VALUE;
        }

        private final WorkInfo.b b() {
            long j10 = this.f44820e;
            if (j10 != 0) {
                return new WorkInfo.b(j10, this.f44821f);
            }
            return null;
        }

        public final boolean c() {
            if (this.f44817b == WorkInfo.State.ENQUEUED && this.f44823h > 0) {
                return true;
            }
            return false;
        }

        public final boolean d() {
            if (this.f44820e != 0) {
                return true;
            }
            return false;
        }

        public final WorkInfo e() {
            androidx.work.f fVar;
            if (!this.f44832q.isEmpty()) {
                fVar = this.f44832q.get(0);
            } else {
                fVar = androidx.work.f.f7026c;
            }
            androidx.work.f progress = fVar;
            UUID fromString = UUID.fromString(this.f44816a);
            kotlin.jvm.internal.r.f(fromString, "fromString(id)");
            WorkInfo.State state = this.f44817b;
            HashSet hashSet = new HashSet(this.f44831p);
            androidx.work.f fVar2 = this.f44818c;
            kotlin.jvm.internal.r.f(progress, "progress");
            return new WorkInfo(fromString, state, hashSet, fVar2, progress, this.f44823h, this.f44828m, this.f44822g, this.f44819d, b(), a(), this.f44830o);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (kotlin.jvm.internal.r.b(this.f44816a, cVar.f44816a) && this.f44817b == cVar.f44817b && kotlin.jvm.internal.r.b(this.f44818c, cVar.f44818c) && this.f44819d == cVar.f44819d && this.f44820e == cVar.f44820e && this.f44821f == cVar.f44821f && kotlin.jvm.internal.r.b(this.f44822g, cVar.f44822g) && this.f44823h == cVar.f44823h && this.f44824i == cVar.f44824i && this.f44825j == cVar.f44825j && this.f44826k == cVar.f44826k && this.f44827l == cVar.f44827l && this.f44828m == cVar.f44828m && this.f44829n == cVar.f44829n && this.f44830o == cVar.f44830o && kotlin.jvm.internal.r.b(this.f44831p, cVar.f44831p) && kotlin.jvm.internal.r.b(this.f44832q, cVar.f44832q)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((this.f44816a.hashCode() * 31) + this.f44817b.hashCode()) * 31) + this.f44818c.hashCode()) * 31) + Long.hashCode(this.f44819d)) * 31) + Long.hashCode(this.f44820e)) * 31) + Long.hashCode(this.f44821f)) * 31) + this.f44822g.hashCode()) * 31) + Integer.hashCode(this.f44823h)) * 31) + this.f44824i.hashCode()) * 31) + Long.hashCode(this.f44825j)) * 31) + Long.hashCode(this.f44826k)) * 31) + Integer.hashCode(this.f44827l)) * 31) + Integer.hashCode(this.f44828m)) * 31) + Long.hashCode(this.f44829n)) * 31) + Integer.hashCode(this.f44830o)) * 31) + this.f44831p.hashCode()) * 31) + this.f44832q.hashCode();
        }

        public String toString() {
            return "WorkInfoPojo(id=" + this.f44816a + ", state=" + this.f44817b + ", output=" + this.f44818c + ", initialDelay=" + this.f44819d + ", intervalDuration=" + this.f44820e + ", flexDuration=" + this.f44821f + ", constraints=" + this.f44822g + ", runAttemptCount=" + this.f44823h + ", backoffPolicy=" + this.f44824i + ", backoffDelayDuration=" + this.f44825j + ", lastEnqueueTime=" + this.f44826k + ", periodCount=" + this.f44827l + ", generation=" + this.f44828m + ", nextScheduleTimeOverride=" + this.f44829n + ", stopReason=" + this.f44830o + ", tags=" + this.f44831p + ", progress=" + this.f44832q + ')';
        }
    }

    static {
        String i10 = androidx.work.n.i("WorkSpec");
        kotlin.jvm.internal.r.f(i10, "tagWithPrefix(\"WorkSpec\")");
        f44789y = i10;
        f44790z = new t();
    }

    public u(String id2, WorkInfo.State state, String workerClassName, String inputMergerClassName, androidx.work.f input, androidx.work.f output, long j10, long j11, long j12, androidx.work.d constraints, int i10, BackoffPolicy backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, OutOfQuotaPolicy outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14) {
        kotlin.jvm.internal.r.g(id2, "id");
        kotlin.jvm.internal.r.g(state, "state");
        kotlin.jvm.internal.r.g(workerClassName, "workerClassName");
        kotlin.jvm.internal.r.g(inputMergerClassName, "inputMergerClassName");
        kotlin.jvm.internal.r.g(input, "input");
        kotlin.jvm.internal.r.g(output, "output");
        kotlin.jvm.internal.r.g(constraints, "constraints");
        kotlin.jvm.internal.r.g(backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.r.g(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f44791a = id2;
        this.f44792b = state;
        this.f44793c = workerClassName;
        this.f44794d = inputMergerClassName;
        this.f44795e = input;
        this.f44796f = output;
        this.f44797g = j10;
        this.f44798h = j11;
        this.f44799i = j12;
        this.f44800j = constraints;
        this.f44801k = i10;
        this.f44802l = backoffPolicy;
        this.f44803m = j13;
        this.f44804n = j14;
        this.f44805o = j15;
        this.f44806p = j16;
        this.f44807q = z10;
        this.f44808r = outOfQuotaPolicy;
        this.f44809s = i11;
        this.f44810t = i12;
        this.f44811u = j17;
        this.f44812v = i13;
        this.f44813w = i14;
    }

    public static final List b(List list) {
        int t10;
        if (list != null) {
            List<c> list2 = list;
            t10 = yj.s.t(list2, 10);
            ArrayList arrayList = new ArrayList(t10);
            for (c cVar : list2) {
                arrayList.add(cVar.e());
            }
            return arrayList;
        }
        return null;
    }

    public static /* synthetic */ u e(u uVar, String str, WorkInfo.State state, String str2, String str3, androidx.work.f fVar, androidx.work.f fVar2, long j10, long j11, long j12, androidx.work.d dVar, int i10, BackoffPolicy backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, OutOfQuotaPolicy outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, int i15, Object obj) {
        String str4 = (i15 & 1) != 0 ? uVar.f44791a : str;
        WorkInfo.State state2 = (i15 & 2) != 0 ? uVar.f44792b : state;
        String str5 = (i15 & 4) != 0 ? uVar.f44793c : str2;
        String str6 = (i15 & 8) != 0 ? uVar.f44794d : str3;
        androidx.work.f fVar3 = (i15 & 16) != 0 ? uVar.f44795e : fVar;
        androidx.work.f fVar4 = (i15 & 32) != 0 ? uVar.f44796f : fVar2;
        long j18 = (i15 & 64) != 0 ? uVar.f44797g : j10;
        long j19 = (i15 & 128) != 0 ? uVar.f44798h : j11;
        long j20 = (i15 & 256) != 0 ? uVar.f44799i : j12;
        androidx.work.d dVar2 = (i15 & 512) != 0 ? uVar.f44800j : dVar;
        return uVar.d(str4, state2, str5, str6, fVar3, fVar4, j18, j19, j20, dVar2, (i15 & 1024) != 0 ? uVar.f44801k : i10, (i15 & 2048) != 0 ? uVar.f44802l : backoffPolicy, (i15 & 4096) != 0 ? uVar.f44803m : j13, (i15 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? uVar.f44804n : j14, (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uVar.f44805o : j15, (i15 & 32768) != 0 ? uVar.f44806p : j16, (i15 & ImageSize.MAX_IMAGE_SIDE_DIMENSION) != 0 ? uVar.f44807q : z10, (131072 & i15) != 0 ? uVar.f44808r : outOfQuotaPolicy, (i15 & MediaHttpUploader.MINIMUM_CHUNK_SIZE) != 0 ? uVar.f44809s : i11, (i15 & 524288) != 0 ? uVar.f44810t : i12, (i15 & 1048576) != 0 ? uVar.f44811u : j17, (i15 & 2097152) != 0 ? uVar.f44812v : i13, (i15 & 4194304) != 0 ? uVar.f44813w : i14);
    }

    public final long c() {
        return f44788x.a(l(), this.f44801k, this.f44802l, this.f44803m, this.f44804n, this.f44809s, m(), this.f44797g, this.f44799i, this.f44798h, this.f44811u);
    }

    public final u d(String id2, WorkInfo.State state, String workerClassName, String inputMergerClassName, androidx.work.f input, androidx.work.f output, long j10, long j11, long j12, androidx.work.d constraints, int i10, BackoffPolicy backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, OutOfQuotaPolicy outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14) {
        kotlin.jvm.internal.r.g(id2, "id");
        kotlin.jvm.internal.r.g(state, "state");
        kotlin.jvm.internal.r.g(workerClassName, "workerClassName");
        kotlin.jvm.internal.r.g(inputMergerClassName, "inputMergerClassName");
        kotlin.jvm.internal.r.g(input, "input");
        kotlin.jvm.internal.r.g(output, "output");
        kotlin.jvm.internal.r.g(constraints, "constraints");
        kotlin.jvm.internal.r.g(backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.r.g(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new u(id2, state, workerClassName, inputMergerClassName, input, output, j10, j11, j12, constraints, i10, backoffPolicy, j13, j14, j15, j16, z10, outOfQuotaPolicy, i11, i12, j17, i13, i14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (kotlin.jvm.internal.r.b(this.f44791a, uVar.f44791a) && this.f44792b == uVar.f44792b && kotlin.jvm.internal.r.b(this.f44793c, uVar.f44793c) && kotlin.jvm.internal.r.b(this.f44794d, uVar.f44794d) && kotlin.jvm.internal.r.b(this.f44795e, uVar.f44795e) && kotlin.jvm.internal.r.b(this.f44796f, uVar.f44796f) && this.f44797g == uVar.f44797g && this.f44798h == uVar.f44798h && this.f44799i == uVar.f44799i && kotlin.jvm.internal.r.b(this.f44800j, uVar.f44800j) && this.f44801k == uVar.f44801k && this.f44802l == uVar.f44802l && this.f44803m == uVar.f44803m && this.f44804n == uVar.f44804n && this.f44805o == uVar.f44805o && this.f44806p == uVar.f44806p && this.f44807q == uVar.f44807q && this.f44808r == uVar.f44808r && this.f44809s == uVar.f44809s && this.f44810t == uVar.f44810t && this.f44811u == uVar.f44811u && this.f44812v == uVar.f44812v && this.f44813w == uVar.f44813w) {
            return true;
        }
        return false;
    }

    public final int f() {
        return this.f44810t;
    }

    public final long g() {
        return this.f44811u;
    }

    public final int h() {
        return this.f44812v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((((((((((((((((((((((((this.f44791a.hashCode() * 31) + this.f44792b.hashCode()) * 31) + this.f44793c.hashCode()) * 31) + this.f44794d.hashCode()) * 31) + this.f44795e.hashCode()) * 31) + this.f44796f.hashCode()) * 31) + Long.hashCode(this.f44797g)) * 31) + Long.hashCode(this.f44798h)) * 31) + Long.hashCode(this.f44799i)) * 31) + this.f44800j.hashCode()) * 31) + Integer.hashCode(this.f44801k)) * 31) + this.f44802l.hashCode()) * 31) + Long.hashCode(this.f44803m)) * 31) + Long.hashCode(this.f44804n)) * 31) + Long.hashCode(this.f44805o)) * 31) + Long.hashCode(this.f44806p)) * 31;
        boolean z10 = this.f44807q;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        return ((((((((((((hashCode + i10) * 31) + this.f44808r.hashCode()) * 31) + Integer.hashCode(this.f44809s)) * 31) + Integer.hashCode(this.f44810t)) * 31) + Long.hashCode(this.f44811u)) * 31) + Integer.hashCode(this.f44812v)) * 31) + Integer.hashCode(this.f44813w);
    }

    public final int i() {
        return this.f44809s;
    }

    public final int j() {
        return this.f44813w;
    }

    public final boolean k() {
        return !kotlin.jvm.internal.r.b(androidx.work.d.f7005j, this.f44800j);
    }

    public final boolean l() {
        if (this.f44792b == WorkInfo.State.ENQUEUED && this.f44801k > 0) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        if (this.f44798h != 0) {
            return true;
        }
        return false;
    }

    public final void n(long j10) {
        this.f44811u = j10;
    }

    public final void o(int i10) {
        this.f44812v = i10;
    }

    public final void p(long j10, long j11) {
        long c10;
        long g10;
        if (j10 < 900000) {
            androidx.work.n.e().k(f44789y, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        c10 = ok.g.c(j10, 900000L);
        this.f44798h = c10;
        if (j11 < 300000) {
            androidx.work.n.e().k(f44789y, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j11 > this.f44798h) {
            androidx.work.n e10 = androidx.work.n.e();
            String str = f44789y;
            e10.k(str, "Flex duration greater than interval duration; Changed to " + j10);
        }
        g10 = ok.g.g(j11, 300000L, this.f44798h);
        this.f44799i = g10;
    }

    public String toString() {
        return "{WorkSpec: " + this.f44791a + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ u(java.lang.String r35, androidx.work.WorkInfo.State r36, java.lang.String r37, java.lang.String r38, androidx.work.f r39, androidx.work.f r40, long r41, long r43, long r45, androidx.work.d r47, int r48, androidx.work.BackoffPolicy r49, long r50, long r52, long r54, long r56, boolean r58, androidx.work.OutOfQuotaPolicy r59, int r60, int r61, long r62, int r64, int r65, int r66, kotlin.jvm.internal.j r67) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.u.<init>(java.lang.String, androidx.work.WorkInfo$State, java.lang.String, java.lang.String, androidx.work.f, androidx.work.f, long, long, long, androidx.work.d, int, androidx.work.BackoffPolicy, long, long, long, long, boolean, androidx.work.OutOfQuotaPolicy, int, int, long, int, int, int, kotlin.jvm.internal.j):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(String id2, String workerClassName_) {
        this(id2, null, workerClassName_, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, 8388602, null);
        kotlin.jvm.internal.r.g(id2, "id");
        kotlin.jvm.internal.r.g(workerClassName_, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(String newId, u other) {
        this(newId, other.f44792b, other.f44793c, other.f44794d, new androidx.work.f(other.f44795e), new androidx.work.f(other.f44796f), other.f44797g, other.f44798h, other.f44799i, new androidx.work.d(other.f44800j), other.f44801k, other.f44802l, other.f44803m, other.f44804n, other.f44805o, other.f44806p, other.f44807q, other.f44808r, other.f44809s, 0, other.f44811u, other.f44812v, other.f44813w, 524288, null);
        kotlin.jvm.internal.r.g(newId, "newId");
        kotlin.jvm.internal.r.g(other, "other");
    }
}
