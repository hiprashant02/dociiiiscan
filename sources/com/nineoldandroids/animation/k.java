package com.nineoldandroids.animation;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AndroidRuntimeException;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.nineoldandroids.animation.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
/* compiled from: ValueAnimator.java */
/* loaded from: classes2.dex */
public class k extends com.nineoldandroids.animation.a {

    /* renamed from: a  reason: collision with root package name */
    long f40378a;

    /* renamed from: g  reason: collision with root package name */
    private long f40384g;

    /* renamed from: r  reason: collision with root package name */
    i[] f40395r;

    /* renamed from: s  reason: collision with root package name */
    HashMap<String, i> f40396s;

    /* renamed from: t  reason: collision with root package name */
    private static ThreadLocal<f> f40371t = new ThreadLocal<>();

    /* renamed from: u  reason: collision with root package name */
    private static final ThreadLocal<ArrayList<k>> f40372u = new a();

    /* renamed from: v  reason: collision with root package name */
    private static final ThreadLocal<ArrayList<k>> f40373v = new b();

    /* renamed from: w  reason: collision with root package name */
    private static final ThreadLocal<ArrayList<k>> f40374w = new c();

    /* renamed from: x  reason: collision with root package name */
    private static final ThreadLocal<ArrayList<k>> f40375x = new d();

    /* renamed from: y  reason: collision with root package name */
    private static final ThreadLocal<ArrayList<k>> f40376y = new e();

    /* renamed from: z  reason: collision with root package name */
    private static final Interpolator f40377z = new AccelerateDecelerateInterpolator();
    private static final j A = new com.nineoldandroids.animation.d();
    private static final j B = new com.nineoldandroids.animation.b();
    private static long C = 10;

    /* renamed from: b  reason: collision with root package name */
    long f40379b = -1;

    /* renamed from: c  reason: collision with root package name */
    private boolean f40380c = false;

    /* renamed from: d  reason: collision with root package name */
    private int f40381d = 0;

    /* renamed from: e  reason: collision with root package name */
    private float f40382e = 0.0f;

    /* renamed from: f  reason: collision with root package name */
    private boolean f40383f = false;

    /* renamed from: h  reason: collision with root package name */
    int f40385h = 0;

    /* renamed from: i  reason: collision with root package name */
    private boolean f40386i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f40387j = false;

    /* renamed from: k  reason: collision with root package name */
    boolean f40388k = false;

    /* renamed from: l  reason: collision with root package name */
    private long f40389l = 300;

    /* renamed from: m  reason: collision with root package name */
    private long f40390m = 0;

    /* renamed from: n  reason: collision with root package name */
    private int f40391n = 0;

    /* renamed from: o  reason: collision with root package name */
    private int f40392o = 1;

    /* renamed from: p  reason: collision with root package name */
    private Interpolator f40393p = f40377z;

