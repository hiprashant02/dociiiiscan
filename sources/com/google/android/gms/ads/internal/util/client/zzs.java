package com.google.android.gms.ads.internal.util.client;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final class zzs {
    public static Context zza(Context context) {
        return zzc(context).getModuleContext();
    }

    public static Object zzb(Context context, String str, zzq zzqVar) {
        try {
            return zzqVar.zza(zzc(context).instantiate(str));
        } catch (Exception e10) {
            throw new zzr(e10);
        }
    }

    private static DynamiteModule zzc(Context context) {
        try {
            return DynamiteModule.load(context, DynamiteModule.PREFER_REMOTE, ModuleDescriptor.MODULE_ID);
        } catch (Exception e10) {
            throw new zzr(e10);
        }
    }
}
