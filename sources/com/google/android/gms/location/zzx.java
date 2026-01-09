package com.google.android.gms.location;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzx implements zzan {
    private final FusedLocationProviderClient zza;
    private final zzap zzb;
    private final LocationCallback zzc;
    private final zzan zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzx(FusedLocationProviderClient fusedLocationProviderClient, zzap zzapVar, LocationCallback locationCallback, zzan zzanVar) {
        this.zza = fusedLocationProviderClient;
        this.zzb = zzapVar;
        this.zzc = locationCallback;
        this.zzd = zzanVar;
    }

    @Override // com.google.android.gms.location.zzan
    public final void zza() {
        FusedLocationProviderClient fusedLocationProviderClient = this.zza;
        zzap zzapVar = this.zzb;
        LocationCallback locationCallback = this.zzc;
        zzan zzanVar = this.zzd;
        zzapVar.zzb(false);
        fusedLocationProviderClient.removeLocationUpdates(locationCallback);
        if (zzanVar != null) {
            zzanVar.zza();
        }
    }
}
