package com.microsoft.identity.common.java.providers.microsoft;

import com.microsoft.identity.common.java.platform.Device;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.DefaultStateGenerator;
import com.microsoft.identity.common.java.providers.oauth2.PkceChallenge;
import java.net.URL;
import java.util.UUID;
import lombok.NonNull;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public abstract class MicrosoftAuthorizationRequest<T extends MicrosoftAuthorizationRequest<T>> extends AuthorizationRequest<T> {
    public static final String INSTANCE_AWARE = "instance_aware";
    private static final String TAG = "MicrosoftAuthorizationRequest";
    private static final long serialVersionUID = 6873634931996113294L;
    private final transient URL mAuthority;
    @a
    @c("client-request-id")
    private final UUID mCorrelationId;
    @a
    @c("x-client-CPU")
    private final String mDiagnosticCPU;
    @a
    @c("x-client-DM")
    private final String mDiagnosticDM;
    @a
    @c("x-client-OS")
    private final String mDiagnosticOS;
    @a
    @c("x-client-SKU")
    private final String mLibraryName;
    @a
    @c("x-client-Ver")
    private final String mLibraryVersion;
    @c("login_hint")
    private final String mLoginHint;
    @a
    @c("instance_aware")
    private final Boolean mMultipleCloudAware;
    @c("code_challenge")
    private final String mPkceCodeChallenge;
    @c("code_challenge_method")
    private final String mPkceCodeChallengeMethod;
    private final transient String mPkceCodeVerifier;

    /* loaded from: classes4.dex */
    public static abstract class Builder<B extends Builder<B>> extends AuthorizationRequest.Builder<B> {
        private URL mAuthority;
        private UUID mCorrelationId;
        private String mLibraryName;
        private String mLibraryVersion;
        private String mLoginHint;
        private Boolean mMultipleCloudAware;
        private PkceChallenge mPkceChallenge;

        public Builder() {
            setState(new DefaultStateGenerator().generate());
        }

        @Override // com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest.Builder
        public abstract B self();

        public B setAuthority(URL url) {
            this.mAuthority = url;
            return self();
        }

        public B setCorrelationId(UUID uuid) {
            this.mCorrelationId = uuid;
            return self();
        }

        public B setLibraryName(String str) {
            this.mLibraryName = str;
            return self();
        }

        public B setLibraryVersion(String str) {
            this.mLibraryVersion = str;
            return self();
        }

        public B setLoginHint(String str) {
            this.mLoginHint = str;
            return self();
        }

        public B setMultipleCloudAware(boolean z10) {
            this.mMultipleCloudAware = Boolean.valueOf(z10);
            return self();
        }

        public B setPkceChallenge(@NonNull PkceChallenge pkceChallenge) {
            if (pkceChallenge != null) {
                this.mPkceChallenge = pkceChallenge;
                return self();
            }
            throw new NullPointerException("pkceChallenge is marked non-null but is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MicrosoftAuthorizationRequest(Builder builder) {
        super(builder);
        PkceChallenge pkceChallenge;
        this.mAuthority = builder.mAuthority;
        this.mLoginHint = builder.mLoginHint;
        this.mCorrelationId = builder.mCorrelationId;
        if (builder.mPkceChallenge != null) {
            pkceChallenge = builder.mPkceChallenge;
        } else {
            pkceChallenge = PkceChallenge.newPkceChallenge();
        }
        this.mPkceCodeChallengeMethod = pkceChallenge.getCodeChallengeMethod();
        this.mPkceCodeChallenge = pkceChallenge.getCodeChallenge();
        this.mPkceCodeVerifier = pkceChallenge.getCodeVerifier();
        this.mMultipleCloudAware = builder.mMultipleCloudAware;
        this.mLibraryVersion = builder.mLibraryVersion;
        this.mLibraryName = builder.mLibraryName;
        this.mDiagnosticOS = Device.getOsForEsts();
        this.mDiagnosticDM = Device.getModel();
        this.mDiagnosticCPU = Device.getCpu();
    }

    public URL getAuthority() {
        return this.mAuthority;
    }

    public UUID getCorrelationId() {
        return this.mCorrelationId;
    }

    public String getDiagnosticCPU() {
        return this.mDiagnosticCPU;
    }

    public String getDiagnosticDM() {
        return this.mDiagnosticDM;
    }

    public String getDiagnosticOS() {
        return this.mDiagnosticOS;
    }

    public String getLibraryName() {
        return this.mLibraryName;
    }

    public String getLibraryVersion() {
        return this.mLibraryVersion;
    }

    public String getLoginHint() {
        return this.mLoginHint;
    }

    public Boolean getMultipleCloudAware() {
        return this.mMultipleCloudAware;
    }

    public String getPkceCodeChallenge() {
        return this.mPkceCodeChallenge;
    }

    public String getPkceCodeChallengeMethod() {
        return this.mPkceCodeChallengeMethod;
    }

    public String getPkceCodeVerifier() {
        return this.mPkceCodeVerifier;
    }
}
