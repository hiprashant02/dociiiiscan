package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzgp extends zzfwm {
    private final Map zza;

    public zzgp(Map map) {
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzfwm, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj != null && super.containsKey(obj)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfwm, java.util.Map
    public final boolean containsValue(Object obj) {
        return super.zzd(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzfwm, java.util.Map
    public final Set entrySet() {
        return zzfyy.zzc(this.zza.entrySet(), new zzgn());
    }

    @Override // com.google.android.gms.internal.ads.zzfwm, java.util.Map
    public final boolean equals(Object obj) {
        if (obj != null && super.zze(obj)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfwm, java.util.Map
    public final /* synthetic */ Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.zza.get(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzfwm, java.util.Map
    public final int hashCode() {
        return super.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzfwm, java.util.Map
    public final boolean isEmpty() {
        if (this.zza.isEmpty()) {
            return true;
        }
        if (super.size() == 1 && super.containsKey(null)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfwm, java.util.Map
    public final Set keySet() {
        return zzfyy.zzc(this.zza.keySet(), new zzgo());
    }

    @Override // com.google.android.gms.internal.ads.zzfwm, java.util.Map
    public final int size() {
        return super.size() - (super.containsKey(null) ? 1 : 0);
    }

    @Override // com.google.android.gms.internal.ads.zzfwm, com.google.android.gms.internal.ads.zzfwn
    protected final /* synthetic */ Object zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfwm
    protected final Map zzb() {
        return this.zza;
    }
}
