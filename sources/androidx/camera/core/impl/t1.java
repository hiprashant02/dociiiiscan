package androidx.camera.core.impl;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import androidx.camera.core.impl.r1;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
/* compiled from: QuirkSettingsLoader.java */
/* loaded from: classes.dex */
public class t1 implements m.a<Context, r1> {

    /* compiled from: QuirkSettingsLoader.java */
    /* loaded from: classes.dex */
    public static class a extends Service {
        private a() {
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            throw new UnsupportedOperationException();
        }
    }

    private static r1 b(Context context, Bundle bundle) {
        boolean z10 = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] c10 = c(context, bundle, "androidx.camera.core.quirks.FORCE_ENABLED");
        String[] c11 = c(context, bundle, "androidx.camera.core.quirks.FORCE_DISABLED");
        androidx.camera.core.n1.a("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        androidx.camera.core.n1.a("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z10);
        androidx.camera.core.n1.a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(c10));
        androidx.camera.core.n1.a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(c11));
        return new r1.b().d(z10).c(e(c10)).b(e(c11)).a();
    }

    private static String[] c(Context context, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i10 = bundle.getInt(str, -1);
        if (i10 == -1) {
            androidx.camera.core.n1.l("QuirkSettingsLoader", "Resource ID not found for key: " + str);
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i10);
        } catch (Resources.NotFoundException e10) {
            androidx.camera.core.n1.m("QuirkSettingsLoader", "Quirk class names resource not found: " + i10, e10);
            return new String[0];
        }
    }

    private static Class<? extends q1> d(String str) {
        try {
            Class cls = Class.forName(str);
            if (q1.class.isAssignableFrom(cls)) {
                return cls;
            }
            androidx.camera.core.n1.l("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
            return null;
        } catch (ClassNotFoundException e10) {
            androidx.camera.core.n1.m("QuirkSettingsLoader", "Class not found: " + str, e10);
            return null;
        }
    }

    private static Set<Class<? extends q1>> e(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            Class<? extends q1> d10 = d(str);
            if (d10 != null) {
                hashSet.add(d10);
            }
        }
        return hashSet;
    }

    @Override // m.a
    /* renamed from: a */
    public r1 apply(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, a.class), 640).metaData;
            if (bundle == null) {
                androidx.camera.core.n1.l("QuirkSettingsLoader", "No metadata in MetadataHolderService.");
                return null;
            }
            return b(context, bundle);
        } catch (PackageManager.NameNotFoundException unused) {
            androidx.camera.core.n1.a("QuirkSettingsLoader", "QuirkSettings$MetadataHolderService is not found.");
            return null;
        }
    }
}
