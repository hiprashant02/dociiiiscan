package com.vungle.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import com.vungle.ads.LinkError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.util.o;
/* compiled from: ExternalRouter.kt */
/* loaded from: classes5.dex */
public final class d {
    public static final d INSTANCE = new d();
    private static final String TAG = "ExternalRouter";

    private d() {
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0013 A[Catch: URISyntaxException -> 0x000d, TryCatch #0 {URISyntaxException -> 0x000d, blocks: (B:4:0x0004, B:16:0x001c, B:13:0x0013), top: B:20:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.content.Intent getIntentFromUrl(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            r0 = 0
            r1 = 0
            if (r4 == 0) goto Lf
            int r2 = r4.length()     // Catch: java.net.URISyntaxException -> Ld
            if (r2 != 0) goto Lb
            goto Lf
        Lb:
            r2 = r0
            goto L10
        Ld:
            r4 = move-exception
            goto L22
        Lf:
            r2 = 1
        L10:
            if (r2 == 0) goto L13
            goto L18
        L13:
            android.content.Intent r4 = android.content.Intent.parseUri(r4, r0)     // Catch: java.net.URISyntaxException -> Ld
            r1 = r4
        L18:
            if (r1 == 0) goto L3e
            if (r5 == 0) goto L3e
            r4 = 268435456(0x10000000, float:2.5243549E-29)
            r1.setFlags(r4)     // Catch: java.net.URISyntaxException -> Ld
            goto L3e
        L22:
            com.vungle.ads.internal.util.o$a r5 = com.vungle.ads.internal.util.o.Companion
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "url format is not correct "
            r0.append(r2)
            java.lang.String r4 = r4.getLocalizedMessage()
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "ExternalRouter"
            r5.e(r0, r4)
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.util.d.getIntentFromUrl(java.lang.String, boolean):android.content.Intent");
    }

    public static final boolean launch(String str, String str2, Context context, n nVar, com.vungle.ads.internal.ui.c cVar) {
        boolean z10;
        boolean z11;
        kotlin.jvm.internal.r.g(context, "context");
        boolean z12 = true;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (str2 != null && str2.length() != 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                return false;
            }
        }
        boolean z13 = !(context instanceof Activity);
        try {
            d dVar = INSTANCE;
            return a.Companion.startWhenForeground(context, dVar.getIntentFromUrl(str, z13), dVar.getIntentFromUrl(str2, z13), cVar);
        } catch (Exception e10) {
            if (str != null && str.length() != 0) {
                z12 = false;
            }
            if (!z12) {
                new LinkError(Sdk$SDKError.Reason.DEEPLINK_OPEN_FAILED, "Fail to open " + str).setLogEntry$vungle_ads_release(nVar).logErrorNoReturnValue$vungle_ads_release();
            } else {
                new LinkError(Sdk$SDKError.Reason.LINK_COMMAND_OPEN_FAILED, "Fail to open " + str2).setLogEntry$vungle_ads_release(nVar).logErrorNoReturnValue$vungle_ads_release();
            }
            o.a aVar = o.Companion;
            aVar.e(TAG, "Error while opening url" + e10.getLocalizedMessage());
            aVar.d(TAG, "Cannot open url " + str2);
            return false;
        }
    }

    public static /* synthetic */ boolean launch$default(String str, String str2, Context context, n nVar, com.vungle.ads.internal.ui.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            nVar = null;
        }
        if ((i10 & 16) != 0) {
            cVar = null;
        }
        return launch(str, str2, context, nVar, cVar);
    }
}
