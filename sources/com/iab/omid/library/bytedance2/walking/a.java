package com.iab.omid.library.bytedance2.walking;

import android.view.View;
import android.view.ViewParent;
import com.iab.omid.library.bytedance2.internal.e;
import com.iab.omid.library.bytedance2.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<View, String> f20783a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<View, C0386a> f20784b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, View> f20785c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private final HashSet<View> f20786d = new HashSet<>();

    /* renamed from: e  reason: collision with root package name */
    private final HashSet<String> f20787e = new HashSet<>();

    /* renamed from: f  reason: collision with root package name */
    private final HashSet<String> f20788f = new HashSet<>();

    /* renamed from: g  reason: collision with root package name */
    private final HashMap<String, String> f20789g = new HashMap<>();

    /* renamed from: h  reason: collision with root package name */
    private final Map<View, Boolean> f20790h = new WeakHashMap();

    /* renamed from: i  reason: collision with root package name */
    private boolean f20791i;

    /* renamed from: com.iab.omid.library.bytedance2.walking.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0386a {

        /* renamed from: a  reason: collision with root package name */
        private final e f20792a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<String> f20793b = new ArrayList<>();

        public C0386a(e eVar, String str) {
            this.f20792a = eVar;
            a(str);
        }

        public e a() {
            return this.f20792a;
        }

        public ArrayList<String> b() {
            return this.f20793b;
        }

        public void a(String str) {
            this.f20793b.add(str);
        }
    }

    private Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.f20790h.remove(view);
            return Boolean.FALSE;
        } else if (this.f20790h.containsKey(view)) {
            return this.f20790h.get(view);
        } else {
            Map<View, Boolean> map = this.f20790h;
            Boolean bool = Boolean.FALSE;
            map.put(view, bool);
            return bool;
        }
    }

    public View a(String str) {
        return this.f20785c.get(str);
    }

    public C0386a c(View view) {
        C0386a c0386a = this.f20784b.get(view);
        if (c0386a != null) {
            this.f20784b.remove(view);
        }
        return c0386a;
    }

    public String d(View view) {
        if (this.f20783a.size() == 0) {
            return null;
        }
        String str = this.f20783a.get(view);
        if (str != null) {
            this.f20783a.remove(view);
        }
        return str;
    }

    public c e(View view) {
        return this.f20786d.contains(view) ? c.PARENT_VIEW : this.f20791i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public boolean f(View view) {
        if (this.f20790h.containsKey(view)) {
            this.f20790h.put(view, Boolean.TRUE);
            return false;
        }
        return true;
    }

    private String a(View view) {
        if (view.isAttachedToWindow()) {
            if (b(view).booleanValue()) {
                return "noWindowFocus";
            }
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
            this.f20786d.addAll(hashSet);
            return null;
        }
        return "notAttached";
    }

    public String b(String str) {
        return this.f20789g.get(str);
    }

    public HashSet<String> c() {
        return this.f20787e;
    }

    public void d() {
        this.f20791i = true;
    }

    public void e() {
        com.iab.omid.library.bytedance2.internal.c c10 = com.iab.omid.library.bytedance2.internal.c.c();
        if (c10 != null) {
            for (com.iab.omid.library.bytedance2.adsession.a aVar : c10.a()) {
                View c11 = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (c11 != null) {
                        String a10 = a(c11);
                        if (a10 == null) {
                            this.f20787e.add(adSessionId);
                            this.f20783a.put(c11, adSessionId);
                            a(aVar);
                        } else if (a10 != "noWindowFocus") {
                            this.f20788f.add(adSessionId);
                            this.f20785c.put(adSessionId, c11);
                            this.f20789g.put(adSessionId, a10);
                        }
                    } else {
                        this.f20788f.add(adSessionId);
                        this.f20789g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public void a() {
        this.f20783a.clear();
        this.f20784b.clear();
        this.f20785c.clear();
        this.f20786d.clear();
        this.f20787e.clear();
        this.f20788f.clear();
        this.f20789g.clear();
        this.f20791i = false;
    }

    public HashSet<String> b() {
        return this.f20788f;
    }

    private void a(com.iab.omid.library.bytedance2.adsession.a aVar) {
        for (e eVar : aVar.d()) {
            a(eVar, aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.bytedance2.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0386a c0386a = this.f20784b.get(view);
        if (c0386a != null) {
            c0386a.a(aVar.getAdSessionId());
        } else {
            this.f20784b.put(view, new C0386a(eVar, aVar.getAdSessionId()));
        }
    }
}
