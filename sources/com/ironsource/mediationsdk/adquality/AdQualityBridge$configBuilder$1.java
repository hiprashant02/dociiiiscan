package com.ironsource.mediationsdk.adquality;

import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class AdQualityBridge$configBuilder$1 implements ISAdQualityInitListener {
    public void adQualitySdkInitFailed(ISAdQualityInitError isAdQualityInitError, String message) {
        int i10;
        r.g(isAdQualityInitError, "isAdQualityInitError");
        r.g(message, "message");
        if (isAdQualityInitError == ISAdQualityInitError.AD_QUALITY_ALREADY_INITIALIZED) {
            i10 = 82;
        } else {
            i10 = 83;
        }
        AdQualityBridge.Companion.logEvent(i10, Integer.valueOf(isAdQualityInitError.getValue()), message);
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        logger.log(ironSourceTag, "Ad Quality failed to initialize: " + message, 3);
    }

    public void adQualitySdkInitSuccess() {
        AdQualityBridge.Companion.logEvent$default(AdQualityBridge.Companion, 81, null, null, 6, null);
    }
}
