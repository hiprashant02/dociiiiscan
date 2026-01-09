package com.microsoft.identity.common.java.commands.parameters;

import com.microsoft.identity.common.java.broker.IBrokerAccount;
import com.microsoft.identity.common.java.cache.BrokerOAuth2TokenCache;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters;
import com.microsoft.identity.common.java.exception.ArgumentException;
import com.microsoft.identity.common.java.request.BrokerRequestType;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.Map;
import md.a;
/* loaded from: classes4.dex */
public class BrokerInteractiveTokenCommandParameters extends InteractiveTokenCommandParameters implements IHasExtraParameters, IBrokerTokenCommandParameters {
    private final IBrokerAccount brokerAccount;
    @a
    private final String brokerVersion;
    @a
    private final String callerAppVersion;
    @a
    private final int callerUid;
    private final String enrollmentId;
    private final Iterable<Map.Entry<String, String>> extraParameters;
    private final String homeAccountId;
    @a
    private final String homeTenantId;
    private final String localAccountId;
    @a
    private final String negotiatedBrokerProtocolVersion;
    @a
    private final boolean pKeyAuthHeaderAllowed;
    @a
    private final BrokerRequestType requestType;
    @a
    private final boolean shouldResolveInterrupt;

    /* loaded from: classes4.dex */
    public static abstract class BrokerInteractiveTokenCommandParametersBuilder<C extends BrokerInteractiveTokenCommandParameters, B extends BrokerInteractiveTokenCommandParametersBuilder<C, B>> extends InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder<C, B> {
        private IBrokerAccount brokerAccount;
        private String brokerVersion;
        private String callerAppVersion;
        private int callerUid;
        private String enrollmentId;
        private Iterable<Map.Entry<String, String>> extraParameters;
        private String homeAccountId;
        private String homeTenantId;
        private String localAccountId;
        private String negotiatedBrokerProtocolVersion;
        private boolean pKeyAuthHeaderAllowed;
        private BrokerRequestType requestType;
        private boolean shouldResolveInterrupt;

        private static void $fillValuesFromInstanceIntoBuilder(BrokerInteractiveTokenCommandParameters brokerInteractiveTokenCommandParameters, BrokerInteractiveTokenCommandParametersBuilder<?, ?> brokerInteractiveTokenCommandParametersBuilder) {
            brokerInteractiveTokenCommandParametersBuilder.callerUid(brokerInteractiveTokenCommandParameters.callerUid);
            brokerInteractiveTokenCommandParametersBuilder.callerAppVersion(brokerInteractiveTokenCommandParameters.callerAppVersion);
            brokerInteractiveTokenCommandParametersBuilder.brokerVersion(brokerInteractiveTokenCommandParameters.brokerVersion);
            brokerInteractiveTokenCommandParametersBuilder.shouldResolveInterrupt(brokerInteractiveTokenCommandParameters.shouldResolveInterrupt);
            brokerInteractiveTokenCommandParametersBuilder.requestType(brokerInteractiveTokenCommandParameters.requestType);
            brokerInteractiveTokenCommandParametersBuilder.negotiatedBrokerProtocolVersion(brokerInteractiveTokenCommandParameters.negotiatedBrokerProtocolVersion);
            brokerInteractiveTokenCommandParametersBuilder.extraParameters(brokerInteractiveTokenCommandParameters.extraParameters);
            brokerInteractiveTokenCommandParametersBuilder.enrollmentId(brokerInteractiveTokenCommandParameters.enrollmentId);
            brokerInteractiveTokenCommandParametersBuilder.brokerAccount(brokerInteractiveTokenCommandParameters.brokerAccount);
            brokerInteractiveTokenCommandParametersBuilder.homeAccountId(brokerInteractiveTokenCommandParameters.homeAccountId);
            brokerInteractiveTokenCommandParametersBuilder.localAccountId(brokerInteractiveTokenCommandParameters.localAccountId);
            brokerInteractiveTokenCommandParametersBuilder.pKeyAuthHeaderAllowed(brokerInteractiveTokenCommandParameters.pKeyAuthHeaderAllowed);
            brokerInteractiveTokenCommandParametersBuilder.homeTenantId(brokerInteractiveTokenCommandParameters.homeTenantId);
        }

