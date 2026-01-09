package com.cv.lufick.common.helper;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: RememberSelectionOrderSelectionListener.java */
/* loaded from: classes2.dex */
public class n3 implements sg.o {

    /* renamed from: a  reason: collision with root package name */
    private LinkedHashMap<Long, sg.l> f13537a = new LinkedHashMap<>();

    @Override // sg.o
    public void a(sg.l lVar, boolean z10) {
        if (lVar == null) {
            return;
        }
        if (z10) {
            this.f13537a.put(Long.valueOf(lVar.getIdentifier()), lVar);
        } else {
            this.f13537a.remove(Long.valueOf(lVar.getIdentifier()));
        }
    }

    public <V> ArrayList<V> b(Class<V> cls, ug.a<com.mikepenz.fastadapter.items.a> aVar) {
        ArrayList<V> arrayList = new ArrayList<>();
        try {
            for (Map.Entry<Long, sg.l> entry : this.f13537a.entrySet()) {
                sg.l value = entry.getValue();
                if (value != null && cls.isInstance(value)) {
                    arrayList.add(cls.cast(value));
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return arrayList;
    }

    public <V> ArrayList<V> c(Class<V> cls, ug.a<com.mikepenz.fastadapter.items.a> aVar) {
        ArrayList<V> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < aVar.I0().size(); i10++) {
            try {
                if (aVar.I0().get(i10).isSelected()) {
                    arrayList.add(cls.cast(aVar.G0(i10)));
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
        return arrayList;
    }
}
