package com.microsoft.identity.common.components;

import com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.providers.oauth2.IAuthorizationStrategy;
import com.microsoft.identity.common.java.strategies.IAuthorizationStrategyFactory;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class b implements IAuthorizationStrategyFactory {
    @Override // com.microsoft.identity.common.java.strategies.IAuthorizationStrategyFactory
    public final IAuthorizationStrategy getAuthorizationStrategy(InteractiveTokenCommandParameters interactiveTokenCommandParameters) {
        IAuthorizationStrategy lambda$static$1;
        lambda$static$1 = MockPlatformComponentsFactory.lambda$static$1(interactiveTokenCommandParameters);
        return lambda$static$1;
    }
}