        protected B $fillValuesFrom(C c10) {
            super.$fillValuesFrom((BrokerInteractiveTokenCommandParametersBuilder<C, B>) c10);
            $fillValuesFromInstanceIntoBuilder((BrokerInteractiveTokenCommandParameters) c10, (BrokerInteractiveTokenCommandParametersBuilder<?, ?>) this);
            return self();
        }

        public B brokerAccount(IBrokerAccount iBrokerAccount) {
            this.brokerAccount = iBrokerAccount;
            return self();
        }

        public B brokerVersion(String str) {
            this.brokerVersion = str;
            return self();
        }

        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public abstract C build();

        public B callerAppVersion(String str) {
            this.callerAppVersion = str;
            return self();
        }

        public B callerUid(int i10) {
            this.callerUid = i10;
            return self();
        }

        public B enrollmentId(String str) {
            this.enrollmentId = str;
            return self();
        }

        public B extraParameters(Iterable<Map.Entry<String, String>> iterable) {
            this.extraParameters = iterable;
            return self();
        }

        public B homeAccountId(String str) {
            this.homeAccountId = str;
            return self();
        }

        public B homeTenantId(String str) {
            this.homeTenantId = str;
            return self();
        }

        public B localAccountId(String str) {
            this.localAccountId = str;
            return self();
        }

        public B negotiatedBrokerProtocolVersion(String str) {
            this.negotiatedBrokerProtocolVersion = str;
            return self();
        }

        public B pKeyAuthHeaderAllowed(boolean z10) {
            this.pKeyAuthHeaderAllowed = z10;
            return self();
        }

