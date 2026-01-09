package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.HashMap;
import java.util.Map;
import lc.c;
import lc.e;
import mc.b;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
public final class zzde implements b {
    public static final /* synthetic */ int zza = 0;
    private static final c zzb = zzdd.zza;
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private final c zze = zzb;

    @Override // mc.b
    public final /* bridge */ /* synthetic */ b registerEncoder(Class cls, c cVar) {
        this.zzc.put(cls, cVar);
        this.zzd.remove(cls);
        return this;
    }

    public final zzdf zza() {
        return new zzdf(new HashMap(this.zzc), new HashMap(this.zzd), this.zze);
    }

    public final /* bridge */ /* synthetic */ b registerEncoder(Class cls, e eVar) {
        this.zzd.put(cls, eVar);
        this.zzc.remove(cls);
        return this;
    }
}
