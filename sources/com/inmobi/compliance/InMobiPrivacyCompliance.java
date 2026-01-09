package com.inmobi.compliance;

import com.inmobi.media.B2;
import com.ironsource.mediationsdk.metadata.a;
import java.util.HashMap;
import kotlin.jvm.internal.r;
/* loaded from: classes2.dex */
public final class InMobiPrivacyCompliance {
    public static final InMobiPrivacyCompliance INSTANCE = new InMobiPrivacyCompliance();

    public static final void setDoNotSell(boolean z10) {
        String str;
        HashMap hashMap = B2.f21321a;
        if (z10) {
            str = "1";
        } else {
            str = "0";
        }
        hashMap.put(a.f25786a, str);
    }

    public static final void setUSPrivacyString(String privacyString) {
        r.g(privacyString, "privacyString");
        HashMap hashMap = B2.f21321a;
        r.g(privacyString, "privacyString");
        B2.f21321a.put("us_privacy", privacyString);
    }
}
