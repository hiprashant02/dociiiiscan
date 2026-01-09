package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbie implements zzftl {
    public final /* synthetic */ String zza;

    public /* synthetic */ zzbie(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzftl
    public final Object apply(Object obj) {
        String str = (String) obj;
        zzbjj zzbjjVar = zzbji.zza;
        String str2 = this.zza;
        if (str != null) {
            if (((Boolean) zzbeh.zzf.zze()).booleanValue()) {
                String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                String host = Uri.parse(str2).getHost();
                for (int i10 = 0; i10 < 3; i10++) {
                    if (!host.endsWith(strArr[i10])) {
                    }
                }
            }
            String str3 = (String) zzbeh.zza.zze();
            String str4 = (String) zzbeh.zzb.zze();
            if (!TextUtils.isEmpty(str3)) {
                str2 = str2.replace(str3, str);
            }
            if (!TextUtils.isEmpty(str4)) {
                Uri parse = Uri.parse(str2);
                if (TextUtils.isEmpty(parse.getQueryParameter(str4))) {
                    return parse.buildUpon().appendQueryParameter(str4, str).toString();
                }
            }
        }
        return str2;
    }
}
