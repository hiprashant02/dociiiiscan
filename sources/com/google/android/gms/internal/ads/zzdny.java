package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdny implements View.OnTouchListener {
    public final /* synthetic */ zzdod zza;

    public /* synthetic */ zzdny(zzdod zzdodVar) {
        this.zza = zzdodVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        zzdod.zzh(this.zza, view, motionEvent);
        return false;
    }
}
