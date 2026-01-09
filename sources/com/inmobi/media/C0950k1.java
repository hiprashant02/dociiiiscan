package com.inmobi.media;

import android.content.ContentValues;
import com.box.androidsdk.content.models.BoxRealTimeServer;
import java.util.ArrayList;
import java.util.Iterator;
/* renamed from: com.inmobi.media.k1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0950k1 extends R1 {
    public C0950k1() {
        super("asset", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, disk_uri TEXT, ts TEXT NOT NULL, created_ts TEXT NOT NULL, ttl TEXT NOT NULL, soft_ttl TEXT NOT NULL)");
    }

    @Override // com.inmobi.media.R1
    public final Object a(ContentValues contentValues) {
        kotlin.jvm.internal.r.g(contentValues, "contentValues");
        Integer asInteger = contentValues.getAsInteger("id");
        Integer asInteger2 = contentValues.getAsInteger("pending_attempts");
        String asString = contentValues.getAsString("url");
        String asString2 = contentValues.getAsString("disk_uri");
        Long asLong = contentValues.getAsLong("ts");
        Long asLong2 = contentValues.getAsLong("created_ts");
        Long asLong3 = contentValues.getAsLong(BoxRealTimeServer.FIELD_TTL);
        Long asLong4 = contentValues.getAsLong("soft_ttl");
        kotlin.jvm.internal.r.d(asInteger);
        int intValue = asInteger.intValue();
        kotlin.jvm.internal.r.d(asString);
        kotlin.jvm.internal.r.d(asInteger2);
        int intValue2 = asInteger2.intValue();
        kotlin.jvm.internal.r.d(asLong);
        long longValue = asLong.longValue();
        kotlin.jvm.internal.r.d(asLong2);
        long longValue2 = asLong2.longValue();
        kotlin.jvm.internal.r.d(asLong3);
        long longValue3 = asLong3.longValue();
        kotlin.jvm.internal.r.d(asLong4);
        return new C0933j(intValue, asString, asString2, intValue2, longValue, longValue2, longValue3, asLong4.longValue());
    }

    @Override // com.inmobi.media.R1
    public final ContentValues b(Object obj) {
        C0933j adAsset = (C0933j) obj;
        kotlin.jvm.internal.r.g(adAsset, "adAsset");
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(adAsset.f22590a));
        contentValues.put("url", adAsset.f22591b);
        contentValues.put("disk_uri", adAsset.f22592c);
        contentValues.put("pending_attempts", Integer.valueOf(adAsset.f22593d));
        contentValues.put("ts", String.valueOf(adAsset.f22594e));
        contentValues.put("created_ts", String.valueOf(adAsset.f22595f));
        contentValues.put(BoxRealTimeServer.FIELD_TTL, String.valueOf(adAsset.f22596g));
        contentValues.put("soft_ttl", String.valueOf(adAsset.f22597h));
        return contentValues;
    }

    public final ArrayList a() {
        ArrayList a10 = R1.a(this, null, null, null, null, "created_ts DESC ", null, 47);
        ArrayList arrayList = new ArrayList();
        for (Object obj : a10) {
            C0933j c0933j = (C0933j) obj;
            if (c0933j != null && c0933j.a()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C0933j c0933j2 = (C0933j) it2.next();
            if (c0933j2 != null) {
                arrayList2.add(c0933j2);
            }
        }
        return arrayList2;
    }

    public final ArrayList b() {
        ArrayList a10 = R1.a(this, null, null, null, null, "ts ASC ", null, 47);
        ArrayList arrayList = new ArrayList();
        for (Object obj : a10) {
            C0933j c0933j = (C0933j) obj;
            if (c0933j != null && !c0933j.a()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C0933j c0933j2 = (C0933j) it2.next();
            if (c0933j2 != null) {
                arrayList2.add(c0933j2);
            }
        }
        return arrayList2;
    }

    public final C0933j a(String remoteUrl) {
        kotlin.jvm.internal.r.g(remoteUrl, "remoteUrl");
        ArrayList a10 = R1.a(this, "url=? ", new String[]{remoteUrl}, null, null, "created_ts DESC ", 1, 12);
        if (a10.isEmpty()) {
            return null;
        }
        return (C0933j) a10.get(0);
    }

    public final C0933j b(String remoteUrl) {
        kotlin.jvm.internal.r.g(remoteUrl, "remoteUrl");
        ArrayList a10 = R1.a(this, "url=? ", new String[]{remoteUrl}, null, null, "created_ts DESC ", 1, 12);
        if (a10.isEmpty()) {
            return null;
        }
        return (C0933j) a10.get(0);
    }

    public final void a(C0933j asset) {
        kotlin.jvm.internal.r.g(asset, "asset");
        b(asset, "url = ?", new String[]{asset.f22591b.toString()});
    }
}
