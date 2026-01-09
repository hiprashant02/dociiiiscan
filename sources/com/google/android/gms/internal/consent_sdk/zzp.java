package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import wb.a;
import wb.c;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final class zzp {
    private final zzn zza;
    private final Activity zzb;
    private final a zzc;
    private final c zzd;

    public /* synthetic */ zzp(zzn zznVar, Activity activity, a aVar, c cVar, zzo zzoVar) {
        this.zza = zznVar;
        this.zzb = activity;
        this.zzc = aVar;
        this.zzd = cVar;
    }

    public static /* bridge */ /* synthetic */ zzcj zza(zzp zzpVar) {
        Bundle bundle;
        Application application;
        Application application2;
        List list;
        zzaq zzaqVar;
        Application application3;
        Application application4;
        Application application5;
        Window window;
        View decorView;
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        List<Rect> boundingRects;
        List list2;
        Application application6;
        PackageInfo packageInfo;
        Application application7;
        Application application8;
        long j10;
        Application application9;
        zzcj zzcjVar = new zzcj();
        String c10 = zzpVar.zzd.c();
        String str = null;
        if (TextUtils.isEmpty(c10)) {
            try {
                zzn zznVar = zzpVar.zza;
                application = zznVar.zza;
                PackageManager packageManager = application.getPackageManager();
                application2 = zznVar.zza;
                bundle = packageManager.getApplicationInfo(application2.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                bundle = null;
            }
            if (bundle != null) {
                c10 = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
            }
            if (TextUtils.isEmpty(c10)) {
                throw new zzg(3, "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
            }
        }
        zzcjVar.zza = c10;
        a aVar = zzpVar.zzc;
        if (!aVar.b()) {
            list = Collections.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            int a10 = aVar.a();
            if (a10 != 1) {
                if (a10 != 2) {
                    if (a10 != 3) {
                        if (a10 == 4) {
                            arrayList.add(zzce.GEO_OVERRIDE_OTHER);
                        }
                    } else {
                        arrayList.add(zzce.GEO_OVERRIDE_REGULATED_US_STATE);
                    }
                } else {
                    arrayList.add(zzce.GEO_OVERRIDE_NON_EEA);
                }
            } else {
                arrayList.add(zzce.GEO_OVERRIDE_EEA);
            }
            arrayList.add(zzce.PREVIEWING_DEBUG_MESSAGES);
            list = arrayList;
        }
        zzcjVar.zzi = list;
        zzn zznVar2 = zzpVar.zza;
        zzaqVar = zznVar2.zzb;
        zzcjVar.zze = zzaqVar.zzc();
        zzcjVar.zzd = Boolean.valueOf(zzpVar.zzd.b());
        zzcjVar.zzc = Locale.getDefault().toLanguageTag();
        zzcf zzcfVar = new zzcf();
        int i10 = Build.VERSION.SDK_INT;
        zzcfVar.zzb = Integer.valueOf(i10);
        zzcfVar.zza = Build.MODEL;
        zzcfVar.zzc = 2;
        zzcjVar.zzb = zzcfVar;
        application3 = zznVar2.zza;
        Configuration configuration = application3.getResources().getConfiguration();
        application4 = zznVar2.zza;
        application4.getResources().getConfiguration();
        zzch zzchVar = new zzch();
        zzchVar.zza = Integer.valueOf(configuration.screenWidthDp);
        zzchVar.zzb = Integer.valueOf(configuration.screenHeightDp);
        application5 = zznVar2.zza;
        zzchVar.zzc = Double.valueOf(application5.getResources().getDisplayMetrics().density);
        if (i10 < 28) {
            list2 = Collections.emptyList();
        } else {
            Activity activity = zzpVar.zzb;
            if (activity == null) {
                window = null;
            } else {
                window = activity.getWindow();
            }
            if (window == null) {
                decorView = null;
            } else {
                decorView = window.getDecorView();
            }
            if (decorView == null) {
                rootWindowInsets = null;
            } else {
                rootWindowInsets = decorView.getRootWindowInsets();
            }
            if (rootWindowInsets != null) {
                displayCutout = rootWindowInsets.getDisplayCutout();
            } else {
                displayCutout = null;
            }
            if (displayCutout != null) {
                displayCutout.getSafeInsetBottom();
                ArrayList arrayList2 = new ArrayList();
                boundingRects = displayCutout.getBoundingRects();
                for (Rect rect : boundingRects) {
                    if (rect != null) {
                        zzcg zzcgVar = new zzcg();
                        zzcgVar.zzb = Integer.valueOf(rect.left);
                        zzcgVar.zzc = Integer.valueOf(rect.right);
                        zzcgVar.zza = Integer.valueOf(rect.top);
                        zzcgVar.zzd = Integer.valueOf(rect.bottom);
                        arrayList2.add(zzcgVar);
                    }
                }
                list2 = arrayList2;
            } else {
                list2 = Collections.emptyList();
            }
        }
        zzchVar.zzd = list2;
        zzcjVar.zzf = zzchVar;
        application6 = zznVar2.zza;
        try {
            application9 = zznVar2.zza;
            packageInfo = application9.getPackageManager().getPackageInfo(application6.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused2) {
            packageInfo = null;
        }
        zzcd zzcdVar = new zzcd();
        zzcdVar.zza = application6.getPackageName();
        zzn zznVar3 = zzpVar.zza;
        application7 = zznVar3.zza;
        PackageManager packageManager2 = application7.getPackageManager();
        application8 = zznVar3.zza;
        CharSequence applicationLabel = packageManager2.getApplicationLabel(application8.getApplicationInfo());
        if (applicationLabel != null) {
            str = applicationLabel.toString();
        }
        zzcdVar.zzb = str;
        if (packageInfo != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                j10 = packageInfo.getLongVersionCode();
            } else {
                j10 = packageInfo.versionCode;
            }
            zzcdVar.zzc = Long.toString(j10);
        }
        zzcjVar.zzg = zzcdVar;
        zzci zzciVar = new zzci();
        zzciVar.zza = "3.2.0";
        zzcjVar.zzh = zzciVar;
        return zzcjVar;
    }
}
