package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzaqu extends zzhej {
    static {
        zzheq.zzb(zzaqu.class);
    }

    public zzaqu(zzhek zzhekVar, zzaqt zzaqtVar) {
        zze(zzhekVar, zzhekVar.zzc(), zzaqtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhej
    public final String toString() {
        String obj = this.zzc.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(obj).length() + 7);
        sb2.append("model(");
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhej, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
