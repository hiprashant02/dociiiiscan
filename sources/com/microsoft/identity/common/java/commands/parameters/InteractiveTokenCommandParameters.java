package com.microsoft.identity.common.java.commands.parameters;

import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdConnectPromptParameter;
import com.microsoft.identity.common.java.ui.AuthorizationAgent;
import com.microsoft.identity.common.java.ui.BrowserDescriptor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import md.a;
/* loaded from: classes4.dex */
public class InteractiveTokenCommandParameters extends TokenCommandParameters {
    @a
    private final AuthorizationAgent authorizationAgent;
    private final boolean brokerBrowserSupportEnabled;
    private final transient List<BrowserDescriptor> browserSafeList;
    private final List<Map.Entry<String, String>> extraQueryStringParameters;
    @a
    private final List<String> extraScopesToConsent;
    @a
    private final boolean handleNullTaskAffinity;
    @a
    private final boolean isWebViewZoomControlsEnabled;
    @a
    private final boolean isWebViewZoomEnabled;
    private final transient BrowserDescriptor preferredBrowser;
    @a
    private final OpenIdConnectPromptParameter prompt;
    private final transient HashMap<String, String> requestHeaders;

    /* loaded from: classes4.dex */
    public static abstract class InteractiveTokenCommandParametersBuilder<C extends InteractiveTokenCommandParameters, B extends InteractiveTokenCommandParametersBuilder<C, B>> extends TokenCommandParameters.TokenCommandParametersBuilder<C, B> {
        private AuthorizationAgent authorizationAgent;
        private boolean brokerBrowserSupportEnabled;
        private List<BrowserDescriptor> browserSafeList;
        private List<Map.Entry<String, String>> extraQueryStringParameters;
        private List<String> extraScopesToConsent;
        private boolean handleNullTaskAffinity;
        private boolean isWebViewZoomControlsEnabled;
        private boolean isWebViewZoomEnabled;
        private BrowserDescriptor preferredBrowser;
        private OpenIdConnectPromptParameter prompt;
        private HashMap<String, String> requestHeaders;

