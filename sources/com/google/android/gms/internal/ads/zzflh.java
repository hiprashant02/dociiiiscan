package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebView;
import com.ironsource.da;
import com.ironsource.ge;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public class zzflh {
    private final String zza;
    private zzfmj zzb;
    private long zzc;
    private int zzd;

    public zzflh(String str) {
        zzb();
        this.zza = str;
        this.zzb = new zzfmj(null);
    }

    public final WebView zza() {
        return (WebView) this.zzb.get();
    }

    public final void zzb() {
        this.zzc = System.nanoTime();
        this.zzd = 1;
    }

    public void zzc() {
        this.zzb.clear();
    }

    public final void zzd(String str, long j10) {
        if (j10 >= this.zzc && this.zzd != 3) {
            this.zzd = 3;
            zzfky.zza().zzh(zza(), this.zza, str);
        }
    }

    public final void zze() {
        zzfky.zza().zzc(zza(), this.zza);
    }

    public final void zzf(zzfjw zzfjwVar) {
        zzfky.zza().zzd(zza(), this.zza, zzfjwVar.zzb());
    }

    public final void zzg(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        zzfln.zze(jSONObject, da.a.f23979d, Long.valueOf(date.getTime()));
        zzfky.zza().zzf(zza(), jSONObject);
    }

    public final void zzh(String str, long j10) {
        if (j10 >= this.zzc) {
            this.zzd = 2;
            zzfky.zza().zzh(zza(), this.zza, str);
        }
    }

    public void zzi(zzfjz zzfjzVar, zzfjx zzfjxVar) {
        zzj(zzfjzVar, zzfjxVar, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzj(zzfjz zzfjzVar, zzfjx zzfjxVar, JSONObject jSONObject) {
        String zzh = zzfjzVar.zzh();
        JSONObject jSONObject2 = new JSONObject();
        zzfln.zze(jSONObject2, "environment", "app");
        zzfln.zze(jSONObject2, "adSessionType", zzfjxVar.zzd());
        JSONObject jSONObject3 = new JSONObject();
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        zzfln.zze(jSONObject3, "deviceType", str + "; " + str2);
        zzfln.zze(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        zzfln.zze(jSONObject3, ge.E, "Android");
        zzfln.zze(jSONObject2, "deviceInfo", jSONObject3);
        zzfln.zze(jSONObject2, "deviceCategory", zzflm.zza().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        zzfln.zze(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        zzfln.zze(jSONObject4, "partnerName", zzfjxVar.zze().zzb());
        zzfln.zze(jSONObject4, "partnerVersion", zzfjxVar.zze().zzc());
        zzfln.zze(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        zzfln.zze(jSONObject5, "libraryVersion", "1.5.2-google_20241009");
        zzfln.zze(jSONObject5, "appId", zzfkw.zzb().zza().getApplicationContext().getPackageName());
        zzfln.zze(jSONObject2, "app", jSONObject5);
        if (zzfjxVar.zzf() != null) {
            zzfln.zze(jSONObject2, "contentUrl", zzfjxVar.zzf());
        }
        if (zzfjxVar.zzg() != null) {
            zzfln.zze(jSONObject2, "customReferenceData", zzfjxVar.zzg());
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it2 = zzfjxVar.zzh().iterator();
        if (!it2.hasNext()) {
            zzfky.zza().zzj(zza(), zzh, jSONObject2, jSONObject6, jSONObject);
        } else {
            zzfkj zzfkjVar = (zzfkj) it2.next();
            throw null;
        }
    }

    public final void zzk(boolean z10) {
        String str;
        if (zzp()) {
            if (true != z10) {
                str = "backgrounded";
            } else {
                str = "foregrounded";
            }
            zzfky.zza().zzi(zza(), this.zza, str);
        }
    }

    public final void zzl(float f10) {
        zzfky.zza().zze(zza(), this.zza, f10);
    }

    public final void zzm(boolean z10) {
        String str;
        if (zzp()) {
            if (true != z10) {
                str = "unlocked";
            } else {
                str = "locked";
            }
            zzfky.zza().zzg(zza(), this.zza, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzn(WebView webView) {
        this.zzb = new zzfmj(webView);
    }

    public final boolean zzp() {
        if (this.zzb.get() != 0) {
            return true;
        }
        return false;
    }

    public void zzo() {
    }
}
