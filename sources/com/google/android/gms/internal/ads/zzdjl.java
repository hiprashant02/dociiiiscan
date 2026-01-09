package com.google.android.gms.internal.ads;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdjl implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ View zza;
    public final /* synthetic */ zzcel zzb;
    public final /* synthetic */ String zzc;
    public final /* synthetic */ WindowManager.LayoutParams zzd;
    public final /* synthetic */ int zze;
    public final /* synthetic */ WindowManager zzf;

    public /* synthetic */ zzdjl(View view, zzcel zzcelVar, String str, WindowManager.LayoutParams layoutParams, int i10, WindowManager windowManager) {
        this.zza = view;
        this.zzb = zzcelVar;
        this.zzc = str;
        this.zzd = layoutParams;
        this.zze = i10;
        this.zzf = windowManager;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        Rect rect = new Rect();
        if (this.zza.getGlobalVisibleRect(rect)) {
            zzcel zzcelVar = this.zzb;
            if (zzcelVar.zzF().getWindowToken() != null) {
                int i10 = this.zze;
                WindowManager.LayoutParams layoutParams = this.zzd;
                String str = this.zzc;
                if (!"1".equals(str) && !"2".equals(str)) {
                    layoutParams.y = rect.top - i10;
                } else {
                    layoutParams.y = rect.bottom - i10;
                }
                this.zzf.updateViewLayout(zzcelVar.zzF(), layoutParams);
            }
        }
    }
}
