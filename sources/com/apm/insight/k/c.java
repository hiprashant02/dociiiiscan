package com.apm.insight.k;

import com.apm.insight.CrashType;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: CrashUploadHandler.java */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    private static ConcurrentLinkedQueue<c> f9031a = new ConcurrentLinkedQueue<>();

    /* compiled from: CrashUploadHandler.java */
    /* renamed from: com.apm.insight.k.c$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9032a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f9032a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9032a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9032a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: CrashUploadHandler.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private JSONObject f9033a;

        /* renamed from: b  reason: collision with root package name */
        private JSONObject f9034b;

        /* renamed from: c  reason: collision with root package name */
        private CrashType f9035c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(JSONObject jSONObject, CrashType crashType) {
            this.f9035c = crashType;
            if (crashType == CrashType.LAUNCH) {
                this.f9033a = ((JSONArray) jSONObject.opt("data")).optJSONObject(0);
            } else {
                this.f9033a = jSONObject;
            }
            this.f9034b = jSONObject.optJSONObject("header");
        }

        public final String a() {
            return this.f9033a.optString("crash_thread_name", null);
        }

        public final long b() {
            return this.f9033a.optInt("app_start_time", -1);
        }

        public final String c() {
            int i10 = AnonymousClass1.f9032a[this.f9035c.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return this.f9033a.optString("data", null);
                }
                return this.f9033a.optString("stack", null);
            }
            return this.f9033a.optString("data", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(CrashType crashType, JSONObject jSONObject) {
        ConcurrentLinkedQueue<c> concurrentLinkedQueue = f9031a;
        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            new a(jSONObject, crashType);
            while (!f9031a.isEmpty()) {
                f9031a.poll();
            }
            f9031a = null;
        }
    }
}
