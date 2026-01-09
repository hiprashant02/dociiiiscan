package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzful {
    private final zzfuk zza;

    private zzful(zzfuk zzfukVar) {
        int i10 = zzftg.zzb;
        this.zza = zzfukVar;
    }

    public static zzful zza(int i10) {
        return new zzful(new zzfuc(4000));
    }

    public static zzful zzb(zzfth zzfthVar) {
        return new zzful(new zzfud(zzfthVar));
    }

    public static zzful zzc(Pattern pattern) {
        zzftn zzftnVar = new zzftn(pattern);
        zzftw.zzi(!((zzftm) zzftnVar.zza("")).zza.matches(), "The pattern may not match the empty string: %s", zzftnVar);
        return new zzful(new zzfue(zzftnVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Iterator zzg(CharSequence charSequence) {
        return this.zza.zza(this, charSequence);
    }

    public final Iterable zzd(CharSequence charSequence) {
        charSequence.getClass();
        return new zzfui(this, charSequence);
    }

    public final List zzf(CharSequence charSequence) {
        charSequence.getClass();
        Iterator zzg = zzg(charSequence);
        ArrayList arrayList = new ArrayList();
        while (zzg.hasNext()) {
            arrayList.add((String) zzg.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
