package com.google.android.gms.ads.internal.util;

import android.content.DialogInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzaq implements DialogInterface.OnCancelListener {
    public final /* synthetic */ zzau zza;

    public /* synthetic */ zzaq(zzau zzauVar) {
        this.zza = zzauVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.zza.zzr();
    }
}
