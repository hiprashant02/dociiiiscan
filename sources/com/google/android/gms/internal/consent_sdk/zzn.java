package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import wb.a;
import wb.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final class zzn {
    private final Application zza;
    private final zzaq zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzn(Application application, zzaq zzaqVar) {
        this.zza = application;
        this.zzb = zzaqVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzcj zzc(Activity activity, c cVar) {
        a a10 = cVar.a();
        if (a10 == null) {
            a10 = new a.C0738a(this.zza).a();
        }
        return zzp.zza(new zzp(this, activity, a10, cVar, null));
    }
}
