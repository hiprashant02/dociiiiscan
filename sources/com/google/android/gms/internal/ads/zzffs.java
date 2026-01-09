package com.google.android.gms.internal.ads;

import java.util.Set;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzffs extends zzdat implements zzffm {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzffs(Set set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzffm
    public final void zza(zzfez zzfezVar) {
        zzq(new zzffq(zzfezVar));
    }

    @Override // com.google.android.gms.internal.ads.zzffm
    public final void zzb(zzfez zzfezVar, Throwable th2) {
        zzq(new zzffo(zzfezVar, th2));
    }

    @Override // com.google.android.gms.internal.ads.zzffm
    public final void zzc(zzfez zzfezVar) {
        zzq(new zzffr(zzfezVar));
    }

    @Override // com.google.android.gms.internal.ads.zzffm
    public final void zzd(zzfez zzfezVar) {
        zzq(new zzffp(zzfezVar));
    }
}
