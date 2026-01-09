package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcaq implements Runnable {
    public final /* synthetic */ zzcau zza;
    public final /* synthetic */ boolean zzb;

    public /* synthetic */ zzcaq(zzcau zzcauVar, boolean z10) {
        this.zza = zzcauVar;
        this.zzb = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzK("windowFocusChanged", "hasWindowFocus", String.valueOf(this.zzb));
    }
}
