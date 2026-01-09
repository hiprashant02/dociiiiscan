package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
/* loaded from: classes4.dex */
public abstract class C9 {
    public static C1173z9 a(String creativeType, Ya webView, boolean z10, String str, byte b10, String str2) {
        AdSessionContext adSessionContext;
        ImpressionType impressionType;
        kotlin.jvm.internal.r.g(creativeType, "creativeType");
        if (webView != null) {
            H9 h92 = G9.f21522a;
            h92.getClass();
            kotlin.jvm.internal.r.g(webView, "webView");
            adSessionContext = AdSessionContext.createHtmlAdSessionContext(h92.f21540b, webView, str, str2);
            kotlin.jvm.internal.r.f(adSessionContext, "createHtmlAdSessionContext(...)");
        } else {
            adSessionContext = null;
        }
        if (b10 == 1) {
            impressionType = ImpressionType.DEFINED_BY_JAVASCRIPT;
        } else if (b10 == 2) {
            impressionType = ImpressionType.UNSPECIFIED;
        } else if (b10 == 3) {
            impressionType = ImpressionType.LOADED;
        } else if (b10 == 4) {
            impressionType = ImpressionType.BEGIN_TO_RENDER;
        } else if (b10 == 5) {
            impressionType = ImpressionType.ONE_PIXEL;
        } else if (b10 == 6) {
            impressionType = ImpressionType.VIEWABLE;
        } else if (b10 == 7) {
            impressionType = ImpressionType.AUDIBLE;
        } else if (b10 == 0) {
            impressionType = ImpressionType.OTHER;
        } else {
            impressionType = ImpressionType.OTHER;
        }
        int hashCode = creativeType.hashCode();
        if (hashCode != -284840886) {
            if (hashCode != 93166550) {
                if (hashCode != 112202875) {
                    if (hashCode == 1425678798 && creativeType.equals("nonvideo")) {
                        return new C1173z9("html_display_ad", impressionType, adSessionContext, false);
                    }
                } else if (creativeType.equals("video")) {
                    return new C1173z9("html_video_ad", impressionType, adSessionContext, z10);
                }
            } else if (creativeType.equals("audio")) {
                return new C1173z9("html_audio_ad", impressionType, adSessionContext, z10);
            }
        } else if (creativeType.equals("unknown")) {
            kotlin.jvm.internal.r.f("D9", "access$getTAG$cp(...)");
            return null;
        }
        kotlin.jvm.internal.r.f("D9", "access$getTAG$cp(...)");
        return null;
    }
}
