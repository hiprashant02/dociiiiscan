package com.google.android.gms.internal.ads;

import java.security.Provider;
import java.security.Signature;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgvh implements zzgvi {
    @Override // com.google.android.gms.internal.ads.zzgvi
    public final /* bridge */ /* synthetic */ Object zza(String str, Provider provider) {
        if (provider == null) {
            return Signature.getInstance(str);
        }
        return Signature.getInstance(str, provider);
    }
}
