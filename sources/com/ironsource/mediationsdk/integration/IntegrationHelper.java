package com.ironsource.mediationsdk.integration;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.o9;
/* loaded from: classes4.dex */
public class IntegrationHelper {

    /* renamed from: a  reason: collision with root package name */
    private static final String f25731a = "IntegrationHelper";

    /* renamed from: b  reason: collision with root package name */
    private static final String f25732b = "4.1";

    /* renamed from: c  reason: collision with root package name */
    private static final String f25733c = "4.3";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a extends Thread {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f25734a;

        a(Context context) {
            this.f25734a = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Log.w(IntegrationHelper.f25731a, "--------------- Google Play Services --------------");
                if (this.f25734a.getPackageManager().getApplicationInfo(this.f25734a.getPackageName(), 128).metaData.containsKey("com.google.android.gms.version")) {
                    Log.i(IntegrationHelper.f25731a, "Google Play Services - VERIFIED");
                    String b10 = p.m().b(this.f25734a);
                    if (!TextUtils.isEmpty(b10)) {
                        Log.i(IntegrationHelper.f25731a, "GAID is: " + b10 + " (use this for test devices)");
                    }
                } else {
                    Log.e(IntegrationHelper.f25731a, "Google Play Services - MISSING");
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                Log.e(IntegrationHelper.f25731a, "Google Play Services - MISSING");
            }
        }
    }

    private static IntegrationData a(Context context, String str) {
        String str2;
        try {
            IntegrationData integrationData = (IntegrationData) Class.forName(str).getMethod("getIntegrationData", Context.class).invoke(null, context);
            Log.i(f25731a, "Adapter " + integrationData.version + " - VERIFIED");
            return integrationData;
        } catch (ClassNotFoundException e10) {
            o9.d().a(e10);
            str2 = "Adapter - MISSING";
            Log.e(f25731a, str2);
            return null;
        } catch (Exception e11) {
            o9.d().a(e11);
            str2 = "Adapter version - NOT VERIFIED";
            Log.e(f25731a, str2);
            return null;
        }
    }

