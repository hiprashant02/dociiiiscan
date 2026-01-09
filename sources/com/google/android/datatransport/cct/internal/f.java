package com.google.android.datatransport.cct.internal;

import com.google.android.datatransport.cct.internal.j;
import java.util.Arrays;
/* compiled from: AutoValue_LogEvent.java */
/* loaded from: classes2.dex */
final class f extends j {

    /* renamed from: a  reason: collision with root package name */
    private final long f16545a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f16546b;

    /* renamed from: c  reason: collision with root package name */
    private final long f16547c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f16548d;

    /* renamed from: e  reason: collision with root package name */
    private final String f16549e;

    /* renamed from: f  reason: collision with root package name */
    private final long f16550f;

    /* renamed from: g  reason: collision with root package name */
    private final NetworkConnectionInfo f16551g;

    /* compiled from: AutoValue_LogEvent.java */
    /* loaded from: classes2.dex */
    static final class b extends j.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f16552a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f16553b;

        /* renamed from: c  reason: collision with root package name */
        private Long f16554c;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f16555d;

        /* renamed from: e  reason: collision with root package name */
        private String f16556e;

        /* renamed from: f  reason: collision with root package name */
        private Long f16557f;

        /* renamed from: g  reason: collision with root package name */
        private NetworkConnectionInfo f16558g;

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j a() {
            String str = "";
            if (this.f16552a == null) {
                str = " eventTimeMs";
            }
            if (this.f16554c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f16557f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f16552a.longValue(), this.f16553b, this.f16554c.longValue(), this.f16555d, this.f16556e, this.f16557f.longValue(), this.f16558g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a b(Integer num) {
            this.f16553b = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a c(long j10) {
            this.f16552a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a d(long j10) {
            this.f16554c = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a e(NetworkConnectionInfo networkConnectionInfo) {
            this.f16558g = networkConnectionInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        j.a f(byte[] bArr) {
            this.f16555d = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        j.a g(String str) {
            this.f16556e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a h(long j10) {
            this.f16557f = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public Integer b() {
        return this.f16546b;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public long c() {
        return this.f16545a;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public long d() {
        return this.f16547c;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public NetworkConnectionInfo e() {
        return this.f16551g;
    }

    public boolean equals(Object obj) {
        Integer num;
        byte[] f10;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f16545a == jVar.c() && ((num = this.f16546b) != null ? num.equals(jVar.b()) : jVar.b() == null) && this.f16547c == jVar.d()) {
            byte[] bArr = this.f16548d;
            if (jVar instanceof f) {
                f10 = ((f) jVar).f16548d;
            } else {
                f10 = jVar.f();
            }
            if (Arrays.equals(bArr, f10) && ((str = this.f16549e) != null ? str.equals(jVar.g()) : jVar.g() == null) && this.f16550f == jVar.h()) {
                NetworkConnectionInfo networkConnectionInfo = this.f16551g;
                if (networkConnectionInfo == null) {
                    if (jVar.e() == null) {
                        return true;
                    }
                } else if (networkConnectionInfo.equals(jVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public byte[] f() {
        return this.f16548d;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public String g() {
        return this.f16549e;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public long h() {
        return this.f16550f;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        long j10 = this.f16545a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f16546b;
        int i11 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        long j11 = this.f16547c;
        int hashCode3 = (((((i10 ^ hashCode) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f16548d)) * 1000003;
        String str = this.f16549e;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        long j12 = this.f16550f;
        int i12 = (((hashCode3 ^ hashCode2) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.f16551g;
        if (networkConnectionInfo != null) {
            i11 = networkConnectionInfo.hashCode();
        }
        return i12 ^ i11;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f16545a + ", eventCode=" + this.f16546b + ", eventUptimeMs=" + this.f16547c + ", sourceExtension=" + Arrays.toString(this.f16548d) + ", sourceExtensionJsonProto3=" + this.f16549e + ", timezoneOffsetSeconds=" + this.f16550f + ", networkConnectionInfo=" + this.f16551g + "}";
    }

    private f(long j10, Integer num, long j11, byte[] bArr, String str, long j12, NetworkConnectionInfo networkConnectionInfo) {
        this.f16545a = j10;
        this.f16546b = num;
        this.f16547c = j11;
        this.f16548d = bArr;
        this.f16549e = str;
        this.f16550f = j12;
        this.f16551g = networkConnectionInfo;
    }
}
