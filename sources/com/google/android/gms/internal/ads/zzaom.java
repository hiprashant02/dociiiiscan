package com.google.android.gms.internal.ads;

import java.security.cert.X509Certificate;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzaom extends zzaon {
    private final byte[] zza;

    public zzaom(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzaon, java.security.cert.Certificate
    public final byte[] getEncoded() {
        return this.zza;
    }
}
