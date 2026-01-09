package com.inmobi.media;

import android.content.ContentValues;
import com.ironsource.da;
/* loaded from: classes4.dex */
public final class Y2 extends R1 {
    public Y2() {
        super("c_data", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, e_data TEXT NOT NULL, timestamp INTEGER NOT NULL )");
        kotlin.jvm.internal.r.f(Y2.class.getSimpleName(), "getSimpleName(...)");
    }

    @Override // com.inmobi.media.R1
    public final Object a(ContentValues contentValues) {
        kotlin.jvm.internal.r.g(contentValues, "contentValues");
        String asString = contentValues.getAsString("e_data");
        kotlin.jvm.internal.r.f(asString, "getAsString(...)");
        Long asLong = contentValues.getAsLong(da.a.f23979d);
        kotlin.jvm.internal.r.f(asLong, "getAsLong(...)");
        return new Z3(asString, asLong.longValue());
    }

    @Override // com.inmobi.media.R1
    public final ContentValues b(Object obj) {
        Z3 data = (Z3) obj;
        kotlin.jvm.internal.r.g(data, "data");
        ContentValues contentValues = new ContentValues();
        contentValues.put("e_data", data.f22188a);
        contentValues.put(da.a.f23979d, Long.valueOf(data.f22189b));
        return contentValues;
    }
}
