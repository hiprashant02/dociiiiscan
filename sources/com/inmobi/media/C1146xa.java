package com.inmobi.media;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import java.util.concurrent.ScheduledExecutorService;
/* renamed from: com.inmobi.media.xa  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1146xa implements InterfaceC1009o0 {

    /* renamed from: a  reason: collision with root package name */
    public final AdQualityResult f23110a;

    public C1146xa(AdQualityResult result) {
        kotlin.jvm.internal.r.g(result, "result");
        this.f23110a = result;
    }

    @Override // com.inmobi.media.InterfaceC1009o0
    public final Object a() {
        boolean z10;
        try {
            ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
            ((C0874f0) Db.f21414a.getValue()).a(this.f23110a);
            z10 = true;
        } catch (SQLiteException e10) {
            kotlin.jvm.internal.r.g("QueueProcess", "tag");
            kotlin.jvm.internal.r.g("failed to queue the result", "message");
            Log.e("QueueProcess", "failed to queue the result", e10);
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
