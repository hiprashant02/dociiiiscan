package com.yubico.yubikit.piv;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.nimbusds.jose.shaded.json.parser.JSONParser;
import com.vungle.ads.internal.protos.Sdk$SDKError;
/* loaded from: classes5.dex */
public enum Slot {
    AUTHENTICATION(154, 6275333),
    SIGNATURE(156, 6275338),
    KEY_MANAGEMENT(157, 6275339),
    CARD_AUTH(158, 6275329),
    RETIRED1(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE, 6275341),
    RETIRED2(Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 6275342),
    RETIRED3(Sdk$SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 6275343),
    RETIRED4(Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 6275344),
    RETIRED5(Sdk$SDKError.Reason.STORE_REGION_CODE_ERROR_VALUE, 6275345),
    RETIRED6(Sdk$SDKError.Reason.INVALID_CONFIG_RESPONSE_VALUE, 6275346),
    RETIRED7(Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 6275347),
    RETIRED8(Sdk$SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 6275348),
    RETIRED9(Sdk$SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE, 6275349),
    RETIRED10(139, 6275350),
    RETIRED11(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 6275351),
    RETIRED12(141, 6275352),
    RETIRED13(142, 6275353),
    RETIRED14(143, 6275354),
    RETIRED15(JSONParser.MODE_STRICTEST, 6275355),
    RETIRED16(145, 6275356),
    RETIRED17(146, 6275357),
    RETIRED18(147, 6275358),
    RETIRED19(148, 6275359),
    RETIRED20(149, 6275360),
    ATTESTATION(249, 6291201);
    
    public final int objectId;
    public final int value;

    Slot(int i10, int i11) {
        this.value = i10;
        this.objectId = i11;
    }

    public static Slot fromStringAlias(String str) {
        return fromValue(Integer.parseInt(str, 16));
    }

    public static Slot fromValue(int i10) {
        Slot[] values;
        for (Slot slot : values()) {
            if (slot.value == i10) {
                return slot;
            }
        }
        throw new IllegalArgumentException("Not a valid Slot :" + i10);
    }

    public String getStringAlias() {
        return Integer.toString(this.value, 16);
    }
}
