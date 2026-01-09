package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.util.Set;
/* compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
/* loaded from: classes2.dex */
final class b extends SchedulerConfig.b {

    /* renamed from: a  reason: collision with root package name */
    private final long f16593a;

    /* renamed from: b  reason: collision with root package name */
    private final long f16594b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<SchedulerConfig.Flag> f16595c;

    /* compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    /* renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    static final class C0320b extends SchedulerConfig.b.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f16596a;

        /* renamed from: b  reason: collision with root package name */
        private Long f16597b;

        /* renamed from: c  reason: collision with root package name */
        private Set<SchedulerConfig.Flag> f16598c;

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b.a
        public SchedulerConfig.b a() {
            String str = "";
            if (this.f16596a == null) {
                str = " delta";
            }
            if (this.f16597b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f16598c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new b(this.f16596a.longValue(), this.f16597b.longValue(), this.f16598c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b.a
        public SchedulerConfig.b.a b(long j10) {
            this.f16596a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b.a
        public SchedulerConfig.b.a c(Set<SchedulerConfig.Flag> set) {
            if (set != null) {
                this.f16598c = set;
                return this;
            }
            throw new NullPointerException("Null flags");
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b.a
        public SchedulerConfig.b.a d(long j10) {
            this.f16597b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b
    long b() {
        return this.f16593a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b
    Set<SchedulerConfig.Flag> c() {
        return this.f16595c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b
    long d() {
        return this.f16594b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig.b)) {
            return false;
        }
        SchedulerConfig.b bVar = (SchedulerConfig.b) obj;
        if (this.f16593a == bVar.b() && this.f16594b == bVar.d() && this.f16595c.equals(bVar.c())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f16593a;
        long j11 = this.f16594b;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f16595c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f16593a + ", maxAllowedDelay=" + this.f16594b + ", flags=" + this.f16595c + "}";
    }

    private b(long j10, long j11, Set<SchedulerConfig.Flag> set) {
        this.f16593a = j10;
        this.f16594b = j11;
        this.f16595c = set;
    }
}
