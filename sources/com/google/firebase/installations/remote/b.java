package com.google.firebase.installations.remote;

import com.google.firebase.installations.remote.TokenResult;
/* compiled from: AutoValue_TokenResult.java */
/* loaded from: classes2.dex */
final class b extends TokenResult {

    /* renamed from: a  reason: collision with root package name */
    private final String f19394a;

    /* renamed from: b  reason: collision with root package name */
    private final long f19395b;

    /* renamed from: c  reason: collision with root package name */
    private final TokenResult.ResponseCode f19396c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AutoValue_TokenResult.java */
    /* renamed from: com.google.firebase.installations.remote.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0367b extends TokenResult.a {

        /* renamed from: a  reason: collision with root package name */
        private String f19397a;

        /* renamed from: b  reason: collision with root package name */
        private Long f19398b;

        /* renamed from: c  reason: collision with root package name */
        private TokenResult.ResponseCode f19399c;

        @Override // com.google.firebase.installations.remote.TokenResult.a
        public TokenResult a() {
            String str = "";
            if (this.f19398b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new b(this.f19397a, this.f19398b.longValue(), this.f19399c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.remote.TokenResult.a
        public TokenResult.a b(TokenResult.ResponseCode responseCode) {
            this.f19399c = responseCode;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.a
        public TokenResult.a c(String str) {
            this.f19397a = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.a
        public TokenResult.a d(long j10) {
            this.f19398b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public TokenResult.ResponseCode b() {
        return this.f19396c;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public String c() {
        return this.f19394a;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public long d() {
        return this.f19395b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TokenResult)) {
            return false;
        }
        TokenResult tokenResult = (TokenResult) obj;
        String str = this.f19394a;
        if (str != null ? str.equals(tokenResult.c()) : tokenResult.c() == null) {
            if (this.f19395b == tokenResult.d()) {
                TokenResult.ResponseCode responseCode = this.f19396c;
                if (responseCode == null) {
                    if (tokenResult.b() == null) {
                        return true;
                    }
                } else if (responseCode.equals(tokenResult.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        String str = this.f19394a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        long j10 = this.f19395b;
        int i11 = (((hashCode ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        TokenResult.ResponseCode responseCode = this.f19396c;
        if (responseCode != null) {
            i10 = responseCode.hashCode();
        }
        return i11 ^ i10;
    }

    public String toString() {
        return "TokenResult{token=" + this.f19394a + ", tokenExpirationTimestamp=" + this.f19395b + ", responseCode=" + this.f19396c + "}";
    }

    private b(String str, long j10, TokenResult.ResponseCode responseCode) {
        this.f19394a = str;
        this.f19395b = j10;
        this.f19396c = responseCode;
    }
}
