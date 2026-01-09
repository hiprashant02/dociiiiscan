package com.google.android.datatransport.cct.internal;

import com.google.android.datatransport.cct.internal.k;
import java.util.List;
/* compiled from: AutoValue_LogRequest.java */
/* loaded from: classes2.dex */
final class g extends k {

    /* renamed from: a  reason: collision with root package name */
    private final long f16559a;

    /* renamed from: b  reason: collision with root package name */
    private final long f16560b;

    /* renamed from: c  reason: collision with root package name */
    private final ClientInfo f16561c;

    /* renamed from: d  reason: collision with root package name */
    private final Integer f16562d;

    /* renamed from: e  reason: collision with root package name */
    private final String f16563e;

    /* renamed from: f  reason: collision with root package name */
    private final List<j> f16564f;

    /* renamed from: g  reason: collision with root package name */
    private final QosTier f16565g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AutoValue_LogRequest.java */
    /* loaded from: classes2.dex */
    public static final class b extends k.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f16566a;

        /* renamed from: b  reason: collision with root package name */
        private Long f16567b;

        /* renamed from: c  reason: collision with root package name */
        private ClientInfo f16568c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f16569d;

        /* renamed from: e  reason: collision with root package name */
        private String f16570e;

        /* renamed from: f  reason: collision with root package name */
        private List<j> f16571f;

        /* renamed from: g  reason: collision with root package name */
        private QosTier f16572g;

        @Override // com.google.android.datatransport.cct.internal.k.a
        public k a() {
            String str = "";
            if (this.f16566a == null) {
                str = " requestTimeMs";
            }
            if (this.f16567b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f16566a.longValue(), this.f16567b.longValue(), this.f16568c, this.f16569d, this.f16570e, this.f16571f, this.f16572g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        public k.a b(ClientInfo clientInfo) {
            this.f16568c = clientInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        public k.a c(List<j> list) {
            this.f16571f = list;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        k.a d(Integer num) {
            this.f16569d = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        k.a e(String str) {
            this.f16570e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        public k.a f(QosTier qosTier) {
            this.f16572g = qosTier;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        public k.a g(long j10) {
            this.f16566a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.k.a
        public k.a h(long j10) {
            this.f16567b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.k
    public ClientInfo b() {
        return this.f16561c;
    }

    @Override // com.google.android.datatransport.cct.internal.k
    public List<j> c() {
        return this.f16564f;
    }

    @Override // com.google.android.datatransport.cct.internal.k
    public Integer d() {
        return this.f16562d;
    }

    @Override // com.google.android.datatransport.cct.internal.k
    public String e() {
        return this.f16563e;
    }

    public boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List<j> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f16559a == kVar.g() && this.f16560b == kVar.h() && ((clientInfo = this.f16561c) != null ? clientInfo.equals(kVar.b()) : kVar.b() == null) && ((num = this.f16562d) != null ? num.equals(kVar.d()) : kVar.d() == null) && ((str = this.f16563e) != null ? str.equals(kVar.e()) : kVar.e() == null) && ((list = this.f16564f) != null ? list.equals(kVar.c()) : kVar.c() == null)) {
            QosTier qosTier = this.f16565g;
            if (qosTier == null) {
                if (kVar.f() == null) {
                    return true;
                }
            } else if (qosTier.equals(kVar.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.k
    public QosTier f() {
        return this.f16565g;
    }

    @Override // com.google.android.datatransport.cct.internal.k
    public long g() {
        return this.f16559a;
    }

    @Override // com.google.android.datatransport.cct.internal.k
    public long h() {
        return this.f16560b;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        long j10 = this.f16559a;
        long j11 = this.f16560b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        ClientInfo clientInfo = this.f16561c;
        int i11 = 0;
        if (clientInfo == null) {
            hashCode = 0;
        } else {
            hashCode = clientInfo.hashCode();
        }
        int i12 = (i10 ^ hashCode) * 1000003;
        Integer num = this.f16562d;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i13 = (i12 ^ hashCode2) * 1000003;
        String str = this.f16563e;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i14 = (i13 ^ hashCode3) * 1000003;
        List<j> list = this.f16564f;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i15 = (i14 ^ hashCode4) * 1000003;
        QosTier qosTier = this.f16565g;
        if (qosTier != null) {
            i11 = qosTier.hashCode();
        }
        return i15 ^ i11;
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f16559a + ", requestUptimeMs=" + this.f16560b + ", clientInfo=" + this.f16561c + ", logSource=" + this.f16562d + ", logSourceName=" + this.f16563e + ", logEvents=" + this.f16564f + ", qosTier=" + this.f16565g + "}";
    }

    private g(long j10, long j11, ClientInfo clientInfo, Integer num, String str, List<j> list, QosTier qosTier) {
        this.f16559a = j10;
        this.f16560b = j11;
        this.f16561c = clientInfo;
        this.f16562d = num;
        this.f16563e = str;
        this.f16564f = list;
        this.f16565g = qosTier;
    }
}
