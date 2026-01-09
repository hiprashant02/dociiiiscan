package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.ironsource.b9;
import java.util.Objects;
import okhttp3.internal.http2.Http2;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzsz {
    public final String zza;
    public final String zzb;
    public final String zzc;
    public final MediaCodecInfo.CodecCapabilities zzd;
    public final boolean zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    private final boolean zzi;

    zzsz(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        str.getClass();
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = codecCapabilities;
        this.zzg = z10;
        this.zze = z13;
        this.zzf = z15;
        this.zzh = z16;
        this.zzi = zzay.zzj(str2);
    }

    public static zzsz zzc(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        if (codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback")) {
            int i10 = zzeu.zza;
            z15 = true;
        } else {
            z15 = false;
        }
        if (codecCapabilities != null && codecCapabilities.isFeatureSupported("tunneled-playback")) {
            z16 = true;
        } else {
            z16 = false;
        }
        if (!z14 && (codecCapabilities == null || !codecCapabilities.isFeatureSupported("secure-playback"))) {
            z17 = false;
        } else {
            z17 = true;
        }
        if (zzeu.zza >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface")) {
            String str4 = Build.MANUFACTURER;
            if (!str4.equals("Xiaomi") && !str4.equals("OPPO")) {
                z18 = true;
                return new zzsz(str, str2, str3, codecCapabilities, z10, z11, z12, z15, z16, z17, z18);
            }
        }
        z18 = false;
        return new zzsz(str, str2, str3, codecCapabilities, z10, z11, z12, z15, z16, z17, z18);
    }

    private static Point zzi(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i12 = zzeu.zza;
        return new Point((((i10 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i11 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    private final void zzj(String str) {
        String str2 = zzeu.zzb;
        zzdx.zzb("MediaCodecInfo", "NoSupport [" + str + "] [" + this.zza + ", " + this.zzb + "] [" + str2 + b9.i.f23668e);
    }

    private static boolean zzk(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point zzi = zzi(videoCapabilities, i10, i11);
        int i12 = zzi.x;
        int i13 = zzi.y;
        if (d10 != -1.0d && d10 >= 1.0d) {
            return videoCapabilities.areSizeAndRateSupported(i12, i13, Math.floor(d10));
        }
        return videoCapabilities.isSizeSupported(i12, i13);
    }

    private final boolean zzl(zzz zzzVar, boolean z10) {
        int i10;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i11 = zztt.zza;
        Pair zza = zzdh.zza(zzzVar);
        String str = zzzVar.zzo;
        char c10 = 65535;
        if (str != null && str.equals("video/mv-hevc")) {
            String zze = zzay.zze(this.zzc);
            if (!zze.equals("video/mv-hevc")) {
                if (zze.equals("video/hevc")) {
                    String zzh = zzfq.zzh(zzzVar.zzr);
                    if (zzh == null) {
                        zza = null;
                    } else {
                        String trim = zzh.trim();
                        int i12 = zzeu.zza;
                        zza = zzdh.zzb(zzh, trim.split("\\.", -1), zzzVar.zzC);
                    }
                }
            }
            return true;
        }
        if (zza != null) {
            int intValue = ((Integer) zza.first).intValue();
            int intValue2 = ((Integer) zza.second).intValue();
            int i13 = 8;
            if ("video/dolby-vision".equals(str)) {
                String str2 = this.zzb;
                int hashCode = str2.hashCode();
                if (hashCode != -1662735862) {
                    if (hashCode != -1662541442) {
                        if (hashCode == 1331836730 && str2.equals("video/avc")) {
                            c10 = 0;
                        }
                    } else if (str2.equals("video/hevc")) {
                        c10 = 1;
                    }
                } else if (str2.equals("video/av01")) {
                    c10 = 2;
                }
                if (c10 != 0) {
                    if (c10 == 1 || c10 == 2) {
                        intValue = 2;
                    }
                } else {
                    intValue = 8;
                }
                intValue2 = 0;
            }
            if (!this.zzi) {
                if (intValue == 42) {
                    intValue = 42;
                }
            }
            MediaCodecInfo.CodecProfileLevel[] zzh2 = zzh();
            if (zzeu.zza <= 23 && "video/x-vnd.on2.vp9".equals(this.zzb) && zzh2.length == 0) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
                if (codecCapabilities != null && (videoCapabilities = codecCapabilities.getVideoCapabilities()) != null) {
                    i10 = videoCapabilities.getBitrateRange().getUpper().intValue();
                } else {
                    i10 = 0;
                }
                if (i10 >= 180000000) {
                    i13 = 1024;
                } else if (i10 >= 120000000) {
                    i13 = 512;
                } else if (i10 >= 60000000) {
                    i13 = 256;
                } else if (i10 >= 30000000) {
                    i13 = 128;
                } else if (i10 >= 18000000) {
                    i13 = 64;
                } else if (i10 >= 12000000) {
                    i13 = 32;
                } else if (i10 >= 7200000) {
                    i13 = 16;
                } else if (i10 < 3600000) {
                    if (i10 >= 1800000) {
                        i13 = 4;
                    } else if (i10 >= 800000) {
                        i13 = 2;
                    } else {
                        i13 = 1;
                    }
                }
                MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                codecProfileLevel.profile = 1;
                codecProfileLevel.level = i13;
                zzh2 = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : zzh2) {
                if (codecProfileLevel2.profile == intValue && (codecProfileLevel2.level >= intValue2 || !z10)) {
                    if ("video/hevc".equals(this.zzb) && intValue == 2) {
                        String str3 = Build.DEVICE;
                        if (!"sailfish".equals(str3) && !"marlin".equals(str3)) {
                        }
                    }
                }
            }
            zzj("codec.profileLevel, " + zzzVar.zzk + ", " + this.zzc);
            return false;
        }
        return true;
    }

    private final boolean zzm(zzz zzzVar) {
        if (Objects.equals(zzzVar.zzo, "audio/flac") && zzzVar.zzG == 22 && zzeu.zza < 34 && this.zza.equals("c2.android.flac.decoder")) {
            return false;
        }
        return true;
    }

    private final boolean zzn(zzz zzzVar) {
        String str = this.zzb;
        if (!str.equals(zzzVar.zzo) && !str.equals(zztt.zzb(zzzVar))) {
            return false;
        }
        return true;
    }

    public final String toString() {
        return this.zza;
    }

    public final Point zza(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities != null && (videoCapabilities = codecCapabilities.getVideoCapabilities()) != null) {
            return zzi(videoCapabilities, i10, i11);
        }
        return null;
    }

    public final zzhz zzb(zzz zzzVar, zzz zzzVar2) {
        int i10;
        int i11;
        if (true != Objects.equals(zzzVar.zzo, zzzVar2.zzo)) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        if (this.zzi) {
            if (zzzVar.zzy != zzzVar2.zzy) {
                i10 |= 1024;
            }
            if (!this.zze && (zzzVar.zzv != zzzVar2.zzv || zzzVar.zzw != zzzVar2.zzw)) {
                i10 |= 512;
            }
            zzk zzkVar = zzzVar.zzC;
            if ((!zzk.zzg(zzkVar) || !zzk.zzg(zzzVar2.zzC)) && !Objects.equals(zzkVar, zzzVar2.zzC)) {
                i10 |= 2048;
            }
            String str = this.zza;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str) && !zzzVar.zzd(zzzVar2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                if (true != zzzVar.zzd(zzzVar2)) {
                    i11 = 2;
                } else {
                    i11 = 3;
                }
                return new zzhz(str, zzzVar, zzzVar2, i11, 0);
            }
        } else {
            if (zzzVar.zzE != zzzVar2.zzE) {
                i10 |= 4096;
            }
            if (zzzVar.zzF != zzzVar2.zzF) {
                i10 |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
            }
            if (zzzVar.zzG != zzzVar2.zzG) {
                i10 |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if (i10 == 0 && "audio/mp4a-latm".equals(this.zzb)) {
                int i12 = zztt.zza;
                Pair zza = zzdh.zza(zzzVar);
                Pair zza2 = zzdh.zza(zzzVar2);
                if (zza != null && zza2 != null) {
                    int intValue = ((Integer) zza.first).intValue();
                    int intValue2 = ((Integer) zza2.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new zzhz(this.zza, zzzVar, zzzVar2, 3, 0);
                    }
                }
            }
            if (!zzzVar.zzd(zzzVar2)) {
                i10 |= 32;
            }
            if ("audio/opus".equals(this.zzb)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new zzhz(this.zza, zzzVar, zzzVar2, 1, 0);
            }
        }
        return new zzhz(this.zza, zzzVar, zzzVar2, 0, i10);
    }

    public final boolean zzd(zzz zzzVar) {
        if (!zzn(zzzVar) || !zzl(zzzVar, false) || !zzm(zzzVar)) {
            return false;
        }
        return true;
    }

    public final boolean zze(zzz zzzVar) {
        int i10;
        int i11;
        if (!zzn(zzzVar) || !zzl(zzzVar, true) || !zzm(zzzVar)) {
            return false;
        }
        if (this.zzi) {
            int i12 = zzzVar.zzv;
            if (i12 <= 0 || (i11 = zzzVar.zzw) <= 0) {
                return true;
            }
            return zzg(i12, i11, zzzVar.zzx);
        }
        int i13 = zzzVar.zzF;
        if (i13 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
            if (codecCapabilities == null) {
                zzj("sampleRate.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                zzj("sampleRate.aCaps");
                return false;
            } else if (!audioCapabilities.isSampleRateSupported(i13)) {
                zzj("sampleRate.support, " + i13);
                return false;
            }
        }
        int i14 = zzzVar.zzE;
        if (i14 == -1) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.zzd;
        if (codecCapabilities2 == null) {
            zzj("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
        if (audioCapabilities2 == null) {
            zzj("channelCount.aCaps");
            return false;
        }
        String str = this.zza;
        String str2 = this.zzb;
        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
        if (maxInputChannelCount <= 1 && ((zzeu.zza < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
            if ("audio/ac3".equals(str2)) {
                i10 = 6;
            } else if ("audio/eac3".equals(str2)) {
                i10 = 16;
            } else {
                i10 = 30;
            }
            zzdx.zzf("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i10 + b9.i.f23668e);
            maxInputChannelCount = i10;
        }
        if (maxInputChannelCount >= i14) {
            return true;
        }
        zzj("channelCount.support, " + i14);
        return false;
    }

    public final boolean zzf(zzz zzzVar) {
        if (this.zzi) {
            return this.zze;
        }
        int i10 = zztt.zza;
        Pair zza = zzdh.zza(zzzVar);
        if (zza != null && ((Integer) zza.first).intValue() == 42) {
            return true;
        }
        return false;
    }

    public final boolean zzg(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null) {
            zzj("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            zzj("sizeAndRate.vCaps");
            return false;
        }
        if (zzeu.zza >= 29) {
            int zza = zztb.zza(videoCapabilities, i10, i11, d10);
            if (zza != 2) {
                if (zza == 1) {
                    zzj("sizeAndRate.cover, " + i10 + "x" + i11 + "@" + d10);
                    return false;
                }
            }
            return true;
        }
        if (!zzk(videoCapabilities, i10, i11, d10)) {
            if (i10 < i11) {
                String str = this.zza;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && zzk(videoCapabilities, i11, i10, d10)) {
                    zzdx.zzb("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i10 + "x" + i11 + "@" + d10) + "] [" + str + ", " + this.zzb + "] [" + zzeu.zzb + b9.i.f23668e);
                }
            }
            zzj("sizeAndRate.support, " + i10 + "x" + i11 + "@" + d10);
            return false;
        }
        return true;
    }

    public final MediaCodecInfo.CodecProfileLevel[] zzh() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            return new MediaCodecInfo.CodecProfileLevel[0];
        }
        return codecProfileLevelArr;
    }
}
