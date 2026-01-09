package com.inmobi.media;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.j2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0936j2 extends R1 {
    public C0936j2() {
        super("click", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, ping_in_webview TEXT NOT NULL, follow_redirect TEXT NOT NULL, ts TEXT NOT NULL, track_extras TEXT, created_ts TEXT NOT NULL )");
    }

    @Override // com.inmobi.media.R1
    public final Object a(ContentValues contentValues) {
        kotlin.jvm.internal.r.g(contentValues, "contentValues");
        Integer asInteger = contentValues.getAsInteger("id");
        Integer asInteger2 = contentValues.getAsInteger("pending_attempts");
        String asString = contentValues.getAsString("url");
        Long asLong = contentValues.getAsLong("ts");
        Long asLong2 = contentValues.getAsLong("created_ts");
        Boolean asBoolean = contentValues.getAsBoolean("follow_redirect");
        Boolean asBoolean2 = contentValues.getAsBoolean("ping_in_webview");
        String asString2 = contentValues.getAsString("track_extras");
        HashMap hashMap = new HashMap();
        if (asString2 != null) {
            try {
                hashMap.putAll(a(new JSONObject(asString2)));
            } catch (JSONException unused) {
                kotlin.jvm.internal.r.f("j2", "TAG");
            } catch (Exception unused2) {
                kotlin.jvm.internal.r.f("j2", "TAG");
            }
        }
        kotlin.jvm.internal.r.d(asInteger);
        int intValue = asInteger.intValue();
        kotlin.jvm.internal.r.d(asString);
        kotlin.jvm.internal.r.d(asBoolean);
        boolean booleanValue = asBoolean.booleanValue();
        kotlin.jvm.internal.r.d(asBoolean2);
        boolean booleanValue2 = asBoolean2.booleanValue();
        kotlin.jvm.internal.r.d(asInteger2);
        int intValue2 = asInteger2.intValue();
        kotlin.jvm.internal.r.d(asLong);
        long longValue = asLong.longValue();
        kotlin.jvm.internal.r.d(asLong2);
        return new C0921i2(intValue, asString, hashMap, booleanValue, booleanValue2, intValue2, longValue, asLong2.longValue());
    }

    @Override // com.inmobi.media.R1
    public final ContentValues b(Object obj) {
        C0921i2 click = (C0921i2) obj;
        kotlin.jvm.internal.r.g(click, "click");
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(click.f22555a));
        contentValues.put("url", click.f22556b);
        contentValues.put("pending_attempts", Integer.valueOf(click.f22560f));
        contentValues.put("ts", Long.valueOf(click.f22561g));
        contentValues.put("created_ts", Long.valueOf(click.f22562h));
        contentValues.put("follow_redirect", Boolean.valueOf(click.f22558d));
        contentValues.put("ping_in_webview", Boolean.valueOf(click.f22559e));
        Map map = click.f22557c;
        if (map != null && !map.isEmpty()) {
            Map map2 = click.f22557c;
            kotlin.jvm.internal.r.e(map2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            contentValues.put("track_extras", new JSONObject(map2).toString());
        }
        return contentValues;
    }

    public final ArrayList a(int i10, int i11) {
        if (R1.a((R1) this) == 0) {
            return new ArrayList();
        }
        Integer valueOf = -1 == i10 ? null : Integer.valueOf(i10);
        ArrayList<C0921i2> a10 = R1.a(this, null, null, "ts", "ts < " + (System.currentTimeMillis() - i11), "ts ASC ", valueOf, 3);
        ArrayList arrayList = new ArrayList();
        for (C0921i2 c0921i2 : a10) {
            if (c0921i2 != null) {
                arrayList.add(c0921i2);
            }
        }
        return arrayList;
    }

    public static HashMap a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            kotlin.jvm.internal.r.d(next);
            Object obj = jSONObject.get(next);
            kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlin.String");
            hashMap.put(next, (String) obj);
        }
        return hashMap;
    }
}
