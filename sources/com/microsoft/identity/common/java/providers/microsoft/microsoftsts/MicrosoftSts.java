package com.microsoft.identity.common.java.providers.microsoft.microsoftsts;

import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.providers.IdentityProvider;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2StrategyParameters;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class MicrosoftSts extends IdentityProvider<MicrosoftStsOAuth2Strategy, MicrosoftStsOAuth2Configuration> {
    @Override // com.microsoft.identity.common.java.providers.IdentityProvider
    public MicrosoftStsOAuth2Strategy createOAuth2Strategy(@NonNull MicrosoftStsOAuth2Configuration microsoftStsOAuth2Configuration, @NonNull IPlatformComponents iPlatformComponents) {
        if (microsoftStsOAuth2Configuration != null) {
            if (iPlatformComponents != null) {
                return new MicrosoftStsOAuth2Strategy(microsoftStsOAuth2Configuration, OAuth2StrategyParameters.builder().platformComponents(iPlatformComponents).build());
            }
            throw new NullPointerException("commonComponents is marked non-null but is null");
        }
        throw new NullPointerException("config is marked non-null but is null");
    }
}
