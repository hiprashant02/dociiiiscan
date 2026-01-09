package com.google.android.gms.internal.ads;

import com.ironsource.b9;
import com.ironsource.cc;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.io.UnsupportedEncodingException;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public class zzaqo extends zzapj {
    private final Object zza;
    private final zzapo zzb;

    public zzaqo(int i10, String str, zzapo zzapoVar, zzapn zzapnVar) {
        super(i10, str, zzapnVar);
        this.zza = new Object();
        this.zzb = zzapoVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zzapj
    public final zzapp zzh(zzapf zzapfVar) {
        String str;
        String str2;
        try {
            byte[] bArr = zzapfVar.zzb;
            Map map = zzapfVar.zzc;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] split = str2.split(AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER, 0);
                int i10 = 1;
                while (true) {
                    if (i10 >= split.length) {
                        break;
                    }
                    String[] split2 = split[i10].trim().split(b9.i.f23662b, 0);
                    if (split2.length == 2 && split2[0].equals(cc.M)) {
                        str3 = split2[1];
                        break;
                    }
                    i10++;
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzapfVar.zzb);
        }
        return zzapp.zzb(str, zzaqg.zzb(zzapfVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zzapj
    /* renamed from: zzz */
    public void zzo(String str) {
        zzapo zzapoVar;
        synchronized (this.zza) {
            zzapoVar = this.zzb;
        }
        zzapoVar.zza(str);
    }
}
