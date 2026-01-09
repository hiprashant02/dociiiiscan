package com.inmobi.media;

import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.box.androidsdk.content.models.BoxEvent;
import java.util.Map;
/* loaded from: classes4.dex */
public abstract class Jd {
    public static boolean a(WebView view, RenderProcessGoneDetail renderProcessGoneDetail, String source) {
        boolean z10;
        Map k10;
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(source, "source");
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        xj.o a10 = xj.u.a(BoxEvent.FIELD_SOURCE, source);
        if (renderProcessGoneDetail != null) {
            z10 = renderProcessGoneDetail.didCrash();
        } else {
            z10 = false;
        }
        k10 = yj.m0.k(a10, xj.u.a("isCrashed", Boolean.valueOf(z10)));
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("WebViewRenderProcessGoneEvent", k10, EnumC0991mc.f22736a);
        view.destroy();
        return true;
    }
}
