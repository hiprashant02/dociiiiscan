package com.microsoft.identity.client;

import com.microsoft.identity.common.adal.internal.tokensharing.ITokenShareResultInternal;
import com.microsoft.identity.common.adal.internal.tokensharing.TokenShareResultInternal;
/* loaded from: classes4.dex */
public class TokenShareResult extends TokenShareResultInternal {

    /* loaded from: classes4.dex */
    public static class TokenShareExportFormat {
        public static final String RAW = "RAW";
        public static final String SSO_STATE_SERIALIZER_BLOB = "SSO_STATE_SERIALIZER_BLOB";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TokenShareResult(ITokenShareResultInternal iTokenShareResultInternal) {
        super(iTokenShareResultInternal.getCacheRecord(), iTokenShareResultInternal.getRefreshToken(), iTokenShareResultInternal.getFormat());
    }

    @Override // com.microsoft.identity.common.adal.internal.tokensharing.TokenShareResultInternal, com.microsoft.identity.common.adal.internal.tokensharing.ITokenShareResultInternal
    public String getFormat() {
        return super.getFormat();
    }
}
