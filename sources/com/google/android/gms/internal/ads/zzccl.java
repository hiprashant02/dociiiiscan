package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzccl implements Iterable {
    private final List zza = new ArrayList();

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zza.iterator();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzcck zza(zzcbg zzcbgVar) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            zzcck zzcckVar = (zzcck) it2.next();
            if (zzcckVar.zza == zzcbgVar) {
                return zzcckVar;
            }
        }
        return null;
    }

    public final void zzb(zzcck zzcckVar) {
        this.zza.add(zzcckVar);
    }

    public final void zzc(zzcck zzcckVar) {
        this.zza.remove(zzcckVar);
    }

    public final boolean zzd(zzcbg zzcbgVar) {
        ArrayList<zzcck> arrayList = new ArrayList();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            zzcck zzcckVar = (zzcck) it2.next();
            if (zzcckVar.zza == zzcbgVar) {
                arrayList.add(zzcckVar);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        for (zzcck zzcckVar2 : arrayList) {
            zzcckVar2.zzb.zzf();
        }
        return true;
    }
}