    /* renamed from: q  reason: collision with root package name */
    private ArrayList<g> f40394q = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ValueAnimator.java */
    /* loaded from: classes2.dex */
    public static class a extends ThreadLocal<ArrayList<k>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ArrayList<k> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: ValueAnimator.java */
    /* loaded from: classes2.dex */
    static class b extends ThreadLocal<ArrayList<k>> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ArrayList<k> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: ValueAnimator.java */
    /* loaded from: classes2.dex */
    static class c extends ThreadLocal<ArrayList<k>> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ArrayList<k> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: ValueAnimator.java */
    /* loaded from: classes2.dex */
    static class d extends ThreadLocal<ArrayList<k>> {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ArrayList<k> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: ValueAnimator.java */
    /* loaded from: classes2.dex */
    static class e extends ThreadLocal<ArrayList<k>> {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ArrayList<k> initialValue() {
            return new ArrayList<>();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ValueAnimator.java */
    /* loaded from: classes2.dex */
    public static class f extends Handler {
        private f() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z10;
            ArrayList arrayList = (ArrayList) k.f40372u.get();
            ArrayList arrayList2 = (ArrayList) k.f40374w.get();
            int i10 = message.what;
            if (i10 != 0) {
                if (i10 == 1) {
                    z10 = true;
                } else {
                    return;
                }
            } else {
                ArrayList arrayList3 = (ArrayList) k.f40373v.get();
                if (arrayList.size() <= 0 && arrayList2.size() <= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                while (arrayList3.size() > 0) {
                    ArrayList arrayList4 = (ArrayList) arrayList3.clone();
                    arrayList3.clear();
                    int size = arrayList4.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        k kVar = (k) arrayList4.get(i11);
                        if (kVar.f40390m == 0) {
                            kVar.z();
                        } else {
                            arrayList2.add(kVar);
                        }
                    }
                }
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            ArrayList arrayList5 = (ArrayList) k.f40376y.get();
            ArrayList arrayList6 = (ArrayList) k.f40375x.get();
            int size2 = arrayList2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                k kVar2 = (k) arrayList2.get(i12);
                if (kVar2.q(currentAnimationTimeMillis)) {
                    arrayList5.add(kVar2);
                }
            }
            int size3 = arrayList5.size();
            if (size3 > 0) {
                for (int i13 = 0; i13 < size3; i13++) {
                    k kVar3 = (k) arrayList5.get(i13);
                    kVar3.z();
                    kVar3.f40386i = true;
                    arrayList2.remove(kVar3);
                }
                arrayList5.clear();
            }
            int size4 = arrayList.size();
            int i14 = 0;
            while (i14 < size4) {
                k kVar4 = (k) arrayList.get(i14);
                if (kVar4.o(currentAnimationTimeMillis)) {
                    arrayList6.add(kVar4);
                }
                if (arrayList.size() == size4) {
                    i14++;
                } else {
                    size4--;
                    arrayList6.remove(kVar4);
                }
            }
            if (arrayList6.size() > 0) {
                for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                    ((k) arrayList6.get(i15)).r();
                }
                arrayList6.clear();
            }
            if (z10) {
                if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                    sendEmptyMessageDelayed(1, Math.max(0L, k.C - (AnimationUtils.currentAnimationTimeMillis() - currentAnimationTimeMillis)));
                }
            }
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    /* compiled from: ValueAnimator.java */
    /* loaded from: classes2.dex */
    public interface g {
        void a(k kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q(long j10) {
        if (!this.f40383f) {
            this.f40383f = true;
            this.f40384g = j10;
            return false;
        }
        long j11 = j10 - this.f40384g;
        long j12 = this.f40390m;
        if (j11 > j12) {
            this.f40378a = j10 - (j11 - j12);
            this.f40385h = 1;
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        ArrayList<a.InterfaceC0452a> arrayList;
        f40372u.get().remove(this);
        f40373v.get().remove(this);
        f40374w.get().remove(this);
        this.f40385h = 0;
        if (this.f40386i && (arrayList = this.mListeners) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((a.InterfaceC0452a) arrayList2.get(i10)).d(this);
            }
        }
        this.f40386i = false;
        this.f40387j = false;
    }

    private void y(boolean z10) {
        if (Looper.myLooper() != null) {
            this.f40380c = z10;
            this.f40381d = 0;
            this.f40385h = 0;
            this.f40387j = true;
            this.f40383f = false;
            f40373v.get().add(this);
            if (this.f40390m == 0) {
                u(s());
                this.f40385h = 0;
                this.f40386i = true;
                ArrayList<a.InterfaceC0452a> arrayList = this.mListeners;
                if (arrayList != null) {
                    ArrayList arrayList2 = (ArrayList) arrayList.clone();
                    int size = arrayList2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((a.InterfaceC0452a) arrayList2.get(i10)).c(this);
                    }
                }
            }
            f fVar = f40371t.get();
            if (fVar == null) {
                fVar = new f(null);
                f40371t.set(fVar);
            }
            fVar.sendEmptyMessage(0);
            return;
        }
        throw new AndroidRuntimeException("Animators may only be run on Looper threads");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        ArrayList<a.InterfaceC0452a> arrayList;
        t();
        f40372u.get().add(this);
        if (this.f40390m > 0 && (arrayList = this.mListeners) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((a.InterfaceC0452a) arrayList2.get(i10)).c(this);
            }
        }
    }

