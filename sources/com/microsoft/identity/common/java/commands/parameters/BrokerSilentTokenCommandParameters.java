package com.microsoft.identity.common.java.commands.parameters;

import com.microsoft.identity.common.java.broker.IBrokerAccount;
import com.microsoft.identity.common.java.cache.BrokerOAuth2TokenCache;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters;
import com.microsoft.identity.common.java.exception.ArgumentException;
import com.microsoft.identity.common.java.request.BrokerRequestType;
import com.microsoft.identity.common.java.util.StringUtil;
import md.a;
/* loaded from: classes4.dex */
public class BrokerSilentTokenCommandParameters extends SilentTokenCommandParameters implements IBrokerTokenCommandParameters {
    private final IBrokerAccount brokerAccount;
    @a
    private final String brokerVersion;
    @a
    private final String callerAppVersion;
    @a
    private final int callerUid;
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
    private final int sleepTimeBeforePrtAcquisition;

    /* loaded from: classes4.dex */
    public static abstract class BrokerSilentTokenCommandParametersBuilder<C extends BrokerSilentTokenCommandParameters, B extends BrokerSilentTokenCommandParametersBuilder<C, B>> extends SilentTokenCommandParameters.SilentTokenCommandParametersBuilder<C, B> {
        private IBrokerAccount brokerAccount;
        private String brokerVersion;
        private String callerAppVersion;
        private int callerUid;
        private String homeAccountId;
        private String homeTenantId;
        private String localAccountId;
        private String negotiatedBrokerProtocolVersion;
        private boolean pKeyAuthHeaderAllowed;
        private BrokerRequestType requestType;
        private int sleepTimeBeforePrtAcquisition;

        private static void $fillValuesFromInstanceIntoBuilder(BrokerSilentTokenCommandParameters brokerSilentTokenCommandParameters, BrokerSilentTokenCommandParametersBuilder<?, ?> brokerSilentTokenCommandParametersBuilder) {
            brokerSilentTokenCommandParametersBuilder.callerUid(brokerSilentTokenCommandParameters.callerUid);
            brokerSilentTokenCommandParametersBuilder.callerAppVersion(brokerSilentTokenCommandParameters.callerAppVersion);
            brokerSilentTokenCommandParametersBuilder.brokerVersion(brokerSilentTokenCommandParameters.brokerVersion);
            brokerSilentTokenCommandParametersBuilder.brokerAccount(brokerSilentTokenCommandParameters.brokerAccount);
            brokerSilentTokenCommandParametersBuilder.homeAccountId(brokerSilentTokenCommandParameters.homeAccountId);
            brokerSilentTokenCommandParametersBuilder.localAccountId(brokerSilentTokenCommandParameters.localAccountId);
            brokerSilentTokenCommandParametersBuilder.sleepTimeBeforePrtAcquisition(brokerSilentTokenCommandParameters.sleepTimeBeforePrtAcquisition);
            brokerSilentTokenCommandParametersBuilder.negotiatedBrokerProtocolVersion(brokerSilentTokenCommandParameters.negotiatedBrokerProtocolVersion);
            brokerSilentTokenCommandParametersBuilder.pKeyAuthHeaderAllowed(brokerSilentTokenCommandParameters.pKeyAuthHeaderAllowed);
            brokerSilentTokenCommandParametersBuilder.requestType(brokerSilentTokenCommandParameters.requestType);
            brokerSilentTokenCommandParametersBuilder.homeTenantId(brokerSilentTokenCommandParameters.homeTenantId);
        }

