package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import java.io.IOException;
/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzg implements zzk {
    public final /* synthetic */ Account zza;

    public /* synthetic */ zzg(Account account) {
        this.zza = account;
    }

    @Override // com.google.android.gms.auth.zzk
    public final Object zza(IBinder iBinder) {
        Bundle zzf = com.google.android.gms.internal.auth.zze.zzb(iBinder).zzf(this.zza);
        if (zzf != null) {
            return zzf;
        }
        throw new IOException("Service call returned null.");
    }
}
