package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.WindowManager;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdji implements zzbjj {
    public final /* synthetic */ zzdjm zza;
    public final /* synthetic */ View zzb;
    public final /* synthetic */ WindowManager zzc;

    public /* synthetic */ zzdji(zzdjm zzdjmVar, View view, WindowManager windowManager) {
        this.zza = zzdjmVar;
        this.zzb = view;
        this.zzc = windowManager;
    }

    @Override // com.google.android.gms.internal.ads.zzbjj
    public final void zza(Object obj, Map map) {
        zzdjm.zzc(this.zza, this.zzb, this.zzc, (zzcel) obj, map);
    }
}
