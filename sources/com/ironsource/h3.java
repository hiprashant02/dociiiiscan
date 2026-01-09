package com.ironsource;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
/* loaded from: classes4.dex */
public final class h3 implements gt<JSONArray> {

    /* renamed from: a  reason: collision with root package name */
    private final List<g3> f24625a = new ArrayList();

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f24626a;

        static {
            int[] iArr = new int[ft.values().length];
            try {
                iArr[ft.FullHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ft.CurrentlyLoadedAds.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f24626a = iArr;
        }
    }

    private final List<g3> b() {
        List<g3> list = this.f24625a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((g3) obj).e() != dt.LoadRequest) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<g3> a() {
        int t10;
        Set m02;
        List<g3> list = this.f24625a;
        ArrayList<g3> arrayList = new ArrayList();
        Iterator<T> it2 = list.iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            g3 g3Var = (g3) next;
            if ((g3Var.e() == dt.LoadSuccess || g3Var.e() == dt.LoadRequest) ? false : false) {
                arrayList.add(next);
            }
        }
        t10 = yj.s.t(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(t10);
        for (g3 g3Var2 : arrayList) {
            arrayList2.add(g3Var2.a());
        }
        m02 = yj.z.m0(arrayList2);
        List<g3> list2 = this.f24625a;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list2) {
            g3 g3Var3 = (g3) obj;
            if (g3Var3.e() == dt.LoadSuccess && !m02.contains(g3Var3.a())) {
                arrayList3.add(obj);
            }
        }
        return arrayList3;
    }

    @Override // com.ironsource.xe
    /* renamed from: b */
    public JSONArray a(ft mode) {
        int t10;
        int t11;
        kotlin.jvm.internal.r.g(mode, "mode");
        int i10 = a.f24626a[mode.ordinal()];
        if (i10 == 1) {
            List<g3> b10 = b();
            t10 = yj.s.t(b10, 10);
            ArrayList arrayList = new ArrayList(t10);
            for (g3 g3Var : b10) {
                arrayList.add(g3Var.d());
            }
            return new JSONArray((Collection) arrayList);
        } else if (i10 == 2) {
            List<g3> a10 = a();
            t11 = yj.s.t(a10, 10);
            ArrayList arrayList2 = new ArrayList(t11);
            for (g3 g3Var2 : a10) {
                arrayList2.add(g3Var2.c());
            }
            return new JSONArray((Collection) arrayList2);
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final void a(g3 event) {
        kotlin.jvm.internal.r.g(event, "event");
        this.f24625a.add(event);
    }
}
