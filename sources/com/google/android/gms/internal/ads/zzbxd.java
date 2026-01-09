package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbxd implements zzbxi {
    public static final /* synthetic */ int zzb = 0;
    private static final List zzc = Collections.synchronizedList(new ArrayList());
    boolean zza;
    private final zzhbu zzd;
    private final LinkedHashMap zze;
    private final Context zzh;
    private final zzbxf zzi;
    private final List zzf = new ArrayList();
    private final List zzg = new ArrayList();
    private final Object zzj = new Object();
    private HashSet zzk = new HashSet();
    private boolean zzl = false;
    private boolean zzm = false;

    public zzbxd(Context context, VersionInfoParcel versionInfoParcel, zzbxf zzbxfVar, String str, zzbxe zzbxeVar) {
        Preconditions.checkNotNull(zzbxfVar, "SafeBrowsing config is not present.");
        this.zzh = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zze = new LinkedHashMap();
        this.zzi = zzbxfVar;
        for (String str2 : zzbxfVar.zze) {
            this.zzk.add(str2.toLowerCase(Locale.ENGLISH));
        }
        this.zzk.remove("cookie".toLowerCase(Locale.ENGLISH));
        zzhbu zzc2 = zzhdt.zzc();
        zzc2.zzn(9);
        zzc2.zzj(str);
        zzc2.zzh(str);
        zzhbv zzc3 = zzhbw.zzc();
        String str3 = this.zzi.zza;
        if (str3 != null) {
            zzc3.zza(str3);
        }
        zzc2.zzg((zzhbw) zzc3.zzbr());
        zzhdk zzc4 = zzhdl.zzc();
        zzc4.zzc(Wrappers.packageManager(this.zzh).isCallerInstantApp());
        String str4 = versionInfoParcel.afmaVersion;
        if (str4 != null) {
            zzc4.zza(str4);
        }
        long apkVersion = GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zzh);
        if (apkVersion > 0) {
            zzc4.zzb(apkVersion);
        }
        zzc2.zzf((zzhdl) zzc4.zzbr());
        this.zzd = zzc2;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzb(zzbxd zzbxdVar, Map map) {
        int length;
        zzhdi zzhdiVar;
        com.google.common.util.concurrent.f zzm;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    JSONArray optJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                    if (optJSONArray != null) {
                        Object obj = zzbxdVar.zzj;
                        synchronized (obj) {
                            length = optJSONArray.length();
                            synchronized (obj) {
                                zzhdiVar = (zzhdi) zzbxdVar.zze.get(str);
                            }
                        }
                        if (zzhdiVar == null) {
                            zzbxh.zza("Cannot find the corresponding resource object for " + str);
                        } else {
                            boolean z10 = false;
                            for (int i10 = 0; i10 < length; i10++) {
                                zzhdiVar.zza(optJSONArray.getJSONObject(i10).getString("threat_type"));
                            }
                            boolean z11 = zzbxdVar.zza;
                            if (length > 0) {
                                z10 = true;
                            }
                            zzbxdVar.zza = z10 | z11;
                        }
                    }
                }
            } catch (JSONException e10) {
                if (((Boolean) zzbeq.zza.zze()).booleanValue()) {
                    int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to get SafeBrowsing metadata", e10);
                }
                return zzgbs.zzg(new Exception("Safebrowsing report transmission failed."));
            }
        }
        if (zzbxdVar.zza) {
            synchronized (zzbxdVar.zzj) {
                zzbxdVar.zzd.zzn(10);
            }
        }
        boolean z12 = zzbxdVar.zza;
        if ((z12 && zzbxdVar.zzi.zzg) || ((zzbxdVar.zzm && zzbxdVar.zzi.zzf) || (!z12 && zzbxdVar.zzi.zzd))) {
            synchronized (zzbxdVar.zzj) {
                for (zzhdi zzhdiVar2 : zzbxdVar.zze.values()) {
                    zzbxdVar.zzd.zzc((zzhdj) zzhdiVar2.zzbr());
                }
                zzhbu zzhbuVar = zzbxdVar.zzd;
                zzhbuVar.zza(zzbxdVar.zzf);
                zzhbuVar.zzb(zzbxdVar.zzg);
                if (zzbxh.zzb()) {
                    StringBuilder sb2 = new StringBuilder("Sending SB report\n  url: " + zzhbuVar.zzl() + "\n  clickUrl: " + zzhbuVar.zzk() + "\n  resources: \n");
                    for (zzhdj zzhdjVar : zzhbuVar.zzm()) {
                        sb2.append("    [");
                        sb2.append(zzhdjVar.zzc());
                        sb2.append("] ");
                        sb2.append(zzhdjVar.zzg());
                    }
                    zzbxh.zza(sb2.toString());
                }
                com.google.common.util.concurrent.f zzb2 = new com.google.android.gms.ads.internal.util.zzbo(zzbxdVar.zzh).zzb(1, zzbxdVar.zzi.zzb, null, ((zzhdt) zzhbuVar.zzbr()).zzaV());
                if (zzbxh.zzb()) {
                    zzb2.addListener(new zzbxa(), zzbzk.zza);
                }
                zzm = zzgbs.zzm(zzb2, new zzbxb(), zzbzk.zzg);
            }
            return zzm;
        }
        return zzgbs.zzh(null);
    }

    public static /* synthetic */ void zzd(zzbxd zzbxdVar, Bitmap bitmap) {
        zzgwl zzt = zzgwn.zzt();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, zzt);
        synchronized (zzbxdVar.zzj) {
            zzhbu zzhbuVar = zzbxdVar.zzd;
            zzhdc zzc2 = zzhde.zzc();
            zzc2.zza(zzt.zzb());
            zzc2.zzb("image/png");
            zzc2.zzc(2);
            zzhbuVar.zzi((zzhde) zzc2.zzbr());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxi
    public final zzbxf zza() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzbxi
    public final void zze(String str, Map map, int i10) {
        String str2;
        String str3;
        synchronized (this.zzj) {
            if (i10 == 3) {
                this.zzm = true;
            }
            LinkedHashMap linkedHashMap = this.zze;
            if (linkedHashMap.containsKey(str)) {
                if (i10 == 3) {
                    ((zzhdi) linkedHashMap.get(str)).zze(4);
                }
                return;
            }
            zzhdi zzd = zzhdj.zzd();
            int zza = zzhdh.zza(i10);
            if (zza != 0) {
                zzd.zze(zza);
            }
            zzd.zzb(linkedHashMap.size());
            zzd.zzd(str);
            zzhch zzc2 = zzhck.zzc();
            if (!this.zzk.isEmpty() && map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getKey() != null) {
                        str2 = (String) entry.getKey();
                    } else {
                        str2 = "";
                    }
                    if (entry.getValue() != null) {
                        str3 = (String) entry.getValue();
                    } else {
                        str3 = "";
                    }
                    if (this.zzk.contains(str2.toLowerCase(Locale.ENGLISH))) {
                        zzhcf zzc3 = zzhcg.zzc();
                        zzc3.zza(zzgwn.zzw(str2));
                        zzc3.zzb(zzgwn.zzw(str3));
                        zzc2.zza((zzhcg) zzc3.zzbr());
                    }
                }
            }
            zzd.zzc((zzhck) zzc2.zzbr());
            linkedHashMap.put(str, zzd);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxi
    public final void zzf() {
        synchronized (this.zzj) {
            this.zze.keySet();
            com.google.common.util.concurrent.f zzh = zzgbs.zzh(Collections.emptyMap());
            zzbwy zzbwyVar = new zzbwy(this);
            zzgcd zzgcdVar = zzbzk.zzg;
            com.google.common.util.concurrent.f zzn = zzgbs.zzn(zzh, zzbwyVar, zzgcdVar);
            com.google.common.util.concurrent.f zzo = zzgbs.zzo(zzn, 10L, TimeUnit.SECONDS, zzbzk.zzd);
            zzgbs.zzr(zzn, new zzbxc(this, zzo), zzgcdVar);
            zzc.add(zzo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzbxi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzg(android.view.View r8) {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.zzbxf r0 = r7.zzi
            boolean r0 = r0.zzc
            if (r0 != 0) goto L8
            goto L85
        L8:
            boolean r0 = r7.zzl
            if (r0 != 0) goto L85
            com.google.android.gms.ads.internal.zzv.zzq()
            r0 = 1
            r1 = 0
            if (r8 != 0) goto L14
            goto L73
        L14:
            boolean r2 = r8.isDrawingCacheEnabled()     // Catch: java.lang.RuntimeException -> L2d
            r8.setDrawingCacheEnabled(r0)     // Catch: java.lang.RuntimeException -> L2d
            android.graphics.Bitmap r3 = r8.getDrawingCache()     // Catch: java.lang.RuntimeException -> L2d
            if (r3 == 0) goto L26
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3)     // Catch: java.lang.RuntimeException -> L2d
            goto L27
        L26:
            r3 = r1
        L27:
            r8.setDrawingCacheEnabled(r2)     // Catch: java.lang.RuntimeException -> L2b
            goto L36
        L2b:
            r2 = move-exception
            goto L2f
        L2d:
            r2 = move-exception
            r3 = r1
        L2f:
            int r4 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r4 = "Fail to capture the web view"
            com.google.android.gms.ads.internal.util.client.zzo.zzh(r4, r2)
        L36:
            if (r3 != 0) goto L72
            int r2 = r8.getWidth()     // Catch: java.lang.RuntimeException -> L69
            int r3 = r8.getHeight()     // Catch: java.lang.RuntimeException -> L69
            if (r2 == 0) goto L61
            if (r3 != 0) goto L45
            goto L61
        L45:
            int r4 = r8.getWidth()     // Catch: java.lang.RuntimeException -> L69
            int r5 = r8.getHeight()     // Catch: java.lang.RuntimeException -> L69
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.RuntimeException -> L69
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r4, r5, r6)     // Catch: java.lang.RuntimeException -> L69
            android.graphics.Canvas r5 = new android.graphics.Canvas     // Catch: java.lang.RuntimeException -> L69
            r5.<init>(r4)     // Catch: java.lang.RuntimeException -> L69
            r6 = 0
            r8.layout(r6, r6, r2, r3)     // Catch: java.lang.RuntimeException -> L69
            r8.draw(r5)     // Catch: java.lang.RuntimeException -> L69
            r1 = r4
            goto L73
        L61:
            java.lang.String r8 = "Width or height of view is zero"
            int r2 = com.google.android.gms.ads.internal.util.zze.zza     // Catch: java.lang.RuntimeException -> L69
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r8)     // Catch: java.lang.RuntimeException -> L69
            goto L73
        L69:
            r8 = move-exception
            int r2 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r2 = "Fail to capture the webview"
            com.google.android.gms.ads.internal.util.client.zzo.zzh(r2, r8)
            goto L73
        L72:
            r1 = r3
        L73:
            if (r1 != 0) goto L7b
            java.lang.String r8 = "Failed to capture the webview bitmap."
            com.google.android.gms.internal.ads.zzbxh.zza(r8)
            return
        L7b:
            r7.zzl = r0
            com.google.android.gms.internal.ads.zzbwz r8 = new com.google.android.gms.internal.ads.zzbwz
            r8.<init>(r7, r1)
            com.google.android.gms.ads.internal.util.zzs.zzh(r8)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbxd.zzg(android.view.View):void");
    }

    @Override // com.google.android.gms.internal.ads.zzbxi
    public final void zzh(String str) {
        synchronized (this.zzj) {
            if (str == null) {
                this.zzd.zzd();
            } else {
                this.zzd.zze(str);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxi
    public final boolean zzi() {
        if (PlatformVersion.isAtLeastKitKat() && this.zzi.zzc && !this.zzl) {
            return true;
        }
        return false;
    }
}
