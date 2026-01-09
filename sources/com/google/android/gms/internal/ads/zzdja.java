package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdja implements zzbjj {
    public final /* synthetic */ zzdje zza;

    public /* synthetic */ zzdja(zzdje zzdjeVar) {
        this.zza = zzdjeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjj
    public final void zza(Object obj, Map map) {
        zzcel zzcelVar = (zzcel) obj;
        zzcelVar.zzN().zzC(new zzdjd(this.zza, map));
        String str = (String) map.get("overlayHtml");
        String str2 = (String) map.get("baseUrl");
        if (TextUtils.isEmpty(str2)) {
            zzcelVar.loadData(str, "text/html", "UTF-8");
        } else {
            zzcelVar.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
        }
    }
}
