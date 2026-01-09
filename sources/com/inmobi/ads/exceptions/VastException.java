package com.inmobi.ads.exceptions;

import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.TTAdConstant;
@Keep
/* loaded from: classes2.dex */
public final class VastException extends Exception {
    private final int mVastErrorCode;
    private short telemetryErrorCode;

    public VastException(int i10) {
        this.mVastErrorCode = i10;
    }

    private final void convertVastErrorToTelemetryErrorCode() {
        short s10;
        int i10 = this.mVastErrorCode;
        if (i10 != 100) {
            if (i10 != 101) {
                if (i10 != 201) {
                    if (i10 != 405) {
                        if (i10 != 900) {
                            if (i10 != 600) {
                                if (i10 != 601) {
                                    if (i10 != 603) {
                                        if (i10 != 604) {
                                            switch (i10) {
                                                case 300:
                                                    s10 = 63;
                                                    break;
                                                case 301:
                                                    s10 = 72;
                                                    break;
                                                case 302:
                                                    s10 = 73;
                                                    break;
                                                case 303:
                                                    s10 = 74;
                                                    break;
                                                default:
                                                    switch (i10) {
                                                        case 400:
                                                            s10 = 62;
                                                            break;
                                                        case 401:
                                                            s10 = 64;
                                                            break;
                                                        case TTAdConstant.AD_ID_IS_NULL_CODE /* 402 */:
                                                            s10 = 65;
                                                            break;
                                                        case 403:
                                                            s10 = 68;
                                                            break;
                                                        default:
                                                            s10 = 0;
                                                            break;
                                                    }
                                            }
                                        } else {
                                            s10 = 67;
                                        }
                                    } else {
                                        s10 = 60;
                                    }
                                } else {
                                    s10 = 23;
                                }
                            } else {
                                s10 = 61;
                            }
                        } else {
                            s10 = 70;
                        }
                    } else {
                        s10 = 66;
                    }
                } else {
                    s10 = 71;
                }
            } else {
                s10 = 69;
            }
        } else {
            s10 = 59;
        }
        this.telemetryErrorCode = s10;
    }

    public final short getTelemetryErrorCode() {
        convertVastErrorToTelemetryErrorCode();
        return this.telemetryErrorCode;
    }

    public static /* synthetic */ void getTelemetryErrorCode$annotations() {
    }
}
