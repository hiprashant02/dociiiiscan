package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
/* renamed from: com.inmobi.media.w2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1124w2 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f23065a = 0;

    public static boolean a(Context context, String str) {
        if (str != null) {
            if (context != null) {
                try {
                    if (new Intent("android.intent.action.VIEW", Uri.parse(str)).resolveActivity(context.getPackageManager()) != null) {
                        return true;
                    }
                } catch (Exception unused) {
                }
            } else {
                Uri parse = Uri.parse(str);
                kotlin.jvm.internal.r.f(parse, "parse(...)");
                return a(parse);
            }
        }
        return false;
    }

    public static final String b(Context context, C1059r7 c1059r7, String str, String str2) {
        String str3;
        if (AbstractC1152y2.a(str)) {
            kotlin.jvm.internal.r.d(str);
            return a(context, c1059r7, str, (String) null);
        }
        try {
            Uri parse = Uri.parse(str2);
            try {
                str3 = Intent.parseUri(str2, 1).getStringExtra("browser_fallback_url");
            } catch (URISyntaxException unused) {
                kotlin.jvm.internal.r.f("w2", "TAG");
                str3 = null;
            }
            if (kotlin.jvm.internal.r.b("intent", parse.getScheme()) && AbstractC1152y2.a(str3)) {
                String decode = URLDecoder.decode(str3, "UTF-8");
                kotlin.jvm.internal.r.f(decode, "decode(...)");
                return a(context, c1059r7, decode, (String) null);
            }
        } catch (Exception unused2) {
            kotlin.jvm.internal.r.f("w2", "TAG");
        }
        return null;
    }

    public static int a(Context context, String url, ResolveInfo resolveInfo, Aa redirectionValidator, String api) {
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(redirectionValidator, "redirectionValidator");
        kotlin.jvm.internal.r.g(api, "api");
        if (context == null) {
            return 7;
        }
        if (!redirectionValidator.d()) {
            redirectionValidator.a("EX_" + api);
            return 8;
        }
        Intent parseUri = Intent.parseUri(url, 3);
        kotlin.jvm.internal.r.f(parseUri, "parseUri(...)");
        if ((resolveInfo != null ? resolveInfo.activityInfo : null) != null) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if ((activityInfo != null ? activityInfo.packageName : null) != null) {
                if ((activityInfo != null ? activityInfo.name : null) != null) {
                    parseUri.setClassName(activityInfo.packageName, activityInfo.name);
                }
            }
        }
        parseUri.setFlags(268435456);
        context.startActivity(parseUri);
        return 0;
    }

    public static ArrayList b(Context context, String url) {
        kotlin.jvm.internal.r.g(url, "url");
        ArrayList arrayList = new ArrayList();
        if (url.length() == 0 || context == null) {
            return arrayList;
        }
        Intent parseUri = Intent.parseUri(url, 3);
        kotlin.jvm.internal.r.f(parseUri, "parseUri(...)");
        List<ResolveInfo> queryIntentActivityOptions = context.getPackageManager().queryIntentActivityOptions(null, null, parseUri, 0);
        kotlin.jvm.internal.r.f(queryIntentActivityOptions, "queryIntentActivityOptions(...)");
        for (ResolveInfo resolveInfo : queryIntentActivityOptions) {
            if (resolveInfo.activityInfo.exported) {
                kotlin.jvm.internal.r.d(resolveInfo);
                arrayList.add(resolveInfo);
            }
        }
        return arrayList;
    }

    public static int a(Context context, String url, Aa redirectionValidator, String api) {
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(redirectionValidator, "redirectionValidator");
        kotlin.jvm.internal.r.g(api, "api");
        if (context == null) {
            return 7;
        }
        if (!redirectionValidator.d()) {
            redirectionValidator.a("EX_" + api);
            return 8;
        }
        String str = null;
        try {
            Intent parseUri = Intent.parseUri(url, 0);
            parseUri.setFlags(268435456);
            context.startActivity(parseUri);
            return 0;
        } catch (ActivityNotFoundException e10) {
            Uri parse = Uri.parse(url);
            try {
                str = Intent.parseUri(url, 1).getStringExtra("browser_fallback_url");
            } catch (URISyntaxException unused) {
                kotlin.jvm.internal.r.f("w2", "TAG");
            }
            if (kotlin.jvm.internal.r.b("intent", parse.getScheme()) && str != null && str.length() != 0) {
                return a(context, str, redirectionValidator, api);
            }
            throw e10;
        } catch (NullPointerException e11) {
            Uri parse2 = Uri.parse(url);
            try {
                str = Intent.parseUri(url, 1).getStringExtra("browser_fallback_url");
            } catch (URISyntaxException unused2) {
                kotlin.jvm.internal.r.f("w2", "TAG");
            }
            if (kotlin.jvm.internal.r.b("intent", parse2.getScheme()) && str != null && str.length() != 0) {
                return a(context, str, redirectionValidator, api);
            }
            throw e11;
        }
    }

    public static String a(Context context, C1059r7 redirectionValidator, String url, String str) {
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(redirectionValidator, "redirectionValidator");
        kotlin.jvm.internal.r.g("NATIVE", "api");
        if (context == null) {
            return null;
        }
        redirectionValidator.getClass();
        try {
            Intent parseUri = Intent.parseUri(url, 0);
            if (parseUri.resolveActivity(context.getPackageManager()) != null) {
                parseUri.setFlags(268435456);
                context.startActivity(parseUri);
            } else {
                kotlin.jvm.internal.r.f("w2", "TAG");
                url = b(context, redirectionValidator, str, url);
            }
            return url;
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("w2", "TAG");
            return b(context, redirectionValidator, str, url);
        }
    }

    public static boolean a(Uri uri) {
        kotlin.jvm.internal.r.g(uri, "uri");
        return kotlin.jvm.internal.r.b("http", uri.getScheme()) || kotlin.jvm.internal.r.b(AuthenticationConstants.HTTPS_PROTOCOL_STRING, uri.getScheme());
    }

    public static boolean a(String url) {
        kotlin.jvm.internal.r.g(url, "url");
        Uri parse = Uri.parse(url);
        kotlin.jvm.internal.r.d(parse);
        return (!a(parse) || kotlin.jvm.internal.r.b("play.google.com", parse.getHost()) || kotlin.jvm.internal.r.b("market.android.com", parse.getHost()) || kotlin.jvm.internal.r.b("market", parse.getScheme())) ? false : true;
    }
}
