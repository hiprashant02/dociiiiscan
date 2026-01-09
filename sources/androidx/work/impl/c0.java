package androidx.work.impl;

import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* compiled from: WorkContinuationImpl.java */
/* loaded from: classes.dex */
public class c0 extends androidx.work.v {

    /* renamed from: j  reason: collision with root package name */
    private static final String f7117j = androidx.work.n.i("WorkContinuationImpl");

    /* renamed from: a  reason: collision with root package name */
    private final p0 f7118a;

    /* renamed from: b  reason: collision with root package name */
    private final String f7119b;

    /* renamed from: c  reason: collision with root package name */
    private final ExistingWorkPolicy f7120c;

    /* renamed from: d  reason: collision with root package name */
    private final List<? extends androidx.work.w> f7121d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f7122e;

    /* renamed from: f  reason: collision with root package name */
    private final List<String> f7123f;

    /* renamed from: g  reason: collision with root package name */
    private final List<c0> f7124g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f7125h;

    /* renamed from: i  reason: collision with root package name */
    private androidx.work.q f7126i;

    public c0(p0 p0Var, List<? extends androidx.work.w> list) {
        this(p0Var, null, ExistingWorkPolicy.KEEP, list, null);
    }

    private static boolean i(c0 c0Var, Set<String> set) {
        set.addAll(c0Var.c());
        Set<String> l10 = l(c0Var);
        for (String str : set) {
            if (l10.contains(str)) {
                return true;
            }
        }
        List<c0> e10 = c0Var.e();
        if (e10 != null && !e10.isEmpty()) {
            for (c0 c0Var2 : e10) {
                if (i(c0Var2, set)) {
                    return true;
                }
            }
        }
        set.removeAll(c0Var.c());
        return false;
    }

    public static Set<String> l(c0 c0Var) {
        HashSet hashSet = new HashSet();
        List<c0> e10 = c0Var.e();
        if (e10 != null && !e10.isEmpty()) {
            for (c0 c0Var2 : e10) {
                hashSet.addAll(c0Var2.c());
            }
        }
        return hashSet;
    }

    public androidx.work.q a() {
        if (!this.f7125h) {
            j2.d dVar = new j2.d(this);
            this.f7118a.v().d(dVar);
            this.f7126i = dVar.d();
        } else {
            androidx.work.n e10 = androidx.work.n.e();
            String str = f7117j;
            e10.k(str, "Already enqueued work ids (" + TextUtils.join(", ", this.f7122e) + ")");
        }
        return this.f7126i;
    }

    public ExistingWorkPolicy b() {
        return this.f7120c;
    }

    public List<String> c() {
        return this.f7122e;
    }

    public String d() {
        return this.f7119b;
    }

    public List<c0> e() {
        return this.f7124g;
    }

    public List<? extends androidx.work.w> f() {
        return this.f7121d;
    }

    public p0 g() {
        return this.f7118a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.f7125h;
    }

    public void k() {
        this.f7125h = true;
    }

    public c0(p0 p0Var, String str, ExistingWorkPolicy existingWorkPolicy, List<? extends androidx.work.w> list) {
        this(p0Var, str, existingWorkPolicy, list, null);
    }

    public c0(p0 p0Var, String str, ExistingWorkPolicy existingWorkPolicy, List<? extends androidx.work.w> list, List<c0> list2) {
        this.f7118a = p0Var;
        this.f7119b = str;
        this.f7120c = existingWorkPolicy;
        this.f7121d = list;
        this.f7124g = list2;
        this.f7122e = new ArrayList(list.size());
        this.f7123f = new ArrayList();
        if (list2 != null) {
            for (c0 c0Var : list2) {
                this.f7123f.addAll(c0Var.f7123f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (existingWorkPolicy == ExistingWorkPolicy.REPLACE && list.get(i10).d().g() != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String b10 = list.get(i10).b();
            this.f7122e.add(b10);
            this.f7123f.add(b10);
        }
    }
}
