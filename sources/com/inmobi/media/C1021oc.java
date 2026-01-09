package com.inmobi.media;

import android.content.ContentValues;
/* renamed from: com.inmobi.media.oc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1021oc extends AbstractC0863e4 {
    public C1021oc() {
        super("telemetry", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, eventSource TEXT NOT NULL, ts TEXT NOT NULL)");
    }

    @Override // com.inmobi.media.R1
    public final Object a(ContentValues contentValues) {
        kotlin.jvm.internal.r.g(contentValues, "contentValues");
        kotlin.jvm.internal.r.g(contentValues, "contentValues");
        String asString = contentValues.getAsString("eventType");
        String asString2 = contentValues.getAsString("payload");
        String asString3 = contentValues.getAsString("eventSource");
        String asString4 = contentValues.getAsString("ts");
        kotlin.jvm.internal.r.f(asString4, "getAsString(...)");
        long parseLong = Long.parseLong(asString4);
        kotlin.jvm.internal.r.d(asString);
        kotlin.jvm.internal.r.d(asString3);
        C1036pc c1036pc = new C1036pc(asString, asString2, asString3);
        c1036pc.f21954b = parseLong;
        Integer asInteger = contentValues.getAsInteger("id");
        kotlin.jvm.internal.r.f(asInteger, "getAsInteger(...)");
        c1036pc.f21955c = asInteger.intValue();
        return c1036pc;
    }

    @Override // com.inmobi.media.R1
    public final ContentValues b(Object obj) {
        C1036pc item = (C1036pc) obj;
        kotlin.jvm.internal.r.g(item, "item");
        item.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("eventType", item.f21953a);
        contentValues.put("payload", item.a());
        contentValues.put("eventSource", item.f22829e);
        contentValues.put("ts", String.valueOf(item.f21954b));
        return contentValues;
    }
}
