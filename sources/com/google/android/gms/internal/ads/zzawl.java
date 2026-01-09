package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzawl extends zzaxo {
    private final Activity zzh;
    private final View zzi;

    public zzawl(zzawb zzawbVar, String str, String str2, zzarz zzarzVar, int i10, int i11, View view, Activity activity) {
        super(zzawbVar, "pU4fz37mUnFskzkjpWeE6FeP4zxun0Vi/cHUa+ShQyzwB7kVjKkTqY+tD4Acjs+V", "Xr6iV2TsXBCx3do6H/9RIpbcZekNyEQeKhEDMIoivd0=", zzarzVar, i10, 62);
        this.zzi = view;
        this.zzh = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzaxo
    protected final void zza() {
        View view = this.zzi;
        if (view == null) {
            return;
        }
        boolean booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcP)).booleanValue();
        Object[] objArr = (Object[]) this.zze.invoke(null, view, this.zzh, Boolean.valueOf(booleanValue));
        zzarz zzarzVar = this.zzd;
        synchronized (zzarzVar) {
            zzarzVar.zzc(((Long) objArr[0]).longValue());
            zzarzVar.zze(((Long) objArr[1]).longValue());
            if (booleanValue) {
                zzarzVar.zzd((String) objArr[2]);
            }
        }
    }
}
