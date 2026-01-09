package com.inmobi.media;

import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledExecutorService;
/* renamed from: com.inmobi.media.b0  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0814b0 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0829c0 f22256a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdQualityResult f22257b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0814b0(C0829c0 c0829c0, AdQualityResult adQualityResult) {
        super(1);
        this.f22256a = c0829c0;
        this.f22257b = adQualityResult;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        La la2;
        La la3;
        C0928i9 c0928i9 = (C0928i9) obj;
        if (EnumC0833c4.f22308d.equals(c0928i9)) {
            kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
            kotlin.jvm.internal.r.g("no network... skipping cleanup", "message");
            Log.i("AdQualityBeaconExecutor", "no network... skipping cleanup");
        } else {
            kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
            kotlin.jvm.internal.r.g("beacon hit completed... cleaning up", "message");
            Log.i("AdQualityBeaconExecutor", "beacon hit completed... cleaning up");
            if (c0928i9 == null) {
                WeakReference weakReference = (WeakReference) this.f22256a.f22292d.get(this.f22257b.getBeaconUrl());
                if (weakReference != null && (la3 = (La) weakReference.get()) != null) {
                    la3.f21687a.b("window.mraidview.broadcastEvent('AdReportSuccess')");
                }
            } else {
                WeakReference weakReference2 = (WeakReference) this.f22256a.f22292d.get(this.f22257b.getBeaconUrl());
                if (weakReference2 != null && (la2 = (La) weakReference2.get()) != null) {
                    la2.f21687a.b("window.mraidview.broadcastEvent('AdReportFailed')");
                }
            }
            C0829c0 c0829c0 = this.f22256a;
            AdQualityResult result = this.f22257b;
            c0829c0.getClass();
            kotlin.jvm.internal.r.g(result, "result");
            try {
                ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
                C0874f0 c0874f0 = (C0874f0) Db.f21414a.getValue();
                c0874f0.getClass();
                kotlin.jvm.internal.r.g(result, "result");
                Log.i("AdQualityDao", "de-queueing");
                c0874f0.a("image_location=?", new String[]{result.getImageLocation()});
                if (c0874f0.f22444b != null) {
                    Log.i("AdQualityDao", "sending callback - dequeue");
                }
                if (result.getImageLocation().length() == 0) {
                    kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
                    kotlin.jvm.internal.r.g("no image to clear. clean up done.", "message");
                    Log.i("AdQualityBeaconExecutor", "no image to clear. clean up done.");
                } else {
                    File file = new File(result.getImageLocation());
                    kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
                    kotlin.jvm.internal.r.g("deleting file", "message");
                    Log.i("AdQualityBeaconExecutor", "deleting file");
                    String message = "delete file result - " + file.delete();
                    kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
                    kotlin.jvm.internal.r.g(message, "message");
                    Log.i("AdQualityBeaconExecutor", message);
                }
            } catch (Exception e10) {
                kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
                kotlin.jvm.internal.r.g("exception while cleanup", "message");
                Log.e("AdQualityBeaconExecutor", "exception while cleanup", e10);
            }
        }
        return xj.e0.f54843a;
    }
}
