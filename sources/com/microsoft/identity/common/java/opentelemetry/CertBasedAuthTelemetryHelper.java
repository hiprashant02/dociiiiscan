package com.microsoft.identity.common.java.opentelemetry;

import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.StatusCode;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class CertBasedAuthTelemetryHelper implements ICertBasedAuthTelemetryHelper {
    private final Span mSpan = OTelUtility.createSpan(SpanName.CertBasedAuth.name());

    /* renamed from: com.microsoft.identity.common.java.opentelemetry.CertBasedAuthTelemetryHelper$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$common$java$opentelemetry$CertBasedAuthChoice;

        static {
            int[] iArr = new int[CertBasedAuthChoice.values().length];
            $SwitchMap$com$microsoft$identity$common$java$opentelemetry$CertBasedAuthChoice = iArr;
            try {
                iArr[CertBasedAuthChoice.ON_DEVICE_CHOICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$opentelemetry$CertBasedAuthChoice[CertBasedAuthChoice.SMARTCARD_CHOICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper
    public void setCertBasedAuthChallengeHandler(@NonNull String str) {
        if (str != null) {
            this.mSpan.setAttribute(AttributeName.cert_based_auth_challenge_handler.name(), str);
            return;
        }
        throw new NullPointerException("challengeHandlerName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper
    public void setExistingPivProviderPresent(boolean z10) {
        this.mSpan.setAttribute(AttributeName.cert_based_auth_existing_piv_provider_present.name(), z10);
    }

    @Override // com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper
    public void setResultFailure(@NonNull String str) {
        if (str != null) {
            this.mSpan.setStatus(StatusCode.ERROR, str);
            this.mSpan.end();
            return;
        }
        throw new NullPointerException("message is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper
    public void setResultSuccess() {
        this.mSpan.setStatus(StatusCode.OK);
        this.mSpan.end();
    }

    @Override // com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper
    public void setUserChoice(@NonNull CertBasedAuthChoice certBasedAuthChoice) {
        if (certBasedAuthChoice != null) {
            int i10 = AnonymousClass1.$SwitchMap$com$microsoft$identity$common$java$opentelemetry$CertBasedAuthChoice[certBasedAuthChoice.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    this.mSpan.setAttribute(AttributeName.cert_based_auth_user_choice.name(), "N/A");
                    return;
                } else {
                    this.mSpan.setAttribute(AttributeName.cert_based_auth_user_choice.name(), "smartcard");
                    return;
                }
            }
            this.mSpan.setAttribute(AttributeName.cert_based_auth_user_choice.name(), "on-device");
            return;
        }
        throw new NullPointerException("choice is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper
    public void setResultFailure(@NonNull Exception exc) {
        if (exc != null) {
            this.mSpan.recordException(exc);
            this.mSpan.setStatus(StatusCode.ERROR);
            this.mSpan.end();
            return;
        }
        throw new NullPointerException("exception is marked non-null but is null");
    }
}