        public B requestType(BrokerRequestType brokerRequestType) {
            this.requestType = brokerRequestType;
            return self();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public abstract B self();

        public B shouldResolveInterrupt(boolean z10) {
            this.shouldResolveInterrupt = z10;
            return self();
        }

        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public String toString() {
            return "BrokerInteractiveTokenCommandParameters.BrokerInteractiveTokenCommandParametersBuilder(super=" + super.toString() + ", callerUid=" + this.callerUid + ", callerAppVersion=" + this.callerAppVersion + ", brokerVersion=" + this.brokerVersion + ", shouldResolveInterrupt=" + this.shouldResolveInterrupt + ", requestType=" + this.requestType + ", negotiatedBrokerProtocolVersion=" + this.negotiatedBrokerProtocolVersion + ", extraParameters=" + this.extraParameters + ", enrollmentId=" + this.enrollmentId + ", brokerAccount=" + this.brokerAccount + ", homeAccountId=" + this.homeAccountId + ", localAccountId=" + this.localAccountId + ", pKeyAuthHeaderAllowed=" + this.pKeyAuthHeaderAllowed + ", homeTenantId=" + this.homeTenantId + ")";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public /* bridge */ /* synthetic */ CommandParameters.CommandParametersBuilder $fillValuesFrom(CommandParameters commandParameters) {
            return $fillValuesFrom((BrokerInteractiveTokenCommandParametersBuilder<C, B>) ((BrokerInteractiveTokenCommandParameters) commandParameters));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder
        public /* bridge */ /* synthetic */ InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder $fillValuesFrom(InteractiveTokenCommandParameters interactiveTokenCommandParameters) {
            return $fillValuesFrom((BrokerInteractiveTokenCommandParametersBuilder<C, B>) ((BrokerInteractiveTokenCommandParameters) interactiveTokenCommandParameters));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder
        public /* bridge */ /* synthetic */ TokenCommandParameters.TokenCommandParametersBuilder $fillValuesFrom(TokenCommandParameters tokenCommandParameters) {
            return $fillValuesFrom((BrokerInteractiveTokenCommandParametersBuilder<C, B>) ((BrokerInteractiveTokenCommandParameters) tokenCommandParameters));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static final class BrokerInteractiveTokenCommandParametersBuilderImpl extends BrokerInteractiveTokenCommandParametersBuilder<BrokerInteractiveTokenCommandParameters, BrokerInteractiveTokenCommandParametersBuilderImpl> {
        private BrokerInteractiveTokenCommandParametersBuilderImpl() {
        }

        @Override // com.microsoft.identity.common.java.commands.parameters.BrokerInteractiveTokenCommandParameters.BrokerInteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public BrokerInteractiveTokenCommandParameters build() {
            return new BrokerInteractiveTokenCommandParameters(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.commands.parameters.BrokerInteractiveTokenCommandParameters.BrokerInteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public BrokerInteractiveTokenCommandParametersBuilderImpl self() {
            return this;
        }
    }

    protected BrokerInteractiveTokenCommandParameters(BrokerInteractiveTokenCommandParametersBuilder<?, ?> brokerInteractiveTokenCommandParametersBuilder) {
        super(brokerInteractiveTokenCommandParametersBuilder);
        this.callerUid = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).callerUid;
        this.callerAppVersion = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).callerAppVersion;
        this.brokerVersion = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).brokerVersion;
        this.shouldResolveInterrupt = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).shouldResolveInterrupt;
        this.requestType = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).requestType;
        this.negotiatedBrokerProtocolVersion = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).negotiatedBrokerProtocolVersion;
        this.extraParameters = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).extraParameters;
        this.enrollmentId = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).enrollmentId;
        this.brokerAccount = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).brokerAccount;
        this.homeAccountId = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).homeAccountId;
        this.localAccountId = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).localAccountId;
        this.pKeyAuthHeaderAllowed = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).pKeyAuthHeaderAllowed;
        this.homeTenantId = ((BrokerInteractiveTokenCommandParametersBuilder) brokerInteractiveTokenCommandParametersBuilder).homeTenantId;
    }

    public static BrokerInteractiveTokenCommandParametersBuilder<?, ?> builder() {
        return new BrokerInteractiveTokenCommandParametersBuilderImpl();
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    protected boolean canEqual(Object obj) {
        return obj instanceof BrokerInteractiveTokenCommandParameters;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrokerInteractiveTokenCommandParameters)) {
            return false;
        }
        BrokerInteractiveTokenCommandParameters brokerInteractiveTokenCommandParameters = (BrokerInteractiveTokenCommandParameters) obj;
        if (!brokerInteractiveTokenCommandParameters.canEqual(this) || !super.equals(obj) || getCallerUid() != brokerInteractiveTokenCommandParameters.getCallerUid()) {
            return false;
        }
        String callerAppVersion = getCallerAppVersion();
        String callerAppVersion2 = brokerInteractiveTokenCommandParameters.getCallerAppVersion();
        if (callerAppVersion != null ? !callerAppVersion.equals(callerAppVersion2) : callerAppVersion2 != null) {
            return false;
        }
        String brokerVersion = getBrokerVersion();
        String brokerVersion2 = brokerInteractiveTokenCommandParameters.getBrokerVersion();
        if (brokerVersion != null ? !brokerVersion.equals(brokerVersion2) : brokerVersion2 != null) {
            return false;
        }
        if (isShouldResolveInterrupt() != brokerInteractiveTokenCommandParameters.isShouldResolveInterrupt()) {
            return false;
        }
        BrokerRequestType requestType = getRequestType();
        BrokerRequestType requestType2 = brokerInteractiveTokenCommandParameters.getRequestType();
        if (requestType != null ? !requestType.equals(requestType2) : requestType2 != null) {
            return false;
        }
        String negotiatedBrokerProtocolVersion = getNegotiatedBrokerProtocolVersion();
        String negotiatedBrokerProtocolVersion2 = brokerInteractiveTokenCommandParameters.getNegotiatedBrokerProtocolVersion();
        if (negotiatedBrokerProtocolVersion != null ? !negotiatedBrokerProtocolVersion.equals(negotiatedBrokerProtocolVersion2) : negotiatedBrokerProtocolVersion2 != null) {
            return false;
        }
        Iterable<Map.Entry<String, String>> extraParameters = getExtraParameters();
        Iterable<Map.Entry<String, String>> extraParameters2 = brokerInteractiveTokenCommandParameters.getExtraParameters();
        if (extraParameters != null ? !extraParameters.equals(extraParameters2) : extraParameters2 != null) {
            return false;
        }
        String enrollmentId = getEnrollmentId();
        String enrollmentId2 = brokerInteractiveTokenCommandParameters.getEnrollmentId();
        if (enrollmentId != null ? !enrollmentId.equals(enrollmentId2) : enrollmentId2 != null) {
            return false;
        }
        IBrokerAccount brokerAccount = getBrokerAccount();
        IBrokerAccount brokerAccount2 = brokerInteractiveTokenCommandParameters.getBrokerAccount();
        if (brokerAccount != null ? !brokerAccount.equals(brokerAccount2) : brokerAccount2 != null) {
            return false;
        }
        String homeAccountId = getHomeAccountId();
        String homeAccountId2 = brokerInteractiveTokenCommandParameters.getHomeAccountId();
        if (homeAccountId != null ? !homeAccountId.equals(homeAccountId2) : homeAccountId2 != null) {
            return false;
        }
        String localAccountId = getLocalAccountId();
        String localAccountId2 = brokerInteractiveTokenCommandParameters.getLocalAccountId();
        if (localAccountId != null ? !localAccountId.equals(localAccountId2) : localAccountId2 != null) {
            return false;
        }
        if (isPKeyAuthHeaderAllowed() != brokerInteractiveTokenCommandParameters.isPKeyAuthHeaderAllowed()) {
            return false;
        }
        String homeTenantId = getHomeTenantId();
        String homeTenantId2 = brokerInteractiveTokenCommandParameters.getHomeTenantId();
        if (homeTenantId != null ? homeTenantId.equals(homeTenantId2) : homeTenantId2 == null) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IBrokerTokenCommandParameters
    public IBrokerAccount getBrokerAccount() {
        return this.brokerAccount;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IBrokerTokenCommandParameters
    public String getBrokerVersion() {
        return this.brokerVersion;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IBrokerTokenCommandParameters
    public String getCallerAppVersion() {
        return this.callerAppVersion;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IBrokerTokenCommandParameters
    public int getCallerUid() {
        return this.callerUid;
    }

    public String getEnrollmentId() {
        return this.enrollmentId;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IHasExtraParameters
    public Iterable<Map.Entry<String, String>> getExtraParameters() {
        return this.extraParameters;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IBrokerTokenCommandParameters
    public String getHomeAccountId() {
        return this.homeAccountId;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IBrokerTokenCommandParameters
    public String getHomeTenantId() {
        return this.homeTenantId;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IBrokerTokenCommandParameters
    public String getLocalAccountId() {
        return this.localAccountId;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IBrokerTokenCommandParameters
    public String getNegotiatedBrokerProtocolVersion() {
        return this.negotiatedBrokerProtocolVersion;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IBrokerTokenCommandParameters
    public BrokerRequestType getRequestType() {
        return this.requestType;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public int hashCode() {
        int hashCode;
        int hashCode2;
        int i10;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10 = (super.hashCode() * 59) + getCallerUid();
        String callerAppVersion = getCallerAppVersion();
        int i11 = hashCode10 * 59;
        int i12 = 43;
        if (callerAppVersion == null) {
            hashCode = 43;
        } else {
            hashCode = callerAppVersion.hashCode();
        }
        int i13 = i11 + hashCode;
        String brokerVersion = getBrokerVersion();
        int i14 = i13 * 59;
        if (brokerVersion == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = brokerVersion.hashCode();
        }
        int i15 = (i14 + hashCode2) * 59;
        int i16 = 79;
        if (isShouldResolveInterrupt()) {
            i10 = 79;
        } else {
            i10 = 97;
        }
        int i17 = i15 + i10;
        BrokerRequestType requestType = getRequestType();
        int i18 = i17 * 59;
        if (requestType == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = requestType.hashCode();
        }
        int i19 = i18 + hashCode3;
        String negotiatedBrokerProtocolVersion = getNegotiatedBrokerProtocolVersion();
        int i20 = i19 * 59;
        if (negotiatedBrokerProtocolVersion == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = negotiatedBrokerProtocolVersion.hashCode();
        }
        int i21 = i20 + hashCode4;
        Iterable<Map.Entry<String, String>> extraParameters = getExtraParameters();
        int i22 = i21 * 59;
        if (extraParameters == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = extraParameters.hashCode();
        }
        int i23 = i22 + hashCode5;
        String enrollmentId = getEnrollmentId();
        int i24 = i23 * 59;
        if (enrollmentId == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = enrollmentId.hashCode();
        }
        int i25 = i24 + hashCode6;
        IBrokerAccount brokerAccount = getBrokerAccount();
        int i26 = i25 * 59;
        if (brokerAccount == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = brokerAccount.hashCode();
        }
        int i27 = i26 + hashCode7;
        String homeAccountId = getHomeAccountId();
        int i28 = i27 * 59;
        if (homeAccountId == null) {
            hashCode8 = 43;
        } else {
            hashCode8 = homeAccountId.hashCode();
        }
        int i29 = i28 + hashCode8;
        String localAccountId = getLocalAccountId();
        int i30 = i29 * 59;
        if (localAccountId == null) {
            hashCode9 = 43;
        } else {
            hashCode9 = localAccountId.hashCode();
        }
        int i31 = (i30 + hashCode9) * 59;
        if (!isPKeyAuthHeaderAllowed()) {
            i16 = 97;
        }
        String homeTenantId = getHomeTenantId();
        int i32 = (i31 + i16) * 59;
        if (homeTenantId != null) {
            i12 = homeTenantId.hashCode();
        }
        return i32 + i12;
    }

    public boolean isPKeyAuthHeaderAllowed() {
        return this.pKeyAuthHeaderAllowed;
    }

    public boolean isShouldResolveInterrupt() {
        return this.shouldResolveInterrupt;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IHasExtraParameters
    public void setExtraParameters(Iterable<Map.Entry<String, String>> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters
    public void validate() {
        super.validate();
        if (getAuthority() != null) {
            if (getScopes() != null && !getScopes().isEmpty()) {
                if (!StringUtil.isNullOrEmpty(getClientId())) {
                    if (!isRequestFromBroker()) {
                        if (this.callerUid != 0) {
                            if (getOAuth2TokenCache() instanceof BrokerOAuth2TokenCache) {
                                if (getSdkType().isCapableOfMSA() && !getPlatformComponents().getPlatformUtil().isValidCallingApp(getRedirectUri(), getCallerPackageName())) {
                                    throw new ArgumentException("acquireToken", "mRedirectUri", "The redirect URI doesn't match the uri generated with caller package name and signature");
                                }
                                return;
                            }
                            throw new ArgumentException("acquireToken", "AcquireTokenSilentOperationParameters", "OAuth2Cache not an instance of BrokerOAuth2TokenCache");
                        }
                        throw new ArgumentException("acquireToken", "mCallerUId", "Caller Uid is not set");
                    }
                    return;
                }
                throw new ArgumentException("acquireToken", "mClientId", "Client Id is not set");
            }
            throw new ArgumentException("acquireToken", "mScopes", "Scope or resource is not set");
        }
        throw new ArgumentException("acquireToken", "mAuthority", "Authority Url is not set");
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public BrokerInteractiveTokenCommandParametersBuilder<?, ?> toBuilder() {
        return new BrokerInteractiveTokenCommandParametersBuilderImpl().$fillValuesFrom((BrokerInteractiveTokenCommandParametersBuilderImpl) this);
    }
}
