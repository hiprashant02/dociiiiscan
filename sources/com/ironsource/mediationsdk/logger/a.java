package com.ironsource.mediationsdk.logger;

import android.os.Looper;
import android.util.Log;
import com.ironsource.b9;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
/* loaded from: classes4.dex */
public class a extends IronSourceLogger {

    /* renamed from: c  reason: collision with root package name */
    public static final String f25765c = "console";

    /* renamed from: d  reason: collision with root package name */
    public static final String f25766d = "LevelPlaySDK: ";

    private a() {
        super("console");
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i10) {
        boolean z10;
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UIThread: ");
        if (Looper.getMainLooper() == Looper.myLooper()) {
            z10 = true;
        } else {
            z10 = false;
        }
        sb2.append(z10);
        sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        String sb3 = sb2.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Activity: ");
        if (ContextProvider.getInstance().getCurrentActiveActivity() != null) {
            obj = Integer.valueOf(ContextProvider.getInstance().getCurrentActiveActivity().hashCode());
        } else {
            obj = Boolean.FALSE;
        }
        sb4.append(obj);
        sb4.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        String sb5 = sb4.toString();
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            return;
                        }
                    } else {
                        Log.e(f25766d + ironSourceTag, str);
                        return;
                    }
                } else {
                    Log.w(f25766d + ironSourceTag, str);
                    return;
                }
            }
            Log.i(f25766d + ironSourceTag, str);
            return;
        }
        Log.v(f25766d + ironSourceTag, sb3 + sb5 + str);
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th2) {
        log(ironSourceTag, str + ":stacktrace[" + Log.getStackTraceString(th2) + b9.i.f23668e, 3);
    }

    public a(int i10) {
        super("console", i10);
    }
}
