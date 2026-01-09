package com.inmobi.media;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
/* renamed from: com.inmobi.media.j1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0935j1 {
    public static boolean a(Context context, String url, Aa redirectionValidator, String api, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(redirectionValidator, "redirectionValidator");
        kotlin.jvm.internal.r.g(api, "api");
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("AppstoreLinkHandler", "In appStoreLinkHandled");
        }
        kotlin.jvm.internal.r.g(url, "url");
        if (url.length() != 0) {
            Uri parse = Uri.parse(url);
            if (kotlin.jvm.internal.r.b("market", parse.getScheme()) || kotlin.jvm.internal.r.b("play.google.com", parse.getHost()) || kotlin.jvm.internal.r.b("market.android.com", parse.getHost())) {
                Uri parse2 = Uri.parse(url);
                if (context != null) {
                    try {
                        context.getPackageManager().getPackageInfo("com.android.vending", 0);
                        if (!redirectionValidator.d()) {
                            redirectionValidator.a("EX_" + api);
                            return false;
                        }
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW", parse2);
                            intent.setPackage("com.android.vending");
                            intent.addFlags(268435456);
                            context.startActivity(intent);
                            if (interfaceC0879f5 != null) {
                                ((C0894g5) interfaceC0879f5).c("AppstoreLinkHandler", "Playstore link handled successfully");
                            }
                            return true;
                        } catch (Exception e10) {
                            if (interfaceC0879f5 == null) {
                                return false;
                            }
                            ((C0894g5) interfaceC0879f5).c("AppstoreLinkHandler", Ed.a(e10, new StringBuilder("Error message in processing appStoreLinkHandling: ")));
                            return false;
                        }
                    } catch (PackageManager.NameNotFoundException e11) {
                        e11.printStackTrace();
                    }
                }
                int a10 = AbstractC1139x3.a(context, url, redirectionValidator, api, interfaceC0879f5);
                if (a10 != 0 && a10 != 1) {
                    return false;
                }
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).c("AppstoreLinkHandler", "Playstore link handled successfully");
                }
                return true;
            }
        }
        return false;
    }
}
