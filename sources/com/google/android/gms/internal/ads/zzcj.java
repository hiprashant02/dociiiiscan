package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcj {
    private static AudioManager zza;

    public static int zza(AudioManager audioManager, zzch zzchVar) {
        int abandonAudioFocusRequest;
        if (zzeu.zza >= 26) {
            abandonAudioFocusRequest = audioManager.abandonAudioFocusRequest(zzchVar.zza());
            return abandonAudioFocusRequest;
        }
        return audioManager.abandonAudioFocus(zzchVar.zzb());
    }

    public static int zzb(AudioManager audioManager, zzch zzchVar) {
        int requestAudioFocus;
        if (zzeu.zza >= 26) {
            requestAudioFocus = audioManager.requestAudioFocus(zzchVar.zza());
            return requestAudioFocus;
        }
        AudioManager.OnAudioFocusChangeListener zzb = zzchVar.zzb();
        zzchVar.zzc();
        return audioManager.requestAudioFocus(zzb, 3, 1);
    }

    public static synchronized AudioManager zzc(Context context) {
        synchronized (zzcj.class) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                zza = null;
            }
            AudioManager audioManager = zza;
            if (audioManager != null) {
                return audioManager;
            }
            Looper myLooper = Looper.myLooper();
            if (myLooper != null && myLooper != Looper.getMainLooper()) {
                zzdj zzdjVar = new zzdj(zzdg.zza);
                zzdd.zza().execute(new zzci(applicationContext, zzdjVar));
                zzdjVar.zzb();
                AudioManager audioManager2 = zza;
                audioManager2.getClass();
                return audioManager2;
            }
            AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService("audio");
            zza = audioManager3;
            audioManager3.getClass();
            return audioManager3;
        }
    }

    public static /* synthetic */ void zzd(Context context, zzdj zzdjVar) {
        zza = (AudioManager) context.getSystemService("audio");
        zzdjVar.zze();
    }
}
