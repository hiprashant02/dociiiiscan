package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.a3;
import androidx.core.view.b3;
import androidx.core.view.z2;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: ViewPropertyAnimatorCompatSet.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: c  reason: collision with root package name */
    private Interpolator f1038c;

    /* renamed from: d  reason: collision with root package name */
    a3 f1039d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f1040e;

    /* renamed from: b  reason: collision with root package name */
    private long f1037b = -1;

    /* renamed from: f  reason: collision with root package name */
    private final b3 f1041f = new a();

    /* renamed from: a  reason: collision with root package name */
    final ArrayList<z2> f1036a = new ArrayList<>();

    /* compiled from: ViewPropertyAnimatorCompatSet.java */
    /* loaded from: classes.dex */
    class a extends b3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f1042a = false;

        /* renamed from: b  reason: collision with root package name */
        private int f1043b = 0;

        a() {
        }

        @Override // androidx.core.view.a3
        public void b(View view) {
            int i10 = this.f1043b + 1;
            this.f1043b = i10;
            if (i10 == h.this.f1036a.size()) {
                a3 a3Var = h.this.f1039d;
                if (a3Var != null) {
                    a3Var.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.b3, androidx.core.view.a3
        public void c(View view) {
            if (this.f1042a) {
                return;
            }
            this.f1042a = true;
            a3 a3Var = h.this.f1039d;
            if (a3Var != null) {
                a3Var.c(null);
            }
        }

        void d() {
            this.f1043b = 0;
            this.f1042a = false;
            h.this.b();
        }
    }

    public void a() {
        if (!this.f1040e) {
            return;
        }
        Iterator<z2> it2 = this.f1036a.iterator();
        while (it2.hasNext()) {
            it2.next().c();
        }
        this.f1040e = false;
    }

    void b() {
        this.f1040e = false;
    }

    public h c(z2 z2Var) {
        if (!this.f1040e) {
            this.f1036a.add(z2Var);
        }
        return this;
    }

    public h d(z2 z2Var, z2 z2Var2) {
        this.f1036a.add(z2Var);
        z2Var2.k(z2Var.d());
        this.f1036a.add(z2Var2);
        return this;
    }

    public h e(long j10) {
        if (!this.f1040e) {
            this.f1037b = j10;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f1040e) {
            this.f1038c = interpolator;
        }
        return this;
    }

    public h g(a3 a3Var) {
        if (!this.f1040e) {
            this.f1039d = a3Var;
        }
        return this;
    }

    public void h() {
        if (this.f1040e) {
            return;
        }
        Iterator<z2> it2 = this.f1036a.iterator();
        while (it2.hasNext()) {
            z2 next = it2.next();
            long j10 = this.f1037b;
            if (j10 >= 0) {
                next.g(j10);
            }
            Interpolator interpolator = this.f1038c;
            if (interpolator != null) {
                next.h(interpolator);
            }
            if (this.f1039d != null) {
                next.i(this.f1041f);
            }
            next.m();
        }
        this.f1040e = true;
    }
}
