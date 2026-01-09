package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.view.View;
import android.view.WindowInsets;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzw implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ zzx zza;
    public final /* synthetic */ Activity zzb;

    public /* synthetic */ zzw(zzx zzxVar, Activity activity) {
        this.zza = zzxVar;
        this.zzb = activity;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        return zzx.zzk(this.zza, this.zzb, view, windowInsets);
    }
}
