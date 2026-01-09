package com.microsoft.identity.common.java.strategies;

import com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.providers.oauth2.IAuthorizationStrategy;
import lombok.NonNull;
/* loaded from: classes4.dex */
public interface IAuthorizationStrategyFactory<GenericAuthorizationStrategy extends IAuthorizationStrategy> {
    GenericAuthorizationStrategy getAuthorizationStrategy(@NonNull InteractiveTokenCommandParameters interactiveTokenCommandParameters);
}
