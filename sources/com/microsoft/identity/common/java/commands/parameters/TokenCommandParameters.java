package com.microsoft.identity.common.java.commands.parameters;

import com.microsoft.identity.common.java.authorities.Authority;
import com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.dto.IAccountRecord;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import md.a;
/* loaded from: classes4.dex */
public class TokenCommandParameters extends CommandParameters {
    private static final String TAG = "TokenCommandParameters";
    private final IAccountRecord account;
    @a
    private final AbstractAuthenticationScheme authenticationScheme;
    @a
    private final Authority authority;
    @a
    private final String claimsRequestJson;
    private final List<Map.Entry<String, String>> extraOptions;
    @a
    private final boolean forceRefresh;
    private final String loginHint;
    @a
    private final String mamEnrollmentId;
    @a
    private final Set<String> scopes;

    /* loaded from: classes4.dex */
    public static abstract class TokenCommandParametersBuilder<C extends TokenCommandParameters, B extends TokenCommandParametersBuilder<C, B>> extends CommandParameters.CommandParametersBuilder<C, B> {
        private IAccountRecord account;
        private AbstractAuthenticationScheme authenticationScheme;
        private Authority authority;
        private String claimsRequestJson;
        private List<Map.Entry<String, String>> extraOptions;
        private boolean forceRefresh;
        private String loginHint;
        private String mamEnrollmentId;
        private Set<String> scopes;

