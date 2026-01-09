package com.github.barteksc.pdfviewer;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import w9.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CacheManager.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final PriorityQueue<t9.b> f16237a;

    /* renamed from: b  reason: collision with root package name */
    private final PriorityQueue<t9.b> f16238b;

    /* renamed from: c  reason: collision with root package name */
    private final List<t9.b> f16239c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f16240d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private final a f16241e;

    /* compiled from: CacheManager.java */
    /* loaded from: classes2.dex */
    class a implements Comparator<t9.b> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(t9.b bVar, t9.b bVar2) {
            if (bVar.a() == bVar2.a()) {
                return 0;
            }
            if (bVar.a() > bVar2.a()) {
                return 1;
            }
            return -1;
        }
    }

    public c() {
        a aVar = new a();
        this.f16241e = aVar;
        this.f16238b = new PriorityQueue<>(a.C0737a.f54167a, aVar);
        this.f16237a = new PriorityQueue<>(a.C0737a.f54167a, aVar);
        this.f16239c = new ArrayList();
    }

    private void a(Collection<t9.b> collection, t9.b bVar) {
        for (t9.b bVar2 : collection) {
            if (bVar2.equals(bVar)) {
                bVar.d().recycle();
                return;
            }
        }
        collection.add(bVar);
    }

    private static t9.b e(PriorityQueue<t9.b> priorityQueue, t9.b bVar) {
        Iterator<t9.b> it2 = priorityQueue.iterator();
        while (it2.hasNext()) {
            t9.b next = it2.next();
            if (next.equals(bVar)) {
                return next;
            }
        }
        return null;
    }

    private void h() {
        synchronized (this.f16240d) {
            while (this.f16238b.size() + this.f16237a.size() >= a.C0737a.f54167a && !this.f16237a.isEmpty()) {
                this.f16237a.poll().d().recycle();
            }
            while (this.f16238b.size() + this.f16237a.size() >= a.C0737a.f54167a && !this.f16238b.isEmpty()) {
                this.f16238b.poll().d().recycle();
            }
        }
    }

    public void b(t9.b bVar) {
        synchronized (this.f16240d) {
            h();
            this.f16238b.offer(bVar);
        }
    }

    public void c(t9.b bVar) {
        synchronized (this.f16239c) {
            while (this.f16239c.size() >= a.C0737a.f54168b) {
                this.f16239c.remove(0).d().recycle();
            }
            a(this.f16239c, bVar);
        }
    }

    public boolean d(int i10, RectF rectF) {
        t9.b bVar = new t9.b(i10, null, rectF, true, 0);
        synchronized (this.f16239c) {
            for (t9.b bVar2 : this.f16239c) {
                if (bVar2.equals(bVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    public List<t9.b> f() {
        ArrayList arrayList;
        synchronized (this.f16240d) {
            arrayList = new ArrayList(this.f16237a);
            arrayList.addAll(this.f16238b);
        }
        return arrayList;
    }

    public List<t9.b> g() {
        List<t9.b> list;
        synchronized (this.f16239c) {
            list = this.f16239c;
        }
        return list;
    }

    public void i() {
        synchronized (this.f16240d) {
            this.f16237a.addAll(this.f16238b);
            this.f16238b.clear();
        }
    }

    public void j() {
        synchronized (this.f16240d) {
            Iterator<t9.b> it2 = this.f16237a.iterator();
            while (it2.hasNext()) {
                it2.next().d().recycle();
            }
            this.f16237a.clear();
            Iterator<t9.b> it3 = this.f16238b.iterator();
            while (it3.hasNext()) {
                it3.next().d().recycle();
            }
            this.f16238b.clear();
        }
        synchronized (this.f16239c) {
            for (t9.b bVar : this.f16239c) {
                bVar.d().recycle();
            }
            this.f16239c.clear();
        }
    }

    public boolean k(int i10, RectF rectF, int i11) {
        t9.b bVar = new t9.b(i10, null, rectF, false, 0);
        synchronized (this.f16240d) {
            t9.b e10 = e(this.f16237a, bVar);
            boolean z10 = true;
            if (e10 != null) {
                this.f16237a.remove(e10);
                e10.f(i11);
                this.f16238b.offer(e10);
                return true;
            }
            if (e(this.f16238b, bVar) == null) {
                z10 = false;
            }
            return z10;
        }
    }
}
