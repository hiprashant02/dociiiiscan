package com.iab.omid.library.vungle.walking;

import android.view.View;
import android.view.ViewParent;
import com.iab.omid.library.vungle.internal.e;
import com.iab.omid.library.vungle.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<View, String> f21187a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<View, C0398a> f21188b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, View> f21189c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private final HashSet<View> f21190d = new HashSet<>();

    /* renamed from: e  reason: collision with root package name */
    private final HashSet<String> f21191e = new HashSet<>();

    /* renamed from: f  reason: collision with root package name */
    private final HashSet<String> f21192f = new HashSet<>();

    /* renamed from: g  reason: collision with root package name */
    private final HashMap<String, String> f21193g = new HashMap<>();

    /* renamed from: h  reason: collision with root package name */
    private final HashSet<String> f21194h = new HashSet<>();

    /* renamed from: i  reason: collision with root package name */
    private final Map<View, Boolean> f21195i = new WeakHashMap();

    /* renamed from: j  reason: collision with root package name */
    private boolean f21196j;

    /* renamed from: com.iab.omid.library.vungle.walking.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0398a {

        /* renamed from: a  reason: collision with root package name */
        private final e f21197a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<String> f21198b = new ArrayList<>();

        public C0398a(e eVar, String str) {
            this.f21197a = eVar;
            a(str);
        }

        public e a() {
            return this.f21197a;
        }

        public ArrayList<String> b() {
            return this.f21198b;
        }

        public void a(String str) {
            this.f21198b.add(str);
        }
    }

    public View a(String str) {
        return this.f21189c.get(str);
    }

    public C0398a b(View view) {
        C0398a c0398a = this.f21188b.get(view);
        if (c0398a != null) {
            this.f21188b.remove(view);
        }
        return c0398a;
    }

    public String c(View view) {
        if (this.f21187a.size() == 0) {
            return null;
        }
        String str = this.f21187a.get(view);
        if (str != null) {
            this.f21187a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        return this.f21190d.contains(view) ? c.PARENT_VIEW : this.f21196j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.vungle.internal.c c10 = com.iab.omid.library.vungle.internal.c.c();
        if (c10 != null) {
            for (com.iab.omid.library.vungle.adsession.a aVar : c10.a()) {
                View e10 = aVar.e();
                if (aVar.h()) {
                    String c11 = aVar.c();
                    if (e10 != null) {
                        boolean e11 = h.e(e10);
                        if (e11) {
                            this.f21194h.add(c11);
                        }
                        String a10 = a(e10, e11);
                        if (a10 == null) {
                            this.f21191e.add(c11);
                            this.f21187a.put(e10, c11);
                            a(aVar);
                        } else if (a10 != "noWindowFocus") {
                            this.f21192f.add(c11);
                            this.f21189c.put(c11, e10);
                            this.f21193g.put(c11, a10);
                        }
                    } else {
                        this.f21192f.add(c11);
                        this.f21193g.put(c11, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.f21195i.remove(view);
            return Boolean.FALSE;
        } else if (this.f21195i.containsKey(view)) {
            return this.f21195i.get(view);
        } else {
            Map<View, Boolean> map = this.f21195i;
            Boolean bool = Boolean.FALSE;
            map.put(view, bool);
            return bool;
        }
    }

    public String b(String str) {
        return this.f21193g.get(str);
    }

    public HashSet<String> c() {
        return this.f21191e;
    }

    public void d() {
        this.f21196j = true;
    }

    public boolean e(View view) {
        if (this.f21195i.containsKey(view)) {
            this.f21195i.put(view, Boolean.TRUE);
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
                this.f21190d.addAll(hashSet);
                return null;
            }
            return "noWindowFocus";
        }
        return "notAttached";
    }

    public HashSet<String> b() {
        return this.f21192f;
    }

    public boolean c(String str) {
        return this.f21194h.contains(str);
    }

    public void a() {
        this.f21187a.clear();
        this.f21188b.clear();
        this.f21189c.clear();
        this.f21190d.clear();
        this.f21191e.clear();
        this.f21192f.clear();
        this.f21193g.clear();
        this.f21196j = false;
        this.f21194h.clear();
    }

    private void a(com.iab.omid.library.vungle.adsession.a aVar) {
        for (e eVar : aVar.f()) {
            a(eVar, aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.vungle.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0398a c0398a = this.f21188b.get(view);
        if (c0398a != null) {
            c0398a.a(aVar.c());
        } else {
            this.f21188b.put(view, new C0398a(eVar, aVar.c()));
        }
    }
}
