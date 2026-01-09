package com.google.android.gms.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* loaded from: classes3.dex */
final /* synthetic */ class zzd implements RemoteCall {
    private final ActivityRecognitionClient zza;
    private final PendingIntent zzb;
    private final SleepSegmentRequest zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzd(ActivityRecognitionClient activityRecognitionClient, PendingIntent pendingIntent, SleepSegmentRequest sleepSegmentRequest) {
        this.zza = activityRecognitionClient;
        this.zzb = pendingIntent;
        this.zzc = sleepSegmentRequest;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ActivityRecognitionClient activityRecognitionClient = this.zza;
        ((com.google.android.gms.internal.location.zzam) ((com.google.android.gms.internal.location.zzaz) obj).getService()).zzv(this.zzb, this.zzc, new zzi(activityRecognitionClient, (TaskCompletionSource) obj2));
    }
}
