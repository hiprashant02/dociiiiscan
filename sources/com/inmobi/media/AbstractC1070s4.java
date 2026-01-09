package com.inmobi.media;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
/* renamed from: com.inmobi.media.s4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1070s4 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f22913a = 0;

    public static final ArrayList a(Context context) {
        File databasePath;
        kotlin.jvm.internal.r.g(context, "context");
        ArrayList arrayList = new ArrayList();
        String[] databaseList = context.databaseList();
        if (databaseList != null && databaseList.length != 0) {
            for (String str : databaseList) {
                kotlin.jvm.internal.r.d(str);
                if (new kotlin.text.h("com\\.im_([0-9]+\\.){3}db").b(str)) {
                    int i10 = C1097u3.f23006a;
                    if (!kotlin.jvm.internal.r.b(str, "com.im_10.8.3.db") && (databasePath = context.getDatabasePath(str)) != null && databasePath.exists() && !context.deleteDatabase(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(Context context) {
        List<String> m10;
        kotlin.jvm.internal.r.g(context, "context");
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        kotlin.jvm.internal.r.g("carb_store", "fileKey");
        kotlin.jvm.internal.r.g("aes_key_store", "fileKey");
        kotlin.jvm.internal.r.g("mraid_js_store", "fileKey");
        kotlin.jvm.internal.r.g("omid_js_store", "fileKey");
        kotlin.jvm.internal.r.g("user_info_store", "fileKey");
        kotlin.jvm.internal.r.g("coppa_store", "fileKey");
        kotlin.jvm.internal.r.g("gesture_info_store", "fileKey");
        kotlin.jvm.internal.r.g("display_info_store", "fileKey");
        kotlin.jvm.internal.r.g("unified_id_info_store", "fileKey");
        kotlin.jvm.internal.r.g("app_bundle_store", "fileKey");
        kotlin.jvm.internal.r.g("pub_signals_store", "fileKey");
        kotlin.jvm.internal.r.g("CrashSession-store", "fileKey");
        m10 = yj.r.m("com.im.keyValueStore.carb_store", "com.im.keyValueStore.aes_key_store", "com.im.keyValueStore.mraid_js_store", "com.im.keyValueStore.omid_js_store", "com.im.keyValueStore.user_info_store", "com.im.keyValueStore.coppa_store", "com.im.keyValueStore.gesture_info_store", "com.im.keyValueStore.display_info_store", "com.im.keyValueStore.unified_id_info_store", "com.im.keyValueStore.app_bundle_store", "com.im.keyValueStore.pub_signals_store", "com.im.keyValueStore.CrashSession-store");
        for (String str : m10) {
            context.deleteSharedPreferences(str);
        }
        return !a(context).isEmpty();
    }

    public static final void a(File path) {
        kotlin.jvm.internal.r.g(path, "path");
        try {
            if (path.exists()) {
                File[] listFiles = path.listFiles();
                if (listFiles != null) {
                    for (File file : listFiles) {
                        if (file.isDirectory()) {
                            kotlin.jvm.internal.r.d(file);
                            a(file);
                        } else if (file.delete()) {
                            kotlin.jvm.internal.r.f("s4", "TAG");
                            file.getName();
                        }
                    }
                }
                if (path.delete()) {
                    kotlin.jvm.internal.r.f("s4", "TAG");
                    path.getName();
                }
            }
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("s4", "TAG");
        }
    }
}
