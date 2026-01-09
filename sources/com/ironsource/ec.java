package com.ironsource;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public final class ec {

    /* renamed from: a  reason: collision with root package name */
    private String f24105a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f24106b;

    /* renamed from: c  reason: collision with root package name */
    private String f24107c;

    /* renamed from: d  reason: collision with root package name */
    private wf f24108d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f24109e;

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<Pair<String, String>> f24110f;

    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f24111a;

        /* renamed from: d  reason: collision with root package name */
        private wf f24114d;

        /* renamed from: b  reason: collision with root package name */
        private boolean f24112b = false;

        /* renamed from: c  reason: collision with root package name */
        private String f24113c = "POST";

        /* renamed from: e  reason: collision with root package name */
        private boolean f24115e = false;

        /* renamed from: f  reason: collision with root package name */
        private ArrayList<Pair<String, String>> f24116f = new ArrayList<>();

        public a(String str) {
            this.f24111a = "";
            if (str != null && !str.isEmpty()) {
                this.f24111a = str;
            }
        }

        public a a(Pair<String, String> pair) {
            this.f24116f.add(pair);
            return this;
        }

        public a b() {
            this.f24113c = "GET";
            return this;
        }

        public a c() {
            this.f24113c = "POST";
            return this;
        }

        public a a(wf wfVar) {
            this.f24114d = wfVar;
            return this;
        }

        public a b(boolean z10) {
            this.f24112b = z10;
            return this;
        }

        public a a(List<Pair<String, String>> list) {
            this.f24116f.addAll(list);
            return this;
        }

        public a a(boolean z10) {
            this.f24115e = z10;
            return this;
        }

        public ec a() {
            return new ec(this);
        }
    }

    ec(a aVar) {
        this.f24109e = false;
        this.f24105a = aVar.f24111a;
        this.f24106b = aVar.f24112b;
        this.f24107c = aVar.f24113c;
        this.f24108d = aVar.f24114d;
        this.f24109e = aVar.f24115e;
        if (aVar.f24116f != null) {
            this.f24110f = new ArrayList<>(aVar.f24116f);
        }
    }

    public boolean a() {
        return this.f24106b;
    }

    public String b() {
        return this.f24105a;
    }

    public wf c() {
        return this.f24108d;
    }

    public ArrayList<Pair<String, String>> d() {
        return new ArrayList<>(this.f24110f);
    }

    public String e() {
        return this.f24107c;
    }

    public boolean f() {
        return this.f24109e;
    }
}
