package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.h;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
/* compiled from: AsyncListDiffer.java */
/* loaded from: classes.dex */
public class d<T> {

    /* renamed from: h  reason: collision with root package name */
    private static final Executor f6295h = new c();

    /* renamed from: a  reason: collision with root package name */
    private final s f6296a;

    /* renamed from: b  reason: collision with root package name */
    final androidx.recyclerview.widget.c<T> f6297b;

    /* renamed from: c  reason: collision with root package name */
    Executor f6298c;

    /* renamed from: e  reason: collision with root package name */
    private List<T> f6300e;

    /* renamed from: g  reason: collision with root package name */
    int f6302g;

    /* renamed from: d  reason: collision with root package name */
    private final List<b<T>> f6299d = new CopyOnWriteArrayList();

    /* renamed from: f  reason: collision with root package name */
    private List<T> f6301f = Collections.emptyList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AsyncListDiffer.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f6303a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f6304b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f6305c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Runnable f6306d;

        /* compiled from: AsyncListDiffer.java */
        /* renamed from: androidx.recyclerview.widget.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0092a extends h.b {
            C0092a() {
            }

            @Override // androidx.recyclerview.widget.h.b
            public boolean areContentsTheSame(int i10, int i11) {
                Object obj = a.this.f6303a.get(i10);
                Object obj2 = a.this.f6304b.get(i11);
                if (obj != null && obj2 != null) {
                    return d.this.f6297b.b().a(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.h.b
            public boolean areItemsTheSame(int i10, int i11) {
                Object obj = a.this.f6303a.get(i10);
                Object obj2 = a.this.f6304b.get(i11);
                if (obj != null && obj2 != null) {
                    return d.this.f6297b.b().b(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.h.b
            public Object getChangePayload(int i10, int i11) {
                Object obj = a.this.f6303a.get(i10);
                Object obj2 = a.this.f6304b.get(i11);
                if (obj != null && obj2 != null) {
                    return d.this.f6297b.b().c(obj, obj2);
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getNewListSize() {
                return a.this.f6304b.size();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getOldListSize() {
                return a.this.f6303a.size();
            }
        }

        /* compiled from: AsyncListDiffer.java */
        /* loaded from: classes.dex */
        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ h.e f6309a;

            b(h.e eVar) {
                this.f6309a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.f6302g == aVar.f6305c) {
                    dVar.c(aVar.f6304b, this.f6309a, aVar.f6306d);
                }
            }
        }

        a(List list, List list2, int i10, Runnable runnable) {
            this.f6303a = list;
            this.f6304b = list2;
            this.f6305c = i10;
            this.f6306d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f6298c.execute(new b(h.b(new C0092a())));
        }
    }

    /* compiled from: AsyncListDiffer.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        void a(List<T> list, List<T> list2);
    }

    /* compiled from: AsyncListDiffer.java */
    /* loaded from: classes.dex */
    private static class c implements Executor {

        /* renamed from: a  reason: collision with root package name */
        final Handler f6311a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f6311a.post(runnable);
        }
    }

    public d(s sVar, androidx.recyclerview.widget.c<T> cVar) {
        this.f6296a = sVar;
        this.f6297b = cVar;
        if (cVar.c() != null) {
            this.f6298c = cVar.c();
        } else {
            this.f6298c = f6295h;
        }
    }

    private void d(List<T> list, Runnable runnable) {
        for (b<T> bVar : this.f6299d) {
            bVar.a(list, this.f6301f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a(b<T> bVar) {
        this.f6299d.add(bVar);
    }

    public List<T> b() {
        return this.f6301f;
    }

    void c(List<T> list, h.e eVar, Runnable runnable) {
        List<T> list2 = this.f6301f;
        this.f6300e = list;
        this.f6301f = Collections.unmodifiableList(list);
        eVar.b(this.f6296a);
        d(list2, runnable);
    }

    public void e(List<T> list) {
        f(list, null);
    }

    public void f(List<T> list, Runnable runnable) {
        int i10 = this.f6302g + 1;
        this.f6302g = i10;
        List<T> list2 = this.f6300e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<T> list3 = this.f6301f;
        if (list == null) {
            int size = list2.size();
            this.f6300e = null;
            this.f6301f = Collections.emptyList();
            this.f6296a.onRemoved(0, size);
            d(list3, runnable);
        } else if (list2 == null) {
            this.f6300e = list;
            this.f6301f = Collections.unmodifiableList(list);
            this.f6296a.onInserted(0, list.size());
            d(list3, runnable);
        } else {
            this.f6297b.a().execute(new a(list2, list, i10, runnable));
        }
    }
}
