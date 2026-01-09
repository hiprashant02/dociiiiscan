package com.google.android.gms.internal.ads;

import android.net.Network;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfqa extends zzfpo {
    private zzfuo<Integer> zza;
    private zzfuo<Integer> zzb;
    private zzfpz zzc;
    private HttpURLConnection zzd;

    public zzfqa(zzfuo<Integer> zzfuoVar, zzfuo<Integer> zzfuoVar2, zzfpz zzfpzVar) {
        this.zza = zzfuoVar;
        this.zzb = zzfuoVar2;
        this.zzc = zzfpzVar;
    }

    public static /* synthetic */ Integer zzf() {
        return -1;
    }

    public static /* synthetic */ Integer zzg() {
        return -1;
    }

    public static /* synthetic */ URLConnection zzp(URL url) {
        int i10 = zzfpj.zzb;
        return url.openConnection();
    }

    public static void zzs(HttpURLConnection httpURLConnection) {
        zzfpp.zza();
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        zzs(this.zzd);
    }

    public HttpURLConnection zzm() {
        zzfpp.zzb(((Integer) this.zza.zza()).intValue(), ((Integer) this.zzb.zza()).intValue());
        zzfpz zzfpzVar = this.zzc;
        zzfpzVar.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) zzfpzVar.zza();
        this.zzd = httpURLConnection;
        return httpURLConnection;
    }

    public HttpURLConnection zzn(zzfpz zzfpzVar, int i10, int i11) {
        this.zza = new zzfps(i10);
        this.zzb = new zzfpt(i11);
        this.zzc = zzfpzVar;
        return zzm();
    }

    public HttpURLConnection zzo(Network network, URL url, int i10, int i11) {
        this.zza = new zzfpu(i10);
        this.zzb = new zzfpv(i11);
        this.zzc = new zzfpw(network, url);
        return zzm();
    }

    public URLConnection zzr(URL url, int i10) {
        this.zza = new zzfpx(i10);
        this.zzc = new zzfpy(url);
        return zzm();
    }

    public zzfqa() {
        this(new zzfpq(), new zzfpr(), null);
    }
}
