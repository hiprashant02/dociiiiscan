package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zztt {
    public static final /* synthetic */ int zza = 0;
    private static final HashMap zzb = new HashMap();

    public static zzsz zza() {
        List zzd = zzd("audio/raw", false, false);
        if (zzd.isEmpty()) {
            return null;
        }
        return (zzsz) zzd.get(0);
    }

    public static String zzb(zzz zzzVar) {
        Pair zza2;
        String str = zzzVar.zzo;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(str) && (zza2 = zzdh.zza(zzzVar)) != null) {
            int intValue = ((Integer) zza2.first).intValue();
            if (intValue != 16 && intValue != 256) {
                if (intValue == 512) {
                    return "video/avc";
                }
                if (intValue == 1024) {
                    return "video/av01";
                }
            } else {
                return "video/hevc";
            }
        }
        if (!"video/mv-hevc".equals(str)) {
            return null;
        }
        return "video/hevc";
    }

    public static List zzc(zzti zztiVar, zzz zzzVar, boolean z10, boolean z11) {
        String zzb2 = zzb(zzzVar);
        if (zzb2 == null) {
            return zzfww.zzn();
        }
        return zztiVar.zza(zzb2, z10, z11);
    }

    public static synchronized List zzd(String str, boolean z10, boolean z11) {
        synchronized (zztt.class) {
            zztm zztmVar = new zztm(str, z10, z11);
            HashMap hashMap = zzb;
            List list = (List) hashMap.get(zztmVar);
            if (list != null) {
                return list;
            }
            ArrayList zzg = zzg(zztmVar, new zztq(z10, z11, str.equals("video/mv-hevc")));
            if (z10 && zzg.isEmpty() && zzeu.zza <= 23) {
                zzg = zzg(zztmVar, new zztp(null));
                if (!zzg.isEmpty()) {
                    String str2 = ((zzsz) zzg.get(0)).zza;
                    zzdx.zzf("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + str2);
                }
            }
            if ("audio/raw".equals(str)) {
                if (zzeu.zza < 26 && Build.DEVICE.equals("R9") && zzg.size() == 1 && ((zzsz) zzg.get(0)).zza.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                    zzg.add(zzsz.zzc("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
                }
                zzh(zzg, new zztk());
            }
            if (zzeu.zza < 32 && zzg.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((zzsz) zzg.get(0)).zza)) {
                zzg.add((zzsz) zzg.remove(0));
            }
            zzfww zzl = zzfww.zzl(zzg);
            hashMap.put(zztmVar, zzl);
            return zzl;
        }
    }

    public static List zze(zzti zztiVar, zzz zzzVar, boolean z10, boolean z11) {
        List zza2 = zztiVar.zza(zzzVar.zzo, z10, z11);
        List zzc = zzc(zztiVar, zzzVar, z10, z11);
        int i10 = zzfww.zzd;
        zzfwt zzfwtVar = new zzfwt();
        zzfwtVar.zzh(zza2);
        zzfwtVar.zzh(zzc);
        return zzfwtVar.zzi();
    }

    public static List zzf(List list, zzz zzzVar) {
        ArrayList arrayList = new ArrayList(list);
        zzh(arrayList, new zztl(zzzVar));
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a8, code lost:
        if ("SCV31".equals(r10) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
        if (r9 != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0187 A[Catch: Exception -> 0x022e, TryCatch #2 {Exception -> 0x022e, blocks: (B:91:0x0165, B:97:0x0170, B:105:0x0187, B:110:0x0199, B:112:0x01a1, B:113:0x01a6, B:115:0x01b6, B:117:0x01be, B:106:0x018e), top: B:166:0x0165 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x018e A[Catch: Exception -> 0x022e, TryCatch #2 {Exception -> 0x022e, blocks: (B:91:0x0165, B:97:0x0170, B:105:0x0187, B:110:0x0199, B:112:0x01a1, B:113:0x01a6, B:115:0x01b6, B:117:0x01be, B:106:0x018e), top: B:166:0x0165 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a1 A[Catch: Exception -> 0x022e, TryCatch #2 {Exception -> 0x022e, blocks: (B:91:0x0165, B:97:0x0170, B:105:0x0187, B:110:0x0199, B:112:0x01a1, B:113:0x01a6, B:115:0x01b6, B:117:0x01be, B:106:0x018e), top: B:166:0x0165 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a6 A[Catch: Exception -> 0x022e, TryCatch #2 {Exception -> 0x022e, blocks: (B:91:0x0165, B:97:0x0170, B:105:0x0187, B:110:0x0199, B:112:0x01a1, B:113:0x01a6, B:115:0x01b6, B:117:0x01be, B:106:0x018e), top: B:166:0x0165 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.ArrayList zzg(com.google.android.gms.internal.ads.zztm r25, com.google.android.gms.internal.ads.zzto r26) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztt.zzg(com.google.android.gms.internal.ads.zztm, com.google.android.gms.internal.ads.zzto):java.util.ArrayList");
    }

    private static void zzh(List list, zztr zztrVar) {
        Collections.sort(list, new zztj(zztrVar));
    }

    private static boolean zzi(MediaCodecInfo mediaCodecInfo, String str) {
        boolean isSoftwareOnly;
        if (zzeu.zza >= 29) {
            isSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
            return isSoftwareOnly;
        } else if (zzay.zzh(str)) {
            return true;
        } else {
            String zza2 = zzftc.zza(mediaCodecInfo.getName());
            if (zza2.startsWith("arc.")) {
                return false;
            }
            if (zza2.startsWith("omx.google.") || zza2.startsWith("omx.ffmpeg.")) {
                return true;
            }
            if ((zza2.startsWith("omx.sec.") && zza2.contains(".sw.")) || zza2.equals("omx.qcom.video.decoder.hevcswvdec") || zza2.startsWith("c2.android.") || zza2.startsWith("c2.google.")) {
                return true;
            }
            if (!zza2.startsWith("omx.") && !zza2.startsWith("c2.")) {
                return true;
            }
            return false;
        }
    }
}
