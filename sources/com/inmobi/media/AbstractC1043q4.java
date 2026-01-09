package com.inmobi.media;

import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
/* renamed from: com.inmobi.media.q4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1043q4 {
    public static final boolean a(String str) {
        CharSequence U0;
        boolean K;
        boolean K2;
        if (str != null) {
            U0 = kotlin.text.x.U0(str);
            if (U0.toString().length() != 0) {
                K = kotlin.text.u.K(str, "http://", false, 2, null);
                if (K) {
                    return false;
                }
                K2 = kotlin.text.u.K(str, AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX, false, 2, null);
                if (K2) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final void a(Thread thread, String name) {
        kotlin.jvm.internal.r.g(thread, "<this>");
        kotlin.jvm.internal.r.g(name, "name");
        try {
            thread.start();
        } catch (InternalError e10) {
            e10.toString();
        }
    }
}
