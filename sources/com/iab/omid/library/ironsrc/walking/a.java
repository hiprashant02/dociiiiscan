package com.iab.omid.library.ironsrc.walking;

import android.view.View;
import android.view.ViewParent;
import com.iab.omid.library.ironsrc.internal.e;
import com.iab.omid.library.ironsrc.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<View, String> f21052a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<View, C0394a> f21053b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, View> f21054c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private final HashSet<View> f21055d = new HashSet<>();

    /* renamed from: e  reason: collision with root package name */
    private final HashSet<String> f21056e = new HashSet<>();

    /* renamed from: f  reason: collision with root package name */
    private final HashSet<String> f21057f = new HashSet<>();

    /* renamed from: g  reason: collision with root package name */
    private final HashMap<String, String> f21058g = new HashMap<>();

    /* renamed from: h  reason: collision with root package name */
    private final HashSet<String> f21059h = new HashSet<>();

    /* renamed from: i  reason: collision with root package name */
    private final Map<View, Boolean> f21060i = new WeakHashMap();

    /* renamed from: j  reason: collision with root package name */
    private boolean f21061j;

    /* renamed from: com.iab.omid.library.ironsrc.walking.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0394a {

        /* renamed from: a  reason: collision with root package name */
        private final e f21062a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<String> f21063b = new ArrayList<>();

        public C0394a(e eVar, String str) {
            this.f21062a = eVar;
            a(str);
        }

        public e a() {
            return this.f21062a;
        }

        public ArrayList<String> b() {
            return this.f21063b;
        }

        public void a(String str) {
            this.f21063b.add(str);
        }
    }

    public View a(String str) {
        return this.f21054c.get(str);
    }

    public C0394a b(View view) {
        C0394a c0394a = this.f21053b.get(view);
        if (c0394a != null) {
            this.f21053b.remove(view);
        }
        return c0394a;
    }

    public String c(View view) {
        if (this.f21052a.size() == 0) {
            return null;
        }
        String str = this.f21052a.get(view);
        if (str != null) {
            this.f21052a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        return this.f21055d.contains(view) ? c.PARENT_VIEW : this.f21061j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.ironsrc.internal.c c10 = com.iab.omid.library.ironsrc.internal.c.c();
        if (c10 != null) {
            for (com.iab.omid.library.ironsrc.adsession.a aVar : c10.a()) {
                View c11 = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (c11 != null) {
                        boolean e10 = h.e(c11);
                        if (e10) {
                            this.f21059h.add(adSessionId);
                        }
                        String a10 = a(c11, e10);
                        if (a10 == null) {
                            this.f21056e.add(adSessionId);
                            this.f21052a.put(c11, adSessionId);
                            a(aVar);
                        } else if (a10 != "noWindowFocus") {
                            this.f21057f.add(adSessionId);
                            this.f21054c.put(adSessionId, c11);
                            this.f21058g.put(adSessionId, a10);
                        }
                    } else {
                        this.f21057f.add(adSessionId);
                        this.f21058g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.f21060i.remove(view);
            return Boolean.FALSE;
        } else if (this.f21060i.containsKey(view)) {
            return this.f21060i.get(view);
        } else {
            Map<View, Boolean> map = this.f21060i;
            Boolean bool = Boolean.FALSE;
            map.put(view, bool);
            return bool;
        }
    }

    public String b(String str) {
        return this.f21058g.get(str);
    }

    public HashSet<String> c() {
        return this.f21056e;
    }

    public void d() {
        this.f21061j = true;
    }

    public boolean e(View view) {
        if (this.f21060i.containsKey(view)) {
            this.f21060i.put(view, Boolean.TRUE);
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
                this.f21055d.addAll(hashSet);
                return null;
            }
            return "noWindowFocus";
        }
        return "notAttached";
    }

    public HashSet<String> b() {
        return this.f21057f;
    }

    public boolean c(String str) {
        return this.f21059h.contains(str);
    }

    public void a() {
        this.f21052a.clear();
        this.f21053b.clear();
        this.f21054c.clear();
        this.f21055d.clear();
        this.f21056e.clear();
        this.f21057f.clear();
        this.f21058g.clear();
        this.f21061j = false;
        this.f21059h.clear();
    }

    private void a(com.iab.omid.library.ironsrc.adsession.a aVar) {
        for (e eVar : aVar.d()) {
            a(eVar, aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.ironsrc.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0394a c0394a = this.f21053b.get(view);
        if (c0394a != null) {
            c0394a.a(aVar.getAdSessionId());
        } else {
            this.f21053b.put(view, new C0394a(eVar, aVar.getAdSessionId()));
        }
    }
}
