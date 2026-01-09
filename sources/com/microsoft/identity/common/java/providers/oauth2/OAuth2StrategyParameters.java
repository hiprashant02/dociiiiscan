package com.microsoft.identity.common.java.providers.oauth2;

import com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
/* loaded from: classes4.dex */
public class OAuth2StrategyParameters {
    private final transient AbstractAuthenticationScheme mAuthenticationScheme;
    private final transient IPlatformComponents mPlatformComponents;
    private transient boolean mUsingOpenIdConfiguration;

    /* loaded from: classes4.dex */
    public static class OAuth2StrategyParametersBuilder {
        private AbstractAuthenticationScheme authenticationScheme;
        private IPlatformComponents platformComponents;
        private boolean usingOpenIdConfiguration;

        OAuth2StrategyParametersBuilder() {
        }

        public OAuth2StrategyParametersBuilder authenticationScheme(AbstractAuthenticationScheme abstractAuthenticationScheme) {
            this.authenticationScheme = abstractAuthenticationScheme;
            return this;
        }

        public OAuth2StrategyParameters build() {
            return new OAuth2StrategyParameters(this.platformComponents, this.authenticationScheme, this.usingOpenIdConfiguration);
        }

        public OAuth2StrategyParametersBuilder platformComponents(IPlatformComponents iPlatformComponents) {
            this.platformComponents = iPlatformComponents;
            return this;
        }

        public String toString() {
            return "OAuth2StrategyParameters.OAuth2StrategyParametersBuilder(platformComponents=" + this.platformComponents + ", authenticationScheme=" + this.authenticationScheme + ", usingOpenIdConfiguration=" + this.usingOpenIdConfiguration + ")";
        }

        public OAuth2StrategyParametersBuilder usingOpenIdConfiguration(boolean z10) {
            this.usingOpenIdConfiguration = z10;
            return this;
        }
    }

    OAuth2StrategyParameters(IPlatformComponents iPlatformComponents, AbstractAuthenticationScheme abstractAuthenticationScheme, boolean z10) {
        this.mPlatformComponents = iPlatformComponents;
        this.mAuthenticationScheme = abstractAuthenticationScheme;
        this.mUsingOpenIdConfiguration = z10;
    }

    public static OAuth2StrategyParametersBuilder builder() {
        return new OAuth2StrategyParametersBuilder();
    }

    public AbstractAuthenticationScheme getAuthenticationScheme() {
        return this.mAuthenticationScheme;
    }

    public IPlatformComponents getPlatformComponents() {
        return this.mPlatformComponents;
    }

    public boolean isUsingOpenIdConfiguration() {
        return this.mUsingOpenIdConfiguration;
    }

    public void setUsingOpenIdConfiguration(boolean z10) {
        this.mUsingOpenIdConfiguration = z10;
    }
}