    @Override // com.nineoldandroids.animation.a
    public void cancel() {
        ArrayList<a.InterfaceC0452a> arrayList;
        if (this.f40385h != 0 || f40373v.get().contains(this) || f40374w.get().contains(this)) {
            if (this.f40386i && (arrayList = this.mListeners) != null) {
                Iterator it2 = ((ArrayList) arrayList.clone()).iterator();
                while (it2.hasNext()) {
                    ((a.InterfaceC0452a) it2.next()).a(this);
                }
            }
            r();
        }
    }

    @Override // com.nineoldandroids.animation.a
    public void end() {
        if (!f40372u.get().contains(this) && !f40373v.get().contains(this)) {
            this.f40383f = false;
            z();
        } else if (!this.f40388k) {
            t();
        }
        int i10 = this.f40391n;
        if (i10 > 0 && (i10 & 1) == 1) {
            m(0.0f);
        } else {
            m(1.0f);
        }
        r();
    }

    @Override // com.nineoldandroids.animation.a
    public long getDuration() {
        return this.f40389l;
    }

    @Override // com.nineoldandroids.animation.a
    public long getStartDelay() {
        return this.f40390m;
    }

    @Override // com.nineoldandroids.animation.a
    public boolean isRunning() {
        if (this.f40385h == 1 || this.f40386i) {
            return true;
        }
        return false;
    }

