package com.cv.docscanner.common;

import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.helper.q3;
import g5.t0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
/* compiled from: AppMainTagsUI.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    AppMainActivity f11992a;

    /* renamed from: b  reason: collision with root package name */
    p4.h f11993b;

    public a(AppMainActivity appMainActivity) {
        this.f11992a = appMainActivity;
    }

    public boolean a(List<com.mikepenz.fastadapter.items.a> list) {
        if (com.cv.lufick.common.helper.c.d().f().d("tag_item_key", q3.a(R.bool.tab_visibility_dv).booleanValue())) {
            if (this.f11993b == null) {
                this.f11993b = new p4.h(this);
            }
            list.add(this.f11993b);
            return true;
        }
        return false;
    }

    public List<com.mikepenz.fastadapter.items.a> b(List<com.mikepenz.fastadapter.items.a> list) {
        if (!c()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        HashSet<Long> n10 = n6.g.n(s6.a.f52285a.f13850a);
        int i10 = 0;
        h hVar = null;
        h hVar2 = null;
        int i11 = 0;
        for (com.mikepenz.fastadapter.items.a aVar : list) {
            if (aVar instanceof com.cv.lufick.common.model.e) {
                if (n10.contains(Long.valueOf(((com.cv.lufick.common.model.e) aVar).i()))) {
                    arrayList.add(aVar);
                    i10++;
                }
            } else if (aVar instanceof com.cv.lufick.common.model.q) {
                if (n10.contains(Long.valueOf(((com.cv.lufick.common.model.q) aVar).A()))) {
                    arrayList.add(aVar);
                    i11++;
                }
            } else {
                if (aVar instanceof h) {
                    h hVar3 = (h) aVar;
                    if (hVar3.h().equals("Folders")) {
                        hVar = hVar3;
                    } else if (hVar3.h().equals("Documents")) {
                        hVar2 = hVar3;
                    }
                }
                arrayList.add(aVar);
            }
        }
        if (i10 == 0) {
            int indexOf = arrayList.indexOf(hVar);
            if (indexOf != -1) {
                arrayList.remove(indexOf);
            }
        } else {
            hVar.j(i10);
        }
        if (i11 == 0) {
            int indexOf2 = arrayList.indexOf(hVar2);
            if (indexOf2 != -1) {
                arrayList.remove(indexOf2);
            }
        } else {
            hVar2.j(i11);
        }
        return arrayList;
    }

    public boolean c() {
        com.cv.lufick.common.model.f fVar = s6.a.f52285a;
        if (fVar != null && fVar.f13850a != 0) {
            return true;
        }
        return false;
    }

    public void d() {
        p4.h hVar = this.f11993b;
        if (hVar != null) {
            hVar.i();
        }
    }

    public void e(com.cv.lufick.common.model.f fVar) {
        s6.a.f52285a = fVar;
        t0 t0Var = this.f11992a.f11092s;
        if (t0Var != null) {
            t0Var.f();
        }
        this.f11992a.h0();
    }

    public void f() {
        String e10;
        if (c()) {
            long j10 = s6.a.f52285a.f13850a;
            if (j10 == 1) {
                e10 = q3.e(R.string.recent_tag_subtitle);
            } else if (j10 == 2) {
                e10 = q3.e(R.string.favourite_tag_subtitle);
            } else {
                e10 = q3.e(R.string.other_tag_subtitle);
            }
            this.f11992a.o0(s6.a.f52285a.a(), e10);
        }
    }
}
