package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.server.ServerURL;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.ms;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class ks {
    private final nr a(String str) {
        return str != null ? new nr(2110, str) : new nr(nr.f26404d, "noServerResponse");
    }

    private final xr a(Context context, cs csVar, sr srVar) {
        try {
            String a10 = csVar.a(context);
            if (TextUtils.isEmpty(a10)) {
                a10 = csVar.b(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str = a10;
            IronSourceSegment d10 = csVar.d();
            ArrayList<Pair<String, String>> segmentData = d10 != null ? d10.getSegmentData() : null;
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            String sendPostRequest = HttpFunctions.sendPostRequest(ServerURL.buildInitURL(context, srVar.d(), srVar.f(), str, null, true, segmentData, false), ri.a().toString(), new kz(f0Var));
            if (sendPostRequest == null) {
                IronLog.INTERNAL.warning("serverResponseString is null");
                return new xr(a((String) f0Var.f48048a));
            }
            if (csVar.e()) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("encrypt");
                JSONObject jSONObject = new JSONObject(sendPostRequest);
                String encryptedResponse = jSONObject.optString(ms.f26185n);
                if (TextUtils.isEmpty(encryptedResponse)) {
                    ironLog.warning("encryptedResponse is empty - return null");
                    return new xr(new nr(2100, qr.f26893h));
                }
                boolean optBoolean = jSONObject.optBoolean("compression", false);
                kotlin.jvm.internal.r.f(encryptedResponse, "encryptedResponse");
                sendPostRequest = a(encryptedResponse, optBoolean);
                if (TextUtils.isEmpty(sendPostRequest)) {
                    ironLog.warning("encoded response invalid - return null");
                    csVar.f();
                    return new xr(new nr(nr.f26406f, qr.f26892g));
                }
            }
            ms msVar = new ms(context, srVar.d(), srVar.f(), sendPostRequest);
            msVar.a(ms.a.SERVER);
            if (msVar.p()) {
                return new xr(new tr(msVar));
            }
            IronLog.INTERNAL.warning("response invalid - return null");
            return new xr(new nr(nr.f26405e, "serverResponseIsNotValid"));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.warning("exception = " + e10);
            return new xr(e10 instanceof JSONException ? new nr(nr.f26405e, "serverResponseIsNotValid") : new nr(510, "internal error"));
        }
    }

    private final xr b(Context context, cs csVar, sr srVar) {
        xr a10 = a(context, csVar, srVar);
        if (a10.c()) {
            return a10;
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "Null or invalid response. Trying to get cached response", 0);
        ms a11 = csVar.a(context, srVar.d());
        if (a11 != null) {
            xr xrVar = new xr(new tr(a11));
            IronSourceError buildUsingCachedConfigurationError = ErrorBuilder.buildUsingCachedConfigurationError(srVar.d(), srVar.f());
            IronSourceLoggerManager logger2 = IronSourceLoggerManager.getLogger();
            logger2.log(ironSourceTag, buildUsingCachedConfigurationError + ": " + xrVar.b(), 1);
            csVar.g();
            return xrVar;
        }
        return a10;
    }

    private final String a(String str, boolean z10) {
        String decryptAndDecompress = z10 ? IronSourceAES.decryptAndDecompress(mb.b().c(), str) : IronSourceAES.decode(mb.b().c(), str);
        kotlin.jvm.internal.r.f(decryptAndDecompress, "{\n      IronSourceAES.de… encryptedResponse)\n    }");
        return decryptAndDecompress;
    }

    public final void a(Context context, sr request, cs tools, rr listener) {
        nr a10;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(request, "request");
        kotlin.jvm.internal.r.g(tools, "tools");
        kotlin.jvm.internal.r.g(listener, "listener");
        String f10 = request.f();
        if (f10 == null) {
            f10 = "";
        }
        tools.a("userId", f10);
        tools.a("appKey", request.d());
        tools.c().h(request.f());
        tools.a();
        xr b10 = b(context, tools, request);
        if (b10.b() != null) {
            lr lrVar = new lr(b10.b());
            if (b10.c()) {
                listener.a(lrVar);
                return;
            }
            a10 = new nr(nr.f26405e, "serverResponseIsNotValid");
        } else {
            a10 = b10.a();
            if (a10 == null) {
                a10 = new nr(510, "unknown error");
            }
        }
        listener.a(a10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(kotlin.jvm.internal.f0 reason, String errorMessage) {
        kotlin.jvm.internal.r.g(reason, "$reason");
        kotlin.jvm.internal.r.g(errorMessage, "errorMessage");
        reason.f48048a = errorMessage;
    }
}
