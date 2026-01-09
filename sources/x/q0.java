package x;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.d1;
import androidx.camera.core.i1;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProcessingRequest.java */
/* loaded from: classes.dex */
public class q0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f54538a;

    /* renamed from: b  reason: collision with root package name */
    private final d1.g f54539b;

    /* renamed from: c  reason: collision with root package name */
    private final Rect f54540c;

    /* renamed from: d  reason: collision with root package name */
    private final int f54541d;

    /* renamed from: e  reason: collision with root package name */
    private final int f54542e;

    /* renamed from: f  reason: collision with root package name */
    private final Matrix f54543f;

    /* renamed from: g  reason: collision with root package name */
    private final v0 f54544g;

    /* renamed from: h  reason: collision with root package name */
    private final String f54545h;

    /* renamed from: j  reason: collision with root package name */
    final com.google.common.util.concurrent.f<Void> f54547j;

    /* renamed from: k  reason: collision with root package name */
    private int f54548k = -1;

    /* renamed from: i  reason: collision with root package name */
    private final List<Integer> f54546i = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public q0(androidx.camera.core.impl.f0 f0Var, d1.g gVar, Rect rect, int i10, int i11, Matrix matrix, v0 v0Var, com.google.common.util.concurrent.f<Void> fVar, int i12) {
        this.f54538a = i12;
        this.f54539b = gVar;
        this.f54542e = i11;
        this.f54541d = i10;
        this.f54540c = rect;
        this.f54543f = matrix;
        this.f54544g = v0Var;
        this.f54545h = String.valueOf(f0Var.hashCode());
        List<androidx.camera.core.impl.h0> a10 = f0Var.a();
        Objects.requireNonNull(a10);
        for (androidx.camera.core.impl.h0 h0Var : a10) {
            this.f54546i.add(Integer.valueOf(h0Var.getId()));
        }
        this.f54547j = fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.common.util.concurrent.f<Void> a() {
        return this.f54547j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Rect b() {
        return this.f54540c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f54542e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d1.g d() {
        return this.f54539b;
    }

    public int e() {
        return this.f54538a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f54541d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Matrix g() {
        return this.f54543f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Integer> h() {
        return this.f54546i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String i() {
        return this.f54545h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j() {
        return this.f54544g.isAborted();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean k() {
        if (d() == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(ImageCaptureException imageCaptureException) {
        this.f54544g.f(imageCaptureException);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(int i10) {
        if (this.f54548k != i10) {
            this.f54548k = i10;
            this.f54544g.onCaptureProcessProgressed(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n() {
        this.f54544g.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(d1.h hVar) {
        this.f54544g.c(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(i1 i1Var) {
        this.f54544g.e(i1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q() {
        if (this.f54548k != -1) {
            m(100);
        }
        this.f54544g.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(Bitmap bitmap) {
        this.f54544g.b(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(ImageCaptureException imageCaptureException) {
        this.f54544g.d(imageCaptureException);
    }
}