        private static void $fillValuesFromInstanceIntoBuilder(TokenCommandParameters tokenCommandParameters, TokenCommandParametersBuilder<?, ?> tokenCommandParametersBuilder) {
            tokenCommandParametersBuilder.account(tokenCommandParameters.account);
            tokenCommandParametersBuilder.scopes(tokenCommandParameters.scopes);
            tokenCommandParametersBuilder.authority(tokenCommandParameters.authority);
            tokenCommandParametersBuilder.claimsRequestJson(tokenCommandParameters.claimsRequestJson);
            tokenCommandParametersBuilder.authenticationScheme(tokenCommandParameters.authenticationScheme);
            tokenCommandParametersBuilder.mamEnrollmentId(tokenCommandParameters.mamEnrollmentId);
            tokenCommandParametersBuilder.forceRefresh(tokenCommandParameters.forceRefresh);
            tokenCommandParametersBuilder.loginHint(tokenCommandParameters.loginHint);
            tokenCommandParametersBuilder.extraOptions(tokenCommandParameters.extraOptions);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public /* bridge */ /* synthetic */ CommandParameters.CommandParametersBuilder $fillValuesFrom(CommandParameters commandParameters) {
            return $fillValuesFrom((TokenCommandParametersBuilder<C, B>) ((TokenCommandParameters) commandParameters));
        }

        public B account(IAccountRecord iAccountRecord) {
            this.account = iAccountRecord;
            return self();
        }

        public B authenticationScheme(AbstractAuthenticationScheme abstractAuthenticationScheme) {
            this.authenticationScheme = abstractAuthenticationScheme;
            return self();
        }

        public B authority(Authority authority) {
            this.authority = authority;
            return self();
        }

        @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public abstract C build();

        public B claimsRequestJson(String str) {
            this.claimsRequestJson = str;
            return self();
        }

        public B extraOptions(List<Map.Entry<String, String>> list) {
            this.extraOptions = list;
            return self();
        }

        public B forceRefresh(boolean z10) {
            this.forceRefresh = z10;
            return self();
        }

        public B loginHint(String str) {
            this.loginHint = str;
            return self();
        }

        public B mamEnrollmentId(String str) {
            this.mamEnrollmentId = str;
            return self();
        }

        public B scopes(Set<String> set) {
            this.scopes = set;
            return self();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public abstract B self();

        @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public String toString() {
            return "TokenCommandParameters.TokenCommandParametersBuilder(super=" + super.toString() + ", account=" + this.account + ", scopes=" + this.scopes + ", authority=" + this.authority + ", claimsRequestJson=" + this.claimsRequestJson + ", authenticationScheme=" + this.authenticationScheme + ", mamEnrollmentId=" + this.mamEnrollmentId + ", forceRefresh=" + this.forceRefresh + ", loginHint=" + this.loginHint + ", extraOptions=" + this.extraOptions + ")";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public B $fillValuesFrom(C c10) {
            super.$fillValuesFrom((TokenCommandParametersBuilder<C, B>) c10);
            $fillValuesFromInstanceIntoBuilder((TokenCommandParameters) c10, (TokenCommandParametersBuilder<?, ?>) this);
            return self();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static final class TokenCommandParametersBuilderImpl extends TokenCommandParametersBuilder<TokenCommandParameters, TokenCommandParametersBuilderImpl> {
        private TokenCommandParametersBuilderImpl() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public TokenCommandParametersBuilderImpl self() {
            return this;
        }

        @Override // com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public TokenCommandParameters build() {
            return new TokenCommandParameters(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TokenCommandParameters(TokenCommandParametersBuilder<?, ?> tokenCommandParametersBuilder) {
        super(tokenCommandParametersBuilder);
        this.account = ((TokenCommandParametersBuilder) tokenCommandParametersBuilder).account;
        this.scopes = ((TokenCommandParametersBuilder) tokenCommandParametersBuilder).scopes;
        this.authority = ((TokenCommandParametersBuilder) tokenCommandParametersBuilder).authority;
        this.claimsRequestJson = ((TokenCommandParametersBuilder) tokenCommandParametersBuilder).claimsRequestJson;
        this.authenticationScheme = ((TokenCommandParametersBuilder) tokenCommandParametersBuilder).authenticationScheme;
        this.mamEnrollmentId = ((TokenCommandParametersBuilder) tokenCommandParametersBuilder).mamEnrollmentId;
        this.forceRefresh = ((TokenCommandParametersBuilder) tokenCommandParametersBuilder).forceRefresh;
        this.loginHint = ((TokenCommandParametersBuilder) tokenCommandParametersBuilder).loginHint;
        this.extraOptions = ((TokenCommandParametersBuilder) tokenCommandParametersBuilder).extraOptions;
    }

    public static TokenCommandParametersBuilder<?, ?> builder() {
        return new TokenCommandParametersBuilderImpl();
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters
    protected boolean canEqual(Object obj) {
        return obj instanceof TokenCommandParameters;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TokenCommandParameters)) {
            return false;
        }
        TokenCommandParameters tokenCommandParameters = (TokenCommandParameters) obj;
        if (!tokenCommandParameters.canEqual(this) || !super.equals(obj)) {
            return false;
        }
        IAccountRecord account = getAccount();
        IAccountRecord account2 = tokenCommandParameters.getAccount();
        if (account != null ? !account.equals(account2) : account2 != null) {
            return false;
        }
        Set<String> scopes = getScopes();
        Set<String> scopes2 = tokenCommandParameters.getScopes();
        if (scopes != null ? !scopes.equals(scopes2) : scopes2 != null) {
            return false;
        }
        Authority authority = getAuthority();
        Authority authority2 = tokenCommandParameters.getAuthority();
        if (authority != null ? !authority.equals(authority2) : authority2 != null) {
            return false;
        }
        String claimsRequestJson = getClaimsRequestJson();
        String claimsRequestJson2 = tokenCommandParameters.getClaimsRequestJson();
        if (claimsRequestJson != null ? !claimsRequestJson.equals(claimsRequestJson2) : claimsRequestJson2 != null) {
            return false;
        }
        AbstractAuthenticationScheme authenticationScheme = getAuthenticationScheme();
        AbstractAuthenticationScheme authenticationScheme2 = tokenCommandParameters.getAuthenticationScheme();
        if (authenticationScheme != null ? !authenticationScheme.equals(authenticationScheme2) : authenticationScheme2 != null) {
            return false;
        }
        String mamEnrollmentId = getMamEnrollmentId();
        String mamEnrollmentId2 = tokenCommandParameters.getMamEnrollmentId();
        if (mamEnrollmentId != null ? !mamEnrollmentId.equals(mamEnrollmentId2) : mamEnrollmentId2 != null) {
            return false;
        }
        if (isForceRefresh() != tokenCommandParameters.isForceRefresh()) {
            return false;
        }
        String loginHint = getLoginHint();
        String loginHint2 = tokenCommandParameters.getLoginHint();
        if (loginHint != null ? !loginHint.equals(loginHint2) : loginHint2 != null) {
            return false;
        }
        List<Map.Entry<String, String>> extraOptions = getExtraOptions();
        List<Map.Entry<String, String>> extraOptions2 = tokenCommandParameters.getExtraOptions();
        if (extraOptions != null ? extraOptions.equals(extraOptions2) : extraOptions2 == null) {
            return true;
        }
        return false;
    }

    public IAccountRecord getAccount() {
        return this.account;
    }

    public AbstractAuthenticationScheme getAuthenticationScheme() {
        return this.authenticationScheme;
    }

    public Authority getAuthority() {
        return this.authority;
    }

    public String getClaimsRequestJson() {
        return this.claimsRequestJson;
    }

    public List<Map.Entry<String, String>> getExtraOptions() {
        return this.extraOptions;
    }

    public String getLoginHint() {
        return this.loginHint;
    }

    public String getMamEnrollmentId() {
        return this.mamEnrollmentId;
    }

    public Set<String> getScopes() {
        if (this.scopes == null) {
            return null;
        }
        return new HashSet(this.scopes);
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int i10;
        int hashCode7;
        int hashCode8 = super.hashCode();
        IAccountRecord account = getAccount();
        int i11 = hashCode8 * 59;
        int i12 = 43;
        if (account == null) {
            hashCode = 43;
        } else {
            hashCode = account.hashCode();
        }
        int i13 = i11 + hashCode;
        Set<String> scopes = getScopes();
        int i14 = i13 * 59;
        if (scopes == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = scopes.hashCode();
        }
        int i15 = i14 + hashCode2;
        Authority authority = getAuthority();
        int i16 = i15 * 59;
        if (authority == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = authority.hashCode();
        }
        int i17 = i16 + hashCode3;
        String claimsRequestJson = getClaimsRequestJson();
        int i18 = i17 * 59;
        if (claimsRequestJson == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = claimsRequestJson.hashCode();
        }
        int i19 = i18 + hashCode4;
        AbstractAuthenticationScheme authenticationScheme = getAuthenticationScheme();
        int i20 = i19 * 59;
        if (authenticationScheme == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = authenticationScheme.hashCode();
        }
        int i21 = i20 + hashCode5;
        String mamEnrollmentId = getMamEnrollmentId();
        int i22 = i21 * 59;
        if (mamEnrollmentId == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = mamEnrollmentId.hashCode();
        }
        int i23 = (i22 + hashCode6) * 59;
        if (isForceRefresh()) {
            i10 = 79;
        } else {
            i10 = 97;
        }
        int i24 = i23 + i10;
        String loginHint = getLoginHint();
        int i25 = i24 * 59;
        if (loginHint == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = loginHint.hashCode();
        }
        int i26 = i25 + hashCode7;
        List<Map.Entry<String, String>> extraOptions = getExtraOptions();
        int i27 = i26 * 59;
        if (extraOptions != null) {
            i12 = extraOptions.hashCode();
        }
        return i27 + i12;
    }

    public boolean isForceRefresh() {
        return this.forceRefresh;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void validate() {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TAG
            r0.append(r1)
            java.lang.String r1 = ":validate"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Validating operation params..."
            com.microsoft.identity.common.java.logging.Logger.verbose(r0, r1)
            java.util.Set<java.lang.String> r0 = r5.scopes
            if (r0 == 0) goto L34
            java.lang.String r1 = ""
            r2 = 0
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.removeAll(r1)
            java.util.Set<java.lang.String> r0 = r5.scopes
            int r0 = r0.size()
            if (r0 <= 0) goto L34
            r0 = 1
            goto L35
        L34:
            r0 = 0
        L35:
            java.lang.String r1 = "acquireToken"
            java.lang.String r2 = "acquireTokenSilent"
            if (r0 != 0) goto L54
            boolean r0 = r5 instanceof com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters
            java.lang.String r3 = "scope is empty or null"
            java.lang.String r4 = "scopes"
            if (r0 != 0) goto L4e
            boolean r0 = r5 instanceof com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters
            if (r0 != 0) goto L48
            goto L54
        L48:
            com.microsoft.identity.common.java.exception.ArgumentException r0 = new com.microsoft.identity.common.java.exception.ArgumentException
            r0.<init>(r1, r4, r3)
            throw r0
        L4e:
            com.microsoft.identity.common.java.exception.ArgumentException r0 = new com.microsoft.identity.common.java.exception.ArgumentException
            r0.<init>(r2, r4, r3)
            throw r0
        L54:
            com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme r0 = r5.authenticationScheme
            if (r0 != 0) goto L71
            boolean r0 = r5 instanceof com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters
            java.lang.String r3 = "authentication scheme is undefined"
            java.lang.String r4 = "authentication_scheme"
            if (r0 != 0) goto L6b
            boolean r0 = r5 instanceof com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters
            if (r0 != 0) goto L65
            goto L71
        L65:
            com.microsoft.identity.common.java.exception.ArgumentException r0 = new com.microsoft.identity.common.java.exception.ArgumentException
            r0.<init>(r1, r4, r3)
            throw r0
        L6b:
            com.microsoft.identity.common.java.exception.ArgumentException r0 = new com.microsoft.identity.common.java.exception.ArgumentException
            r0.<init>(r2, r4, r3)
            throw r0
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.validate():void");
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public TokenCommandParametersBuilder<?, ?> toBuilder() {
        return new TokenCommandParametersBuilderImpl().$fillValuesFrom((TokenCommandParametersBuilderImpl) this);
    }
}
