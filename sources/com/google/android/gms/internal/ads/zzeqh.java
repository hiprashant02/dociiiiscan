package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.ViewGroup;
import android.view.Window;
import java.util.Set;
import okhttp3.internal.http2.Http2Connection;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeqh implements zzesv {
    private final zzgcd zza;
    private final ViewGroup zzb;
    private final Context zzc;
    private final Set zzd;

    public zzeqh(zzgcd zzgcdVar, ViewGroup viewGroup, Context context, Set set) {
        this.zza = zzgcdVar;
        this.zzd = set;
        this.zzb = viewGroup;
        this.zzc = context;
    }

    public static /* synthetic */ zzeqi zzc(zzeqh zzeqhVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfT)).booleanValue() && zzeqhVar.zzb != null && zzeqhVar.zzd.contains("banner")) {
            return new zzeqi(Boolean.valueOf(zzeqhVar.zzb.isHardwareAccelerated()));
        }
        Boolean bool = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfU)).booleanValue() && zzeqhVar.zzd.contains("native")) {
            Context context = zzeqhVar.zzc;
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                Window window = activity.getWindow();
                if (window != null && (window.getAttributes().flags & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0) {
                    bool = Boolean.TRUE;
                } else {
                    try {
                        boolean z10 = false;
                        if ((activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).flags & 512) != 0) {
                            z10 = true;
                        }
                        bool = Boolean.valueOf(z10);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                return new zzeqi(bool);
            }
        }
        return new zzeqi(null);
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 22;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return this.zza.zzb(new zzeqg(this));
    }
}
