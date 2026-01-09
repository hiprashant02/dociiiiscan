package z1;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import z1.m;
/* compiled from: TransitionSet.java */
/* loaded from: classes.dex */
public class q extends m {
    int L;
    private ArrayList<m> J = new ArrayList<>();
    private boolean K = true;
    boolean M = false;
    private int N = 0;

    /* compiled from: TransitionSet.java */
    /* loaded from: classes.dex */
    class a extends n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f55620a;

        a(m mVar) {
            this.f55620a = mVar;
        }

        @Override // z1.m.f
        public void b(m mVar) {
            this.f55620a.W();
            mVar.S(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TransitionSet.java */
    /* loaded from: classes.dex */
    public static class b extends n {

        /* renamed from: a  reason: collision with root package name */
        q f55622a;

        b(q qVar) {
            this.f55622a = qVar;
        }

        @Override // z1.n, z1.m.f
        public void a(m mVar) {
            q qVar = this.f55622a;
            if (!qVar.M) {
                qVar.e0();
                this.f55622a.M = true;
            }
        }

        @Override // z1.m.f
        public void b(m mVar) {
            q qVar = this.f55622a;
            int i10 = qVar.L - 1;
            qVar.L = i10;
            if (i10 == 0) {
                qVar.M = false;
                qVar.q();
            }
            mVar.S(this);
        }
    }

    private void j0(m mVar) {
        this.J.add(mVar);
        mVar.f55577r = this;
    }

    private void s0() {
        b bVar = new b(this);
        Iterator<m> it2 = this.J.iterator();
        while (it2.hasNext()) {
            it2.next().a(bVar);
        }
        this.L = this.J.size();
    }

    @Override // z1.m
    public void Q(View view) {
        super.Q(view);
        int size = this.J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.J.get(i10).Q(view);
        }
    }

    @Override // z1.m
    public void U(View view) {
        super.U(view);
        int size = this.J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.J.get(i10).U(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z1.m
    public void W() {
        if (this.J.isEmpty()) {
            e0();
            q();
            return;
        }
        s0();
        if (!this.K) {
            for (int i10 = 1; i10 < this.J.size(); i10++) {
                this.J.get(i10 - 1).a(new a(this.J.get(i10)));
            }
            m mVar = this.J.get(0);
            if (mVar != null) {
                mVar.W();
                return;
            }
            return;
        }
        Iterator<m> it2 = this.J.iterator();
        while (it2.hasNext()) {
            it2.next().W();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // z1.m
    public void X(boolean z10) {
        super.X(z10);
        int size = this.J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.J.get(i10).X(z10);
        }
    }

    @Override // z1.m
    public void Z(m.e eVar) {
        super.Z(eVar);
        this.N |= 8;
        int size = this.J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.J.get(i10).Z(eVar);
        }
    }

    @Override // z1.m
    public void b0(g gVar) {
        super.b0(gVar);
        this.N |= 4;
        if (this.J != null) {
            for (int i10 = 0; i10 < this.J.size(); i10++) {
                this.J.get(i10).b0(gVar);
            }
        }
    }

    @Override // z1.m
    public void c0(p pVar) {
        super.c0(pVar);
        this.N |= 2;
        int size = this.J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.J.get(i10).c0(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z1.m
    public void cancel() {
        super.cancel();
        int size = this.J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.J.get(i10).cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // z1.m
    public String f0(String str) {
        String f02 = super.f0(str);
        for (int i10 = 0; i10 < this.J.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f02);
            sb2.append("\n");
            sb2.append(this.J.get(i10).f0(str + "  "));
            f02 = sb2.toString();
        }
        return f02;
    }

    @Override // z1.m
    public void g(t tVar) {
        if (J(tVar.f55629b)) {
            Iterator<m> it2 = this.J.iterator();
            while (it2.hasNext()) {
                m next = it2.next();
                if (next.J(tVar.f55629b)) {
                    next.g(tVar);
                    tVar.f55630c.add(next);
                }
            }
        }
    }

    @Override // z1.m
    /* renamed from: g0 */
    public q a(m.f fVar) {
        return (q) super.a(fVar);
    }

    @Override // z1.m
    /* renamed from: h0 */
    public q b(View view) {
        for (int i10 = 0; i10 < this.J.size(); i10++) {
            this.J.get(i10).b(view);
        }
        return (q) super.b(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // z1.m
    public void i(t tVar) {
        super.i(tVar);
        int size = this.J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.J.get(i10).i(tVar);
        }
    }

    public q i0(m mVar) {
        j0(mVar);
        long j10 = this.f55562c;
        if (j10 >= 0) {
            mVar.Y(j10);
        }
        if ((this.N & 1) != 0) {
            mVar.a0(v());
        }
        if ((this.N & 2) != 0) {
            mVar.c0(z());
        }
        if ((this.N & 4) != 0) {
            mVar.b0(y());
        }
        if ((this.N & 8) != 0) {
            mVar.Z(u());
        }
        return this;
    }

    @Override // z1.m
    public void j(t tVar) {
        if (J(tVar.f55629b)) {
            Iterator<m> it2 = this.J.iterator();
            while (it2.hasNext()) {
                m next = it2.next();
                if (next.J(tVar.f55629b)) {
                    next.j(tVar);
                    tVar.f55630c.add(next);
                }
            }
        }
    }

    public m k0(int i10) {
        if (i10 >= 0 && i10 < this.J.size()) {
            return this.J.get(i10);
        }
        return null;
    }

    public int l0() {
        return this.J.size();
    }

    @Override // z1.m
    /* renamed from: m */
    public m clone() {
        q qVar = (q) super.clone();
        qVar.J = new ArrayList<>();
        int size = this.J.size();
        for (int i10 = 0; i10 < size; i10++) {
            qVar.j0(this.J.get(i10).clone());
        }
        return qVar;
    }

    @Override // z1.m
    /* renamed from: m0 */
    public q S(m.f fVar) {
        return (q) super.S(fVar);
    }

    @Override // z1.m
    /* renamed from: n0 */
    public q T(View view) {
        for (int i10 = 0; i10 < this.J.size(); i10++) {
            this.J.get(i10).T(view);
        }
        return (q) super.T(view);
    }

    @Override // z1.m
    /* renamed from: o0 */
    public q Y(long j10) {
        ArrayList<m> arrayList;
        super.Y(j10);
        if (this.f55562c >= 0 && (arrayList = this.J) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.J.get(i10).Y(j10);
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z1.m
    public void p(ViewGroup viewGroup, u uVar, u uVar2, ArrayList<t> arrayList, ArrayList<t> arrayList2) {
        long B = B();
        int size = this.J.size();
        for (int i10 = 0; i10 < size; i10++) {
            m mVar = this.J.get(i10);
            if (B > 0 && (this.K || i10 == 0)) {
                long B2 = mVar.B();
                if (B2 > 0) {
                    mVar.d0(B2 + B);
                } else {
                    mVar.d0(B);
                }
            }
            mVar.p(viewGroup, uVar, uVar2, arrayList, arrayList2);
        }
    }

    @Override // z1.m
    /* renamed from: p0 */
    public q a0(TimeInterpolator timeInterpolator) {
        this.N |= 1;
        ArrayList<m> arrayList = this.J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.J.get(i10).a0(timeInterpolator);
            }
        }
        return (q) super.a0(timeInterpolator);
    }

    public q q0(int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                this.K = false;
            } else {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
            }
        } else {
            this.K = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // z1.m
    public void r(ViewGroup viewGroup) {
        super.r(viewGroup);
        int size = this.J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.J.get(i10).r(viewGroup);
        }
    }

    @Override // z1.m
    /* renamed from: r0 */
    public q d0(long j10) {
        return (q) super.d0(j10);
    }
}
