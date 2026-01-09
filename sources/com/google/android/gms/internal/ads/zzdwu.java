package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxError;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.ironsource.f4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdwu {
    private static final Pattern zza = Pattern.compile("\\?");
    private final zzcgl zzb;
    private final Context zzc;
    private final VersionInfoParcel zzd;
    private final zzfbp zze;
    private final Executor zzf;
    private final ScheduledExecutorService zzg;
    private final String zzh;
    private final zzfgn zzi;
    private final zzdqy zzj;
    private final zzfio zzk;
    private final Object zzl = new Object();
    private String zzm;
    private List zzn;
    private final zzbvg zzo;

    public zzdwu(zzcgl zzcglVar, Context context, VersionInfoParcel versionInfoParcel, zzfbp zzfbpVar, Executor executor, String str, zzfgn zzfgnVar, zzdqy zzdqyVar, zzbvg zzbvgVar, zzdyz zzdyzVar, ScheduledExecutorService scheduledExecutorService, zzfio zzfioVar) {
        this.zzb = zzcglVar;
        this.zzc = context;
        this.zzd = versionInfoParcel;
        this.zze = zzfbpVar;
        this.zzf = executor;
        this.zzh = str;
        this.zzi = zzfgnVar;
        zzcglVar.zzw();
        this.zzj = zzdqyVar;
        this.zzo = zzbvgVar;
        this.zzg = scheduledExecutorService;
        this.zzk = zzfioVar;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zza(zzdwu zzdwuVar, List list, Exception exc) {
        String message;
        zzefy zzefyVar;
        String message2;
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "PreloadedLoader.getTypeTwoAdResponseString");
        if (exc instanceof TimeoutException) {
            zzefyVar = new zzefy(1, "Timed out waiting for ad response.");
        } else if (exc instanceof zzefy) {
            zzefyVar = (zzefy) exc;
        } else {
            if (exc.getMessage() == null) {
                message = "Fetch failed.";
            } else {
                message = exc.getMessage();
            }
            zzefyVar = new zzefy(1, message);
        }
        if (zzefyVar.getMessage() == null) {
            message2 = "";
        } else {
            message2 = zzefyVar.getMessage();
        }
        if (list != null && !list.isEmpty()) {
            String str = "0.6.0.0";
            if (!TextUtils.isEmpty(message2)) {
                if (message2.contains("Timed out waiting for ad response.")) {
                    message2 = f4.f24321f;
                    str = "0.2.0.0";
                } else if (message2.contains("Received HTTP error code from ad server:")) {
                    List zzf = zzful.zzb(zzfth.zzc(':')).zzf(message2);
                    if (zzf.size() == 2) {
                        message2 = (String) zzf.get(1);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(zzfik.zzc(zzfik.zzc((String) it2.next(), "@gw_adnetstatus@", str), "@error_code@", message2));
            }
            zzdwuVar.zzk.zze(arrayList, null);
        }
        return zzgbs.zzg(zzefyVar);
    }

    public static /* synthetic */ String zzd(zzdwu zzdwuVar, zzdyw zzdywVar) {
        String message;
        zzdwuVar.zzg(zzdqm.RENDERING_ADSTRING_TYPE2_FETCH_START);
        int i10 = 0;
        int i11 = -1;
        while (true) {
            try {
                if (i10 < ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzhf)).intValue()) {
                    zzdyx zza2 = new zzdyy(zzdwuVar.zzc, zzdwuVar.zzd.afmaVersion, zzdwuVar.zzo, Binder.getCallingUid()).zza(zzdywVar);
                    int i12 = zza2.zza;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzhg)).booleanValue()) {
                        zzdwuVar.zzj.zzd("fr", String.valueOf(i10));
                    }
                    if (i12 == 200) {
                        zzdwuVar.zzg(zzdqm.RENDERING_ADSTRING_TYPE2_FETCH_END);
                        return zza2.zzc;
                    }
                    i10++;
                    i11 = i12;
                } else {
                    throw new zzefy(1, "Received HTTP error code from ad server:" + i11);
                }
            } catch (Exception e10) {
                if (e10.getMessage() == null) {
                    message = "Fetch failed.";
                } else {
                    message = e10.getMessage();
                }
                throw new zzefy(1, message, e10);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.common.util.concurrent.f zze(java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdwu.zze(java.lang.String, java.lang.String):com.google.common.util.concurrent.f");
    }

    private final String zzf(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.zzh));
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            String concat = "Failed to update the ad types for rendering. ".concat(e10.toString());
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(concat);
            return str;
        }
    }

    private final void zzg(zzdqm zzdqmVar) {
        Bundle zza2 = this.zzj.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzhg)).booleanValue()) {
            zza2.putLong(zzdqmVar.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
    }

    private static final String zzh(String str) {
        try {
            return new JSONObject(str).optString(BoxError.FIELD_REQUEST_ID, "");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x00ca, code lost:
        if (r2.optString("is_gbid").equals("true") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x01f8, code lost:
        if (r5.zzg(r1, r2, r4) == false) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01b6 A[Catch: all -> 0x020e, TryCatch #5 {, blocks: (B:141:0x0051, B:143:0x006f, B:145:0x0075, B:147:0x008c, B:149:0x0094, B:155:0x00ce, B:157:0x00d6, B:159:0x00dc, B:163:0x00e5, B:170:0x011b, B:166:0x00f7, B:169:0x0104, B:175:0x0123, B:152:0x00be, B:176:0x0139, B:183:0x0152, B:186:0x015a, B:190:0x017e, B:192:0x0193, B:196:0x01b6, B:198:0x01cb, B:201:0x01df, B:203:0x01e5, B:204:0x01f2, B:206:0x01f4, B:209:0x01fd, B:208:0x01fa, B:197:0x01c0, B:193:0x01a6, B:189:0x0168, B:180:0x0142, B:181:0x0147), top: B:241:0x0051, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01c0 A[Catch: all -> 0x020e, TryCatch #5 {, blocks: (B:141:0x0051, B:143:0x006f, B:145:0x0075, B:147:0x008c, B:149:0x0094, B:155:0x00ce, B:157:0x00d6, B:159:0x00dc, B:163:0x00e5, B:170:0x011b, B:166:0x00f7, B:169:0x0104, B:175:0x0123, B:152:0x00be, B:176:0x0139, B:183:0x0152, B:186:0x015a, B:190:0x017e, B:192:0x0193, B:196:0x01b6, B:198:0x01cb, B:201:0x01df, B:203:0x01e5, B:204:0x01f2, B:206:0x01f4, B:209:0x01fd, B:208:0x01fa, B:197:0x01c0, B:193:0x01a6, B:189:0x0168, B:180:0x0142, B:181:0x0147), top: B:241:0x0051, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x01e5 A[Catch: all -> 0x020e, TryCatch #5 {, blocks: (B:141:0x0051, B:143:0x006f, B:145:0x0075, B:147:0x008c, B:149:0x0094, B:155:0x00ce, B:157:0x00d6, B:159:0x00dc, B:163:0x00e5, B:170:0x011b, B:166:0x00f7, B:169:0x0104, B:175:0x0123, B:152:0x00be, B:176:0x0139, B:183:0x0152, B:186:0x015a, B:190:0x017e, B:192:0x0193, B:196:0x01b6, B:198:0x01cb, B:201:0x01df, B:203:0x01e5, B:204:0x01f2, B:206:0x01f4, B:209:0x01fd, B:208:0x01fa, B:197:0x01c0, B:193:0x01a6, B:189:0x0168, B:180:0x0142, B:181:0x0147), top: B:241:0x0051, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x01f4 A[Catch: all -> 0x020e, TryCatch #5 {, blocks: (B:141:0x0051, B:143:0x006f, B:145:0x0075, B:147:0x008c, B:149:0x0094, B:155:0x00ce, B:157:0x00d6, B:159:0x00dc, B:163:0x00e5, B:170:0x011b, B:166:0x00f7, B:169:0x0104, B:175:0x0123, B:152:0x00be, B:176:0x0139, B:183:0x0152, B:186:0x015a, B:190:0x017e, B:192:0x0193, B:196:0x01b6, B:198:0x01cb, B:201:0x01df, B:203:0x01e5, B:204:0x01f2, B:206:0x01f4, B:209:0x01fd, B:208:0x01fa, B:197:0x01c0, B:193:0x01a6, B:189:0x0168, B:180:0x0142, B:181:0x0147), top: B:241:0x0051, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.common.util.concurrent.f zzc() {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdwu.zzc():com.google.common.util.concurrent.f");
    }
}
