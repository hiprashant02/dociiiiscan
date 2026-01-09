package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public class zzheg extends zzhej implements zzaqw {
    protected final String zza = "moov";

    public zzheg(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void zzb(zzhek zzhekVar, ByteBuffer byteBuffer, long j10, zzaqt zzaqtVar) {
        zzhekVar.zzb();
        byteBuffer.remaining();
        byteBuffer.remaining();
        this.zzc = zzhekVar;
        this.zze = zzhekVar.zzb();
        zzhekVar.zze(zzhekVar.zzb() + j10);
        this.zzf = zzhekVar.zzb();
        this.zzb = zzaqtVar;
    }
}
