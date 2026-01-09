package com.google.android.gms.ads.nonagon.signalgeneration;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzbp implements Runnable {
    public final /* synthetic */ TaggingLibraryJsInterface zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzbp(TaggingLibraryJsInterface taggingLibraryJsInterface, String str) {
        this.zza = taggingLibraryJsInterface;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TaggingLibraryJsInterface.zze(this.zza, this.zzb);
    }
}
