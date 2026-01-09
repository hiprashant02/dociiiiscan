package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzahd {
    public byte[] zzO;
    public zzaej zzU;
    public boolean zzV;
    public zzaei zzX;
    public int zzY;
    private int zzZ;
    public boolean zza;
    public String zzb;
    public String zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;
    public boolean zzh;
    public byte[] zzi;
    public zzaeh zzj;
    public byte[] zzk;
    public zzs zzl;
    public int zzm = -1;
    public int zzn = -1;
    public int zzo = -1;
    public int zzp = -1;
    public int zzq = -1;
    public int zzr = 0;
    public int zzs = -1;
    public float zzt = 0.0f;
    public float zzu = 0.0f;
    public float zzv = 0.0f;
    public byte[] zzw = null;
    public int zzx = -1;
    public boolean zzy = false;
    public int zzz = -1;
    public int zzA = -1;
    public int zzB = -1;
    public int zzC = 1000;
    public int zzD = 200;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public float zzG = -1.0f;
    public float zzH = -1.0f;
    public float zzI = -1.0f;
    public float zzJ = -1.0f;
    public float zzK = -1.0f;
    public float zzL = -1.0f;
    public float zzM = -1.0f;
    public float zzN = -1.0f;
    public int zzP = 1;
    public int zzQ = -1;
    public int zzR = 8000;
    public long zzS = 0;
    public long zzT = 0;
    public boolean zzW = true;
    private String zzaa = "eng";

    private static Pair zzf(zzek zzekVar) {
        try {
            zzekVar.zzM(16);
            long zzs = zzekVar.zzs();
            if (zzs == 1482049860) {
                return new Pair("video/divx", null);
            }
            if (zzs == 859189832) {
                return new Pair("video/3gpp", null);
            }
            if (zzs == 826496599) {
                int zzc = zzekVar.zzc() + 20;
                byte[] zzN = zzekVar.zzN();
                while (true) {
                    int length = zzN.length;
                    if (zzc < length - 4) {
                        int i10 = zzc + 1;
                        if (zzN[zzc] == 0 && zzN[i10] == 0 && zzN[zzc + 2] == 1 && zzN[zzc + 3] == 15) {
                            return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(zzN, zzc, length)));
                        }
                        zzc = i10;
                    } else {
                        throw zzaz.zza("Failed to find FourCC VC1 initialization data", null);
                    }
                }
            } else {
                zzdx.zzf("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair("video/x-unknown", null);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzaz.zza("Error parsing FourCC private data", null);
        }
    }

    private static List zzg(byte[] bArr) {
        int i10;
        int i11;
        try {
            if (bArr[0] == 2) {
                int i12 = 0;
                int i13 = 1;
                while (true) {
                    int i14 = bArr[i13];
                    i13++;
                    i10 = i14 & LoaderCallbackInterface.INIT_FAILED;
                    if (i10 != 255) {
                        break;
                    }
                    i12 += LoaderCallbackInterface.INIT_FAILED;
                }
                int i15 = i12 + i10;
                int i16 = 0;
                while (true) {
                    int i17 = bArr[i13];
                    i13++;
                    i11 = i17 & LoaderCallbackInterface.INIT_FAILED;
                    if (i11 != 255) {
                        break;
                    }
                    i16 += LoaderCallbackInterface.INIT_FAILED;
                }
                int i18 = i16 + i11;
                if (bArr[i13] == 1) {
                    byte[] bArr2 = new byte[i15];
                    System.arraycopy(bArr, i13, bArr2, 0, i15);
                    int i19 = i13 + i15;
                    if (bArr[i19] == 3) {
                        int i20 = i19 + i18;
                        if (bArr[i20] == 5) {
                            int length = bArr.length - i20;
                            byte[] bArr3 = new byte[length];
                            System.arraycopy(bArr, i20, bArr3, 0, length);
                            ArrayList arrayList = new ArrayList(2);
                            arrayList.add(bArr2);
                            arrayList.add(bArr3);
                            return arrayList;
                        }
                        throw zzaz.zza("Error parsing vorbis codec private", null);
                    }
                    throw zzaz.zza("Error parsing vorbis codec private", null);
                }
                throw zzaz.zza("Error parsing vorbis codec private", null);
            }
            throw zzaz.zza("Error parsing vorbis codec private", null);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzaz.zza("Error parsing vorbis codec private", null);
        }
    }

    private static boolean zzh(zzek zzekVar) {
        UUID uuid;
        UUID uuid2;
        try {
            int zzk = zzekVar.zzk();
            if (zzk == 1) {
                return true;
            }
            if (zzk == 65534) {
                zzekVar.zzL(24);
                long zzt = zzekVar.zzt();
                uuid = zzahf.zze;
                if (zzt == uuid.getMostSignificantBits()) {
                    long zzt2 = zzekVar.zzt();
                    uuid2 = zzahf.zze;
                    if (zzt2 == uuid2.getLeastSignificantBits()) {
                        return true;
                    }
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzaz.zza("Error parsing MS/ACM codec private", null);
        }
    }

    private final byte[] zzi(String str) {
        byte[] bArr = this.zzk;
        if (bArr != null) {
            return bArr;
        }
        throw zzaz.zza("Missing CodecPrivate for codec ".concat(String.valueOf(str)), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void zze(zzadf zzadfVar, int i10) {
        char c10;
        List zzo;
        List list;
        String str;
        String str2;
        int i11;
        List zzg;
        int i12;
        byte[] bArr;
        int i13;
        zzk zzkVar;
        Map map;
        Map map2;
        byte[] bArr2;
        int i14;
        Map map3;
        zzacy zza;
        String str3 = this.zzc;
        int i15 = 4;
        int i16 = 0;
        int i17 = 3;
        int i18 = -1;
        switch (str3.hashCode()) {
            case -2095576542:
                if (str3.equals("V_MPEG4/ISO/AP")) {
                    c10 = 6;
                    break;
                }
                c10 = 65535;
                break;
            case -2095575984:
                if (str3.equals("V_MPEG4/ISO/SP")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case -1985379776:
                if (str3.equals("A_MS/ACM")) {
                    c10 = 23;
                    break;
                }
                c10 = 65535;
                break;
            case -1784763192:
                if (str3.equals("A_TRUEHD")) {
                    c10 = 18;
                    break;
                }
                c10 = 65535;
                break;
            case -1730367663:
                if (str3.equals("A_VORBIS")) {
                    c10 = 11;
                    break;
                }
                c10 = 65535;
                break;
            case -1482641358:
                if (str3.equals("A_MPEG/L2")) {
                    c10 = 14;
                    break;
                }
                c10 = 65535;
                break;
            case -1482641357:
                if (str3.equals("A_MPEG/L3")) {
                    c10 = 15;
                    break;
                }
                c10 = 65535;
                break;
            case -1373388978:
                if (str3.equals("V_MS/VFW/FOURCC")) {
                    c10 = '\t';
                    break;
                }
                c10 = 65535;
                break;
            case -933872740:
                if (str3.equals("S_DVBSUB")) {
                    c10 = ' ';
                    break;
                }
                c10 = 65535;
                break;
            case -538363189:
                if (str3.equals("V_MPEG4/ISO/ASP")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case -538363109:
                if (str3.equals("V_MPEG4/ISO/AVC")) {
                    c10 = 7;
                    break;
                }
                c10 = 65535;
                break;
            case -425012669:
                if (str3.equals("S_VOBSUB")) {
                    c10 = 30;
                    break;
                }
                c10 = 65535;
                break;
            case -356037306:
                if (str3.equals("A_DTS/LOSSLESS")) {
                    c10 = 21;
                    break;
                }
                c10 = 65535;
                break;
            case 62923557:
                if (str3.equals("A_AAC")) {
                    c10 = '\r';
                    break;
                }
                c10 = 65535;
                break;
            case 62923603:
                if (str3.equals("A_AC3")) {
                    c10 = 16;
                    break;
                }
                c10 = 65535;
                break;
            case 62927045:
                if (str3.equals("A_DTS")) {
                    c10 = 19;
                    break;
                }
                c10 = 65535;
                break;
            case 82318131:
                if (str3.equals("V_AV1")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case 82338133:
                if (str3.equals("V_VP8")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 82338134:
                if (str3.equals("V_VP9")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case 99146302:
                if (str3.equals("S_HDMV/PGS")) {
                    c10 = 31;
                    break;
                }
                c10 = 65535;
                break;
            case 444813526:
                if (str3.equals("V_THEORA")) {
                    c10 = '\n';
                    break;
                }
                c10 = 65535;
                break;
            case 542569478:
                if (str3.equals("A_DTS/EXPRESS")) {
                    c10 = 20;
                    break;
                }
                c10 = 65535;
                break;
            case 635596514:
                if (str3.equals("A_PCM/FLOAT/IEEE")) {
                    c10 = 26;
                    break;
                }
                c10 = 65535;
                break;
            case 725948237:
                if (str3.equals("A_PCM/INT/BIG")) {
                    c10 = 25;
                    break;
                }
                c10 = 65535;
                break;
            case 725957860:
                if (str3.equals("A_PCM/INT/LIT")) {
                    c10 = 24;
                    break;
                }
                c10 = 65535;
                break;
            case 738597099:
                if (str3.equals("S_TEXT/ASS")) {
                    c10 = 28;
                    break;
                }
                c10 = 65535;
                break;
            case 855502857:
                if (str3.equals("V_MPEGH/ISO/HEVC")) {
                    c10 = '\b';
                    break;
                }
                c10 = 65535;
                break;
            case 1045209816:
                if (str3.equals("S_TEXT/WEBVTT")) {
                    c10 = 29;
                    break;
                }
                c10 = 65535;
                break;
            case 1422270023:
                if (str3.equals("S_TEXT/UTF8")) {
                    c10 = 27;
                    break;
                }
                c10 = 65535;
                break;
            case 1809237540:
                if (str3.equals("V_MPEG2")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 1950749482:
                if (str3.equals("A_EAC3")) {
                    c10 = 17;
                    break;
                }
                c10 = 65535;
                break;
            case 1950789798:
                if (str3.equals("A_FLAC")) {
                    c10 = 22;
                    break;
                }
                c10 = 65535;
                break;
            case 1951062397:
                if (str3.equals("A_OPUS")) {
                    c10 = '\f';
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        String str4 = "audio/raw";
        switch (c10) {
            case 0:
                str4 = "video/x-vnd.on2.vp8";
                i11 = -1;
                i15 = -1;
                list = null;
                str2 = null;
                break;
            case 1:
                byte[] bArr3 = this.zzk;
                zzo = bArr3 == null ? null : zzfww.zzo(bArr3);
                str4 = "video/x-vnd.on2.vp9";
                list = zzo;
                i11 = -1;
                i15 = -1;
                str2 = null;
                break;
            case 2:
                byte[] bArr4 = this.zzk;
                zzo = bArr4 == null ? null : zzfww.zzo(bArr4);
                str4 = "video/av01";
                list = zzo;
                i11 = -1;
                i15 = -1;
                str2 = null;
                break;
            case 3:
                str4 = "video/mpeg2";
                i11 = -1;
                i15 = -1;
                list = null;
                str2 = null;
                break;
            case 4:
            case 5:
            case 6:
                byte[] bArr5 = this.zzk;
                zzo = bArr5 == null ? null : Collections.singletonList(bArr5);
                str4 = "video/mp4v-es";
                list = zzo;
                i11 = -1;
                i15 = -1;
                str2 = null;
                break;
            case 7:
                zzacg zza2 = zzacg.zza(new zzek(zzi(this.zzc)));
                list = zza2.zza;
                this.zzY = zza2.zzb;
                str = zza2.zzl;
                str4 = "video/avc";
                str2 = str;
                i11 = -1;
                i15 = -1;
                break;
            case '\b':
                zzadr zza3 = zzadr.zza(new zzek(zzi(this.zzc)));
                list = zza3.zza;
                this.zzY = zza3.zzb;
                str = zza3.zzl;
                str4 = "video/hevc";
                str2 = str;
                i11 = -1;
                i15 = -1;
                break;
            case '\t':
                Pair zzf = zzf(new zzek(zzi(this.zzc)));
                str4 = (String) zzf.first;
                zzo = (List) zzf.second;
                list = zzo;
                i11 = -1;
                i15 = -1;
                str2 = null;
                break;
            case '\n':
                str4 = "video/x-unknown";
                i11 = -1;
                i15 = -1;
                list = null;
                str2 = null;
                break;
            case 11:
                zzg = zzg(zzi(str3));
                i12 = UserMetadata.MAX_INTERNAL_KEY_SIZE;
                str4 = "audio/vorbis";
                list = zzg;
                i15 = -1;
                i11 = i12;
                str2 = null;
                break;
            case '\f':
                zzg = new ArrayList(3);
                zzg.add(zzi(this.zzc));
                ByteBuffer allocate = ByteBuffer.allocate(8);
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                zzg.add(allocate.order(byteOrder).putLong(this.zzS).array());
                zzg.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.zzT).array());
                i12 = 5760;
                str4 = "audio/opus";
                list = zzg;
                i15 = -1;
                i11 = i12;
                str2 = null;
                break;
            case '\r':
                List singletonList = Collections.singletonList(zzi(str3));
                zzabw zza4 = zzaby.zza(this.zzk);
                this.zzR = zza4.zza;
                this.zzP = zza4.zzb;
                str4 = "audio/mp4a-latm";
                str2 = zza4.zzc;
                i15 = -1;
                list = singletonList;
                i11 = -1;
                break;
            case 14:
                str4 = "audio/mpeg-L2";
                i15 = -1;
                i11 = 4096;
                list = null;
                str2 = null;
                break;
            case 15:
                str4 = "audio/mpeg";
                i15 = -1;
                i11 = 4096;
                list = null;
                str2 = null;
                break;
            case 16:
                str4 = "audio/ac3";
                i11 = -1;
                i15 = -1;
                list = null;
                str2 = null;
                break;
            case 17:
                str4 = "audio/eac3";
                i11 = -1;
                i15 = -1;
                list = null;
                str2 = null;
                break;
            case 18:
                this.zzU = new zzaej();
                str4 = "audio/true-hd";
                i11 = -1;
                i15 = -1;
                list = null;
                str2 = null;
                break;
            case 19:
            case 20:
                str4 = "audio/vnd.dts";
                i11 = -1;
                i15 = -1;
                list = null;
                str2 = null;
                break;
            case 21:
                str4 = "audio/vnd.dts.hd";
                i11 = -1;
                i15 = -1;
                list = null;
                str2 = null;
                break;
            case 22:
                zzo = Collections.singletonList(zzi(str3));
                str4 = "audio/flac";
                list = zzo;
                i11 = -1;
                i15 = -1;
                str2 = null;
                break;
            case 23:
                if (zzh(new zzek(zzi(this.zzc)))) {
                    i15 = zzeu.zzn(this.zzQ);
                    if (i15 == 0) {
                        zzdx.zzf("MatroskaExtractor", "Unsupported PCM bit depth: " + this.zzQ + ". Setting mimeType to audio/x-unknown");
                    }
                    i11 = -1;
                    list = null;
                    str2 = null;
                    break;
                } else {
                    zzdx.zzf("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                }
                i11 = -1;
                i15 = -1;
                str4 = "audio/x-unknown";
                list = null;
                str2 = null;
            case 24:
                i15 = zzeu.zzn(this.zzQ);
                if (i15 == 0) {
                    zzdx.zzf("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.zzQ + ". Setting mimeType to audio/x-unknown");
                    i11 = -1;
                    i15 = -1;
                    str4 = "audio/x-unknown";
                    list = null;
                    str2 = null;
                    break;
                }
                i11 = -1;
                list = null;
                str2 = null;
            case 25:
                int i19 = this.zzQ;
                if (i19 != 8) {
                    if (i19 != 16) {
                        if (i19 != 24) {
                            if (i19 != 32) {
                                zzdx.zzf("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + i19 + ". Setting mimeType to audio/x-unknown");
                                i11 = -1;
                                i15 = -1;
                                str4 = "audio/x-unknown";
                                list = null;
                                str2 = null;
                                break;
                            } else {
                                i15 = 1610612736;
                            }
                        } else {
                            i15 = 1342177280;
                        }
                    } else {
                        i15 = 268435456;
                    }
                } else {
                    i15 = 3;
                }
                i11 = -1;
                list = null;
                str2 = null;
            case 26:
                int i20 = this.zzQ;
                if (i20 != 32) {
                    zzdx.zzf("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + i20 + ". Setting mimeType to audio/x-unknown");
                    i11 = -1;
                    i15 = -1;
                    str4 = "audio/x-unknown";
                    list = null;
                    str2 = null;
                    break;
                }
                i11 = -1;
                list = null;
                str2 = null;
            case 27:
                i11 = -1;
                i15 = -1;
                str4 = "application/x-subrip";
                list = null;
                str2 = null;
                break;
            case 28:
                bArr = zzahf.zzb;
                list = zzfww.zzp(bArr, zzi(this.zzc));
                i11 = -1;
                i15 = -1;
                str4 = "text/x-ssa";
                str2 = null;
                break;
            case 29:
                str4 = "text/vtt";
                i11 = -1;
                i15 = -1;
                list = null;
                str2 = null;
                break;
            case 30:
                zzo = zzfww.zzo(zzi(str3));
                str4 = "application/vobsub";
                list = zzo;
                i11 = -1;
                i15 = -1;
                str2 = null;
                break;
            case 31:
                str4 = "application/pgs";
                i11 = -1;
                i15 = -1;
                list = null;
                str2 = null;
                break;
            case ' ':
                byte[] bArr6 = new byte[4];
                System.arraycopy(zzi(str3), 0, bArr6, 0, 4);
                zzo = zzfww.zzo(bArr6);
                str4 = "application/dvbsubs";
                list = zzo;
                i11 = -1;
                i15 = -1;
                str2 = null;
                break;
            default:
                throw zzaz.zza("Unrecognized codec identifier.", null);
        }
        if (this.zzO != null && (zza = zzacy.zza(new zzek(this.zzO))) != null) {
            str2 = zza.zza;
            str4 = "video/dolby-vision";
        }
        String str5 = str4;
        int i21 = (this.zzW ? 1 : 0) | (true != this.zzV ? 0 : 2);
        zzx zzxVar = new zzx();
        if (zzay.zzh(str5)) {
            zzxVar.zzB(this.zzP);
            zzxVar.zzae(this.zzR);
            zzxVar.zzX(i15);
            i17 = 1;
        } else if (zzay.zzj(str5)) {
            if (this.zzr == 0) {
                int i22 = this.zzp;
                if (i22 == -1) {
                    i22 = this.zzm;
                }
                this.zzp = i22;
                int i23 = this.zzq;
                if (i23 == -1) {
                    i23 = this.zzn;
                }
                this.zzq = i23;
            }
            float f10 = (this.zzp == -1 || (i14 = this.zzq) == -1) ? -1.0f : (this.zzn * i13) / (this.zzm * i14);
            if (this.zzy) {
                if (this.zzE == -1.0f || this.zzF == -1.0f || this.zzG == -1.0f || this.zzH == -1.0f || this.zzI == -1.0f || this.zzJ == -1.0f || this.zzK == -1.0f || this.zzL == -1.0f || this.zzM == -1.0f || this.zzN == -1.0f) {
                    bArr2 = null;
                } else {
                    bArr2 = new byte[25];
                    ByteBuffer order = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
                    order.put((byte) 0);
                    order.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                    order.putShort((short) ((this.zzL * 50000.0f) + 0.5f));
                    order.putShort((short) (this.zzM + 0.5f));
                    order.putShort((short) (this.zzN + 0.5f));
                    order.putShort((short) this.zzC);
                    order.putShort((short) this.zzD);
                }
                zzi zziVar = new zzi();
                zziVar.zzc(this.zzz);
                zziVar.zzb(this.zzB);
                zziVar.zzd(this.zzA);
                zziVar.zze(bArr2);
                zziVar.zzf(this.zzo);
                zziVar.zza(this.zzo);
                zzkVar = zziVar.zzg();
            } else {
                zzkVar = null;
            }
            if (this.zzb != null) {
                map = zzahf.zzf;
                if (map.containsKey(this.zzb)) {
                    map2 = zzahf.zzf;
                    i18 = ((Integer) map2.get(this.zzb)).intValue();
                }
            }
            if (this.zzs == 0 && Float.compare(this.zzt, 0.0f) == 0 && Float.compare(this.zzu, 0.0f) == 0) {
                if (Float.compare(this.zzv, 0.0f) != 0) {
                    if (Float.compare(this.zzv, 90.0f) == 0) {
                        i16 = 90;
                    } else if (Float.compare(this.zzv, -180.0f) == 0 || Float.compare(this.zzv, 180.0f) == 0) {
                        i16 = SubsamplingScaleImageView.ORIENTATION_180;
                    } else if (Float.compare(this.zzv, -90.0f) == 0) {
                        i16 = SubsamplingScaleImageView.ORIENTATION_270;
                    }
                }
                zzxVar.zzai(this.zzm);
                zzxVar.zzM(this.zzn);
                zzxVar.zzZ(f10);
                zzxVar.zzac(i16);
                zzxVar.zzaa(this.zzw);
                zzxVar.zzag(this.zzx);
                zzxVar.zzD(zzkVar);
                i17 = 2;
            }
            i16 = i18;
            zzxVar.zzai(this.zzm);
            zzxVar.zzM(this.zzn);
            zzxVar.zzZ(f10);
            zzxVar.zzac(i16);
            zzxVar.zzaa(this.zzw);
            zzxVar.zzag(this.zzx);
            zzxVar.zzD(zzkVar);
            i17 = 2;
        } else if (!"application/x-subrip".equals(str5) && !"text/x-ssa".equals(str5) && !"text/vtt".equals(str5) && !"application/vobsub".equals(str5) && !"application/pgs".equals(str5) && !"application/dvbsubs".equals(str5)) {
            throw zzaz.zza("Unexpected MIME type.", null);
        }
        if (this.zzb != null) {
            map3 = zzahf.zzf;
            if (!map3.containsKey(this.zzb)) {
                zzxVar.zzQ(this.zzb);
            }
        }
        zzxVar.zzN(i10);
        zzxVar.zzE(true != this.zza ? "video/x-matroska" : "video/webm");
        zzxVar.zzad(str5);
        zzxVar.zzT(i11);
        zzxVar.zzS(this.zzaa);
        zzxVar.zzaf(i21);
        zzxVar.zzP(list);
        zzxVar.zzC(str2);
        zzxVar.zzH(this.zzl);
        zzz zzaj = zzxVar.zzaj();
        zzaei zzw = zzadfVar.zzw(this.zzd, i17);
        this.zzX = zzw;
        zzw.zzm(zzaj);
    }
}
