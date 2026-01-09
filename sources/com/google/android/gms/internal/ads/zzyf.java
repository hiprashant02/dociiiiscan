package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzyf {
    private final Spatializer zza;
    private final boolean zzb;
    private final Handler zzc;
    private final Spatializer.OnSpatializerStateChangedListener zzd;

    public zzyf(Context context, zzyn zzynVar) {
        AudioManager zzc;
        Spatializer spatializer;
        int immersiveAudioLevel;
        if (context == null) {
            zzc = null;
        } else {
            zzc = zzcj.zzc(context);
        }
        if (zzc != null && !zzeu.zzN(context)) {
            spatializer = zzc.getSpatializer();
            this.zza = spatializer;
            immersiveAudioLevel = spatializer.getImmersiveAudioLevel();
            this.zzb = immersiveAudioLevel != 0;
            zzye zzyeVar = new zzye(this, zzynVar);
            this.zzd = zzyeVar;
            Looper myLooper = Looper.myLooper();
            zzdc.zzb(myLooper);
            Handler handler = new Handler(myLooper);
            this.zzc = handler;
            Objects.requireNonNull(handler);
            spatializer.addOnSpatializerStateChangedListener(new zzyd(handler), zzyeVar);
            return;
        }
        this.zza = null;
        this.zzb = false;
        this.zzc = null;
        this.zzd = null;
    }

    public final void zza() {
        Spatializer.OnSpatializerStateChangedListener onSpatializerStateChangedListener;
        Handler handler;
        Spatializer spatializer = this.zza;
        if (spatializer != null && (onSpatializerStateChangedListener = this.zzd) != null && (handler = this.zzc) != null) {
            spatializer.removeOnSpatializerStateChangedListener(onSpatializerStateChangedListener);
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final boolean zzb(zze zzeVar, zzz zzzVar) {
        int i10;
        boolean canBeSpatialized;
        String str = zzzVar.zzo;
        if (Objects.equals(str, "audio/eac3-joc")) {
            i10 = zzzVar.zzE;
            if (i10 == 16) {
                i10 = 12;
            }
        } else if (Objects.equals(str, "audio/iamf")) {
            i10 = zzzVar.zzE;
            if (i10 == -1) {
                i10 = 6;
            }
        } else if (Objects.equals(str, "audio/ac4")) {
            i10 = zzzVar.zzE;
            if (i10 == 18 || i10 == 21) {
                i10 = 24;
            }
        } else {
            i10 = zzzVar.zzE;
        }
        int zzi = zzeu.zzi(i10);
        if (zzi == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(zzi);
        int i11 = zzzVar.zzF;
        if (i11 != -1) {
            channelMask.setSampleRate(i11);
        }
        Spatializer spatializer = this.zza;
        spatializer.getClass();
        canBeSpatialized = p3.a(spatializer).canBeSpatialized(zzeVar.zza().zza, channelMask.build());
        return canBeSpatialized;
    }

    public final boolean zzc() {
        boolean isAvailable;
        Spatializer spatializer = this.zza;
        spatializer.getClass();
        isAvailable = p3.a(spatializer).isAvailable();
        return isAvailable;
    }

    public final boolean zzd() {
        boolean isEnabled;
        Spatializer spatializer = this.zza;
        spatializer.getClass();
        isEnabled = p3.a(spatializer).isEnabled();
        return isEnabled;
    }

    public final boolean zze() {
        return this.zzb;
    }
}