        protected B $fillValuesFrom(C c10) {
            super.$fillValuesFrom((BrokerSilentTokenCommandParametersBuilder<C, B>) c10);
            $fillValuesFromInstanceIntoBuilder((BrokerSilentTokenCommandParameters) c10, (BrokerSilentTokenCommandParametersBuilder<?, ?>) this);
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

        @Override // com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters.SilentTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public abstract C build();

        public B callerAppVersion(String str) {
            this.callerAppVersion = str;
            return self();
        }

        public B callerUid(int i10) {
            this.callerUid = i10;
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
        @Override // com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters.SilentTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public abstract B self();

        public B sleepTimeBeforePrtAcquisition(int i10) {
            this.sleepTimeBeforePrtAcquisition = i10;
            return self();
        }

        @Override // com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters.SilentTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public String toString() {
            return "BrokerSilentTokenCommandParameters.BrokerSilentTokenCommandParametersBuilder(super=" + super.toString() + ", callerUid=" + this.callerUid + ", callerAppVersion=" + this.callerAppVersion + ", brokerVersion=" + this.brokerVersion + ", brokerAccount=" + this.brokerAccount + ", homeAccountId=" + this.homeAccountId + ", localAccountId=" + this.localAccountId + ", sleepTimeBeforePrtAcquisition=" + this.sleepTimeBeforePrtAcquisition + ", negotiatedBrokerProtocolVersion=" + this.negotiatedBrokerProtocolVersion + ", pKeyAuthHeaderAllowed=" + this.pKeyAuthHeaderAllowed + ", requestType=" + this.requestType + ", homeTenantId=" + this.homeTenantId + ")";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters.SilentTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public /* bridge */ /* synthetic */ CommandParameters.CommandParametersBuilder $fillValuesFrom(CommandParameters commandParameters) {
            return $fillValuesFrom((BrokerSilentTokenCommandParametersBuilder<C, B>) ((BrokerSilentTokenCommandParameters) commandParameters));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters.SilentTokenCommandParametersBuilder
        public /* bridge */ /* synthetic */ SilentTokenCommandParameters.SilentTokenCommandParametersBuilder $fillValuesFrom(SilentTokenCommandParameters silentTokenCommandParameters) {
            return $fillValuesFrom((BrokerSilentTokenCommandParametersBuilder<C, B>) ((BrokerSilentTokenCommandParameters) silentTokenCommandParameters));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters.SilentTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder
        public /* bridge */ /* synthetic */ TokenCommandParameters.TokenCommandParametersBuilder $fillValuesFrom(TokenCommandParameters tokenCommandParameters) {
            return $fillValuesFrom((BrokerSilentTokenCommandParametersBuilder<C, B>) ((BrokerSilentTokenCommandParameters) tokenCommandParameters));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static final class BrokerSilentTokenCommandParametersBuilderImpl extends BrokerSilentTokenCommandParametersBuilder<BrokerSilentTokenCommandParameters, BrokerSilentTokenCommandParametersBuilderImpl> {
        private BrokerSilentTokenCommandParametersBuilderImpl() {
        }

        @Override // com.microsoft.identity.common.java.commands.parameters.BrokerSilentTokenCommandParameters.BrokerSilentTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters.SilentTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public BrokerSilentTokenCommandParameters build() {
            return new BrokerSilentTokenCommandParameters(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.commands.parameters.BrokerSilentTokenCommandParameters.BrokerSilentTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters.SilentTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public BrokerSilentTokenCommandParametersBuilderImpl self() {
            return this;
        }
    }

    protected BrokerSilentTokenCommandParameters(BrokerSilentTokenCommandParametersBuilder<?, ?> brokerSilentTokenCommandParametersBuilder) {
        super(brokerSilentTokenCommandParametersBuilder);
        this.callerUid = ((BrokerSilentTokenCommandParametersBuilder) brokerSilentTokenCommandParametersBuilder).callerUid;
        this.callerAppVersion = ((BrokerSilentTokenCommandParametersBuilder) brokerSilentTokenCommandParametersBuilder).callerAppVersion;
        this.brokerVersion = ((BrokerSilentTokenCommandParametersBuilder) brokerSilentTokenCommandParametersBuilder).brokerVersion;
        this.brokerAccount = ((BrokerSilentTokenCommandParametersBuilder) brokerSilentTokenCommandParametersBuilder).brokerAccount;
        this.homeAccountId = ((BrokerSilentTokenCommandParametersBuilder) brokerSilentTokenCommandParametersBuilder).homeAccountId;
        this.localAccountId = ((BrokerSilentTokenCommandParametersBuilder) brokerSilentTokenCommandParametersBuilder).localAccountId;
        this.sleepTimeBeforePrtAcquisition = ((BrokerSilentTokenCommandParametersBuilder) brokerSilentTokenCommandParametersBuilder).sleepTimeBeforePrtAcquisition;
        this.negotiatedBrokerProtocolVersion = ((BrokerSilentTokenCommandParametersBuilder) brokerSilentTokenCommandParametersBuilder).negotiatedBrokerProtocolVersion;
        this.pKeyAuthHeaderAllowed = ((BrokerSilentTokenCommandParametersBuilder) brokerSilentTokenCommandParametersBuilder).pKeyAuthHeaderAllowed;
        this.requestType = ((BrokerSilentTokenCommandParametersBuilder) brokerSilentTokenCommandParametersBuilder).requestType;
        this.homeTenantId = ((BrokerSilentTokenCommandParametersBuilder) brokerSilentTokenCommandParametersBuilder).homeTenantId;
    }

    public static BrokerSilentTokenCommandParametersBuilder<?, ?> builder() {
        return new BrokerSilentTokenCommandParametersBuilderImpl();
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    protected boolean canEqual(Object obj) {
        return obj instanceof BrokerSilentTokenCommandParameters;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrokerSilentTokenCommandParameters)) {
            return false;
        }
        BrokerSilentTokenCommandParameters brokerSilentTokenCommandParameters = (BrokerSilentTokenCommandParameters) obj;
        if (!brokerSilentTokenCommandParameters.canEqual(this) || !super.equals(obj) || getCallerUid() != brokerSilentTokenCommandParameters.getCallerUid()) {
            return false;
        }
        String callerAppVersion = getCallerAppVersion();
        String callerAppVersion2 = brokerSilentTokenCommandParameters.getCallerAppVersion();
        if (callerAppVersion != null ? !callerAppVersion.equals(callerAppVersion2) : callerAppVersion2 != null) {
            return false;
        }
        String brokerVersion = getBrokerVersion();
        String brokerVersion2 = brokerSilentTokenCommandParameters.getBrokerVersion();
        if (brokerVersion != null ? !brokerVersion.equals(brokerVersion2) : brokerVersion2 != null) {
            return false;
        }
        IBrokerAccount brokerAccount = getBrokerAccount();
        IBrokerAccount brokerAccount2 = brokerSilentTokenCommandParameters.getBrokerAccount();
        if (brokerAccount != null ? !brokerAccount.equals(brokerAccount2) : brokerAccount2 != null) {
            return false;
        }
        String homeAccountId = getHomeAccountId();
        String homeAccountId2 = brokerSilentTokenCommandParameters.getHomeAccountId();
        if (homeAccountId != null ? !homeAccountId.equals(homeAccountId2) : homeAccountId2 != null) {
            return false;
        }
        String localAccountId = getLocalAccountId();
        String localAccountId2 = brokerSilentTokenCommandParameters.getLocalAccountId();
        if (localAccountId != null ? !localAccountId.equals(localAccountId2) : localAccountId2 != null) {
            return false;
        }
        if (getSleepTimeBeforePrtAcquisition() != brokerSilentTokenCommandParameters.getSleepTimeBeforePrtAcquisition()) {
            return false;
        }
        String negotiatedBrokerProtocolVersion = getNegotiatedBrokerProtocolVersion();
        String negotiatedBrokerProtocolVersion2 = brokerSilentTokenCommandParameters.getNegotiatedBrokerProtocolVersion();
        if (negotiatedBrokerProtocolVersion != null ? !negotiatedBrokerProtocolVersion.equals(negotiatedBrokerProtocolVersion2) : negotiatedBrokerProtocolVersion2 != null) {
            return false;
        }
        if (isPKeyAuthHeaderAllowed() != brokerSilentTokenCommandParameters.isPKeyAuthHeaderAllowed()) {
            return false;
        }
        BrokerRequestType requestType = getRequestType();
        BrokerRequestType requestType2 = brokerSilentTokenCommandParameters.getRequestType();
        if (requestType != null ? !requestType.equals(requestType2) : requestType2 != null) {
            return false;
        }
        String homeTenantId = getHomeTenantId();
        String homeTenantId2 = brokerSilentTokenCommandParameters.getHomeTenantId();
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

    public int getSleepTimeBeforePrtAcquisition() {
        return this.sleepTimeBeforePrtAcquisition;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int i10;
        int hashCode7;
        int hashCode8 = (super.hashCode() * 59) + getCallerUid();
        String callerAppVersion = getCallerAppVersion();
        int i11 = hashCode8 * 59;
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
        int i15 = i14 + hashCode2;
        IBrokerAccount brokerAccount = getBrokerAccount();
        int i16 = i15 * 59;
        if (brokerAccount == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = brokerAccount.hashCode();
        }
        int i17 = i16 + hashCode3;
        String homeAccountId = getHomeAccountId();
        int i18 = i17 * 59;
        if (homeAccountId == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = homeAccountId.hashCode();
        }
        int i19 = i18 + hashCode4;
        String localAccountId = getLocalAccountId();
        int i20 = i19 * 59;
        if (localAccountId == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = localAccountId.hashCode();
        }
        int sleepTimeBeforePrtAcquisition = ((i20 + hashCode5) * 59) + getSleepTimeBeforePrtAcquisition();
        String negotiatedBrokerProtocolVersion = getNegotiatedBrokerProtocolVersion();
        int i21 = sleepTimeBeforePrtAcquisition * 59;
        if (negotiatedBrokerProtocolVersion == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = negotiatedBrokerProtocolVersion.hashCode();
        }
        int i22 = (i21 + hashCode6) * 59;
        if (isPKeyAuthHeaderAllowed()) {
            i10 = 79;
        } else {
            i10 = 97;
        }
        int i23 = i22 + i10;
        BrokerRequestType requestType = getRequestType();
        int i24 = i23 * 59;
        if (requestType == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = requestType.hashCode();
        }
        int i25 = i24 + hashCode7;
        String homeTenantId = getHomeTenantId();
        int i26 = i25 * 59;
        if (homeTenantId != null) {
            i12 = homeTenantId.hashCode();
        }
        return i26 + i12;
    }

    public boolean isPKeyAuthHeaderAllowed() {
        return this.pKeyAuthHeaderAllowed;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters
    public void validate() {
        if (this.callerUid != 0) {
            if (getAuthority() != null) {
                if (getScopes() != null && !getScopes().isEmpty()) {
                    if (!StringUtil.isNullOrEmpty(getClientId())) {
                        if (getSdkType().isCapableOfMSA() && !getPlatformComponents().getPlatformUtil().isValidCallingApp(getRedirectUri(), getCallerPackageName())) {
                            throw new ArgumentException("acquireTokenSilent", "mRedirectUri", "The redirect URI doesn't match the uri generated with caller package name and signature");
                        }
                        if (getOAuth2TokenCache() instanceof BrokerOAuth2TokenCache) {
                            if (this.brokerAccount != null) {
                                return;
                            }
                            throw new ArgumentException("acquireTokenSilent", "mCallerPackageName", "Broker Account is null");
                        }
                        throw new ArgumentException("acquireTokenSilent", "AcquireTokenSilentOperationParameters", "OAuth2Cache not an instance of BrokerOAuth2TokenCache");
                    }
                    throw new ArgumentException("acquireTokenSilent", "mClientId", "Client Id is not set");
                }
                throw new ArgumentException("acquireTokenSilent", "mScopes", "Scope or resource is not set");
            }
            throw new ArgumentException("acquireTokenSilent", "mAuthority", "Authority Url is not set");
        }
        throw new ArgumentException("acquireTokenSilent", "mCallerUId", "Caller Uid is not set");
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public BrokerSilentTokenCommandParametersBuilder<?, ?> toBuilder() {
        return new BrokerSilentTokenCommandParametersBuilderImpl().$fillValuesFrom((BrokerSilentTokenCommandParametersBuilderImpl) this);
    }
}
