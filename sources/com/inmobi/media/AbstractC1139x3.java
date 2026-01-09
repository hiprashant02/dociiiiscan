package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.pm.ResolveInfo;
import java.net.URISyntaxException;
import java.util.ArrayList;
/* renamed from: com.inmobi.media.x3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1139x3 {
    public static int a(Context context, String url, Aa redirectionValidator, String api, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(redirectionValidator, "redirectionValidator");
        kotlin.jvm.internal.r.g(api, "api");
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("DeeplinkHandler", "In appLinkOrDeepLinkHandled");
        }
        if (url.length() == 0) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).c("DeeplinkHandler", "AppLink url is Empty or null");
                return 2;
            }
            return 2;
        }
        try {
            ArrayList b10 = AbstractC1124w2.b(context, url);
            if (!b10.isEmpty()) {
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).c("DeeplinkHandler", "Resolve Info " + ((ResolveInfo) b10.get(0)).activityInfo.name);
                }
                return a(context, url, (ResolveInfo) b10.get(0), redirectionValidator, api, interfaceC0879f5);
            }
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).c("DeeplinkHandler", " Resolve Info Empty");
            }
            try {
                return AbstractC1124w2.a(context, url, redirectionValidator, api);
            } catch (ActivityNotFoundException unused) {
                return a(context, url, null, redirectionValidator, api, interfaceC0879f5);
            } catch (NullPointerException unused2) {
                return a(context, url, null, redirectionValidator, api, interfaceC0879f5);
            } catch (SecurityException unused3) {
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).b("DeeplinkHandler", "SecurityException");
                }
                return 12;
            } catch (URISyntaxException unused4) {
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).b("DeeplinkHandler", "uriSyntaxException");
                    return 5;
                }
                return 5;
            } catch (Exception e10) {
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).b("DeeplinkHandler", "Exception: " + e10);
                }
                return 9;
            }
        } catch (URISyntaxException unused5) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("DeeplinkHandler", "URISyntaxException for url: ".concat(url));
            }
            return 5;
        }
    }

    public static int a(Context context, String str, ResolveInfo resolveInfo, Aa aa2, String str2, InterfaceC0879f5 interfaceC0879f5) {
        try {
            return AbstractC1124w2.a(context, str, resolveInfo, aa2, str2);
        } catch (ActivityNotFoundException unused) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("DeeplinkHandler", AbstractC0889g0.a("ActivityNotFoundException for url: ", str));
            }
            return 6;
        } catch (NullPointerException unused2) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("DeeplinkHandler", AbstractC0889g0.a("NullPointerException for url: ", str));
            }
            return 13;
        } catch (SecurityException unused3) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("DeeplinkHandler", AbstractC0889g0.a("SecurityException for url: ", str));
            }
            return 12;
        } catch (URISyntaxException unused4) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("DeeplinkHandler", AbstractC0889g0.a("URISyntaxException for url: ", str));
            }
            return 5;
        } catch (Exception e10) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("DeeplinkHandler", "Exception: " + e10);
            }
            return 9;
        }
    }
}
