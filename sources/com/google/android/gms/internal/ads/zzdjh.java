package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.WindowManager;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdjh implements zzbjj {
    public final /* synthetic */ zzdjm zza;
    public final /* synthetic */ WindowManager zzb;
    public final /* synthetic */ View zzc;

    public /* synthetic */ zzdjh(zzdjm zzdjmVar, WindowManager windowManager, View view) {
        this.zza = zzdjmVar;
        this.zzb = windowManager;
        this.zzc = view;
    }

    @Override // com.google.android.gms.internal.ads.zzbjj
    public final void zza(Object obj, Map map) {
        zzdjm.zzb(this.zza, this.zzb, this.zzc, (zzcel) obj, map);
    }
}
