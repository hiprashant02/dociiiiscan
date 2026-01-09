package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzepz implements zzesv {
    private final Context zza;
    private final zzgcd zzb;

    public zzepz(zzgcd zzgcdVar, Context context) {
        this.zzb = zzgcdVar;
        this.zza = context;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MarkMethodsForInline
        java.lang.IndexOutOfBoundsException: Index: 0
        	at java.base/java.util.Collections$EmptyList.get(Collections.java:4587)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:104)
        	at jadx.core.dex.visitors.MarkMethodsForInline.isSyntheticAccessPattern(MarkMethodsForInline.java:117)
        	at jadx.core.dex.visitors.MarkMethodsForInline.inlineMth(MarkMethodsForInline.java:86)
        	at jadx.core.dex.visitors.MarkMethodsForInline.process(MarkMethodsForInline.java:53)
        	at jadx.core.dex.visitors.MarkMethodsForInline.visit(MarkMethodsForInline.java:37)
        */
    public static /* synthetic */ com.google.android.gms.internal.ads.zzeqa zzc(com.google.android.gms.internal.ads.zzepz r1) {
        /*
            com.google.android.gms.internal.ads.zzeqa r0 = new com.google.android.gms.internal.ads.zzeqa
            com.google.android.gms.ads.internal.zzv.zzq()
            android.content.Context r1 = r1.zza
            java.lang.Integer r1 = com.google.android.gms.ads.internal.util.zzs.zzt(r1)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzepz.zzc(com.google.android.gms.internal.ads.zzepz):com.google.android.gms.internal.ads.zzeqa");
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 57;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return this.zzb.zzb(new zzepy(this));
    }
}
