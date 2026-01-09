package com.bytedance.sdk.openadsdk.core.AC;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.AC;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.CreativeType;
import com.iab.omid.library.bytedance2.adsession.ImpressionType;
import com.iab.omid.library.bytedance2.adsession.Owner;
import com.iab.omid.library.bytedance2.adsession.Partner;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public class jC {
    public static ISU Ry(View view, Set<BOt> set) {
        AdSession Ry = Ry(CreativeType.VIDEO, set, Owner.NATIVE);
        return new QM(Ry, AdEvents.createAdEvents(Ry), view, MediaEvents.createMediaEvents(Ry));
    }

    public static ISU Ry(WebView webView) {
        Partner Ry = QlQ.Ry();
        if (Ry != null) {
            AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), AdSessionContext.createHtmlAdSessionContext(Ry, webView, "", ""));
            return new ISU(createAdSession, AdEvents.createAdEvents(createAdSession), webView);
        }
        throw new IllegalArgumentException("Parameter 'partner' may not be null.");
    }

    private static AdSession Ry(CreativeType creativeType, Set<BOt> set, Owner owner) {
        List<VerificationScriptResource> Ry = Ry(set);
        if (Ry.isEmpty()) {
            AC.tU("verificationScriptResources is empty");
        }
        Partner Ry2 = QlQ.Ry();
        if (Ry2 == null) {
            return null;
        }
        return AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, owner, false), AdSessionContext.createNativeAdSessionContext(Ry2, QlQ.tU(), Ry, "", ""));
    }

    private static List<VerificationScriptResource> Ry(Set<BOt> set) {
        ArrayList arrayList = new ArrayList();
        for (BOt bOt : set) {
            if (!TextUtils.isEmpty(bOt.Ry()) && !TextUtils.isEmpty(bOt.tU())) {
                arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(bOt.Ry(), bOt.zJ(), bOt.tU()));
            }
            arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(bOt.zJ()));
        }
        return arrayList;
    }
}
