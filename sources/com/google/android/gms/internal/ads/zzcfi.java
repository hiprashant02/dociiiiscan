package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzcfi implements zzbjj {
    final /* synthetic */ zzcfk zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcfi(zzcfk zzcfkVar) {
        this.zza = zzcfkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjj
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        int i10;
        zzcel zzcelVar = (zzcel) obj;
        if (map != null) {
            String str = (String) map.get("height");
            if (!TextUtils.isEmpty(str)) {
                try {
                    int parseInt = Integer.parseInt(str);
                    zzcfk zzcfkVar = this.zza;
                    synchronized (zzcfkVar) {
                        i10 = zzcfkVar.zzI;
                        if (i10 != parseInt) {
                            zzcfkVar.zzI = parseInt;
                            zzcfkVar.requestLayout();
                        }
                    }
                } catch (Exception e10) {
                    int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzk("Exception occurred while getting webview content height", e10);
                }
            }
        }
    }
}
