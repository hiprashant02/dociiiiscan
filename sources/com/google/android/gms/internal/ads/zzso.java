package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.os.Trace;
import java.io.IOException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzso implements zzsu {
    private final Context zza;

    @Deprecated
    public zzso() {
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzsu
    public final zzsw zzd(zzst zzstVar) {
        Context context;
        int i10 = zzeu.zza;
        if (i10 >= 31 || ((context = this.zza) != null && i10 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int zzb = zzay.zzb(zzstVar.zzc.zzo);
            zzdx.zze("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(zzeu.zzD(zzb)));
            return new zzse(zzb).zzc(zzstVar);
        }
        MediaCodec mediaCodec = null;
        try {
            String str = zzstVar.zza.zza;
            Trace.beginSection("createCodec:".concat(str));
            MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
            Trace.endSection();
            try {
                Trace.beginSection("configureCodec");
                createByCodecName.configure(zzstVar.zzb, zzstVar.zzd, (MediaCrypto) null, 0);
                Trace.endSection();
                Trace.beginSection("startCodec");
                createByCodecName.start();
                Trace.endSection();
                return new zztv(createByCodecName, zzstVar.zzf, null);
            } catch (IOException | RuntimeException e10) {
                e = e10;
                mediaCodec = createByCodecName;
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            }
        } catch (IOException e11) {
            e = e11;
        } catch (RuntimeException e12) {
            e = e12;
        }
    }

    public zzso(Context context, zzfuo zzfuoVar, zzfuo zzfuoVar2) {
        this.zza = context;
    }
}
