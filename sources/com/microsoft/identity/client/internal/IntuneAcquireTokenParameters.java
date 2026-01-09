package com.microsoft.identity.client.internal;

import com.microsoft.identity.client.AcquireTokenParameters;
/* loaded from: classes4.dex */
public class IntuneAcquireTokenParameters extends AcquireTokenParameters {
    private boolean mBrokerBrowserSupportEnabled;

    public boolean isBrokerBrowserSupportEnabled() {
        return this.mBrokerBrowserSupportEnabled;
    }

    /* loaded from: classes4.dex */
    public static class Builder extends AcquireTokenParameters.Builder {
        private boolean mBrokerBrowserSupportEnabled;

        public Builder brokerBrowserSupportEnabled(boolean z10) {
            this.mBrokerBrowserSupportEnabled = z10;
            return this;
        }

        @Override // com.microsoft.identity.client.AcquireTokenParameters.Builder, com.microsoft.identity.client.TokenParameters.Builder
        public AcquireTokenParameters.Builder self() {
            return this;
        }

        @Override // com.microsoft.identity.client.AcquireTokenParameters.Builder, com.microsoft.identity.client.TokenParameters.Builder
        public IntuneAcquireTokenParameters build() {
            return new IntuneAcquireTokenParameters(this);
        }
    }

    private IntuneAcquireTokenParameters(Builder builder) {
        super(builder);
        this.mBrokerBrowserSupportEnabled = builder.mBrokerBrowserSupportEnabled;
    }
}