    @Override // com.nineoldandroids.animation.a
    public boolean isStarted() {
        return this.f40387j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(float f10) {
        float interpolation = this.f40393p.getInterpolation(f10);
        this.f40382e = interpolation;
        int length = this.f40395r.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f40395r[i10].a(interpolation);
        }
        ArrayList<g> arrayList = this.f40394q;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f40394q.get(i11).a(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean o(long r11) {
        /*
            r10 = this;
            int r0 = r10.f40385h
            r1 = 0
            r3 = 1
            if (r0 != 0) goto L1a
            r10.f40385h = r3
            long r4 = r10.f40379b
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L12
            r10.f40378a = r11
            goto L1a
        L12:
            long r4 = r11 - r4
            r10.f40378a = r4
            r4 = -1
            r10.f40379b = r4
        L1a:
            int r0 = r10.f40385h
            r4 = 2
            r5 = 0
            if (r0 == r3) goto L23
            if (r0 == r4) goto L23
            goto L81
        L23:
            long r6 = r10.f40389l
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 <= 0) goto L32
            long r8 = r10.f40378a
            long r11 = r11 - r8
            float r11 = (float) r11
            float r12 = (float) r6
            float r11 = r11 / r12
            goto L33
        L32:
            r11 = r1
        L33:
            int r12 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r12 < 0) goto L76
            int r12 = r10.f40381d
            int r0 = r10.f40391n
            if (r12 < r0) goto L46
            r12 = -1
            if (r0 != r12) goto L41
            goto L46
        L41:
            float r11 = java.lang.Math.min(r11, r1)
            goto L77
        L46:
            java.util.ArrayList<com.nineoldandroids.animation.a$a> r12 = r10.mListeners
            if (r12 == 0) goto L5f
            int r12 = r12.size()
            r0 = r5
        L4f:
            if (r0 >= r12) goto L5f
            java.util.ArrayList<com.nineoldandroids.animation.a$a> r2 = r10.mListeners
            java.lang.Object r2 = r2.get(r0)
            com.nineoldandroids.animation.a$a r2 = (com.nineoldandroids.animation.a.InterfaceC0452a) r2
            r2.b(r10)
            int r0 = r0 + 1
            goto L4f
        L5f:
            int r12 = r10.f40392o
            if (r12 != r4) goto L68
            boolean r12 = r10.f40380c
            r12 = r12 ^ r3
            r10.f40380c = r12
        L68:
            int r12 = r10.f40381d
            int r0 = (int) r11
            int r12 = r12 + r0
            r10.f40381d = r12
            float r11 = r11 % r1
            long r2 = r10.f40378a
            long r6 = r10.f40389l
            long r2 = r2 + r6
            r10.f40378a = r2
        L76:
            r3 = r5
        L77:
            boolean r12 = r10.f40380c
            if (r12 == 0) goto L7d
            float r11 = r1 - r11
        L7d:
            r10.m(r11)
            r5 = r3
        L81:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nineoldandroids.animation.k.o(long):boolean");
    }

    @Override // com.nineoldandroids.animation.a
    /* renamed from: p */
    public k mo10clone() {
        k kVar = (k) super.mo10clone();
        ArrayList<g> arrayList = this.f40394q;
        if (arrayList != null) {
            kVar.f40394q = new ArrayList<>();
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                kVar.f40394q.add(arrayList.get(i10));
            }
        }
        kVar.f40379b = -1L;
        kVar.f40380c = false;
        kVar.f40381d = 0;
        kVar.f40388k = false;
        kVar.f40385h = 0;
        kVar.f40383f = false;
        i[] iVarArr = this.f40395r;
        if (iVarArr != null) {
            int length = iVarArr.length;
            kVar.f40395r = new i[length];
            kVar.f40396s = new HashMap<>(length);
            for (int i11 = 0; i11 < length; i11++) {
                i clone = iVarArr[i11].clone();
                kVar.f40395r[i11] = clone;
                kVar.f40396s.put(clone.g(), clone);
            }
        }
        return kVar;
    }

    public long s() {
        if (this.f40388k && this.f40385h != 0) {
            return AnimationUtils.currentAnimationTimeMillis() - this.f40378a;
        }
        return 0L;
    }

    @Override // com.nineoldandroids.animation.a
    public void setInterpolator(Interpolator interpolator) {
        if (interpolator != null) {
            this.f40393p = interpolator;
        } else {
            this.f40393p = new LinearInterpolator();
        }
    }

    @Override // com.nineoldandroids.animation.a
    public void setStartDelay(long j10) {
        this.f40390m = j10;
    }

    @Override // com.nineoldandroids.animation.a
    public void start() {
        y(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t() {
        if (!this.f40388k) {
            int length = this.f40395r.length;
            for (int i10 = 0; i10 < length; i10++) {
                this.f40395r[i10].h();
            }
            this.f40388k = true;
        }
    }

    public String toString() {
        String str = "ValueAnimator@" + Integer.toHexString(hashCode());
        if (this.f40395r != null) {
            for (int i10 = 0; i10 < this.f40395r.length; i10++) {
                str = str + "\n    " + this.f40395r[i10].toString();
            }
        }
        return str;
    }

    public void u(long j10) {
        t();
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.f40385h != 1) {
            this.f40379b = j10;
            this.f40385h = 2;
        }
        this.f40378a = currentAnimationTimeMillis - j10;
        o(currentAnimationTimeMillis);
    }

    @Override // com.nineoldandroids.animation.a
    /* renamed from: v */
    public k setDuration(long j10) {
        if (j10 >= 0) {
            this.f40389l = j10;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j10);
    }

    public void w(float... fArr) {
        if (fArr != null && fArr.length != 0) {
            i[] iVarArr = this.f40395r;
            if (iVarArr != null && iVarArr.length != 0) {
                iVarArr[0].l(fArr);
            } else {
                x(i.i("", fArr));
            }
            this.f40388k = false;
        }
    }

    public void x(i... iVarArr) {
        int length = iVarArr.length;
        this.f40395r = iVarArr;
        this.f40396s = new HashMap<>(length);
        for (i iVar : iVarArr) {
            this.f40396s.put(iVar.g(), iVar);
        }
        this.f40388k = false;
    }
}
