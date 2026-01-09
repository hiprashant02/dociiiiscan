package com.inmobi.media;

import android.content.ContentValues;
import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import java.util.concurrent.ScheduledExecutorService;
/* renamed from: com.inmobi.media.f0  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0874f0 extends R1 {

    /* renamed from: b  reason: collision with root package name */
    public C0829c0 f22444b;

    public C0874f0() {
        super("ad_quality_db", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, image_location TEXT NOT NULL, sdk_model_result TEXT, beacon_url TEXT NOT NULL, extras TEXT)");
    }

    @Override // com.inmobi.media.R1
    public final Object a(ContentValues contentValues) {
        kotlin.jvm.internal.r.g(contentValues, "contentValues");
        String asString = contentValues.getAsString("image_location");
        String asString2 = contentValues.getAsString("beacon_url");
        String asString3 = contentValues.getAsString("sdk_model_result");
        String asString4 = contentValues.getAsString("extras");
        if ((asString2 != null && asString2.length() != 0) || (asString != null && asString.length() != 0)) {
            kotlin.jvm.internal.r.d(asString);
            kotlin.jvm.internal.r.d(asString2);
            return new AdQualityResult(asString, asString3, asString2, asString4);
        }
        String asString5 = contentValues.getAsString("id");
        kotlin.jvm.internal.r.f(asString5, "getAsString(...)");
        a("id=?", new String[]{asString5});
        return null;
    }

    @Override // com.inmobi.media.R1
    public final ContentValues b(Object obj) {
        AdQualityResult item = (AdQualityResult) obj;
        kotlin.jvm.internal.r.g(item, "item");
        ContentValues contentValues = new ContentValues();
        contentValues.put("image_location", item.getImageLocation());
        String sdkModelResult = item.getSdkModelResult();
        if (sdkModelResult == null) {
            sdkModelResult = "";
        }
        contentValues.put("sdk_model_result", sdkModelResult);
        contentValues.put("beacon_url", item.getBeaconUrl());
        contentValues.put("extras", item.getExtras());
        return contentValues;
    }

    public final void a(AdQualityResult result) {
        kotlin.jvm.internal.r.g(result, "result");
        Log.i("AdQualityDao", "queueing");
        a((Object) result);
        C0829c0 c0829c0 = this.f22444b;
        if (c0829c0 != null) {
            Log.i("AdQualityDao", "sending callback - queued");
            kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
            kotlin.jvm.internal.r.g("item update callback received", "message");
            Log.i("AdQualityBeaconExecutor", "item update callback received");
            if (c0829c0.f22291c.get()) {
                kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
                kotlin.jvm.internal.r.g("resume executor", "message");
                Log.i("AdQualityBeaconExecutor", "resume executor");
                c0829c0.f22291c.set(false);
                C0799a0 execute = new C0799a0(c0829c0);
                kotlin.jvm.internal.r.g(execute, "execute");
                ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
                C0859e0.a(new C0828c(execute));
            }
        }
    }
}
