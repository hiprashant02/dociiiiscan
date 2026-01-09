package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: WidgetGroup.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: g  reason: collision with root package name */
    static int f3924g;

    /* renamed from: b  reason: collision with root package name */
    int f3926b;

    /* renamed from: d  reason: collision with root package name */
    int f3928d;

    /* renamed from: a  reason: collision with root package name */
    ArrayList<ConstraintWidget> f3925a = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    boolean f3927c = false;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<a> f3929e = null;

    /* renamed from: f  reason: collision with root package name */
    private int f3930f = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WidgetGroup.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<ConstraintWidget> f3931a;

        /* renamed from: b  reason: collision with root package name */
        int f3932b;

        /* renamed from: c  reason: collision with root package name */
        int f3933c;

        /* renamed from: d  reason: collision with root package name */
        int f3934d;

        /* renamed from: e  reason: collision with root package name */
        int f3935e;

        /* renamed from: f  reason: collision with root package name */
        int f3936f;

        /* renamed from: g  reason: collision with root package name */
        int f3937g;

        public a(ConstraintWidget constraintWidget, androidx.constraintlayout.core.d dVar, int i10) {
            this.f3931a = new WeakReference<>(constraintWidget);
            this.f3932b = dVar.x(constraintWidget.O);
            this.f3933c = dVar.x(constraintWidget.P);
            this.f3934d = dVar.x(constraintWidget.Q);
            this.f3935e = dVar.x(constraintWidget.R);
            this.f3936f = dVar.x(constraintWidget.S);
            this.f3937g = i10;
        }
    }

    public n(int i10) {
        int i11 = f3924g;
        f3924g = i11 + 1;
        this.f3926b = i11;
        this.f3928d = i10;
    }

    private String e() {
        int i10 = this.f3928d;
        if (i10 == 0) {
            return "Horizontal";
        }
        if (i10 == 1) {
            return "Vertical";
        }
        if (i10 == 2) {
            return "Both";
        }
        return "Unknown";
    }

    private int j(androidx.constraintlayout.core.d dVar, ArrayList<ConstraintWidget> arrayList, int i10) {
        int x10;
        int x11;
        androidx.constraintlayout.core.widgets.d dVar2 = (androidx.constraintlayout.core.widgets.d) arrayList.get(0).K();
        dVar.D();
        dVar2.g(dVar, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList.get(i11).g(dVar, false);
        }
        if (i10 == 0 && dVar2.W0 > 0) {
            androidx.constraintlayout.core.widgets.b.b(dVar2, dVar, arrayList, 0);
        }
        if (i10 == 1 && dVar2.X0 > 0) {
            androidx.constraintlayout.core.widgets.b.b(dVar2, dVar, arrayList, 1);
        }
        try {
            dVar.z();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f3929e = new ArrayList<>();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f3929e.add(new a(arrayList.get(i12), dVar, i10));
        }
        if (i10 == 0) {
            x10 = dVar.x(dVar2.O);
            x11 = dVar.x(dVar2.Q);
            dVar.D();
        } else {
            x10 = dVar.x(dVar2.P);
            x11 = dVar.x(dVar2.R);
            dVar.D();
        }
        return x11 - x10;
    }

    public boolean a(ConstraintWidget constraintWidget) {
        if (this.f3925a.contains(constraintWidget)) {
            return false;
        }
        this.f3925a.add(constraintWidget);
        return true;
    }

    public void b(ArrayList<n> arrayList) {
        int size = this.f3925a.size();
        if (this.f3930f != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                n nVar = arrayList.get(i10);
                if (this.f3930f == nVar.f3926b) {
                    g(this.f3928d, nVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f3926b;
    }

    public int d() {
        return this.f3928d;
    }

    public int f(androidx.constraintlayout.core.d dVar, int i10) {
        if (this.f3925a.size() == 0) {
            return 0;
        }
        return j(dVar, this.f3925a, i10);
    }

    public void g(int i10, n nVar) {
        Iterator<ConstraintWidget> it2 = this.f3925a.iterator();
        while (it2.hasNext()) {
            ConstraintWidget next = it2.next();
            nVar.a(next);
            if (i10 == 0) {
                next.I0 = nVar.c();
            } else {
                next.J0 = nVar.c();
            }
        }
        this.f3930f = nVar.f3926b;
    }

    public void h(boolean z10) {
        this.f3927c = z10;
    }

    public void i(int i10) {
        this.f3928d = i10;
    }

    public String toString() {
        Iterator<ConstraintWidget> it2;
        String str = e() + " [" + this.f3926b + "] <";
        while (this.f3925a.iterator().hasNext()) {
            str = str + TokenAuthenticationScheme.SCHEME_DELIMITER + it2.next().t();
        }
        return str + " >";
    }
}
