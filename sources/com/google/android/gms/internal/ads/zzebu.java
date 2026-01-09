package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzebu implements zzebv {
    public static /* synthetic */ zzeca zzc(String str, String str2, String str3, zzebw zzebwVar, String str4, WebView webView, String str5, String str6, zzebx zzebxVar) {
        zzfki zza = zzfki.zza("Google", str2);
        zzfkh zzp = zzp("javascript");
        zzfka zzn = zzn(zzebwVar.toString());
        zzfkh zzfkhVar = zzfkh.NONE;
        if (zzp == zzfkhVar) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        } else if (zzn == null) {
            String valueOf = String.valueOf(zzebwVar);
            int i11 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid html session error; Unable to parse creative type: ".concat(valueOf));
            return null;
        } else {
            zzfkh zzp2 = zzp(str4);
            if (zzn == zzfka.VIDEO && zzp2 == zzfkhVar) {
                String valueOf2 = String.valueOf(str4);
                int i12 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid html session error; Video events owner unknown for video creative: ".concat(valueOf2));
                return null;
            }
            zzfjx zzb = zzfjx.zzb(zza, webView, str5, "");
            return new zzeca(zzfjv.zza(zzfjw.zza(zzn, zzo(zzebxVar.toString()), zzp, zzp2, true), zzb), zzb);
        }
    }

    public static /* synthetic */ zzeca zzd(String str, String str2, String str3, String str4, zzebw zzebwVar, WebView webView, String str5, String str6, zzebx zzebxVar) {
        zzfki zza = zzfki.zza(str, str2);
        zzfkh zzp = zzp("javascript");
        zzfkh zzp2 = zzp(str4);
        zzfka zzn = zzn(zzebwVar.toString());
        zzfkh zzfkhVar = zzfkh.NONE;
        if (zzp == zzfkhVar) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid js session error; Unable to parse impression owner: javascript");
            return null;
        } else if (zzn == null) {
            String valueOf = String.valueOf(zzebwVar);
            int i11 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid js session error; Unable to parse creative type: ".concat(valueOf));
            return null;
        } else if (zzn == zzfka.VIDEO && zzp2 == zzfkhVar) {
            String valueOf2 = String.valueOf(str4);
            int i12 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid js session error; Video events owner unknown for video creative: ".concat(valueOf2));
            return null;
        } else {
            zzfjx zzc = zzfjx.zzc(zza, webView, str5, "");
            return new zzeca(zzfjv.zza(zzfjw.zza(zzn, zzo(zzebxVar.toString()), zzp, zzp2, true), zzc), zzc);
        }
    }

    private static zzfka zzn(String str) {
        char c10;
        int hashCode = str.hashCode();
        if (hashCode != -382745961) {
            if (hashCode != 112202875) {
                if (hashCode == 714893483 && str.equals("nativeDisplay")) {
                    c10 = 1;
                }
                c10 = 65535;
            } else {
                if (str.equals("video")) {
                    c10 = 2;
                }
                c10 = 65535;
            }
        } else {
            if (str.equals("htmlDisplay")) {
                c10 = 0;
            }
            c10 = 65535;
        }
        if (c10 != 0) {
            if (c10 != 1) {
                if (c10 != 2) {
                    return null;
                }
                return zzfka.VIDEO;
            }
            return zzfka.NATIVE_DISPLAY;
        }
        return zzfka.HTML_DISPLAY;
    }

    private static zzfkd zzo(String str) {
        char c10;
        int hashCode = str.hashCode();
        if (hashCode != -1104128070) {
            if (hashCode != 1318088141) {
                if (hashCode == 1988248512 && str.equals("onePixel")) {
                    c10 = 2;
                }
                c10 = 65535;
            } else {
                if (str.equals("definedByJavascript")) {
                    c10 = 1;
                }
                c10 = 65535;
            }
        } else {
            if (str.equals("beginToRender")) {
                c10 = 0;
            }
            c10 = 65535;
        }
        if (c10 != 0) {
            if (c10 != 1) {
                if (c10 != 2) {
                    return zzfkd.UNSPECIFIED;
                }
                return zzfkd.ONE_PIXEL;
            }
            return zzfkd.DEFINED_BY_JAVASCRIPT;
        }
        return zzfkd.BEGIN_TO_RENDER;
    }

    private static zzfkh zzp(String str) {
        if ("native".equals(str)) {
            return zzfkh.NATIVE;
        }
        if ("javascript".equals(str)) {
            return zzfkh.JAVASCRIPT;
        }
        return zzfkh.NONE;
    }

    private static final Object zzq(zzebt zzebtVar) {
        try {
            return zzebtVar.zza();
        } catch (RuntimeException e10) {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(e10, "omid exception");
            return null;
        }
    }

    private static final void zzr(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e10) {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(e10, "omid exception");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzebv
    public final zzeca zza(String str, WebView webView, String str2, String str3, String str4, zzebx zzebxVar, zzebw zzebwVar, String str5) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfm)).booleanValue() && zzfjt.zzb()) {
            return (zzeca) zzq(new zzebj("Google", str, "javascript", zzebwVar, str4, webView, str5, "", zzebxVar));
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzebv
    public final zzeca zzb(String str, WebView webView, String str2, String str3, String str4, String str5, zzebx zzebxVar, zzebw zzebwVar, String str6) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfm)).booleanValue() && zzfjt.zzb()) {
            return (zzeca) zzq(new zzebm(str5, str, "javascript", str4, zzebwVar, webView, str6, "", zzebxVar));
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzebv
    public final zzfkg zze(VersionInfoParcel versionInfoParcel, WebView webView, boolean z10) {
        return (zzfkg) zzq(new zzebr(versionInfoParcel, webView, true));
    }

    @Override // com.google.android.gms.internal.ads.zzebv
    public final String zzf(Context context) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfm)).booleanValue()) {
            return null;
        }
        return (String) zzq(new zzebp());
    }

    @Override // com.google.android.gms.internal.ads.zzebv
    public final void zzg(zzfjv zzfjvVar, View view) {
        zzr(new zzebi(zzfjvVar, view));
    }

    @Override // com.google.android.gms.internal.ads.zzebv
    public final void zzh(zzfkg zzfkgVar, View view) {
        zzr(new zzebo(zzfkgVar, view));
    }

    @Override // com.google.android.gms.internal.ads.zzebv
    public final void zzi(zzfjv zzfjvVar) {
        zzr(new zzebs(zzfjvVar));
    }

    @Override // com.google.android.gms.internal.ads.zzebv
    public final void zzj(zzfjv zzfjvVar, View view) {
        zzr(new zzebk(zzfjvVar, view));
    }

    @Override // com.google.android.gms.internal.ads.zzebv
    public final void zzk(zzfjv zzfjvVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfm)).booleanValue() && zzfjt.zzb()) {
            Objects.requireNonNull(zzfjvVar);
            zzr(new zzebl(zzfjvVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzebv
    public final boolean zzl(Context context) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfm)).booleanValue()) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid flag is disabled");
            return false;
        }
        Boolean bool = (Boolean) zzq(new zzebn(context));
        if (bool == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzebv
    public final void zzm(zzfkg zzfkgVar, zzcfc zzcfcVar) {
        zzr(new zzebq(zzfkgVar, zzcfcVar));
    }
}
