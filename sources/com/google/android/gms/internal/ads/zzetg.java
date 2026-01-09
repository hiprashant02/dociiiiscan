package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.facebook.spectrum.image.ImageSize;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzetg implements zzesv {
    private final zzgcd zza;
    private final Context zzb;

    public zzetg(zzgcd zzgcdVar, Context context) {
        this.zza = zzgcdVar;
        this.zzb = context;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:1|(2:4|2)|5|6|(3:61|62|(19:64|9|10|11|(14:13|14|(2:44|(3:47|(3:50|(2:53|54)(1:52)|48)|55))|16|17|(2:19|(8:21|22|(8:34|35|(1:39)|41|(1:27)(1:33)|(1:29)|30|31)(1:24)|25|(0)(0)|(0)|30|31))|43|22|(0)(0)|25|(0)(0)|(0)|30|31)|57|14|(0)|16|17|(0)|43|22|(0)(0)|25|(0)(0)|(0)|30|31))|8|9|10|11|(0)|57|14|(0)|16|17|(0)|43|22|(0)(0)|25|(0)(0)|(0)|30|31) */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0096 A[Catch: Exception -> 0x00ad, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ad, blocks: (B:87:0x008a, B:89:0x0096), top: B:135:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ com.google.android.gms.internal.ads.zzete zzc(com.google.android.gms.internal.ads.zzetg r26) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzetg.zzc(com.google.android.gms.internal.ads.zzetg):com.google.android.gms.internal.ads.zzete");
    }

    private static ResolveInfo zzd(PackageManager packageManager, String str) {
        return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), ImageSize.MAX_IMAGE_SIDE_DIMENSION);
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 38;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return this.zza.zzb(new zzetf(this));
    }
}
