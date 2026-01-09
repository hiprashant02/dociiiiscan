package com.microsoft.identity.common.java.providers.microsoft.microsoftsts;

import com.microsoft.identity.common.java.providers.microsoft.MicrosoftRefreshToken;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class MicrosoftStsRefreshToken extends MicrosoftRefreshToken {
    public MicrosoftStsRefreshToken(@NonNull MicrosoftStsTokenResponse microsoftStsTokenResponse) {
        super(microsoftStsTokenResponse);
        if (microsoftStsTokenResponse != null) {
            return;
        }
        throw new NullPointerException("response is marked non-null but is null");
    }
}
