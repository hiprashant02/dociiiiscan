package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.internal.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: CheckableGroup.java */
/* loaded from: classes3.dex */
public class a<T extends k<T>> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Integer, T> f17429a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Set<Integer> f17430b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private b f17431c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f17432d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f17433e;

    /* compiled from: CheckableGroup.java */
    /* renamed from: com.google.android.material.internal.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    class C0333a implements k.a<T> {
        C0333a() {
        }

        @Override // com.google.android.material.internal.k.a
        /* renamed from: b */
        public void a(T t10, boolean z10) {
            if (z10) {
                if (!a.this.g(t10)) {
                    return;
                }
            } else {
                a aVar = a.this;
                if (!aVar.r(t10, aVar.f17433e)) {
                    return;
                }
            }
            a.this.m();
        }
    }

    /* compiled from: CheckableGroup.java */
    /* loaded from: classes3.dex */
    public interface b {
        void a(Set<Integer> set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(k<T> kVar) {
        int id2 = kVar.getId();
        if (this.f17430b.contains(Integer.valueOf(id2))) {
            return false;
        }
        T t10 = this.f17429a.get(Integer.valueOf(k()));
        if (t10 != null) {
            r(t10, false);
        }
        boolean add = this.f17430b.add(Integer.valueOf(id2));
        if (!kVar.isChecked()) {
            kVar.setChecked(true);
        }
        return add;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        b bVar = this.f17431c;
        if (bVar != null) {
            bVar.a(i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(k<T> kVar, boolean z10) {
        int id2 = kVar.getId();
        if (!this.f17430b.contains(Integer.valueOf(id2))) {
            return false;
        }
        if (z10 && this.f17430b.size() == 1 && this.f17430b.contains(Integer.valueOf(id2))) {
            kVar.setChecked(true);
            return false;
        }
        boolean remove = this.f17430b.remove(Integer.valueOf(id2));
        if (kVar.isChecked()) {
            kVar.setChecked(false);
        }
        return remove;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e(T t10) {
        this.f17429a.put(Integer.valueOf(t10.getId()), t10);
        if (t10.isChecked()) {
            g(t10);
        }
        t10.setInternalOnCheckedChangeListener(new C0333a());
    }

    public void f(int i10) {
        T t10 = this.f17429a.get(Integer.valueOf(i10));
        if (t10 != null && g(t10)) {
            m();
        }
    }

    public void h() {
        boolean z10 = !this.f17430b.isEmpty();
        for (T t10 : this.f17429a.values()) {
            r(t10, false);
        }
        if (z10) {
            m();
        }
    }

    public Set<Integer> i() {
        return new HashSet(this.f17430b);
    }

    public List<Integer> j(ViewGroup viewGroup) {
        Set<Integer> i10 = i();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof k) && i10.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public int k() {
        if (this.f17432d && !this.f17430b.isEmpty()) {
            return this.f17430b.iterator().next().intValue();
        }
        return -1;
    }

    public boolean l() {
        return this.f17432d;
    }

    public void n(T t10) {
        t10.setInternalOnCheckedChangeListener(null);
        this.f17429a.remove(Integer.valueOf(t10.getId()));
        this.f17430b.remove(Integer.valueOf(t10.getId()));
    }

    public void o(b bVar) {
        this.f17431c = bVar;
    }

    public void p(boolean z10) {
        this.f17433e = z10;
    }

    public void q(boolean z10) {
        if (this.f17432d != z10) {
            this.f17432d = z10;
            h();
        }
    }
}
