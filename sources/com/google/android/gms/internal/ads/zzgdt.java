package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgdt {
    private static final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public static zzgds zza(String str) {
        Iterator it2 = zza.iterator();
        while (it2.hasNext()) {
            zzgds zzgdsVar = (zzgds) it2.next();
            if (zzgdsVar.zza()) {
                return zzgdsVar;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: ".concat(String.valueOf(str)));
    }
}
