package com.ironsource;

import com.ironsource.q9;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class i3 implements q3 {

    /* renamed from: a  reason: collision with root package name */
    private final l3 f24737a;

    /* renamed from: b  reason: collision with root package name */
    private final sf f24738b;

    /* renamed from: c  reason: collision with root package name */
    private final mm<Integer, Integer> f24739c;

    /* renamed from: d  reason: collision with root package name */
    private final q9 f24740d;

    /* renamed from: e  reason: collision with root package name */
    private List<n3> f24741e;

    public i3(l3 eventBaseData, sf eventsManager, mm<Integer, Integer> eventsMapper, q9 currentTimeProvider) {
        kotlin.jvm.internal.r.g(eventBaseData, "eventBaseData");
        kotlin.jvm.internal.r.g(eventsManager, "eventsManager");
        kotlin.jvm.internal.r.g(eventsMapper, "eventsMapper");
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        this.f24737a = eventBaseData;
        this.f24738b = eventsManager;
        this.f24739c = eventsMapper;
        this.f24740d = currentTimeProvider;
        this.f24741e = new ArrayList();
    }

    @Override // com.ironsource.q3
    public void a() {
        this.f24741e.clear();
    }

    public final List<n3> b() {
        return this.f24741e;
    }

    public /* synthetic */ i3(l3 l3Var, sf sfVar, mm mmVar, q9 q9Var, int i10, kotlin.jvm.internal.j jVar) {
        this(l3Var, sfVar, mmVar, (i10 & 8) != 0 ? new q9.a() : q9Var);
    }

    private final JSONObject b(List<? extends n3> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (n3 n3Var : list) {
            n3Var.a(linkedHashMap);
        }
        return new JSONObject(linkedHashMap);
    }

    @Override // com.ironsource.q3
    public void a(int i10, List<n3> arrayList) {
        kotlin.jvm.internal.r.g(arrayList, "arrayList");
        try {
            for (n3 n3Var : this.f24737a.a()) {
                arrayList.add(n3Var);
            }
            for (n3 n3Var2 : this.f24741e) {
                arrayList.add(n3Var2);
            }
            this.f24738b.a(new zb(this.f24739c.a(Integer.valueOf(i10)).intValue(), this.f24740d.a(), b(arrayList)));
        } catch (Exception e10) {
            o9.d().a(e10);
            System.out.println((Object) ("LogRemote | Exception: " + e10.getMessage()));
        }
    }

    public final void a(List<n3> list) {
        kotlin.jvm.internal.r.g(list, "<set-?>");
        this.f24741e = list;
    }

    @Override // com.ironsource.q3
    public void a(n3... analyticsEventEntity) {
        kotlin.jvm.internal.r.g(analyticsEventEntity, "analyticsEventEntity");
        for (n3 n3Var : analyticsEventEntity) {
            this.f24741e.add(n3Var);
        }
    }
}
