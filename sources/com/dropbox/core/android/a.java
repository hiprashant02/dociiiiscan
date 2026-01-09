package com.dropbox.core.android;

import android.content.Context;
import android.content.Intent;
import com.dropbox.core.TokenAccessType;
import n8.d;
import n8.e;
/* compiled from: Auth.java */
/* loaded from: classes2.dex */
public class a {
    public static p8.a a() {
        Intent intent = AuthActivity.f15477q;
        Long l10 = null;
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("ACCESS_TOKEN");
        String stringExtra2 = intent.getStringExtra("ACCESS_SECRET");
        String stringExtra3 = intent.getStringExtra("UID");
        if (stringExtra == null || "".equals(stringExtra) || stringExtra2 == null || "".equals(stringExtra2) || stringExtra3 == null || "".equals(stringExtra3)) {
            return null;
        }
        String stringExtra4 = intent.getStringExtra("CONSUMER_KEY");
        String stringExtra5 = intent.getStringExtra("REFRESH_TOKEN");
        long longExtra = intent.getLongExtra("EXPIRES_AT", -1L);
        if (longExtra >= 0) {
            l10 = Long.valueOf(longExtra);
        }
        return new p8.a(stringExtra2, l10, stringExtra5, stringExtra4);
    }

    public static String b() {
        p8.a a10 = a();
        if (a10 == null) {
            return null;
        }
        return a10.g();
    }

    public static String c() {
        if (a() == null) {
            return null;
        }
        return AuthActivity.f15477q.getStringExtra("UID");
    }

    public static void d(Context context, String str) {
        e(context, str, null, null, null);
    }

    public static void e(Context context, String str, String str2, String[] strArr, String str3) {
        f(context, str, str2, strArr, str3, "www.dropbox.com");
    }

    public static void f(Context context, String str, String str2, String[] strArr, String str3, String str4) {
        g(context, str, str2, strArr, str3, str4, null, null, null);
    }

    private static void g(Context context, String str, String str2, String[] strArr, String str3, String str4, TokenAccessType tokenAccessType, e eVar, d dVar) {
        h(context, str, str2, strArr, str3, str4, tokenAccessType, eVar, dVar, null, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
        r0 = r8.d.g(r22, com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme.SCHEME_DELIMITER);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void h(android.content.Context r13, java.lang.String r14, java.lang.String r15, java.lang.String[] r16, java.lang.String r17, java.lang.String r18, com.dropbox.core.TokenAccessType r19, n8.e r20, n8.d r21, java.util.Collection<java.lang.String> r22, com.dropbox.core.IncludeGrantedScopes r23) {
        /*
            r12 = r13
            r0 = r22
            r1 = 1
            r2 = r14
            boolean r1 = com.dropbox.core.android.AuthActivity.i(r13, r14, r1)
            if (r1 != 0) goto Lc
            return
        Lc:
            if (r16 == 0) goto L22
            java.util.List r1 = java.util.Arrays.asList(r16)
            r3 = r15
            boolean r1 = r1.contains(r15)
            if (r1 != 0) goto L1a
            goto L23
        L1a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "desiredUid cannot be present in alreadyAuthedUids"
            r0.<init>(r1)
            throw r0
        L22:
            r3 = r15
        L23:
            if (r0 == 0) goto L2c
            java.lang.String r1 = " "
            java.lang.String r0 = r8.d.g(r0, r1)
            goto L2d
        L2c:
            r0 = 0
        L2d:
            r10 = r0
            java.lang.String r6 = "1"
            r0 = r13
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r11 = r23
            android.content.Intent r0 = com.dropbox.core.android.AuthActivity.p(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = r12 instanceof android.app.Activity
            if (r1 != 0) goto L4e
            r1 = 268435456(0x10000000, float:2.5243549E-29)
            r0.addFlags(r1)
        L4e:
            r13.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.android.a.h(android.content.Context, java.lang.String, java.lang.String, java.lang.String[], java.lang.String, java.lang.String, com.dropbox.core.TokenAccessType, n8.e, n8.d, java.util.Collection, com.dropbox.core.IncludeGrantedScopes):void");
    }
}