        private static void $fillValuesFromInstanceIntoBuilder(InteractiveTokenCommandParameters interactiveTokenCommandParameters, InteractiveTokenCommandParametersBuilder<?, ?> interactiveTokenCommandParametersBuilder) {
            interactiveTokenCommandParametersBuilder.browserSafeList(interactiveTokenCommandParameters.browserSafeList);
            interactiveTokenCommandParametersBuilder.preferredBrowser(interactiveTokenCommandParameters.preferredBrowser);
            interactiveTokenCommandParametersBuilder.requestHeaders(interactiveTokenCommandParameters.requestHeaders);
            interactiveTokenCommandParametersBuilder.brokerBrowserSupportEnabled(interactiveTokenCommandParameters.brokerBrowserSupportEnabled);
            interactiveTokenCommandParametersBuilder.prompt(interactiveTokenCommandParameters.prompt);
            interactiveTokenCommandParametersBuilder.authorizationAgent(interactiveTokenCommandParameters.authorizationAgent);
            interactiveTokenCommandParametersBuilder.isWebViewZoomEnabled(interactiveTokenCommandParameters.isWebViewZoomEnabled);
            interactiveTokenCommandParametersBuilder.isWebViewZoomControlsEnabled(interactiveTokenCommandParameters.isWebViewZoomControlsEnabled);
            interactiveTokenCommandParametersBuilder.handleNullTaskAffinity(interactiveTokenCommandParameters.handleNullTaskAffinity);
            interactiveTokenCommandParametersBuilder.extraQueryStringParameters(interactiveTokenCommandParameters.extraQueryStringParameters);
            interactiveTokenCommandParametersBuilder.extraScopesToConsent(interactiveTokenCommandParameters.extraScopesToConsent);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public /* bridge */ /* synthetic */ CommandParameters.CommandParametersBuilder $fillValuesFrom(CommandParameters commandParameters) {
            return $fillValuesFrom((InteractiveTokenCommandParametersBuilder<C, B>) ((InteractiveTokenCommandParameters) commandParameters));
        }

        public B authorizationAgent(AuthorizationAgent authorizationAgent) {
            this.authorizationAgent = authorizationAgent;
            return self();
        }

        public B brokerBrowserSupportEnabled(boolean z10) {
            this.brokerBrowserSupportEnabled = z10;
            return self();
        }

        public B browserSafeList(List<BrowserDescriptor> list) {
            this.browserSafeList = list;
            return self();
        }

        @Override // com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public abstract C build();

        public B extraQueryStringParameters(List<Map.Entry<String, String>> list) {
            this.extraQueryStringParameters = list;
            return self();
        }

        public B extraScopesToConsent(List<String> list) {
            this.extraScopesToConsent = list;
            return self();
        }

        public B handleNullTaskAffinity(boolean z10) {
            this.handleNullTaskAffinity = z10;
            return self();
        }

        public B isWebViewZoomControlsEnabled(boolean z10) {
            this.isWebViewZoomControlsEnabled = z10;
            return self();
        }

        public B isWebViewZoomEnabled(boolean z10) {
            this.isWebViewZoomEnabled = z10;
            return self();
        }

        public B preferredBrowser(BrowserDescriptor browserDescriptor) {
            this.preferredBrowser = browserDescriptor;
            return self();
        }

        public B prompt(OpenIdConnectPromptParameter openIdConnectPromptParameter) {
            this.prompt = openIdConnectPromptParameter;
            return self();
        }

        public B requestHeaders(HashMap<String, String> hashMap) {
            this.requestHeaders = hashMap;
            return self();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public abstract B self();

        @Override // com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public String toString() {
            return "InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder(super=" + super.toString() + ", browserSafeList=" + this.browserSafeList + ", preferredBrowser=" + this.preferredBrowser + ", requestHeaders=" + this.requestHeaders + ", brokerBrowserSupportEnabled=" + this.brokerBrowserSupportEnabled + ", prompt=" + this.prompt + ", authorizationAgent=" + this.authorizationAgent + ", isWebViewZoomEnabled=" + this.isWebViewZoomEnabled + ", isWebViewZoomControlsEnabled=" + this.isWebViewZoomControlsEnabled + ", handleNullTaskAffinity=" + this.handleNullTaskAffinity + ", extraQueryStringParameters=" + this.extraQueryStringParameters + ", extraScopesToConsent=" + this.extraScopesToConsent + ")";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public B $fillValuesFrom(C c10) {
            super.$fillValuesFrom((InteractiveTokenCommandParametersBuilder<C, B>) c10);
            $fillValuesFromInstanceIntoBuilder((InteractiveTokenCommandParameters) c10, (InteractiveTokenCommandParametersBuilder<?, ?>) this);
            return self();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder
        public /* bridge */ /* synthetic */ TokenCommandParameters.TokenCommandParametersBuilder $fillValuesFrom(TokenCommandParameters tokenCommandParameters) {
            return $fillValuesFrom((InteractiveTokenCommandParametersBuilder<C, B>) ((InteractiveTokenCommandParameters) tokenCommandParameters));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static final class InteractiveTokenCommandParametersBuilderImpl extends InteractiveTokenCommandParametersBuilder<InteractiveTokenCommandParameters, InteractiveTokenCommandParametersBuilderImpl> {
        private InteractiveTokenCommandParametersBuilderImpl() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public InteractiveTokenCommandParametersBuilderImpl self() {
            return this;
        }

        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public InteractiveTokenCommandParameters build() {
            return new InteractiveTokenCommandParameters(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public InteractiveTokenCommandParameters(InteractiveTokenCommandParametersBuilder<?, ?> interactiveTokenCommandParametersBuilder) {
        super(interactiveTokenCommandParametersBuilder);
        this.browserSafeList = ((InteractiveTokenCommandParametersBuilder) interactiveTokenCommandParametersBuilder).browserSafeList;
        this.preferredBrowser = ((InteractiveTokenCommandParametersBuilder) interactiveTokenCommandParametersBuilder).preferredBrowser;
        this.requestHeaders = ((InteractiveTokenCommandParametersBuilder) interactiveTokenCommandParametersBuilder).requestHeaders;
        this.brokerBrowserSupportEnabled = ((InteractiveTokenCommandParametersBuilder) interactiveTokenCommandParametersBuilder).brokerBrowserSupportEnabled;
        this.prompt = ((InteractiveTokenCommandParametersBuilder) interactiveTokenCommandParametersBuilder).prompt;
        this.authorizationAgent = ((InteractiveTokenCommandParametersBuilder) interactiveTokenCommandParametersBuilder).authorizationAgent;
        this.isWebViewZoomEnabled = ((InteractiveTokenCommandParametersBuilder) interactiveTokenCommandParametersBuilder).isWebViewZoomEnabled;
        this.isWebViewZoomControlsEnabled = ((InteractiveTokenCommandParametersBuilder) interactiveTokenCommandParametersBuilder).isWebViewZoomControlsEnabled;
        this.handleNullTaskAffinity = ((InteractiveTokenCommandParametersBuilder) interactiveTokenCommandParametersBuilder).handleNullTaskAffinity;
        this.extraQueryStringParameters = ((InteractiveTokenCommandParametersBuilder) interactiveTokenCommandParametersBuilder).extraQueryStringParameters;
        this.extraScopesToConsent = ((InteractiveTokenCommandParametersBuilder) interactiveTokenCommandParametersBuilder).extraScopesToConsent;
    }

    public static InteractiveTokenCommandParametersBuilder<?, ?> builder() {
        return new InteractiveTokenCommandParametersBuilderImpl();
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    protected boolean canEqual(Object obj) {
        return obj instanceof InteractiveTokenCommandParameters;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InteractiveTokenCommandParameters)) {
            return false;
        }
        InteractiveTokenCommandParameters interactiveTokenCommandParameters = (InteractiveTokenCommandParameters) obj;
        if (!interactiveTokenCommandParameters.canEqual(this) || !super.equals(obj) || isBrokerBrowserSupportEnabled() != interactiveTokenCommandParameters.isBrokerBrowserSupportEnabled()) {
            return false;
        }
        OpenIdConnectPromptParameter prompt = getPrompt();
        OpenIdConnectPromptParameter prompt2 = interactiveTokenCommandParameters.getPrompt();
        if (prompt != null ? !prompt.equals(prompt2) : prompt2 != null) {
            return false;
        }
        AuthorizationAgent authorizationAgent = getAuthorizationAgent();
        AuthorizationAgent authorizationAgent2 = interactiveTokenCommandParameters.getAuthorizationAgent();
        if (authorizationAgent != null ? !authorizationAgent.equals(authorizationAgent2) : authorizationAgent2 != null) {
            return false;
        }
        if (isWebViewZoomEnabled() != interactiveTokenCommandParameters.isWebViewZoomEnabled() || isWebViewZoomControlsEnabled() != interactiveTokenCommandParameters.isWebViewZoomControlsEnabled() || getHandleNullTaskAffinity() != interactiveTokenCommandParameters.getHandleNullTaskAffinity()) {
            return false;
        }
        List<Map.Entry<String, String>> extraQueryStringParameters = getExtraQueryStringParameters();
        List<Map.Entry<String, String>> extraQueryStringParameters2 = interactiveTokenCommandParameters.getExtraQueryStringParameters();
        if (extraQueryStringParameters != null ? !extraQueryStringParameters.equals(extraQueryStringParameters2) : extraQueryStringParameters2 != null) {
            return false;
        }
        List<String> extraScopesToConsent = getExtraScopesToConsent();
        List<String> extraScopesToConsent2 = interactiveTokenCommandParameters.getExtraScopesToConsent();
        if (extraScopesToConsent != null ? extraScopesToConsent.equals(extraScopesToConsent2) : extraScopesToConsent2 == null) {
            return true;
        }
        return false;
    }

    public AuthorizationAgent getAuthorizationAgent() {
        return this.authorizationAgent;
    }

    public List<BrowserDescriptor> getBrowserSafeList() {
        if (this.browserSafeList == null) {
            return null;
        }
        return new ArrayList(this.browserSafeList);
    }

    public List<Map.Entry<String, String>> getExtraQueryStringParameters() {
        if (this.extraQueryStringParameters == null) {
            return null;
        }
        return new ArrayList(this.extraQueryStringParameters);
    }

    public List<String> getExtraScopesToConsent() {
        if (this.extraScopesToConsent == null) {
            return null;
        }
        return new ArrayList(this.extraScopesToConsent);
    }

    public boolean getHandleNullTaskAffinity() {
        return this.handleNullTaskAffinity;
    }

    public BrowserDescriptor getPreferredBrowser() {
        return this.preferredBrowser;
    }

    public OpenIdConnectPromptParameter getPrompt() {
        return this.prompt;
    }

    public HashMap<String, String> getRequestHeaders() {
        return this.requestHeaders;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public int hashCode() {
        int i10;
        int hashCode;
        int hashCode2;
        int i11;
        int i12;
        int hashCode3;
        int hashCode4 = super.hashCode() * 59;
        int i13 = 79;
        if (isBrokerBrowserSupportEnabled()) {
            i10 = 79;
        } else {
            i10 = 97;
        }
        int i14 = hashCode4 + i10;
        OpenIdConnectPromptParameter prompt = getPrompt();
        int i15 = i14 * 59;
        int i16 = 43;
        if (prompt == null) {
            hashCode = 43;
        } else {
            hashCode = prompt.hashCode();
        }
        int i17 = i15 + hashCode;
        AuthorizationAgent authorizationAgent = getAuthorizationAgent();
        int i18 = i17 * 59;
        if (authorizationAgent == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = authorizationAgent.hashCode();
        }
        int i19 = (i18 + hashCode2) * 59;
        if (isWebViewZoomEnabled()) {
            i11 = 79;
        } else {
            i11 = 97;
        }
        int i20 = (i19 + i11) * 59;
        if (isWebViewZoomControlsEnabled()) {
            i12 = 79;
        } else {
            i12 = 97;
        }
        int i21 = (i20 + i12) * 59;
        if (!getHandleNullTaskAffinity()) {
            i13 = 97;
        }
        List<Map.Entry<String, String>> extraQueryStringParameters = getExtraQueryStringParameters();
        int i22 = (i21 + i13) * 59;
        if (extraQueryStringParameters == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = extraQueryStringParameters.hashCode();
        }
        int i23 = i22 + hashCode3;
        List<String> extraScopesToConsent = getExtraScopesToConsent();
        int i24 = i23 * 59;
        if (extraScopesToConsent != null) {
            i16 = extraScopesToConsent.hashCode();
        }
        return i24 + i16;
    }

    public boolean isBrokerBrowserSupportEnabled() {
        return this.brokerBrowserSupportEnabled;
    }

    public boolean isWebViewZoomControlsEnabled() {
        return this.isWebViewZoomControlsEnabled;
    }

    public boolean isWebViewZoomEnabled() {
        return this.isWebViewZoomEnabled;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public InteractiveTokenCommandParametersBuilder<?, ?> toBuilder() {
        return new InteractiveTokenCommandParametersBuilderImpl().$fillValuesFrom((InteractiveTokenCommandParametersBuilderImpl) this);
    }
}
