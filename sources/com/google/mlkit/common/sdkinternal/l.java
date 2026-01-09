package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstall;
import com.google.android.gms.common.moduleinstall.ModuleInstallRequest;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_common.zzar;
import com.google.android.gms.internal.mlkit_common.zzat;
import com.google.android.gms.internal.mlkit_common.zzau;
import com.google.android.gms.tasks.Tasks;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
/* compiled from: com.google.mlkit:common@@18.8.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class l {
    @KeepForSdk

    /* renamed from: a  reason: collision with root package name */
    public static final Feature[] f20189a = new Feature[0];
    @KeepForSdk

    /* renamed from: b  reason: collision with root package name */
    public static final Feature f20190b;
    @KeepForSdk

    /* renamed from: c  reason: collision with root package name */
    public static final Feature f20191c;
    @KeepForSdk

    /* renamed from: d  reason: collision with root package name */
    public static final Feature f20192d;
    @KeepForSdk

    /* renamed from: e  reason: collision with root package name */
    public static final Feature f20193e;
    @KeepForSdk

    /* renamed from: f  reason: collision with root package name */
    public static final Feature f20194f;
    @KeepForSdk

    /* renamed from: g  reason: collision with root package name */
    public static final Feature f20195g;
    @KeepForSdk

    /* renamed from: h  reason: collision with root package name */
    public static final Feature f20196h;
    @KeepForSdk

    /* renamed from: i  reason: collision with root package name */
    public static final Feature f20197i;
    @KeepForSdk

    /* renamed from: j  reason: collision with root package name */
    public static final Feature f20198j;
    @KeepForSdk

    /* renamed from: k  reason: collision with root package name */
    public static final Feature f20199k;
    @KeepForSdk

    /* renamed from: l  reason: collision with root package name */
    public static final Feature f20200l;
    @KeepForSdk

    /* renamed from: m  reason: collision with root package name */
    public static final Feature f20201m;
    @KeepForSdk

    /* renamed from: n  reason: collision with root package name */
    public static final Feature f20202n;
    @KeepForSdk

    /* renamed from: o  reason: collision with root package name */
    public static final Feature f20203o;
    @KeepForSdk

    /* renamed from: p  reason: collision with root package name */
    public static final Feature f20204p;
    @KeepForSdk

    /* renamed from: q  reason: collision with root package name */
    public static final Feature f20205q;
    @KeepForSdk

    /* renamed from: r  reason: collision with root package name */
    public static final Feature f20206r;
    @KeepForSdk

    /* renamed from: s  reason: collision with root package name */
    public static final Feature f20207s;
    @KeepForSdk

    /* renamed from: t  reason: collision with root package name */
    public static final Feature f20208t;
    @KeepForSdk

    /* renamed from: u  reason: collision with root package name */
    public static final Feature f20209u;
    @KeepForSdk

    /* renamed from: v  reason: collision with root package name */
    public static final Feature f20210v;

    /* renamed from: w  reason: collision with root package name */
    private static final zzau f20211w;

    /* renamed from: x  reason: collision with root package name */
    private static final zzau f20212x;

    static {
        Feature feature = new Feature("vision.barcode", 1L);
        f20190b = feature;
        Feature feature2 = new Feature("vision.custom.ica", 1L);
        f20191c = feature2;
        Feature feature3 = new Feature("vision.face", 1L);
        f20192d = feature3;
        Feature feature4 = new Feature("vision.ica", 1L);
        f20193e = feature4;
        Feature feature5 = new Feature("vision.ocr", 1L);
        f20194f = feature5;
        f20195g = new Feature("mlkit.ocr.chinese", 1L);
        f20196h = new Feature("mlkit.ocr.common", 1L);
        f20197i = new Feature("mlkit.ocr.devanagari", 1L);
        f20198j = new Feature("mlkit.ocr.japanese", 1L);
        f20199k = new Feature("mlkit.ocr.korean", 1L);
        Feature feature6 = new Feature("mlkit.langid", 1L);
        f20200l = feature6;
        Feature feature7 = new Feature("mlkit.nlclassifier", 1L);
        f20201m = feature7;
        Feature feature8 = new Feature("tflite_dynamite", 1L);
        f20202n = feature8;
        Feature feature9 = new Feature("mlkit.barcode.ui", 1L);
        f20203o = feature9;
        Feature feature10 = new Feature("mlkit.smartreply", 1L);
        f20204p = feature10;
        f20205q = new Feature("mlkit.image.caption", 1L);
        f20206r = new Feature("mlkit.docscan.detect", 1L);
        f20207s = new Feature("mlkit.docscan.crop", 1L);
        f20208t = new Feature("mlkit.docscan.enhance", 1L);
        f20209u = new Feature("mlkit.quality.aesthetic", 1L);
        f20210v = new Feature("mlkit.quality.technical", 1L);
        zzat zzatVar = new zzat();
        zzatVar.zza("barcode", feature);
        zzatVar.zza("custom_ica", feature2);
        zzatVar.zza("face", feature3);
        zzatVar.zza("ica", feature4);
        zzatVar.zza("ocr", feature5);
        zzatVar.zza("langid", feature6);
        zzatVar.zza("nlclassifier", feature7);
        zzatVar.zza("tflite_dynamite", feature8);
        zzatVar.zza("barcode_ui", feature9);
        zzatVar.zza("smart_reply", feature10);
        f20211w = zzatVar.zzb();
        zzat zzatVar2 = new zzat();
        zzatVar2.zza("com.google.android.gms.vision.barcode", feature);
        zzatVar2.zza("com.google.android.gms.vision.custom.ica", feature2);
        zzatVar2.zza("com.google.android.gms.vision.face", feature3);
        zzatVar2.zza("com.google.android.gms.vision.ica", feature4);
        zzatVar2.zza("com.google.android.gms.vision.ocr", feature5);
        zzatVar2.zza("com.google.android.gms.mlkit.langid", feature6);
        zzatVar2.zza("com.google.android.gms.mlkit.nlclassifier", feature7);
        zzatVar2.zza("com.google.android.gms.tflite_dynamite", feature8);
        zzatVar2.zza("com.google.android.gms.mlkit_smartreply", feature10);
        f20212x = zzatVar2.zzb();
    }

    @KeepForSdk
    @Deprecated
    public static boolean a(Context context, List<String> list) {
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(context) >= 221500000) {
            return b(context, f(f20212x, list));
        }
        try {
            for (String str : list) {
                DynamiteModule.load(context, DynamiteModule.PREFER_REMOTE, str);
            }
            return true;
        } catch (DynamiteModule.LoadingException unused) {
            return false;
        }
    }

    @KeepForSdk
    public static boolean b(Context context, Feature[] featureArr) {
        try {
            return ((ModuleAvailabilityResponse) Tasks.await(ModuleInstall.getClient(context).areModulesAvailable(new z(featureArr)).addOnFailureListener(a0.f20166a))).areModulesAvailable();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e10);
            return false;
        }
    }

    @KeepForSdk
    @Deprecated
    public static void c(Context context, String str) {
        d(context, zzar.zzh(str));
    }

    @KeepForSdk
    @Deprecated
    public static void d(Context context, List<String> list) {
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(context) >= 221500000) {
            e(context, f(f20211w, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(SchemaConstants.SEPARATOR_COMMA, list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    @KeepForSdk
    public static void e(Context context, Feature[] featureArr) {
        ModuleInstall.getClient(context).installModules(ModuleInstallRequest.newBuilder().addApi(new b0(featureArr)).build()).addOnFailureListener(c0.f20170a);
    }

    private static Feature[] f(Map map, List list) {
        Feature[] featureArr = new Feature[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            featureArr[i10] = (Feature) Preconditions.checkNotNull((Feature) map.get(list.get(i10)));
        }
        return featureArr;
    }
}
