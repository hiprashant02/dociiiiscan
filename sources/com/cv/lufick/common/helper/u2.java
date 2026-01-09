package com.cv.lufick.common.helper;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
/* compiled from: NetHandoffGuard.java */
/* loaded from: classes2.dex */
public final class u2 {

    /* compiled from: NetHandoffGuard.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final Network f13593a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f13594b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f13595c;

        /* renamed from: d  reason: collision with root package name */
        public final int f13596d;

        private b(Network network, boolean z10, boolean z11, int i10) {
            this.f13593a = network;
            this.f13594b = z10;
            this.f13595c = z11;
            this.f13596d = i10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0047 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.content.Context r5, com.cv.lufick.common.helper.u2.b r6) {
        /*
            r0 = 0
            com.cv.lufick.common.helper.u2$b r5 = d(r5)     // Catch: java.lang.Exception -> L4b
            android.net.Network r1 = r5.f13593a     // Catch: java.lang.Exception -> L4b
            if (r1 != 0) goto Le
            android.net.Network r2 = r6.f13593a     // Catch: java.lang.Exception -> L4b
            if (r2 != 0) goto Le
            return r0
        Le:
            android.net.Network r2 = r6.f13593a     // Catch: java.lang.Exception -> L4b
            r3 = 1
            if (r2 == 0) goto L1b
            if (r1 == 0) goto L1b
            boolean r1 = r2.equals(r1)     // Catch: java.lang.Exception -> L4b
            if (r1 == 0) goto L2c
        L1b:
            android.net.Network r1 = r6.f13593a     // Catch: java.lang.Exception -> L4b
            if (r1 != 0) goto L21
            r1 = r3
            goto L22
        L21:
            r1 = r0
        L22:
            android.net.Network r2 = r5.f13593a     // Catch: java.lang.Exception -> L4b
            if (r2 != 0) goto L28
            r2 = r3
            goto L29
        L28:
            r2 = r0
        L29:
            r1 = r1 ^ r2
            if (r1 == 0) goto L2e
        L2c:
            r1 = r3
            goto L2f
        L2e:
            r1 = r0
        L2f:
            boolean r2 = r6.f13595c     // Catch: java.lang.Exception -> L4b
            boolean r4 = r5.f13595c     // Catch: java.lang.Exception -> L4b
            if (r2 != r4) goto L44
            boolean r2 = r6.f13594b     // Catch: java.lang.Exception -> L4b
            boolean r4 = r5.f13594b     // Catch: java.lang.Exception -> L4b
            if (r2 != r4) goto L44
            int r6 = r6.f13596d     // Catch: java.lang.Exception -> L4b
            int r5 = r5.f13596d     // Catch: java.lang.Exception -> L4b
            if (r6 == r5) goto L42
            goto L44
        L42:
            r5 = r0
            goto L45
        L44:
            r5 = r3
        L45:
            if (r1 != 0) goto L49
            if (r5 == 0) goto L4a
        L49:
            r0 = r3
        L4a:
            return r0
        L4b:
            r5 = move-exception
            o6.a.h(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.common.helper.u2.a(android.content.Context, com.cv.lufick.common.helper.u2$b):boolean");
    }

    private static Network b(ConnectivityManager connectivityManager) {
        try {
            return connectivityManager.getActiveNetwork();
        } catch (Throwable unused) {
            return null;
        }
    }

    private static NetworkCapabilities c(ConnectivityManager connectivityManager, Network network) {
        try {
            return connectivityManager.getNetworkCapabilities(network);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static b d(Context context) {
        int i10;
        int i11;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return new b(null, false, false, 0);
            }
            Network b10 = b(connectivityManager);
            if (b10 == null) {
                return new b(null, false, false, 0);
            }
            NetworkCapabilities c10 = c(connectivityManager, b10);
            if (c10 == null) {
                return new b(b10, false, false, 0);
            }
            boolean hasCapability = c10.hasCapability(12);
            boolean hasCapability2 = c10.hasCapability(16);
            int i12 = 1;
            if (!c10.hasTransport(1)) {
                i12 = 0;
                if (c10.hasTransport(0)) {
                    i10 = 2;
                } else {
                    i10 = c10.hasTransport(4) ? 3 : 3;
                }
                i11 = i10;
                return new b(b10, hasCapability, hasCapability2, i11);
            }
            i11 = i12;
            return new b(b10, hasCapability, hasCapability2, i11);
        } catch (Throwable unused) {
            return new b(null, false, false, 0);
        }
    }
}
