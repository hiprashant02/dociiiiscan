package com.inmobi.media;

import android.content.Context;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
/* renamed from: com.inmobi.media.e4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0863e4 extends R1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0863e4(String tableName, String tableSchema) {
        super(tableName, tableSchema);
        kotlin.jvm.internal.r.g(tableName, "tableName");
        kotlin.jvm.internal.r.g(tableSchema, "tableSchema");
    }

    public final void a(ArrayList eventIdList) {
        kotlin.jvm.internal.r.g(eventIdList, "eventIdList");
        if (eventIdList.isEmpty()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int size = eventIdList.size() - 1;
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(eventIdList.get(i10));
            sb2.append(SchemaConstants.SEPARATOR_COMMA);
        }
        sb2.append(eventIdList.get(eventIdList.size() - 1));
        a("id IN (" + ((Object) sb2) + ')', null);
        kotlin.jvm.internal.r.f("e4", "TAG");
    }

    public final ArrayList b(int i10) {
        kotlin.jvm.internal.r.f("e4", "TAG");
        ArrayList<S1> a10 = R1.a(this, null, null, null, null, "ts ASC", Integer.valueOf(i10), 15);
        ArrayList arrayList = new ArrayList();
        for (S1 s12 : a10) {
            if (s12 != null) {
                arrayList.add(s12);
            }
        }
        return arrayList;
    }

    public final void a(long j10) {
        Context d10 = Kb.d();
        if (d10 != null) {
            ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
            C0865e6.a(AbstractC0850d6.a(d10, "batch_processing_info"), this.f21921a.concat("_last_batch_process"), j10, false, 4, (Object) null);
        }
    }

    public final void a(int i10) {
        ArrayList<S1> a10 = R1.a(this, null, null, null, null, "ts ASC", Integer.valueOf(i10), 15);
        ArrayList arrayList = new ArrayList();
        for (S1 s12 : a10) {
            kotlin.jvm.internal.r.f("e4", "TAG");
            arrayList.add(s12 != null ? Integer.valueOf(s12.f21955c) : null);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            if (num != null) {
                arrayList2.add(num);
            }
        }
        a(arrayList2);
    }
}
