package com.inmobi.media;

import android.util.Log;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import java.lang.reflect.Method;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class Xc {

    /* renamed from: a  reason: collision with root package name */
    public static final ScheduledExecutorService f22080a = Executors.newSingleThreadScheduledExecutor();

    public static final String a(Thread thread, Throwable error) {
        kotlin.jvm.internal.r.g(error, "error");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", error.getClass().getSimpleName());
            jSONObject.put("message", error.getMessage());
            jSONObject.put("stack", Log.getStackTraceString(error));
            if (thread != null) {
                jSONObject.put("thread", thread.getName());
            }
            long currentTimeMillis = System.currentTimeMillis();
            StackTraceElement[] stackTrace = error.getStackTrace();
            kotlin.jvm.internal.r.f(stackTrace, "getStackTrace(...)");
            boolean b10 = b(stackTrace);
            C1127w5.a(jSONObject, b10, currentTimeMillis);
            CrashConfig crashConfig = AbstractC1159y9.f23133a;
            AbstractC1159y9.a(jSONObject, error instanceof OutOfMemoryError, b10, currentTimeMillis);
            String jSONObject2 = jSONObject.toString();
            kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
            return jSONObject2;
        } catch (JSONException e10) {
            e10.toString();
            return "";
        }
    }

    public static final boolean b(StackTraceElement[] stackTraceElementArr) {
        boolean Q;
        kotlin.jvm.internal.r.g(stackTraceElementArr, "<this>");
        kotlin.text.h hVar = new kotlin.text.h("com\\.inmobi\\.(media|ads|commons|unification|sdk|unifiedId|adquality|compliance)");
        int length = stackTraceElementArr.length;
        for (int i10 = 0; i10 < length && !a(stackTraceElementArr[i10], InMobiInterstitial.a.class.getSuperclass()) && !a(stackTraceElementArr[i10], InMobiInterstitial.a.class) && !a(stackTraceElementArr[i10], InMobiNative.NativeCallbacks.class) && !a(stackTraceElementArr[i10], InMobiBanner.a.class) && !a(stackTraceElementArr[i10], InMobiBanner.a.class.getSuperclass()) && (!kotlin.jvm.internal.r.b(stackTraceElementArr[i10].getClassName(), InMobiSdk.class.getName()) || !kotlin.jvm.internal.r.b(stackTraceElementArr[i10].getMethodName(), InMobiSdk.class.getDeclaredMethod(dh.a.f41463a, SdkInitializationListener.class, String.class).getName())); i10++) {
            String className = stackTraceElementArr[i10].getClassName();
            kotlin.jvm.internal.r.f(className, "getClassName(...)");
            String name = C0892g3.class.getName();
            kotlin.jvm.internal.r.f(name, "getName(...)");
            Q = kotlin.text.x.Q(className, name, false, 2, null);
            if (Q) {
                break;
            }
            String className2 = stackTraceElementArr[i10].getClassName();
            kotlin.jvm.internal.r.f(className2, "getClassName(...)");
            if (hVar.a(className2)) {
                return true;
            }
        }
        return false;
    }

    public static final String a(StackTraceElement[] stackTraceElementArr) {
        kotlin.jvm.internal.r.g(stackTraceElementArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb2.append(stackTraceElement.toString());
            kotlin.jvm.internal.r.f(sb2, "append(value)");
            sb2.append('\n');
            kotlin.jvm.internal.r.f(sb2, "append('\\n')");
        }
        String sb3 = sb2.toString();
        kotlin.jvm.internal.r.f(sb3, "toString(...)");
        return sb3;
    }

    public static final boolean a(C1141x5 c1141x5) {
        kotlin.jvm.internal.r.g(c1141x5, "<this>");
        if (c1141x5 instanceof C0907h3) {
            StackTraceElement[] stackTraceElementArr = ((C0907h3) c1141x5).f22519g;
            if (stackTraceElementArr == null) {
                kotlin.jvm.internal.r.x("stackTrace");
                stackTraceElementArr = null;
            }
            return b(stackTraceElementArr);
        }
        if (c1141x5 instanceof C0815b1) {
            C0815b1 c0815b1 = (C0815b1) c1141x5;
            if (c0815b1.f22258g == 6) {
                return new kotlin.text.h("com\\.inmobi\\.(media|ads|commons|unification|sdk|unifiedId|adquality|compliance)").a(c0815b1.f22259h);
            }
        } else if (c1141x5 instanceof zd) {
            return b(((zd) c1141x5).f23182g);
        }
        return false;
    }

    public static final boolean a(StackTraceElement stackTraceElement, Class cls) {
        kotlin.jvm.internal.r.g(stackTraceElement, "<this>");
        if (cls != null && kotlin.jvm.internal.r.b(stackTraceElement.getClassName(), cls.getName())) {
            Method[] declaredMethods = PublisherCallbacks.class.getDeclaredMethods();
            kotlin.jvm.internal.r.f(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (kotlin.jvm.internal.r.b(stackTraceElement.getMethodName(), method.getName())) {
                    return true;
                }
            }
        }
        return false;
    }
}
