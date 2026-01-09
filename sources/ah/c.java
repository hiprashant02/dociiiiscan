package ah;

import android.view.View;
import com.google.android.material.snackbar.Snackbar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import sg.b;
import sg.l;
import sg.m;
/* compiled from: UndoHelper.java */
/* loaded from: classes2.dex */
public class c<Item extends l> {

    /* renamed from: a  reason: collision with root package name */
    private sg.b<Item> f502a;

    /* renamed from: b  reason: collision with root package name */
    private f<Item> f503b;

    /* renamed from: c  reason: collision with root package name */
    private c<Item>.e f504c = null;

    /* renamed from: d  reason: collision with root package name */
    private Snackbar f505d = null;

    /* renamed from: e  reason: collision with root package name */
    private String f506e = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UndoHelper.java */
    /* loaded from: classes2.dex */
    public class a implements Comparator<b.e<Item>> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(b.e<Item> eVar, b.e<Item> eVar2) {
            return Integer.valueOf(eVar.f52481c).compareTo(Integer.valueOf(eVar2.f52481c));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UndoHelper.java */
    /* loaded from: classes2.dex */
    public class b extends Snackbar.a {
        b() {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.q
        /* renamed from: c */
        public void a(Snackbar snackbar, int i10) {
            super.c(snackbar, i10);
            if (i10 == 0) {
                c.this.e();
            } else if (i10 == 2) {
                c.this.e();
            } else if (i10 == 4) {
                c.this.e();
            }
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.q
        /* renamed from: d */
        public void b(Snackbar snackbar) {
            super.d(snackbar);
            c.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UndoHelper.java */
    /* renamed from: ah.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC0005c implements View.OnClickListener {
        View$OnClickListenerC0005c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UndoHelper.java */
    /* loaded from: classes2.dex */
    public class d implements Comparator<Integer> {
        d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(Integer num, Integer num2) {
            return num.compareTo(num2);
        }
    }

    /* compiled from: UndoHelper.java */
    /* loaded from: classes2.dex */
    public interface f<Item extends l> {
        void a(Set<Integer> set, ArrayList<b.e<Item>> arrayList);
    }

    public c(sg.b<Item> bVar, f<Item> fVar) {
        this.f502a = bVar;
        this.f503b = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        c<Item>.e eVar = this.f504c;
        if (eVar != null && eVar.f511a == 2) {
            for (int size = eVar.f512b.size() - 1; size >= 0; size--) {
                b.e eVar2 = (b.e) this.f504c.f512b.get(size);
                sg.c<Item> cVar = eVar2.f52479a;
                if (cVar instanceof m) {
                    ((m) cVar).remove(eVar2.f52481c);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        c<Item>.e eVar = this.f504c;
        if (eVar != null && eVar.f511a == 2) {
            TreeSet treeSet = new TreeSet(new d());
            Iterator it2 = this.f504c.f512b.iterator();
            while (it2.hasNext()) {
                treeSet.add(Integer.valueOf(((b.e) it2.next()).f52481c));
            }
            this.f503b.a(treeSet, this.f504c.f512b);
            this.f504c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        c<Item>.e eVar = this.f504c;
        if (eVar != null && eVar.f511a == 2) {
            int size = eVar.f512b.size();
            for (int i10 = 0; i10 < size; i10++) {
                b.e eVar2 = (b.e) this.f504c.f512b.get(i10);
                sg.c<Item> cVar = eVar2.f52479a;
                if (cVar instanceof m) {
                    ((m) cVar).i(eVar2.f52481c, Arrays.asList(eVar2.f52480b));
                    if (eVar2.f52480b.isSelected()) {
                        this.f502a.i0(eVar2.f52481c);
                    }
                }
            }
        }
        this.f504c = null;
    }

    public Snackbar f(View view, String str, String str2, int i10, Set<Integer> set) {
        if (this.f504c != null) {
            e();
        }
        c<Item>.e eVar = new e(this, null);
        eVar.f511a = 2;
        for (Integer num : set) {
            eVar.f512b.add(this.f502a.N(num.intValue()));
        }
        Collections.sort(eVar.f512b, new a());
        this.f504c = eVar;
        Snackbar s10 = Snackbar.o0(view, str, i10).s(new b());
        this.f505d = s10;
        s10.r0(str2, new View$OnClickListenerC0005c());
        this.f505d.Y();
        return this.f505d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UndoHelper.java */
    /* loaded from: classes2.dex */
    public class e {

        /* renamed from: a  reason: collision with root package name */
        public int f511a;

        /* renamed from: b  reason: collision with root package name */
        public ArrayList<b.e<Item>> f512b;

        private e() {
            this.f512b = new ArrayList<>();
        }

        /* synthetic */ e(c cVar, ah.b bVar) {
            this();
        }
    }
}
