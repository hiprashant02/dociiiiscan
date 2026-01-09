package com.vungle.ads.internal.omsdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.iab.omid.library.vungle.Omid;
import com.vungle.ads.R$raw;
import com.vungle.ads.internal.util.o;
import hk.k;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import xj.e0;
import xj.p;
import xj.q;
/* compiled from: OMInjector.kt */
/* loaded from: classes5.dex */
public final class c {
    public static final a Companion = new a(null);
    private static final String OM_SDK_JS = "omsdk.js";
    private static final String OM_SESSION_JS = "omsdk-session.js";
    private AtomicReference<String> cachedOMSDKJS;
    private AtomicReference<String> cachedOMSessionJS;
    private final Context context;
    private final Handler uiHandler;

    /* compiled from: OMInjector.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }
    }

    public c(Context context) {
        r.g(context, "context");
        this.context = context;
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.cachedOMSDKJS = new AtomicReference<>(null);
        this.cachedOMSessionJS = new AtomicReference<>(null);
    }

    private final String getOMSessionJS() {
        String str = this.cachedOMSessionJS.get();
        if (str == null) {
            String loadJsFromRaw = loadJsFromRaw(R$raw.omid_session_client_v1_5_3);
            this.cachedOMSessionJS.set(loadJsFromRaw);
            return loadJsFromRaw;
        }
        return str;
    }

    /* renamed from: init$lambda-2 */
    public static final void m62init$lambda2(c this$0) {
        Object b10;
        r.g(this$0, "this$0");
        try {
            p.a aVar = p.f54856b;
            if (!Omid.isActive()) {
                Omid.activate(this$0.context);
            }
            b10 = p.b(e0.f54843a);
        } catch (Throwable th2) {
            p.a aVar2 = p.f54856b;
            b10 = p.b(q.a(th2));
        }
        Throwable e10 = p.e(b10);
        if (e10 != null) {
            o.a aVar3 = o.Companion;
            aVar3.e("OMSDK", "error: " + e10.getLocalizedMessage());
        }
    }

    private final String loadJsFromRaw(int i10) {
        Object b10;
        BufferedReader bufferedReader;
        String str = null;
        try {
            p.a aVar = p.f54856b;
            InputStream openRawResource = this.context.getResources().openRawResource(i10);
            r.f(openRawResource, "context.resources.openRawResource(resId)");
            InputStreamReader inputStreamReader = new InputStreamReader(openRawResource, kotlin.text.e.f48076b);
            if (inputStreamReader instanceof BufferedReader) {
                bufferedReader = (BufferedReader) inputStreamReader;
            } else {
                bufferedReader = new BufferedReader(inputStreamReader, UserMetadata.MAX_INTERNAL_KEY_SIZE);
            }
            String h10 = k.h(bufferedReader);
            hk.b.a(bufferedReader, null);
            b10 = p.b(h10);
        } catch (Throwable th2) {
            p.a aVar2 = p.f54856b;
            b10 = p.b(q.a(th2));
        }
        if (!p.g(b10)) {
            str = b10;
        }
        return str;
    }

    private final File writeToFile(String str, File file) {
        if (str != null) {
            FileWriter fileWriter = new FileWriter(file);
            try {
                fileWriter.write(str);
                fileWriter.flush();
                hk.b.a(fileWriter, null);
                return file;
            } finally {
            }
        } else {
            throw new IOException("omsdk js must not be null");
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getOMSDKJS$vungle_ads_release() {
        String str = this.cachedOMSDKJS.get();
        if (str == null) {
            String loadJsFromRaw = loadJsFromRaw(R$raw.omsdk_v1_5_3);
            this.cachedOMSDKJS.set(loadJsFromRaw);
            return loadJsFromRaw;
        }
        return str;
    }

    public final void init() {
        this.uiHandler.post(new b(this));
    }

    public final List<File> injectJsFiles$vungle_ads_release(File dir) {
        File file;
        List<File> n10;
        r.g(dir, "dir");
        File[] fileArr = new File[2];
        String oMSDKJS$vungle_ads_release = getOMSDKJS$vungle_ads_release();
        File file2 = null;
        if (oMSDKJS$vungle_ads_release != null) {
            file = writeToFile(oMSDKJS$vungle_ads_release, new File(dir, OM_SDK_JS));
        } else {
            file = null;
        }
        fileArr[0] = file;
        String oMSessionJS = getOMSessionJS();
        if (oMSessionJS != null) {
            file2 = writeToFile(oMSessionJS, new File(dir, OM_SESSION_JS));
        }
        fileArr[1] = file2;
        n10 = yj.r.n(fileArr);
        return n10;
    }
}