    private static void b(Context context) {
        Log.i(f25731a, "*** Permissions ***");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.checkPermission("android.permission.INTERNET", context.getPackageName()) == 0) {
            Log.i(f25731a, "android.permission.INTERNET - VERIFIED");
        } else {
            Log.e(f25731a, "android.permission.INTERNET - MISSING");
        }
        if (packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0) {
            Log.i(f25731a, "android.permission.ACCESS_NETWORK_STATE - VERIFIED");
        } else {
            Log.e(f25731a, "android.permission.ACCESS_NETWORK_STATE - MISSING");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x006e, code lost:
        if (r6.equals("facebook") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b7, code lost:
        if (r6.equals("facebook") == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void validateIntegration(android.content.Context r26) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.integration.IntegrationHelper.validateIntegration(android.content.Context):void");
    }

    private static void a(Context context) {
        new a(context).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e A[Catch: Exception -> 0x00a1, TryCatch #0 {Exception -> 0x00a1, blocks: (B:3:0x0003, B:23:0x0043, B:27:0x0062, B:30:0x008e, B:32:0x0096, B:35:0x009d, B:10:0x001d, B:13:0x0027, B:16:0x0031), top: B:40:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean b(android.content.Context r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "IntegrationHelper"
            r1 = 0
            java.lang.String r2 = com.ironsource.environment.StringUtils.toLowerCase(r8)     // Catch: java.lang.Exception -> La1
            int r3 = r2.hashCode()     // Catch: java.lang.Exception -> La1
            r4 = -805296079(0xffffffffd0002831, float:-8.6004705E9)
            r5 = 2
            r6 = 1
            if (r3 == r4) goto L31
            r4 = 92668925(0x58603fd, float:1.2602765E-35)
            if (r3 == r4) goto L27
            r4 = 497130182(0x1da19ac6, float:4.2776377E-21)
            if (r3 == r4) goto L1d
            goto L3c
        L1d:
            java.lang.String r3 = "facebook"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> La1
            if (r2 == 0) goto L3c
            r2 = r1
            goto L3d
        L27:
            java.lang.String r3 = "admob"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> La1
            if (r2 == 0) goto L3c
            r2 = r6
            goto L3d
        L31:
            java.lang.String r3 = "vungle"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> La1
            if (r2 == 0) goto L3c
            r2 = r5
            goto L3d
        L3c:
            r2 = -1
        L3d:
            if (r2 == 0) goto L60
            if (r2 == r6) goto L5d
            if (r2 == r5) goto L5a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La1
            r2.<init>()     // Catch: java.lang.Exception -> La1
            java.lang.String r3 = "--------------- "
            r2.append(r3)     // Catch: java.lang.Exception -> La1
            r2.append(r8)     // Catch: java.lang.Exception -> La1
            java.lang.String r3 = " --------------"
            r2.append(r3)     // Catch: java.lang.Exception -> La1
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> La1
            goto L62
        L5a:
            java.lang.String r2 = "--------------- Liftoff Monetization --------------"
            goto L62
        L5d:
            java.lang.String r2 = "--------------- Google (AdMob and Ad Manager) --------------"
            goto L62
        L60:
            java.lang.String r2 = "--------------- Meta --------------"
        L62:
            android.util.Log.i(r0, r2)     // Catch: java.lang.Exception -> La1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La1
            r2.<init>()     // Catch: java.lang.Exception -> La1
            java.lang.String r3 = "com.ironsource.adapters."
            r2.append(r3)     // Catch: java.lang.Exception -> La1
            java.lang.String r3 = com.ironsource.environment.StringUtils.toLowerCase(r8)     // Catch: java.lang.Exception -> La1
            r2.append(r3)     // Catch: java.lang.Exception -> La1
            java.lang.String r3 = "."
            r2.append(r3)     // Catch: java.lang.Exception -> La1
            r2.append(r8)     // Catch: java.lang.Exception -> La1
            java.lang.String r3 = "Adapter"
            r2.append(r3)     // Catch: java.lang.Exception -> La1
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> La1
            com.ironsource.mediationsdk.IntegrationData r7 = a(r7, r2)     // Catch: java.lang.Exception -> La1
            if (r7 != 0) goto L8e
            return r1
        L8e:
            java.lang.String r3 = "IronSource"
            boolean r3 = r8.equalsIgnoreCase(r3)     // Catch: java.lang.Exception -> La1
            if (r3 != 0) goto L9d
            boolean r7 = a(r7)     // Catch: java.lang.Exception -> La1
            if (r7 != 0) goto L9d
            return r1
        L9d:
            a(r2)     // Catch: java.lang.Exception -> La1
            return r6
        La1:
            r7 = move-exception
            com.ironsource.o9 r2 = com.ironsource.o9.d()
            r2.a(r7)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "isAdapterValid "
            r2.append(r3)
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            android.util.Log.e(r0, r8, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.integration.IntegrationHelper.b(android.content.Context, java.lang.String):boolean");
    }

    private static void a(String str) {
        try {
            Log.i(f25731a, "SDK Version - " + ((String) Class.forName(str).getMethod("getAdapterSDKVersion", new Class[0]).invoke(null, new Object[0])));
        } catch (Exception e10) {
            o9.d().a(e10);
            Log.w("validateSDKVersion", "Unable to get SDK version");
        }
    }

    private static boolean a(IntegrationData integrationData) {
        if (integrationData.version.startsWith(f25732b) || integrationData.version.startsWith(f25733c)) {
            Log.i(f25731a, "Adapter - VERIFIED");
            return true;
        }
        Log.e(f25731a, integrationData.name + " adapter " + integrationData.version + " is incompatible with SDK version " + IronSourceUtils.getSDKVersion() + ", please update your adapter to version " + f25732b + ".*");
        return false;
    }
}
