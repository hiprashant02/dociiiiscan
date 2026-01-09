package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.HashSet;
/* loaded from: classes.dex */
public class SolverVariable implements Comparable<SolverVariable> {

    /* renamed from: r  reason: collision with root package name */
    private static int f3698r = 1;

    /* renamed from: a  reason: collision with root package name */
    public boolean f3699a;

    /* renamed from: b  reason: collision with root package name */
    private String f3700b;

    /* renamed from: f  reason: collision with root package name */
    public float f3704f;

    /* renamed from: j  reason: collision with root package name */
    Type f3708j;

    /* renamed from: c  reason: collision with root package name */
    public int f3701c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f3702d = -1;

    /* renamed from: e  reason: collision with root package name */
    public int f3703e = 0;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3705g = false;

    /* renamed from: h  reason: collision with root package name */
    float[] f3706h = new float[9];

    /* renamed from: i  reason: collision with root package name */
    float[] f3707i = new float[9];

    /* renamed from: k  reason: collision with root package name */
    b[] f3709k = new b[16];

    /* renamed from: l  reason: collision with root package name */
    int f3710l = 0;

    /* renamed from: m  reason: collision with root package name */
    public int f3711m = 0;

    /* renamed from: n  reason: collision with root package name */
    boolean f3712n = false;

    /* renamed from: o  reason: collision with root package name */
    int f3713o = -1;

    /* renamed from: p  reason: collision with root package name */
    float f3714p = 0.0f;

    /* renamed from: q  reason: collision with root package name */
    HashSet<b> f3715q = null;

    /* loaded from: classes.dex */
    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(Type type, String str) {
        this.f3708j = type;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c() {
        f3698r++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f3710l;
            if (i10 < i11) {
                if (this.f3709k[i10] == bVar) {
                    return;
                }
                i10++;
            } else {
                b[] bVarArr = this.f3709k;
                if (i11 >= bVarArr.length) {
                    this.f3709k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f3709k;
                int i12 = this.f3710l;
                bVarArr2[i12] = bVar;
                this.f3710l = i12 + 1;
                return;
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: b */
    public int compareTo(SolverVariable solverVariable) {
        return this.f3701c - solverVariable.f3701c;
    }

    public final void d(b bVar) {
        int i10 = this.f3710l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f3709k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f3709k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f3710l--;
                return;
            }
            i11++;
        }
    }

    public void e() {
        this.f3700b = null;
        this.f3708j = Type.UNKNOWN;
        this.f3703e = 0;
        this.f3701c = -1;
        this.f3702d = -1;
        this.f3704f = 0.0f;
        this.f3705g = false;
        this.f3712n = false;
        this.f3713o = -1;
        this.f3714p = 0.0f;
        int i10 = this.f3710l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f3709k[i11] = null;
        }
        this.f3710l = 0;
        this.f3711m = 0;
        this.f3699a = false;
        Arrays.fill(this.f3707i, 0.0f);
    }

    public void f(d dVar, float f10) {
        this.f3704f = f10;
        this.f3705g = true;
        this.f3712n = false;
        this.f3713o = -1;
        this.f3714p = 0.0f;
        int i10 = this.f3710l;
        this.f3702d = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f3709k[i11].A(dVar, this, false);
        }
        this.f3710l = 0;
    }

    public void g(Type type, String str) {
        this.f3708j = type;
    }

    public final void h(d dVar, b bVar) {
        int i10 = this.f3710l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f3709k[i11].B(dVar, bVar, false);
        }
        this.f3710l = 0;
    }

    public String toString() {
        if (this.f3700b != null) {
            return "" + this.f3700b;
        }
        return "" + this.f3701c;
    }
}
