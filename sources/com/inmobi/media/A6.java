package com.inmobi.media;

import android.content.ContentValues;
/* loaded from: classes4.dex */
public final class A6 extends R1 {

    /* renamed from: b  reason: collision with root package name */
    public C0924i5 f21304b;

    static {
        kotlin.jvm.internal.r.f(A6.class.getSimpleName(), "getSimpleName(...)");
    }

    public A6() {
        super("logs_v2", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, filename TEXT NOT NULL, saveTimestamp INTEGER NOT NULL, retryCount INTEGER NOT NULL, hasLoggerFinished INTEGER NOT NULL, checkpoints INTEGER NOT NULL,lastRetryTimestamp INTEGER NOT NULL )");
    }

    @Override // com.inmobi.media.R1
    public final Object a(ContentValues contentValues) {
        kotlin.jvm.internal.r.g(contentValues, "contentValues");
        String asString = contentValues.getAsString("filename");
        Long asLong = contentValues.getAsLong("saveTimestamp");
        Integer asInteger = contentValues.getAsInteger("retryCount");
        Long asLong2 = contentValues.getAsLong("lastRetryTimestamp");
        Integer asInteger2 = contentValues.getAsInteger("checkpoints");
        Integer asInteger3 = contentValues.getAsInteger("hasLoggerFinished");
        boolean z10 = asInteger3 != null && asInteger3.intValue() == 1;
        kotlin.jvm.internal.r.d(asString);
        kotlin.jvm.internal.r.d(asLong);
        long longValue = asLong.longValue();
        kotlin.jvm.internal.r.d(asInteger);
        int intValue = asInteger.intValue();
        kotlin.jvm.internal.r.d(asLong2);
        long longValue2 = asLong2.longValue();
        kotlin.jvm.internal.r.d(asInteger2);
        return new C1170z6(asString, longValue, intValue, longValue2, z10, asInteger2.intValue());
    }

    @Override // com.inmobi.media.R1
    public final ContentValues b(Object obj) {
        C1170z6 item = (C1170z6) obj;
        kotlin.jvm.internal.r.g(item, "item");
        ContentValues contentValues = new ContentValues();
        contentValues.put("filename", item.f23156a);
        contentValues.put("saveTimestamp", Long.valueOf(item.f23157b));
        contentValues.put("retryCount", Integer.valueOf(item.f23158c));
        contentValues.put("lastRetryTimestamp", Long.valueOf(item.f23159d));
        contentValues.put("checkpoints", Integer.valueOf(item.f23161f));
        contentValues.put("hasLoggerFinished", Integer.valueOf(item.f23160e ? 1 : 0));
        return contentValues;
    }

    public final void a(C1170z6 data) {
        kotlin.jvm.internal.r.g(data, "data");
        a("filename=\"" + data.f23156a + '\"', null);
    }

    public final void b(C1170z6 data) {
        kotlin.jvm.internal.r.g(data, "data");
        b(data, "filename=\"" + data.f23156a + '\"', null);
        if (this.f21304b != null) {
            C0924i5.a();
        }
    }
}
