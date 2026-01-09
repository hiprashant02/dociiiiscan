package com.inmobi.media;

import android.content.ContentValues;
import com.google.android.gms.measurement.AppMeasurement;
/* renamed from: com.inmobi.media.v5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1113v5 extends AbstractC0863e4 {
    public C1113v5() {
        super(AppMeasurement.CRASH_ORIGIN, "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, componentType TEXT NOT NULL, eventId TEXT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, ts TEXT NOT NULL)");
    }

    @Override // com.inmobi.media.R1
    public final Object a(ContentValues contentValues) {
        kotlin.jvm.internal.r.g(contentValues, "contentValues");
        kotlin.jvm.internal.r.g(contentValues, "contentValues");
        String asString = contentValues.getAsString("eventId");
        String asString2 = contentValues.getAsString("eventType");
        String asString3 = contentValues.getAsString("componentType");
        String asString4 = contentValues.getAsString("payload");
        String asString5 = contentValues.getAsString("ts");
        kotlin.jvm.internal.r.f(asString5, "getAsString(...)");
        long parseLong = Long.parseLong(asString5);
        kotlin.jvm.internal.r.d(asString);
        kotlin.jvm.internal.r.d(asString3);
        kotlin.jvm.internal.r.d(asString2);
        C1141x5 c1141x5 = new C1141x5(asString, asString3, asString2, asString4);
        c1141x5.f21954b = parseLong;
        Integer asInteger = contentValues.getAsInteger("id");
        kotlin.jvm.internal.r.f(asInteger, "getAsInteger(...)");
        c1141x5.f21955c = asInteger.intValue();
        return c1141x5;
    }

    @Override // com.inmobi.media.R1
    public final ContentValues b(Object obj) {
        C1141x5 item = (C1141x5) obj;
        kotlin.jvm.internal.r.g(item, "item");
        item.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("eventId", item.f23106e);
        contentValues.put("componentType", item.f23107f);
        contentValues.put("eventType", item.f21953a);
        contentValues.put("payload", item.a());
        contentValues.put("ts", String.valueOf(item.f21954b));
        return contentValues;
    }
}
