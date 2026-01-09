package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.ironsource.b9;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdqk implements zzcya, zzcwq, zzcvf, zzddo {
    private final zzdqy zza;
    private final zzdrj zzb;
    private final int zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdqk(zzdqy zzdqyVar, zzdrj zzdrjVar, int i10) {
        this.zza = zzdqyVar;
        this.zzb = zzdrjVar;
        this.zzc = i10;
    }

    private final void zzc(Bundle bundle) {
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                long j10 = bundle.getLong(str);
                if (j10 >= 0) {
                    this.zza.zzd(str, String.valueOf(j10));
                }
            }
        }
    }

    private final void zzd(Bundle bundle, zzfww zzfwwVar) {
        String str;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcq)).booleanValue() && bundle != null) {
            bundle.putLong(zzdqm.PUBLIC_API_CALLBACK.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
            zzdqy zzdqyVar = this.zza;
            zzdqyVar.zzc();
            String str2 = "0";
            if (bundle.containsKey("ls")) {
                if (true != bundle.getBoolean("ls")) {
                    str = "0";
                } else {
                    str = "1";
                }
                zzdqyVar.zzd("ls", str);
            }
            int size = zzfwwVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                zzdqn zzdqnVar = (zzdqn) zzfwwVar.get(i10);
                long j10 = bundle.getLong(zzdqnVar.zza().zza(), -1L);
                long j11 = bundle.getLong(zzdqnVar.zzb().zza(), -1L);
                if (j10 > 0 && j11 > 0) {
                    zzdqyVar.zzd(zzdqnVar.zzc(), String.valueOf(j11 - j10));
                }
            }
            zzc(bundle.getBundle("client_sig_latency_key"));
            zzc(bundle.getBundle("gms_sig_latency_key"));
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzhz)).booleanValue()) {
                if (bundle.containsKey("sod_h")) {
                    if (true == bundle.getBoolean("sod_h")) {
                        str2 = "1";
                    }
                    zzdqyVar.zzd("sod_h", str2);
                }
                if (bundle.containsKey("cmr")) {
                    zzdqyVar.zzd("cmr", String.valueOf(bundle.getInt("cmr")));
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcya
    public final void zzdl(zzbuy zzbuyVar) {
        this.zza.zzf(zzbuyVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcya
    public final void zzdm(zzfbg zzfbgVar) {
        this.zza.zze(zzfbgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcvf
    public final void zzdz(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzdqy zzdqyVar = this.zza;
        zzdqyVar.zzb().put("action", "ftl");
        zzdqyVar.zzd("ftl", String.valueOf(zzeVar.zza));
        zzdqyVar.zzd("ed", zzeVar.zzc);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzhh)).booleanValue()) {
            zzdqyVar.zzd("emsg", zzeVar.zzb);
        }
        this.zzb.zzg(zzdqyVar.zzb());
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd  */
    @Override // com.google.android.gms.internal.ads.zzddo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zze(com.google.android.gms.ads.nonagon.signalgeneration.zzbk r6) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdqk.zze(com.google.android.gms.ads.nonagon.signalgeneration.zzbk):void");
    }

    @Override // com.google.android.gms.internal.ads.zzddo
    public final void zzf(String str) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzgT)).booleanValue()) {
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzhz)).booleanValue()) {
            this.zza.zzb().put("sgw", String.valueOf(this.zzc));
        }
        zzdqy zzdqyVar = this.zza;
        zzdqyVar.zzb().put("action", "sgf");
        zzdqyVar.zzd("sgf_reason", str);
        this.zzb.zzg(zzdqyVar.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final void zzt() {
        String str;
        zzdqy zzdqyVar = this.zza;
        zzdqyVar.zzb().put("action", b9.h.f23642r);
        zzd(zzdqyVar.zza(), zzdqn.zzb);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzmH)).booleanValue()) {
            boolean a10 = b2.l.a("MUTE_AUDIO");
            Map zzb = zzdqyVar.zzb();
            if (true != a10) {
                str = "0";
            } else {
                str = "1";
            }
            zzb.put("mafe", str);
        }
        this.zzb.zzg(zzdqyVar.zzb());
    }
}
