package com.google.android.gms.ads.nonagon.util.logging.csi;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.internal.ads.zzbbz;
import com.google.android.gms.internal.ads.zzbci;
import com.google.android.gms.internal.ads.zzfun;
import com.ironsource.b9;
import com.ironsource.ge;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.vungle.ads.internal.e;
import java.util.List;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public class CsiParamDefaults {
    private final Context zza;
    private final String zzb;
    private final String zzc;

    public CsiParamDefaults(Context context, VersionInfoParcel versionInfoParcel) {
        this.zza = context;
        this.zzb = context.getPackageName();
        this.zzc = versionInfoParcel.afmaVersion;
    }

    public void set(Map<String, String> map) {
        String str;
        map.put("s", "gmob_sdk");
        map.put("v", e.AD_VISIBILITY_VISIBLE_LATER);
        map.put(ge.E, Build.VERSION.RELEASE);
        map.put("api_v", Build.VERSION.SDK);
        zzv.zzq();
        map.put(b9.h.G, zzs.zzs());
        map.put("app", this.zzb);
        zzv.zzq();
        Context context = this.zza;
        String str2 = "0";
        if (true != zzs.zzF(context)) {
            str = "0";
        } else {
            str = "1";
        }
        map.put("is_lite_sdk", str);
        zzbbz zzbbzVar = zzbci.zza;
        List zzb = zzbd.zza().zzb();
        if (((Boolean) zzbd.zzc().zzb(zzbci.zzgP)).booleanValue()) {
            zzb.addAll(zzv.zzp().zzi().zzg().zzd());
        }
        map.put("e", TextUtils.join(SchemaConstants.SEPARATOR_COMMA, zzb));
        map.put("sdkVersion", this.zzc);
        if (((Boolean) zzbd.zzc().zzb(zzbci.zzlu)).booleanValue()) {
            zzv.zzq();
            if (true == zzs.zzC(context)) {
                str2 = "1";
            }
            map.put("is_bstar", str2);
        }
        if (((Boolean) zzbd.zzc().zzb(zzbci.zzjy)).booleanValue()) {
            if (((Boolean) zzbd.zzc().zzb(zzbci.zzcz)).booleanValue()) {
                map.put(ge.K, zzfun.zzc(zzv.zzp().zzn()));
            }
        }
    }
}
