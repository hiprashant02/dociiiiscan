package com.iab.omid.library.inmobi.walking;

import android.view.View;
import android.view.ViewParent;
import com.iab.omid.library.inmobi.internal.e;
import com.iab.omid.library.inmobi.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<View, String> f20917a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<View, C0390a> f20918b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, View> f20919c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private final HashSet<View> f20920d = new HashSet<>();

    /* renamed from: e  reason: collision with root package name */
    private final HashSet<String> f20921e = new HashSet<>();

    /* renamed from: f  reason: collision with root package name */
    private final HashSet<String> f20922f = new HashSet<>();

    /* renamed from: g  reason: collision with root package name */
    private final HashMap<String, String> f20923g = new HashMap<>();

    /* renamed from: h  reason: collision with root package name */
    private final HashSet<String> f20924h = new HashSet<>();

    /* renamed from: i  reason: collision with root package name */
    private final Map<View, Boolean> f20925i = new WeakHashMap();

    /* renamed from: j  reason: collision with root package name */
    private boolean f20926j;

    /* renamed from: com.iab.omid.library.inmobi.walking.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0390a {

        /* renamed from: a  reason: collision with root package name */
        private final e f20927a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<String> f20928b = new ArrayList<>();

        public C0390a(e eVar, String str) {
            this.f20927a = eVar;
            a(str);
        }

        public e a() {
            return this.f20927a;
        }

        public ArrayList<String> b() {
            return this.f20928b;
        }

        public void a(String str) {
            this.f20928b.add(str);
        }
    }

    public View a(String str) {
        return this.f20919c.get(str);
    }

    public C0390a b(View view) {
        C0390a c0390a = this.f20918b.get(view);
        if (c0390a != null) {
            this.f20918b.remove(view);
        }
        return c0390a;
    }

    public String c(View view) {
        if (this.f20917a.size() == 0) {
            return null;
        }
        String str = this.f20917a.get(view);
        if (str != null) {
            this.f20917a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        return this.f20920d.contains(view) ? c.PARENT_VIEW : this.f20926j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.inmobi.internal.c c10 = com.iab.omid.library.inmobi.internal.c.c();
        if (c10 != null) {
            for (com.iab.omid.library.inmobi.adsession.a aVar : c10.a()) {
                View c11 = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (c11 != null) {
                        boolean e10 = h.e(c11);
                        if (e10) {
                            this.f20924h.add(adSessionId);
                        }
                        String a10 = a(c11, e10);
                        if (a10 == null) {
                            this.f20921e.add(adSessionId);
                            this.f20917a.put(c11, adSessionId);
                            a(aVar);
                        } else if (a10 != "noWindowFocus") {
                            this.f20922f.add(adSessionId);
                            this.f20919c.put(adSessionId, c11);
                            this.f20923g.put(adSessionId, a10);
                        }
                    } else {
                        this.f20922f.add(adSessionId);
                        this.f20923g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.f20925i.remove(view);
            return Boolean.FALSE;
        } else if (this.f20925i.containsKey(view)) {
            return this.f20925i.get(view);
        } else {
            Map<View, Boolean> map = this.f20925i;
            Boolean bool = Boolean.FALSE;
            map.put(view, bool);
            return bool;
        }
    }

    public String b(String str) {
        return this.f20923g.get(str);
    }

    public HashSet<String> c() {
        return this.f20921e;
    }

    public void d() {
        this.f20926j = true;
    }

    public boolean e(View view) {
        if (this.f20925i.containsKey(view)) {
            this.f20925i.put(view, Boolean.TRUE);
            return false;
        }
        return true;
    }

    private String a(View view, boolean z10) {
        if (view.isAttachedToWindow()) {
            if (!a(view).booleanValue() || z10) {
                HashSet hashSet = new HashSet();
                while (view != null) {
                    String a10 = h.a(view);
                    if (a10 != null) {
                        return a10;
                    }
                    hashSet.add(view);
                    ViewParent parent = view.getParent();
                    view = parent instanceof View ? (View) parent : null;
                }
                this.f20920d.addAll(hashSet);
                return null;
            }
            return "noWindowFocus";
        }
        return "notAttached";
    }

    public HashSet<String> b() {
        return this.f20922f;
    }

    public boolean c(String str) {
        return this.f20924h.contains(str);
    }

    public void a() {
        this.f20917a.clear();
        this.f20918b.clear();
        this.f20919c.clear();
        this.f20920d.clear();
        this.f20921e.clear();
        this.f20922f.clear();
        this.f20923g.clear();
        this.f20926j = false;
        this.f20924h.clear();
    }

    private void a(com.iab.omid.library.inmobi.adsession.a aVar) {
        for (e eVar : aVar.d()) {
            a(eVar, aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.inmobi.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0390a c0390a = this.f20918b.get(view);
        if (c0390a != null) {
            c0390a.a(aVar.getAdSessionId());
        } else {
            this.f20918b.put(view, new C0390a(eVar, aVar.getAdSessionId()));
        }
    }
}
