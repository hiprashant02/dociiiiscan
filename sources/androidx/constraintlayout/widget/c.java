package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import com.google.android.gms.ads.AdError;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: ConstraintSet.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f4237f = {0, 4, 8};

    /* renamed from: g  reason: collision with root package name */
    private static SparseIntArray f4238g = new SparseIntArray();

    /* renamed from: h  reason: collision with root package name */
    private static SparseIntArray f4239h = new SparseIntArray();

    /* renamed from: a  reason: collision with root package name */
    public String f4240a = "";

    /* renamed from: b  reason: collision with root package name */
    public int f4241b = 0;

    /* renamed from: c  reason: collision with root package name */
    private HashMap<String, ConstraintAttribute> f4242c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private boolean f4243d = true;

    /* renamed from: e  reason: collision with root package name */
    private HashMap<Integer, a> f4244e = new HashMap<>();

    /* compiled from: ConstraintSet.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f4245a;

        /* renamed from: b  reason: collision with root package name */
        String f4246b;

        /* renamed from: c  reason: collision with root package name */
        public final d f4247c = new d();

        /* renamed from: d  reason: collision with root package name */
        public final C0044c f4248d = new C0044c();

        /* renamed from: e  reason: collision with root package name */
        public final b f4249e = new b();

        /* renamed from: f  reason: collision with root package name */
        public final e f4250f = new e();

        /* renamed from: g  reason: collision with root package name */
        public HashMap<String, ConstraintAttribute> f4251g = new HashMap<>();

        /* renamed from: h  reason: collision with root package name */
        C0043a f4252h;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ConstraintSet.java */
        /* renamed from: androidx.constraintlayout.widget.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0043a {

            /* renamed from: a  reason: collision with root package name */
            int[] f4253a = new int[10];

            /* renamed from: b  reason: collision with root package name */
            int[] f4254b = new int[10];

            /* renamed from: c  reason: collision with root package name */
            int f4255c = 0;

            /* renamed from: d  reason: collision with root package name */
            int[] f4256d = new int[10];

            /* renamed from: e  reason: collision with root package name */
            float[] f4257e = new float[10];

            /* renamed from: f  reason: collision with root package name */
            int f4258f = 0;

            /* renamed from: g  reason: collision with root package name */
            int[] f4259g = new int[5];

            /* renamed from: h  reason: collision with root package name */
            String[] f4260h = new String[5];

            /* renamed from: i  reason: collision with root package name */
            int f4261i = 0;

            /* renamed from: j  reason: collision with root package name */
            int[] f4262j = new int[4];

            /* renamed from: k  reason: collision with root package name */
            boolean[] f4263k = new boolean[4];

            /* renamed from: l  reason: collision with root package name */
            int f4264l = 0;

            C0043a() {
            }

            void a(int i10, float f10) {
                int i11 = this.f4258f;
                int[] iArr = this.f4256d;
                if (i11 >= iArr.length) {
                    this.f4256d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f4257e;
                    this.f4257e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f4256d;
                int i12 = this.f4258f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f4257e;
                this.f4258f = i12 + 1;
                fArr2[i12] = f10;
            }

            void b(int i10, int i11) {
                int i12 = this.f4255c;
                int[] iArr = this.f4253a;
                if (i12 >= iArr.length) {
                    this.f4253a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f4254b;
                    this.f4254b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f4253a;
                int i13 = this.f4255c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f4254b;
                this.f4255c = i13 + 1;
                iArr4[i13] = i11;
            }

            void c(int i10, String str) {
                int i11 = this.f4261i;
                int[] iArr = this.f4259g;
                if (i11 >= iArr.length) {
                    this.f4259g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f4260h;
                    this.f4260h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f4259g;
                int i12 = this.f4261i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f4260h;
                this.f4261i = i12 + 1;
                strArr2[i12] = str;
            }

            void d(int i10, boolean z10) {
                int i11 = this.f4264l;
                int[] iArr = this.f4262j;
                if (i11 >= iArr.length) {
                    this.f4262j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f4263k;
                    this.f4263k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f4262j;
                int i12 = this.f4264l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f4263k;
                this.f4264l = i12 + 1;
                zArr2[i12] = z10;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(int i10, ConstraintLayout.b bVar) {
            this.f4245a = i10;
            b bVar2 = this.f4249e;
            bVar2.f4284j = bVar.f4160e;
            bVar2.f4286k = bVar.f4162f;
            bVar2.f4288l = bVar.f4164g;
            bVar2.f4290m = bVar.f4166h;
            bVar2.f4292n = bVar.f4168i;
            bVar2.f4294o = bVar.f4170j;
            bVar2.f4296p = bVar.f4172k;
            bVar2.f4298q = bVar.f4174l;
            bVar2.f4300r = bVar.f4176m;
            bVar2.f4301s = bVar.f4178n;
            bVar2.f4302t = bVar.f4180o;
            bVar2.f4303u = bVar.f4188s;
            bVar2.f4304v = bVar.f4190t;
            bVar2.f4305w = bVar.f4192u;
            bVar2.f4306x = bVar.f4194v;
            bVar2.f4307y = bVar.G;
            bVar2.f4308z = bVar.H;
            bVar2.A = bVar.I;
            bVar2.B = bVar.f4182p;
            bVar2.C = bVar.f4184q;
            bVar2.D = bVar.f4186r;
            bVar2.E = bVar.X;
            bVar2.F = bVar.Y;
            bVar2.G = bVar.Z;
            bVar2.f4280h = bVar.f4156c;
            bVar2.f4276f = bVar.f4152a;
            bVar2.f4278g = bVar.f4154b;
            bVar2.f4272d = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f4274e = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.H = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.I = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.J = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.K = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.N = bVar.D;
            bVar2.V = bVar.M;
            bVar2.W = bVar.L;
            bVar2.Y = bVar.O;
            bVar2.X = bVar.N;
            bVar2.f4293n0 = bVar.f4153a0;
            bVar2.f4295o0 = bVar.f4155b0;
            bVar2.Z = bVar.P;
            bVar2.f4267a0 = bVar.Q;
            bVar2.f4269b0 = bVar.T;
            bVar2.f4271c0 = bVar.U;
            bVar2.f4273d0 = bVar.R;
            bVar2.f4275e0 = bVar.S;
            bVar2.f4277f0 = bVar.V;
            bVar2.f4279g0 = bVar.W;
            bVar2.f4291m0 = bVar.f4157c0;
            bVar2.P = bVar.f4198x;
            bVar2.R = bVar.f4200z;
            bVar2.O = bVar.f4196w;
            bVar2.Q = bVar.f4199y;
            bVar2.T = bVar.A;
            bVar2.S = bVar.B;
            bVar2.U = bVar.C;
            bVar2.f4299q0 = bVar.f4159d0;
            bVar2.L = bVar.getMarginEnd();
            this.f4249e.M = bVar.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i10, d.a aVar) {
            f(i10, aVar);
            this.f4247c.f4327d = aVar.f4345x0;
            e eVar = this.f4250f;
            eVar.f4331b = aVar.A0;
            eVar.f4332c = aVar.B0;
            eVar.f4333d = aVar.C0;
            eVar.f4334e = aVar.D0;
            eVar.f4335f = aVar.E0;
            eVar.f4336g = aVar.F0;
            eVar.f4337h = aVar.G0;
            eVar.f4339j = aVar.H0;
            eVar.f4340k = aVar.I0;
            eVar.f4341l = aVar.J0;
            eVar.f4343n = aVar.f4347z0;
            eVar.f4342m = aVar.f4346y0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(androidx.constraintlayout.widget.a aVar, int i10, d.a aVar2) {
            g(i10, aVar2);
            if (aVar instanceof Barrier) {
                b bVar = this.f4249e;
                bVar.f4285j0 = 1;
                Barrier barrier = (Barrier) aVar;
                bVar.f4281h0 = barrier.getType();
                this.f4249e.f4287k0 = barrier.getReferencedIds();
                this.f4249e.f4283i0 = barrier.getMargin();
            }
        }

        public void d(ConstraintLayout.b bVar) {
            b bVar2 = this.f4249e;
            bVar.f4160e = bVar2.f4284j;
            bVar.f4162f = bVar2.f4286k;
            bVar.f4164g = bVar2.f4288l;
            bVar.f4166h = bVar2.f4290m;
            bVar.f4168i = bVar2.f4292n;
            bVar.f4170j = bVar2.f4294o;
            bVar.f4172k = bVar2.f4296p;
            bVar.f4174l = bVar2.f4298q;
            bVar.f4176m = bVar2.f4300r;
            bVar.f4178n = bVar2.f4301s;
            bVar.f4180o = bVar2.f4302t;
            bVar.f4188s = bVar2.f4303u;
            bVar.f4190t = bVar2.f4304v;
            bVar.f4192u = bVar2.f4305w;
            bVar.f4194v = bVar2.f4306x;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.H;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.I;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.J;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.K;
            bVar.A = bVar2.T;
            bVar.B = bVar2.S;
            bVar.f4198x = bVar2.P;
            bVar.f4200z = bVar2.R;
            bVar.G = bVar2.f4307y;
            bVar.H = bVar2.f4308z;
            bVar.f4182p = bVar2.B;
            bVar.f4184q = bVar2.C;
            bVar.f4186r = bVar2.D;
            bVar.I = bVar2.A;
            bVar.X = bVar2.E;
            bVar.Y = bVar2.F;
            bVar.M = bVar2.V;
            bVar.L = bVar2.W;
            bVar.O = bVar2.Y;
            bVar.N = bVar2.X;
            bVar.f4153a0 = bVar2.f4293n0;
            bVar.f4155b0 = bVar2.f4295o0;
            bVar.P = bVar2.Z;
            bVar.Q = bVar2.f4267a0;
            bVar.T = bVar2.f4269b0;
            bVar.U = bVar2.f4271c0;
            bVar.R = bVar2.f4273d0;
            bVar.S = bVar2.f4275e0;
            bVar.V = bVar2.f4277f0;
            bVar.W = bVar2.f4279g0;
            bVar.Z = bVar2.G;
            bVar.f4156c = bVar2.f4280h;
            bVar.f4152a = bVar2.f4276f;
            bVar.f4154b = bVar2.f4278g;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f4272d;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f4274e;
            String str = bVar2.f4291m0;
            if (str != null) {
                bVar.f4157c0 = str;
            }
            bVar.f4159d0 = bVar2.f4299q0;
            bVar.setMarginStart(bVar2.M);
            bVar.setMarginEnd(this.f4249e.L);
            bVar.a();
        }

        /* renamed from: e */
        public a clone() {
            a aVar = new a();
            aVar.f4249e.a(this.f4249e);
            aVar.f4248d.a(this.f4248d);
            aVar.f4247c.a(this.f4247c);
            aVar.f4250f.a(this.f4250f);
            aVar.f4245a = this.f4245a;
            aVar.f4252h = this.f4252h;
            return aVar;
        }
    }

    /* compiled from: ConstraintSet.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: r0  reason: collision with root package name */
        private static SparseIntArray f4265r0;

        /* renamed from: d  reason: collision with root package name */
        public int f4272d;

        /* renamed from: e  reason: collision with root package name */
        public int f4274e;

        /* renamed from: k0  reason: collision with root package name */
        public int[] f4287k0;

        /* renamed from: l0  reason: collision with root package name */
        public String f4289l0;

        /* renamed from: m0  reason: collision with root package name */
        public String f4291m0;

        /* renamed from: a  reason: collision with root package name */
        public boolean f4266a = false;

        /* renamed from: b  reason: collision with root package name */
        public boolean f4268b = false;

        /* renamed from: c  reason: collision with root package name */
        public boolean f4270c = false;

        /* renamed from: f  reason: collision with root package name */
        public int f4276f = -1;

        /* renamed from: g  reason: collision with root package name */
        public int f4278g = -1;

        /* renamed from: h  reason: collision with root package name */
        public float f4280h = -1.0f;

        /* renamed from: i  reason: collision with root package name */
        public boolean f4282i = true;

        /* renamed from: j  reason: collision with root package name */
        public int f4284j = -1;

        /* renamed from: k  reason: collision with root package name */
        public int f4286k = -1;

        /* renamed from: l  reason: collision with root package name */
        public int f4288l = -1;

        /* renamed from: m  reason: collision with root package name */
        public int f4290m = -1;

        /* renamed from: n  reason: collision with root package name */
        public int f4292n = -1;

        /* renamed from: o  reason: collision with root package name */
        public int f4294o = -1;

        /* renamed from: p  reason: collision with root package name */
        public int f4296p = -1;

        /* renamed from: q  reason: collision with root package name */
        public int f4298q = -1;

        /* renamed from: r  reason: collision with root package name */
        public int f4300r = -1;

        /* renamed from: s  reason: collision with root package name */
        public int f4301s = -1;

        /* renamed from: t  reason: collision with root package name */
        public int f4302t = -1;

        /* renamed from: u  reason: collision with root package name */
        public int f4303u = -1;

        /* renamed from: v  reason: collision with root package name */
        public int f4304v = -1;

        /* renamed from: w  reason: collision with root package name */
        public int f4305w = -1;

        /* renamed from: x  reason: collision with root package name */
        public int f4306x = -1;

        /* renamed from: y  reason: collision with root package name */
        public float f4307y = 0.5f;

        /* renamed from: z  reason: collision with root package name */
        public float f4308z = 0.5f;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = Integer.MIN_VALUE;
        public int P = Integer.MIN_VALUE;
        public int Q = Integer.MIN_VALUE;
        public int R = Integer.MIN_VALUE;
        public int S = Integer.MIN_VALUE;
        public int T = Integer.MIN_VALUE;
        public int U = Integer.MIN_VALUE;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* renamed from: a0  reason: collision with root package name */
        public int f4267a0 = 0;

        /* renamed from: b0  reason: collision with root package name */
        public int f4269b0 = 0;

        /* renamed from: c0  reason: collision with root package name */
        public int f4271c0 = 0;

        /* renamed from: d0  reason: collision with root package name */
        public int f4273d0 = 0;

        /* renamed from: e0  reason: collision with root package name */
        public int f4275e0 = 0;

        /* renamed from: f0  reason: collision with root package name */
        public float f4277f0 = 1.0f;

        /* renamed from: g0  reason: collision with root package name */
        public float f4279g0 = 1.0f;

        /* renamed from: h0  reason: collision with root package name */
        public int f4281h0 = -1;

        /* renamed from: i0  reason: collision with root package name */
        public int f4283i0 = 0;

        /* renamed from: j0  reason: collision with root package name */
        public int f4285j0 = -1;

        /* renamed from: n0  reason: collision with root package name */
        public boolean f4293n0 = false;

        /* renamed from: o0  reason: collision with root package name */
        public boolean f4295o0 = false;

        /* renamed from: p0  reason: collision with root package name */
        public boolean f4297p0 = true;

        /* renamed from: q0  reason: collision with root package name */
        public int f4299q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f4265r0 = sparseIntArray;
            sparseIntArray.append(R$styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            f4265r0.append(R$styleable.Layout_layout_constraintLeft_toRightOf, 25);
            f4265r0.append(R$styleable.Layout_layout_constraintRight_toLeftOf, 28);
            f4265r0.append(R$styleable.Layout_layout_constraintRight_toRightOf, 29);
            f4265r0.append(R$styleable.Layout_layout_constraintTop_toTopOf, 35);
            f4265r0.append(R$styleable.Layout_layout_constraintTop_toBottomOf, 34);
            f4265r0.append(R$styleable.Layout_layout_constraintBottom_toTopOf, 4);
            f4265r0.append(R$styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            f4265r0.append(R$styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            f4265r0.append(R$styleable.Layout_layout_editor_absoluteX, 6);
            f4265r0.append(R$styleable.Layout_layout_editor_absoluteY, 7);
            f4265r0.append(R$styleable.Layout_layout_constraintGuide_begin, 17);
            f4265r0.append(R$styleable.Layout_layout_constraintGuide_end, 18);
            f4265r0.append(R$styleable.Layout_layout_constraintGuide_percent, 19);
            f4265r0.append(R$styleable.Layout_guidelineUseRtl, 90);
            f4265r0.append(R$styleable.Layout_android_orientation, 26);
            f4265r0.append(R$styleable.Layout_layout_constraintStart_toEndOf, 31);
            f4265r0.append(R$styleable.Layout_layout_constraintStart_toStartOf, 32);
            f4265r0.append(R$styleable.Layout_layout_constraintEnd_toStartOf, 10);
            f4265r0.append(R$styleable.Layout_layout_constraintEnd_toEndOf, 9);
            f4265r0.append(R$styleable.Layout_layout_goneMarginLeft, 13);
            f4265r0.append(R$styleable.Layout_layout_goneMarginTop, 16);
            f4265r0.append(R$styleable.Layout_layout_goneMarginRight, 14);
            f4265r0.append(R$styleable.Layout_layout_goneMarginBottom, 11);
            f4265r0.append(R$styleable.Layout_layout_goneMarginStart, 15);
            f4265r0.append(R$styleable.Layout_layout_goneMarginEnd, 12);
            f4265r0.append(R$styleable.Layout_layout_constraintVertical_weight, 38);
            f4265r0.append(R$styleable.Layout_layout_constraintHorizontal_weight, 37);
            f4265r0.append(R$styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            f4265r0.append(R$styleable.Layout_layout_constraintVertical_chainStyle, 40);
            f4265r0.append(R$styleable.Layout_layout_constraintHorizontal_bias, 20);
            f4265r0.append(R$styleable.Layout_layout_constraintVertical_bias, 36);
            f4265r0.append(R$styleable.Layout_layout_constraintDimensionRatio, 5);
            f4265r0.append(R$styleable.Layout_layout_constraintLeft_creator, 91);
            f4265r0.append(R$styleable.Layout_layout_constraintTop_creator, 91);
            f4265r0.append(R$styleable.Layout_layout_constraintRight_creator, 91);
            f4265r0.append(R$styleable.Layout_layout_constraintBottom_creator, 91);
            f4265r0.append(R$styleable.Layout_layout_constraintBaseline_creator, 91);
            f4265r0.append(R$styleable.Layout_android_layout_marginLeft, 23);
            f4265r0.append(R$styleable.Layout_android_layout_marginRight, 27);
            f4265r0.append(R$styleable.Layout_android_layout_marginStart, 30);
            f4265r0.append(R$styleable.Layout_android_layout_marginEnd, 8);
            f4265r0.append(R$styleable.Layout_android_layout_marginTop, 33);
            f4265r0.append(R$styleable.Layout_android_layout_marginBottom, 2);
            f4265r0.append(R$styleable.Layout_android_layout_width, 22);
            f4265r0.append(R$styleable.Layout_android_layout_height, 21);
            f4265r0.append(R$styleable.Layout_layout_constraintWidth, 41);
            f4265r0.append(R$styleable.Layout_layout_constraintHeight, 42);
            f4265r0.append(R$styleable.Layout_layout_constrainedWidth, 41);
            f4265r0.append(R$styleable.Layout_layout_constrainedHeight, 42);
            f4265r0.append(R$styleable.Layout_layout_wrapBehaviorInParent, 76);
            f4265r0.append(R$styleable.Layout_layout_constraintCircle, 61);
            f4265r0.append(R$styleable.Layout_layout_constraintCircleRadius, 62);
            f4265r0.append(R$styleable.Layout_layout_constraintCircleAngle, 63);
            f4265r0.append(R$styleable.Layout_layout_constraintWidth_percent, 69);
            f4265r0.append(R$styleable.Layout_layout_constraintHeight_percent, 70);
            f4265r0.append(R$styleable.Layout_chainUseRtl, 71);
            f4265r0.append(R$styleable.Layout_barrierDirection, 72);
            f4265r0.append(R$styleable.Layout_barrierMargin, 73);
            f4265r0.append(R$styleable.Layout_constraint_referenced_ids, 74);
            f4265r0.append(R$styleable.Layout_barrierAllowsGoneWidgets, 75);
        }

        public void a(b bVar) {
            this.f4266a = bVar.f4266a;
            this.f4272d = bVar.f4272d;
            this.f4268b = bVar.f4268b;
            this.f4274e = bVar.f4274e;
            this.f4276f = bVar.f4276f;
            this.f4278g = bVar.f4278g;
            this.f4280h = bVar.f4280h;
            this.f4282i = bVar.f4282i;
            this.f4284j = bVar.f4284j;
            this.f4286k = bVar.f4286k;
            this.f4288l = bVar.f4288l;
            this.f4290m = bVar.f4290m;
            this.f4292n = bVar.f4292n;
            this.f4294o = bVar.f4294o;
            this.f4296p = bVar.f4296p;
            this.f4298q = bVar.f4298q;
            this.f4300r = bVar.f4300r;
            this.f4301s = bVar.f4301s;
            this.f4302t = bVar.f4302t;
            this.f4303u = bVar.f4303u;
            this.f4304v = bVar.f4304v;
            this.f4305w = bVar.f4305w;
            this.f4306x = bVar.f4306x;
            this.f4307y = bVar.f4307y;
            this.f4308z = bVar.f4308z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.f4267a0 = bVar.f4267a0;
            this.f4269b0 = bVar.f4269b0;
            this.f4271c0 = bVar.f4271c0;
            this.f4273d0 = bVar.f4273d0;
            this.f4275e0 = bVar.f4275e0;
            this.f4277f0 = bVar.f4277f0;
            this.f4279g0 = bVar.f4279g0;
            this.f4281h0 = bVar.f4281h0;
            this.f4283i0 = bVar.f4283i0;
            this.f4285j0 = bVar.f4285j0;
            this.f4291m0 = bVar.f4291m0;
            int[] iArr = bVar.f4287k0;
            if (iArr != null && bVar.f4289l0 == null) {
                this.f4287k0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f4287k0 = null;
            }
            this.f4289l0 = bVar.f4289l0;
            this.f4293n0 = bVar.f4293n0;
            this.f4295o0 = bVar.f4295o0;
            this.f4297p0 = bVar.f4297p0;
            this.f4299q0 = bVar.f4299q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Layout);
            this.f4268b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                int i11 = f4265r0.get(index);
                switch (i11) {
                    case 1:
                        this.f4300r = c.p(obtainStyledAttributes, index, this.f4300r);
                        break;
                    case 2:
                        this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f4298q = c.p(obtainStyledAttributes, index, this.f4298q);
                        break;
                    case 4:
                        this.f4296p = c.p(obtainStyledAttributes, index, this.f4296p);
                        break;
                    case 5:
                        this.A = obtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = obtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = obtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case 9:
                        this.f4306x = c.p(obtainStyledAttributes, index, this.f4306x);
                        break;
                    case 10:
                        this.f4305w = c.p(obtainStyledAttributes, index, this.f4305w);
                        break;
                    case 11:
                        this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = obtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = obtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = obtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = obtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f4276f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4276f);
                        break;
                    case 18:
                        this.f4278g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f4278g);
                        break;
                    case 19:
                        this.f4280h = obtainStyledAttributes.getFloat(index, this.f4280h);
                        break;
                    case 20:
                        this.f4307y = obtainStyledAttributes.getFloat(index, this.f4307y);
                        break;
                    case 21:
                        this.f4274e = obtainStyledAttributes.getLayoutDimension(index, this.f4274e);
                        break;
                    case 22:
                        this.f4272d = obtainStyledAttributes.getLayoutDimension(index, this.f4272d);
                        break;
                    case 23:
                        this.H = obtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f4284j = c.p(obtainStyledAttributes, index, this.f4284j);
                        break;
                    case 25:
                        this.f4286k = c.p(obtainStyledAttributes, index, this.f4286k);
                        break;
                    case 26:
                        this.G = obtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = obtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f4288l = c.p(obtainStyledAttributes, index, this.f4288l);
                        break;
                    case 29:
                        this.f4290m = c.p(obtainStyledAttributes, index, this.f4290m);
                        break;
                    case 30:
                        this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f4303u = c.p(obtainStyledAttributes, index, this.f4303u);
                        break;
                    case 32:
                        this.f4304v = c.p(obtainStyledAttributes, index, this.f4304v);
                        break;
                    case 33:
                        this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.f4294o = c.p(obtainStyledAttributes, index, this.f4294o);
                        break;
                    case 35:
                        this.f4292n = c.p(obtainStyledAttributes, index, this.f4292n);
                        break;
                    case 36:
                        this.f4308z = obtainStyledAttributes.getFloat(index, this.f4308z);
                        break;
                    case 37:
                        this.W = obtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = obtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = obtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = obtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        c.q(this, obtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        c.q(this, obtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.B = c.p(obtainStyledAttributes, index, this.B);
                                continue;
                            case 62:
                                this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                continue;
                            case 63:
                                this.D = obtainStyledAttributes.getFloat(index, this.D);
                                continue;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.f4277f0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        continue;
                                    case 70:
                                        this.f4279g0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        continue;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        continue;
                                    case 72:
                                        this.f4281h0 = obtainStyledAttributes.getInt(index, this.f4281h0);
                                        continue;
                                    case 73:
                                        this.f4283i0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f4283i0);
                                        continue;
                                    case 74:
                                        this.f4289l0 = obtainStyledAttributes.getString(index);
                                        continue;
                                    case 75:
                                        this.f4297p0 = obtainStyledAttributes.getBoolean(index, this.f4297p0);
                                        continue;
                                    case 76:
                                        this.f4299q0 = obtainStyledAttributes.getInt(index, this.f4299q0);
                                        continue;
                                    case 77:
                                        this.f4301s = c.p(obtainStyledAttributes, index, this.f4301s);
                                        continue;
                                    case 78:
                                        this.f4302t = c.p(obtainStyledAttributes, index, this.f4302t);
                                        continue;
                                    case 79:
                                        this.U = obtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        continue;
                                    case 80:
                                        this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        continue;
                                    case 81:
                                        this.Z = obtainStyledAttributes.getInt(index, this.Z);
                                        continue;
                                    case 82:
                                        this.f4267a0 = obtainStyledAttributes.getInt(index, this.f4267a0);
                                        continue;
                                    case 83:
                                        this.f4271c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f4271c0);
                                        continue;
                                    case 84:
                                        this.f4269b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f4269b0);
                                        continue;
                                    case 85:
                                        this.f4275e0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f4275e0);
                                        continue;
                                    case 86:
                                        this.f4273d0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f4273d0);
                                        continue;
                                    case 87:
                                        this.f4293n0 = obtainStyledAttributes.getBoolean(index, this.f4293n0);
                                        continue;
                                    case 88:
                                        this.f4295o0 = obtainStyledAttributes.getBoolean(index, this.f4295o0);
                                        continue;
                                    case 89:
                                        this.f4291m0 = obtainStyledAttributes.getString(index);
                                        continue;
                                    case 90:
                                        this.f4282i = obtainStyledAttributes.getBoolean(index, this.f4282i);
                                        continue;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f4265r0.get(index));
                                        continue;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f4265r0.get(index));
                                        continue;
                                        continue;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0044c {

        /* renamed from: o  reason: collision with root package name */
        private static SparseIntArray f4309o;

        /* renamed from: a  reason: collision with root package name */
        public boolean f4310a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f4311b = -1;

        /* renamed from: c  reason: collision with root package name */
        public int f4312c = 0;

        /* renamed from: d  reason: collision with root package name */
        public String f4313d = null;

        /* renamed from: e  reason: collision with root package name */
        public int f4314e = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f4315f = 0;

        /* renamed from: g  reason: collision with root package name */
        public float f4316g = Float.NaN;

        /* renamed from: h  reason: collision with root package name */
        public int f4317h = -1;

        /* renamed from: i  reason: collision with root package name */
        public float f4318i = Float.NaN;

        /* renamed from: j  reason: collision with root package name */
        public float f4319j = Float.NaN;

        /* renamed from: k  reason: collision with root package name */
        public int f4320k = -1;

        /* renamed from: l  reason: collision with root package name */
        public String f4321l = null;

        /* renamed from: m  reason: collision with root package name */
        public int f4322m = -3;

        /* renamed from: n  reason: collision with root package name */
        public int f4323n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f4309o = sparseIntArray;
            sparseIntArray.append(R$styleable.Motion_motionPathRotate, 1);
            f4309o.append(R$styleable.Motion_pathMotionArc, 2);
            f4309o.append(R$styleable.Motion_transitionEasing, 3);
            f4309o.append(R$styleable.Motion_drawPath, 4);
            f4309o.append(R$styleable.Motion_animateRelativeTo, 5);
            f4309o.append(R$styleable.Motion_animateCircleAngleTo, 6);
            f4309o.append(R$styleable.Motion_motionStagger, 7);
            f4309o.append(R$styleable.Motion_quantizeMotionSteps, 8);
            f4309o.append(R$styleable.Motion_quantizeMotionPhase, 9);
            f4309o.append(R$styleable.Motion_quantizeMotionInterpolator, 10);
        }

        public void a(C0044c c0044c) {
            this.f4310a = c0044c.f4310a;
            this.f4311b = c0044c.f4311b;
            this.f4313d = c0044c.f4313d;
            this.f4314e = c0044c.f4314e;
            this.f4315f = c0044c.f4315f;
            this.f4318i = c0044c.f4318i;
            this.f4316g = c0044c.f4316g;
            this.f4317h = c0044c.f4317h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Motion);
            this.f4310a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                switch (f4309o.get(index)) {
                    case 1:
                        this.f4318i = obtainStyledAttributes.getFloat(index, this.f4318i);
                        break;
                    case 2:
                        this.f4314e = obtainStyledAttributes.getInt(index, this.f4314e);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            this.f4313d = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            this.f4313d = r0.b.f51284c[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        this.f4315f = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f4311b = c.p(obtainStyledAttributes, index, this.f4311b);
                        break;
                    case 6:
                        this.f4312c = obtainStyledAttributes.getInteger(index, this.f4312c);
                        break;
                    case 7:
                        this.f4316g = obtainStyledAttributes.getFloat(index, this.f4316g);
                        break;
                    case 8:
                        this.f4320k = obtainStyledAttributes.getInteger(index, this.f4320k);
                        break;
                    case 9:
                        this.f4319j = obtainStyledAttributes.getFloat(index, this.f4319j);
                        break;
                    case 10:
                        int i11 = obtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                            this.f4323n = resourceId;
                            if (resourceId != -1) {
                                this.f4322m = -2;
                                break;
                            } else {
                                break;
                            }
                        } else if (i11 == 3) {
                            String string = obtainStyledAttributes.getString(index);
                            this.f4321l = string;
                            if (string.indexOf("/") > 0) {
                                this.f4323n = obtainStyledAttributes.getResourceId(index, -1);
                                this.f4322m = -2;
                                break;
                            } else {
                                this.f4322m = -1;
                                break;
                            }
                        } else {
                            this.f4322m = obtainStyledAttributes.getInteger(index, this.f4323n);
                            break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public boolean f4324a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f4325b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f4326c = 0;

        /* renamed from: d  reason: collision with root package name */
        public float f4327d = 1.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f4328e = Float.NaN;

        public void a(d dVar) {
            this.f4324a = dVar.f4324a;
            this.f4325b = dVar.f4325b;
            this.f4327d = dVar.f4327d;
            this.f4328e = dVar.f4328e;
            this.f4326c = dVar.f4326c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PropertySet);
            this.f4324a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.PropertySet_android_alpha) {
                    this.f4327d = obtainStyledAttributes.getFloat(index, this.f4327d);
                } else if (index == R$styleable.PropertySet_android_visibility) {
                    this.f4325b = obtainStyledAttributes.getInt(index, this.f4325b);
                    this.f4325b = c.f4237f[this.f4325b];
                } else if (index == R$styleable.PropertySet_visibilityMode) {
                    this.f4326c = obtainStyledAttributes.getInt(index, this.f4326c);
                } else if (index == R$styleable.PropertySet_motionProgress) {
                    this.f4328e = obtainStyledAttributes.getFloat(index, this.f4328e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: o  reason: collision with root package name */
        private static SparseIntArray f4329o;

        /* renamed from: a  reason: collision with root package name */
        public boolean f4330a = false;

        /* renamed from: b  reason: collision with root package name */
        public float f4331b = 0.0f;

        /* renamed from: c  reason: collision with root package name */
        public float f4332c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        public float f4333d = 0.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f4334e = 1.0f;

        /* renamed from: f  reason: collision with root package name */
        public float f4335f = 1.0f;

        /* renamed from: g  reason: collision with root package name */
        public float f4336g = Float.NaN;

        /* renamed from: h  reason: collision with root package name */
        public float f4337h = Float.NaN;

        /* renamed from: i  reason: collision with root package name */
        public int f4338i = -1;

        /* renamed from: j  reason: collision with root package name */
        public float f4339j = 0.0f;

        /* renamed from: k  reason: collision with root package name */
        public float f4340k = 0.0f;

        /* renamed from: l  reason: collision with root package name */
        public float f4341l = 0.0f;

        /* renamed from: m  reason: collision with root package name */
        public boolean f4342m = false;

        /* renamed from: n  reason: collision with root package name */
        public float f4343n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f4329o = sparseIntArray;
            sparseIntArray.append(R$styleable.Transform_android_rotation, 1);
            f4329o.append(R$styleable.Transform_android_rotationX, 2);
            f4329o.append(R$styleable.Transform_android_rotationY, 3);
            f4329o.append(R$styleable.Transform_android_scaleX, 4);
            f4329o.append(R$styleable.Transform_android_scaleY, 5);
            f4329o.append(R$styleable.Transform_android_transformPivotX, 6);
            f4329o.append(R$styleable.Transform_android_transformPivotY, 7);
            f4329o.append(R$styleable.Transform_android_translationX, 8);
            f4329o.append(R$styleable.Transform_android_translationY, 9);
            f4329o.append(R$styleable.Transform_android_translationZ, 10);
            f4329o.append(R$styleable.Transform_android_elevation, 11);
            f4329o.append(R$styleable.Transform_transformPivotTarget, 12);
        }

        public void a(e eVar) {
            this.f4330a = eVar.f4330a;
            this.f4331b = eVar.f4331b;
            this.f4332c = eVar.f4332c;
            this.f4333d = eVar.f4333d;
            this.f4334e = eVar.f4334e;
            this.f4335f = eVar.f4335f;
            this.f4336g = eVar.f4336g;
            this.f4337h = eVar.f4337h;
            this.f4338i = eVar.f4338i;
            this.f4339j = eVar.f4339j;
            this.f4340k = eVar.f4340k;
            this.f4341l = eVar.f4341l;
            this.f4342m = eVar.f4342m;
            this.f4343n = eVar.f4343n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Transform);
            this.f4330a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                switch (f4329o.get(index)) {
                    case 1:
                        this.f4331b = obtainStyledAttributes.getFloat(index, this.f4331b);
                        break;
                    case 2:
                        this.f4332c = obtainStyledAttributes.getFloat(index, this.f4332c);
                        break;
                    case 3:
                        this.f4333d = obtainStyledAttributes.getFloat(index, this.f4333d);
                        break;
                    case 4:
                        this.f4334e = obtainStyledAttributes.getFloat(index, this.f4334e);
                        break;
                    case 5:
                        this.f4335f = obtainStyledAttributes.getFloat(index, this.f4335f);
                        break;
                    case 6:
                        this.f4336g = obtainStyledAttributes.getDimension(index, this.f4336g);
                        break;
                    case 7:
                        this.f4337h = obtainStyledAttributes.getDimension(index, this.f4337h);
                        break;
                    case 8:
                        this.f4339j = obtainStyledAttributes.getDimension(index, this.f4339j);
                        break;
                    case 9:
                        this.f4340k = obtainStyledAttributes.getDimension(index, this.f4340k);
                        break;
                    case 10:
                        this.f4341l = obtainStyledAttributes.getDimension(index, this.f4341l);
                        break;
                    case 11:
                        this.f4342m = true;
                        this.f4343n = obtainStyledAttributes.getDimension(index, this.f4343n);
                        break;
                    case 12:
                        this.f4338i = c.p(obtainStyledAttributes, index, this.f4338i);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        f4238g.append(R$styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        f4238g.append(R$styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        f4238g.append(R$styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        f4238g.append(R$styleable.Constraint_layout_constraintRight_toRightOf, 30);
        f4238g.append(R$styleable.Constraint_layout_constraintTop_toTopOf, 36);
        f4238g.append(R$styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        f4238g.append(R$styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        f4238g.append(R$styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        f4238g.append(R$styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        f4238g.append(R$styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
        f4238g.append(R$styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
        f4238g.append(R$styleable.Constraint_layout_editor_absoluteX, 6);
        f4238g.append(R$styleable.Constraint_layout_editor_absoluteY, 7);
        f4238g.append(R$styleable.Constraint_layout_constraintGuide_begin, 17);
        f4238g.append(R$styleable.Constraint_layout_constraintGuide_end, 18);
        f4238g.append(R$styleable.Constraint_layout_constraintGuide_percent, 19);
        f4238g.append(R$styleable.Constraint_guidelineUseRtl, 99);
        f4238g.append(R$styleable.Constraint_android_orientation, 27);
        f4238g.append(R$styleable.Constraint_layout_constraintStart_toEndOf, 32);
        f4238g.append(R$styleable.Constraint_layout_constraintStart_toStartOf, 33);
        f4238g.append(R$styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        f4238g.append(R$styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        f4238g.append(R$styleable.Constraint_layout_goneMarginLeft, 13);
        f4238g.append(R$styleable.Constraint_layout_goneMarginTop, 16);
        f4238g.append(R$styleable.Constraint_layout_goneMarginRight, 14);
        f4238g.append(R$styleable.Constraint_layout_goneMarginBottom, 11);
        f4238g.append(R$styleable.Constraint_layout_goneMarginStart, 15);
        f4238g.append(R$styleable.Constraint_layout_goneMarginEnd, 12);
        f4238g.append(R$styleable.Constraint_layout_constraintVertical_weight, 40);
        f4238g.append(R$styleable.Constraint_layout_constraintHorizontal_weight, 39);
        f4238g.append(R$styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        f4238g.append(R$styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        f4238g.append(R$styleable.Constraint_layout_constraintHorizontal_bias, 20);
        f4238g.append(R$styleable.Constraint_layout_constraintVertical_bias, 37);
        f4238g.append(R$styleable.Constraint_layout_constraintDimensionRatio, 5);
        f4238g.append(R$styleable.Constraint_layout_constraintLeft_creator, 87);
        f4238g.append(R$styleable.Constraint_layout_constraintTop_creator, 87);
        f4238g.append(R$styleable.Constraint_layout_constraintRight_creator, 87);
        f4238g.append(R$styleable.Constraint_layout_constraintBottom_creator, 87);
        f4238g.append(R$styleable.Constraint_layout_constraintBaseline_creator, 87);
        f4238g.append(R$styleable.Constraint_android_layout_marginLeft, 24);
        f4238g.append(R$styleable.Constraint_android_layout_marginRight, 28);
        f4238g.append(R$styleable.Constraint_android_layout_marginStart, 31);
        f4238g.append(R$styleable.Constraint_android_layout_marginEnd, 8);
        f4238g.append(R$styleable.Constraint_android_layout_marginTop, 34);
        f4238g.append(R$styleable.Constraint_android_layout_marginBottom, 2);
        f4238g.append(R$styleable.Constraint_android_layout_width, 23);
        f4238g.append(R$styleable.Constraint_android_layout_height, 21);
        f4238g.append(R$styleable.Constraint_layout_constraintWidth, 95);
        f4238g.append(R$styleable.Constraint_layout_constraintHeight, 96);
        f4238g.append(R$styleable.Constraint_android_visibility, 22);
        f4238g.append(R$styleable.Constraint_android_alpha, 43);
        f4238g.append(R$styleable.Constraint_android_elevation, 44);
        f4238g.append(R$styleable.Constraint_android_rotationX, 45);
        f4238g.append(R$styleable.Constraint_android_rotationY, 46);
        f4238g.append(R$styleable.Constraint_android_rotation, 60);
        f4238g.append(R$styleable.Constraint_android_scaleX, 47);
        f4238g.append(R$styleable.Constraint_android_scaleY, 48);
        f4238g.append(R$styleable.Constraint_android_transformPivotX, 49);
        f4238g.append(R$styleable.Constraint_android_transformPivotY, 50);
        f4238g.append(R$styleable.Constraint_android_translationX, 51);
        f4238g.append(R$styleable.Constraint_android_translationY, 52);
        f4238g.append(R$styleable.Constraint_android_translationZ, 53);
        f4238g.append(R$styleable.Constraint_layout_constraintWidth_default, 54);
        f4238g.append(R$styleable.Constraint_layout_constraintHeight_default, 55);
        f4238g.append(R$styleable.Constraint_layout_constraintWidth_max, 56);
        f4238g.append(R$styleable.Constraint_layout_constraintHeight_max, 57);
        f4238g.append(R$styleable.Constraint_layout_constraintWidth_min, 58);
        f4238g.append(R$styleable.Constraint_layout_constraintHeight_min, 59);
        f4238g.append(R$styleable.Constraint_layout_constraintCircle, 61);
        f4238g.append(R$styleable.Constraint_layout_constraintCircleRadius, 62);
        f4238g.append(R$styleable.Constraint_layout_constraintCircleAngle, 63);
        f4238g.append(R$styleable.Constraint_animateRelativeTo, 64);
        f4238g.append(R$styleable.Constraint_transitionEasing, 65);
        f4238g.append(R$styleable.Constraint_drawPath, 66);
        f4238g.append(R$styleable.Constraint_transitionPathRotate, 67);
        f4238g.append(R$styleable.Constraint_motionStagger, 79);
        f4238g.append(R$styleable.Constraint_android_id, 38);
        f4238g.append(R$styleable.Constraint_motionProgress, 68);
        f4238g.append(R$styleable.Constraint_layout_constraintWidth_percent, 69);
        f4238g.append(R$styleable.Constraint_layout_constraintHeight_percent, 70);
        f4238g.append(R$styleable.Constraint_layout_wrapBehaviorInParent, 97);
        f4238g.append(R$styleable.Constraint_chainUseRtl, 71);
        f4238g.append(R$styleable.Constraint_barrierDirection, 72);
        f4238g.append(R$styleable.Constraint_barrierMargin, 73);
        f4238g.append(R$styleable.Constraint_constraint_referenced_ids, 74);
        f4238g.append(R$styleable.Constraint_barrierAllowsGoneWidgets, 75);
        f4238g.append(R$styleable.Constraint_pathMotionArc, 76);
        f4238g.append(R$styleable.Constraint_layout_constraintTag, 77);
        f4238g.append(R$styleable.Constraint_visibilityMode, 78);
        f4238g.append(R$styleable.Constraint_layout_constrainedWidth, 80);
        f4238g.append(R$styleable.Constraint_layout_constrainedHeight, 81);
        f4238g.append(R$styleable.Constraint_polarRelativeTo, 82);
        f4238g.append(R$styleable.Constraint_transformPivotTarget, 83);
        f4238g.append(R$styleable.Constraint_quantizeMotionSteps, 84);
        f4238g.append(R$styleable.Constraint_quantizeMotionPhase, 85);
        f4238g.append(R$styleable.Constraint_quantizeMotionInterpolator, 86);
        SparseIntArray sparseIntArray = f4239h;
        int i10 = R$styleable.ConstraintOverride_layout_editor_absoluteY;
        sparseIntArray.append(i10, 6);
        f4239h.append(i10, 7);
        f4239h.append(R$styleable.ConstraintOverride_android_orientation, 27);
        f4239h.append(R$styleable.ConstraintOverride_layout_goneMarginLeft, 13);
        f4239h.append(R$styleable.ConstraintOverride_layout_goneMarginTop, 16);
        f4239h.append(R$styleable.ConstraintOverride_layout_goneMarginRight, 14);
        f4239h.append(R$styleable.ConstraintOverride_layout_goneMarginBottom, 11);
        f4239h.append(R$styleable.ConstraintOverride_layout_goneMarginStart, 15);
        f4239h.append(R$styleable.ConstraintOverride_layout_goneMarginEnd, 12);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintTop_creator, 87);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintRight_creator, 87);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
        f4239h.append(R$styleable.ConstraintOverride_android_layout_marginLeft, 24);
        f4239h.append(R$styleable.ConstraintOverride_android_layout_marginRight, 28);
        f4239h.append(R$styleable.ConstraintOverride_android_layout_marginStart, 31);
        f4239h.append(R$styleable.ConstraintOverride_android_layout_marginEnd, 8);
        f4239h.append(R$styleable.ConstraintOverride_android_layout_marginTop, 34);
        f4239h.append(R$styleable.ConstraintOverride_android_layout_marginBottom, 2);
        f4239h.append(R$styleable.ConstraintOverride_android_layout_width, 23);
        f4239h.append(R$styleable.ConstraintOverride_android_layout_height, 21);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintWidth, 95);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintHeight, 96);
        f4239h.append(R$styleable.ConstraintOverride_android_visibility, 22);
        f4239h.append(R$styleable.ConstraintOverride_android_alpha, 43);
        f4239h.append(R$styleable.ConstraintOverride_android_elevation, 44);
        f4239h.append(R$styleable.ConstraintOverride_android_rotationX, 45);
        f4239h.append(R$styleable.ConstraintOverride_android_rotationY, 46);
        f4239h.append(R$styleable.ConstraintOverride_android_rotation, 60);
        f4239h.append(R$styleable.ConstraintOverride_android_scaleX, 47);
        f4239h.append(R$styleable.ConstraintOverride_android_scaleY, 48);
        f4239h.append(R$styleable.ConstraintOverride_android_transformPivotX, 49);
        f4239h.append(R$styleable.ConstraintOverride_android_transformPivotY, 50);
        f4239h.append(R$styleable.ConstraintOverride_android_translationX, 51);
        f4239h.append(R$styleable.ConstraintOverride_android_translationY, 52);
        f4239h.append(R$styleable.ConstraintOverride_android_translationZ, 53);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintWidth_default, 54);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintHeight_default, 55);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintWidth_max, 56);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintHeight_max, 57);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintWidth_min, 58);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintHeight_min, 59);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
        f4239h.append(R$styleable.ConstraintOverride_animateRelativeTo, 64);
        f4239h.append(R$styleable.ConstraintOverride_transitionEasing, 65);
        f4239h.append(R$styleable.ConstraintOverride_drawPath, 66);
        f4239h.append(R$styleable.ConstraintOverride_transitionPathRotate, 67);
        f4239h.append(R$styleable.ConstraintOverride_motionStagger, 79);
        f4239h.append(R$styleable.ConstraintOverride_android_id, 38);
        f4239h.append(R$styleable.ConstraintOverride_motionTarget, 98);
        f4239h.append(R$styleable.ConstraintOverride_motionProgress, 68);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
        f4239h.append(R$styleable.ConstraintOverride_chainUseRtl, 71);
        f4239h.append(R$styleable.ConstraintOverride_barrierDirection, 72);
        f4239h.append(R$styleable.ConstraintOverride_barrierMargin, 73);
        f4239h.append(R$styleable.ConstraintOverride_constraint_referenced_ids, 74);
        f4239h.append(R$styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        f4239h.append(R$styleable.ConstraintOverride_pathMotionArc, 76);
        f4239h.append(R$styleable.ConstraintOverride_layout_constraintTag, 77);
        f4239h.append(R$styleable.ConstraintOverride_visibilityMode, 78);
        f4239h.append(R$styleable.ConstraintOverride_layout_constrainedWidth, 80);
        f4239h.append(R$styleable.ConstraintOverride_layout_constrainedHeight, 81);
        f4239h.append(R$styleable.ConstraintOverride_polarRelativeTo, 82);
        f4239h.append(R$styleable.ConstraintOverride_transformPivotTarget, 83);
        f4239h.append(R$styleable.ConstraintOverride_quantizeMotionSteps, 84);
        f4239h.append(R$styleable.ConstraintOverride_quantizeMotionPhase, 85);
        f4239h.append(R$styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
        f4239h.append(R$styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    private int[] k(View view, String str) {
        int i10;
        Object g10;
        String[] split = str.split(SchemaConstants.SEPARATOR_COMMA);
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i11 = 0;
        int i12 = 0;
        while (i11 < split.length) {
            String trim = split[i11].trim();
            try {
                i10 = R$id.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i10 = 0;
            }
            if (i10 == 0) {
                i10 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i10 == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (g10 = ((ConstraintLayout) view.getParent()).g(0, trim)) != null && (g10 instanceof Integer)) {
                i10 = ((Integer) g10).intValue();
            }
            iArr[i12] = i10;
            i11++;
            i12++;
        }
        if (i12 != split.length) {
            return Arrays.copyOf(iArr, i12);
        }
        return iArr;
    }

    private a l(Context context, AttributeSet attributeSet, boolean z10) {
        int[] iArr;
        a aVar = new a();
        if (z10) {
            iArr = R$styleable.ConstraintOverride;
        } else {
            iArr = R$styleable.Constraint;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        t(context, aVar, obtainStyledAttributes, z10);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private a m(int i10) {
        if (!this.f4244e.containsKey(Integer.valueOf(i10))) {
            this.f4244e.put(Integer.valueOf(i10), new a());
        }
        return this.f4244e.get(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int p(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        if (resourceId == -1) {
            return typedArray.getInt(i10, -1);
        }
        return resourceId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void q(java.lang.Object r4, android.content.res.TypedArray r5, int r6, int r7) {
        /*
            if (r4 != 0) goto L3
            return
        L3:
            android.util.TypedValue r0 = r5.peekValue(r6)
            int r0 = r0.type
            r1 = 3
            if (r0 == r1) goto L6f
            r1 = 5
            r2 = 0
            if (r0 == r1) goto L26
            int r5 = r5.getInt(r6, r2)
            r6 = -4
            r0 = -2
            if (r5 == r6) goto L22
            r6 = -3
            if (r5 == r6) goto L20
            if (r5 == r0) goto L2a
            r6 = -1
            if (r5 == r6) goto L2a
        L20:
            r5 = r2
            goto L2d
        L22:
            r2 = 1
            r5 = r2
            r2 = r0
            goto L2d
        L26:
            int r5 = r5.getDimensionPixelSize(r6, r2)
        L2a:
            r3 = r2
            r2 = r5
            r5 = r3
        L2d:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r6 == 0) goto L3f
            androidx.constraintlayout.widget.ConstraintLayout$b r4 = (androidx.constraintlayout.widget.ConstraintLayout.b) r4
            if (r7 != 0) goto L3a
            r4.width = r2
            r4.f4153a0 = r5
            goto L6e
        L3a:
            r4.height = r2
            r4.f4155b0 = r5
            goto L6e
        L3f:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.c.b
            if (r6 == 0) goto L51
            androidx.constraintlayout.widget.c$b r4 = (androidx.constraintlayout.widget.c.b) r4
            if (r7 != 0) goto L4c
            r4.f4272d = r2
            r4.f4293n0 = r5
            goto L6e
        L4c:
            r4.f4274e = r2
            r4.f4295o0 = r5
            goto L6e
        L51:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.c.a.C0043a
            if (r6 == 0) goto L6e
            androidx.constraintlayout.widget.c$a$a r4 = (androidx.constraintlayout.widget.c.a.C0043a) r4
            if (r7 != 0) goto L64
            r6 = 23
            r4.b(r6, r2)
            r6 = 80
            r4.d(r6, r5)
            goto L6e
        L64:
            r6 = 21
            r4.b(r6, r2)
            r6 = 81
            r4.d(r6, r5)
        L6e:
            return
        L6f:
            java.lang.String r5 = r5.getString(r6)
            r(r4, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.c.q(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    static void r(Object obj, String str, int i10) {
        if (str == null) {
            return;
        }
        int indexOf = str.indexOf(61);
        int length = str.length();
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            String substring2 = str.substring(indexOf + 1);
            if (substring2.length() > 0) {
                String trim = substring.trim();
                String trim2 = substring2.trim();
                if ("ratio".equalsIgnoreCase(trim)) {
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar).width = 0;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar).height = 0;
                        }
                        s(bVar, trim2);
                        return;
                    } else if (obj instanceof b) {
                        ((b) obj).A = trim2;
                        return;
                    } else if (obj instanceof a.C0043a) {
                        ((a.C0043a) obj).c(5, trim2);
                        return;
                    } else {
                        return;
                    }
                }
                try {
                    if ("weight".equalsIgnoreCase(trim)) {
                        float parseFloat = Float.parseFloat(trim2);
                        if (obj instanceof ConstraintLayout.b) {
                            ConstraintLayout.b bVar2 = (ConstraintLayout.b) obj;
                            if (i10 == 0) {
                                ((ViewGroup.MarginLayoutParams) bVar2).width = 0;
                                bVar2.L = parseFloat;
                            } else {
                                ((ViewGroup.MarginLayoutParams) bVar2).height = 0;
                                bVar2.M = parseFloat;
                            }
                        } else if (obj instanceof b) {
                            b bVar3 = (b) obj;
                            if (i10 == 0) {
                                bVar3.f4272d = 0;
                                bVar3.W = parseFloat;
                            } else {
                                bVar3.f4274e = 0;
                                bVar3.V = parseFloat;
                            }
                        } else if (obj instanceof a.C0043a) {
                            a.C0043a c0043a = (a.C0043a) obj;
                            if (i10 == 0) {
                                c0043a.b(23, 0);
                                c0043a.a(39, parseFloat);
                            } else {
                                c0043a.b(21, 0);
                                c0043a.a(40, parseFloat);
                            }
                        }
                    } else if ("parent".equalsIgnoreCase(trim)) {
                        float max = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(trim2)));
                        if (obj instanceof ConstraintLayout.b) {
                            ConstraintLayout.b bVar4 = (ConstraintLayout.b) obj;
                            if (i10 == 0) {
                                ((ViewGroup.MarginLayoutParams) bVar4).width = 0;
                                bVar4.V = max;
                                bVar4.P = 2;
                            } else {
                                ((ViewGroup.MarginLayoutParams) bVar4).height = 0;
                                bVar4.W = max;
                                bVar4.Q = 2;
                            }
                        } else if (obj instanceof b) {
                            b bVar5 = (b) obj;
                            if (i10 == 0) {
                                bVar5.f4272d = 0;
                                bVar5.f4277f0 = max;
                                bVar5.Z = 2;
                            } else {
                                bVar5.f4274e = 0;
                                bVar5.f4279g0 = max;
                                bVar5.f4267a0 = 2;
                            }
                        } else if (obj instanceof a.C0043a) {
                            a.C0043a c0043a2 = (a.C0043a) obj;
                            if (i10 == 0) {
                                c0043a2.b(23, 0);
                                c0043a2.b(54, 2);
                            } else {
                                c0043a2.b(21, 0);
                                c0043a2.b(55, 2);
                            }
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void s(ConstraintLayout.b bVar, String str) {
        float f10 = Float.NaN;
        int i10 = -1;
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i11 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    i10 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    i10 = 1;
                }
                i11 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            try {
                if (indexOf2 >= 0 && indexOf2 < length - 1) {
                    String substring2 = str.substring(i11, indexOf2);
                    String substring3 = str.substring(indexOf2 + 1);
                    if (substring2.length() > 0 && substring3.length() > 0) {
                        float parseFloat = Float.parseFloat(substring2);
                        float parseFloat2 = Float.parseFloat(substring3);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            f10 = i10 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                        }
                    }
                } else {
                    String substring4 = str.substring(i11);
                    if (substring4.length() > 0) {
                        f10 = Float.parseFloat(substring4);
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        bVar.I = str;
        bVar.J = f10;
        bVar.K = i10;
    }

    private void t(Context context, a aVar, TypedArray typedArray, boolean z10) {
        if (z10) {
            u(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != R$styleable.Constraint_android_id && R$styleable.Constraint_android_layout_marginStart != index && R$styleable.Constraint_android_layout_marginEnd != index) {
                aVar.f4248d.f4310a = true;
                aVar.f4249e.f4268b = true;
                aVar.f4247c.f4324a = true;
                aVar.f4250f.f4330a = true;
            }
            switch (f4238g.get(index)) {
                case 1:
                    b bVar = aVar.f4249e;
                    bVar.f4300r = p(typedArray, index, bVar.f4300r);
                    break;
                case 2:
                    b bVar2 = aVar.f4249e;
                    bVar2.K = typedArray.getDimensionPixelSize(index, bVar2.K);
                    break;
                case 3:
                    b bVar3 = aVar.f4249e;
                    bVar3.f4298q = p(typedArray, index, bVar3.f4298q);
                    break;
                case 4:
                    b bVar4 = aVar.f4249e;
                    bVar4.f4296p = p(typedArray, index, bVar4.f4296p);
                    break;
                case 5:
                    aVar.f4249e.A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f4249e;
                    bVar5.E = typedArray.getDimensionPixelOffset(index, bVar5.E);
                    break;
                case 7:
                    b bVar6 = aVar.f4249e;
                    bVar6.F = typedArray.getDimensionPixelOffset(index, bVar6.F);
                    break;
                case 8:
                    b bVar7 = aVar.f4249e;
                    bVar7.L = typedArray.getDimensionPixelSize(index, bVar7.L);
                    break;
                case 9:
                    b bVar8 = aVar.f4249e;
                    bVar8.f4306x = p(typedArray, index, bVar8.f4306x);
                    break;
                case 10:
                    b bVar9 = aVar.f4249e;
                    bVar9.f4305w = p(typedArray, index, bVar9.f4305w);
                    break;
                case 11:
                    b bVar10 = aVar.f4249e;
                    bVar10.R = typedArray.getDimensionPixelSize(index, bVar10.R);
                    break;
                case 12:
                    b bVar11 = aVar.f4249e;
                    bVar11.S = typedArray.getDimensionPixelSize(index, bVar11.S);
                    break;
                case 13:
                    b bVar12 = aVar.f4249e;
                    bVar12.O = typedArray.getDimensionPixelSize(index, bVar12.O);
                    break;
                case 14:
                    b bVar13 = aVar.f4249e;
                    bVar13.Q = typedArray.getDimensionPixelSize(index, bVar13.Q);
                    break;
                case 15:
                    b bVar14 = aVar.f4249e;
                    bVar14.T = typedArray.getDimensionPixelSize(index, bVar14.T);
                    break;
                case 16:
                    b bVar15 = aVar.f4249e;
                    bVar15.P = typedArray.getDimensionPixelSize(index, bVar15.P);
                    break;
                case 17:
                    b bVar16 = aVar.f4249e;
                    bVar16.f4276f = typedArray.getDimensionPixelOffset(index, bVar16.f4276f);
                    break;
                case 18:
                    b bVar17 = aVar.f4249e;
                    bVar17.f4278g = typedArray.getDimensionPixelOffset(index, bVar17.f4278g);
                    break;
                case 19:
                    b bVar18 = aVar.f4249e;
                    bVar18.f4280h = typedArray.getFloat(index, bVar18.f4280h);
                    break;
                case 20:
                    b bVar19 = aVar.f4249e;
                    bVar19.f4307y = typedArray.getFloat(index, bVar19.f4307y);
                    break;
                case 21:
                    b bVar20 = aVar.f4249e;
                    bVar20.f4274e = typedArray.getLayoutDimension(index, bVar20.f4274e);
                    break;
                case 22:
                    d dVar = aVar.f4247c;
                    dVar.f4325b = typedArray.getInt(index, dVar.f4325b);
                    d dVar2 = aVar.f4247c;
                    dVar2.f4325b = f4237f[dVar2.f4325b];
                    break;
                case 23:
                    b bVar21 = aVar.f4249e;
                    bVar21.f4272d = typedArray.getLayoutDimension(index, bVar21.f4272d);
                    break;
                case 24:
                    b bVar22 = aVar.f4249e;
                    bVar22.H = typedArray.getDimensionPixelSize(index, bVar22.H);
                    break;
                case 25:
                    b bVar23 = aVar.f4249e;
                    bVar23.f4284j = p(typedArray, index, bVar23.f4284j);
                    break;
                case 26:
                    b bVar24 = aVar.f4249e;
                    bVar24.f4286k = p(typedArray, index, bVar24.f4286k);
                    break;
                case 27:
                    b bVar25 = aVar.f4249e;
                    bVar25.G = typedArray.getInt(index, bVar25.G);
                    break;
                case 28:
                    b bVar26 = aVar.f4249e;
                    bVar26.I = typedArray.getDimensionPixelSize(index, bVar26.I);
                    break;
                case 29:
                    b bVar27 = aVar.f4249e;
                    bVar27.f4288l = p(typedArray, index, bVar27.f4288l);
                    break;
                case 30:
                    b bVar28 = aVar.f4249e;
                    bVar28.f4290m = p(typedArray, index, bVar28.f4290m);
                    break;
                case 31:
                    b bVar29 = aVar.f4249e;
                    bVar29.M = typedArray.getDimensionPixelSize(index, bVar29.M);
                    break;
                case 32:
                    b bVar30 = aVar.f4249e;
                    bVar30.f4303u = p(typedArray, index, bVar30.f4303u);
                    break;
                case 33:
                    b bVar31 = aVar.f4249e;
                    bVar31.f4304v = p(typedArray, index, bVar31.f4304v);
                    break;
                case 34:
                    b bVar32 = aVar.f4249e;
                    bVar32.J = typedArray.getDimensionPixelSize(index, bVar32.J);
                    break;
                case 35:
                    b bVar33 = aVar.f4249e;
                    bVar33.f4294o = p(typedArray, index, bVar33.f4294o);
                    break;
                case 36:
                    b bVar34 = aVar.f4249e;
                    bVar34.f4292n = p(typedArray, index, bVar34.f4292n);
                    break;
                case 37:
                    b bVar35 = aVar.f4249e;
                    bVar35.f4308z = typedArray.getFloat(index, bVar35.f4308z);
                    break;
                case 38:
                    aVar.f4245a = typedArray.getResourceId(index, aVar.f4245a);
                    break;
                case 39:
                    b bVar36 = aVar.f4249e;
                    bVar36.W = typedArray.getFloat(index, bVar36.W);
                    break;
                case 40:
                    b bVar37 = aVar.f4249e;
                    bVar37.V = typedArray.getFloat(index, bVar37.V);
                    break;
                case 41:
                    b bVar38 = aVar.f4249e;
                    bVar38.X = typedArray.getInt(index, bVar38.X);
                    break;
                case 42:
                    b bVar39 = aVar.f4249e;
                    bVar39.Y = typedArray.getInt(index, bVar39.Y);
                    break;
                case 43:
                    d dVar3 = aVar.f4247c;
                    dVar3.f4327d = typedArray.getFloat(index, dVar3.f4327d);
                    break;
                case 44:
                    e eVar = aVar.f4250f;
                    eVar.f4342m = true;
                    eVar.f4343n = typedArray.getDimension(index, eVar.f4343n);
                    break;
                case 45:
                    e eVar2 = aVar.f4250f;
                    eVar2.f4332c = typedArray.getFloat(index, eVar2.f4332c);
                    break;
                case 46:
                    e eVar3 = aVar.f4250f;
                    eVar3.f4333d = typedArray.getFloat(index, eVar3.f4333d);
                    break;
                case 47:
                    e eVar4 = aVar.f4250f;
                    eVar4.f4334e = typedArray.getFloat(index, eVar4.f4334e);
                    break;
                case 48:
                    e eVar5 = aVar.f4250f;
                    eVar5.f4335f = typedArray.getFloat(index, eVar5.f4335f);
                    break;
                case 49:
                    e eVar6 = aVar.f4250f;
                    eVar6.f4336g = typedArray.getDimension(index, eVar6.f4336g);
                    break;
                case 50:
                    e eVar7 = aVar.f4250f;
                    eVar7.f4337h = typedArray.getDimension(index, eVar7.f4337h);
                    break;
                case 51:
                    e eVar8 = aVar.f4250f;
                    eVar8.f4339j = typedArray.getDimension(index, eVar8.f4339j);
                    break;
                case 52:
                    e eVar9 = aVar.f4250f;
                    eVar9.f4340k = typedArray.getDimension(index, eVar9.f4340k);
                    break;
                case 53:
                    e eVar10 = aVar.f4250f;
                    eVar10.f4341l = typedArray.getDimension(index, eVar10.f4341l);
                    break;
                case 54:
                    b bVar40 = aVar.f4249e;
                    bVar40.Z = typedArray.getInt(index, bVar40.Z);
                    break;
                case 55:
                    b bVar41 = aVar.f4249e;
                    bVar41.f4267a0 = typedArray.getInt(index, bVar41.f4267a0);
                    break;
                case 56:
                    b bVar42 = aVar.f4249e;
                    bVar42.f4269b0 = typedArray.getDimensionPixelSize(index, bVar42.f4269b0);
                    break;
                case 57:
                    b bVar43 = aVar.f4249e;
                    bVar43.f4271c0 = typedArray.getDimensionPixelSize(index, bVar43.f4271c0);
                    break;
                case 58:
                    b bVar44 = aVar.f4249e;
                    bVar44.f4273d0 = typedArray.getDimensionPixelSize(index, bVar44.f4273d0);
                    break;
                case 59:
                    b bVar45 = aVar.f4249e;
                    bVar45.f4275e0 = typedArray.getDimensionPixelSize(index, bVar45.f4275e0);
                    break;
                case 60:
                    e eVar11 = aVar.f4250f;
                    eVar11.f4331b = typedArray.getFloat(index, eVar11.f4331b);
                    break;
                case 61:
                    b bVar46 = aVar.f4249e;
                    bVar46.B = p(typedArray, index, bVar46.B);
                    break;
                case 62:
                    b bVar47 = aVar.f4249e;
                    bVar47.C = typedArray.getDimensionPixelSize(index, bVar47.C);
                    break;
                case 63:
                    b bVar48 = aVar.f4249e;
                    bVar48.D = typedArray.getFloat(index, bVar48.D);
                    break;
                case 64:
                    C0044c c0044c = aVar.f4248d;
                    c0044c.f4311b = p(typedArray, index, c0044c.f4311b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f4248d.f4313d = typedArray.getString(index);
                        break;
                    } else {
                        aVar.f4248d.f4313d = r0.b.f51284c[typedArray.getInteger(index, 0)];
                        break;
                    }
                case 66:
                    aVar.f4248d.f4315f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    C0044c c0044c2 = aVar.f4248d;
                    c0044c2.f4318i = typedArray.getFloat(index, c0044c2.f4318i);
                    break;
                case 68:
                    d dVar4 = aVar.f4247c;
                    dVar4.f4328e = typedArray.getFloat(index, dVar4.f4328e);
                    break;
                case 69:
                    aVar.f4249e.f4277f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f4249e.f4279g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f4249e;
                    bVar49.f4281h0 = typedArray.getInt(index, bVar49.f4281h0);
                    break;
                case 73:
                    b bVar50 = aVar.f4249e;
                    bVar50.f4283i0 = typedArray.getDimensionPixelSize(index, bVar50.f4283i0);
                    break;
                case 74:
                    aVar.f4249e.f4289l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f4249e;
                    bVar51.f4297p0 = typedArray.getBoolean(index, bVar51.f4297p0);
                    break;
                case 76:
                    C0044c c0044c3 = aVar.f4248d;
                    c0044c3.f4314e = typedArray.getInt(index, c0044c3.f4314e);
                    break;
                case 77:
                    aVar.f4249e.f4291m0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f4247c;
                    dVar5.f4326c = typedArray.getInt(index, dVar5.f4326c);
                    break;
                case 79:
                    C0044c c0044c4 = aVar.f4248d;
                    c0044c4.f4316g = typedArray.getFloat(index, c0044c4.f4316g);
                    break;
                case 80:
                    b bVar52 = aVar.f4249e;
                    bVar52.f4293n0 = typedArray.getBoolean(index, bVar52.f4293n0);
                    break;
                case 81:
                    b bVar53 = aVar.f4249e;
                    bVar53.f4295o0 = typedArray.getBoolean(index, bVar53.f4295o0);
                    break;
                case 82:
                    C0044c c0044c5 = aVar.f4248d;
                    c0044c5.f4312c = typedArray.getInteger(index, c0044c5.f4312c);
                    break;
                case 83:
                    e eVar12 = aVar.f4250f;
                    eVar12.f4338i = p(typedArray, index, eVar12.f4338i);
                    break;
                case 84:
                    C0044c c0044c6 = aVar.f4248d;
                    c0044c6.f4320k = typedArray.getInteger(index, c0044c6.f4320k);
                    break;
                case 85:
                    C0044c c0044c7 = aVar.f4248d;
                    c0044c7.f4319j = typedArray.getFloat(index, c0044c7.f4319j);
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f4248d.f4323n = typedArray.getResourceId(index, -1);
                        C0044c c0044c8 = aVar.f4248d;
                        if (c0044c8.f4323n != -1) {
                            c0044c8.f4322m = -2;
                            break;
                        } else {
                            break;
                        }
                    } else if (i11 == 3) {
                        aVar.f4248d.f4321l = typedArray.getString(index);
                        if (aVar.f4248d.f4321l.indexOf("/") > 0) {
                            aVar.f4248d.f4323n = typedArray.getResourceId(index, -1);
                            aVar.f4248d.f4322m = -2;
                            break;
                        } else {
                            aVar.f4248d.f4322m = -1;
                            break;
                        }
                    } else {
                        C0044c c0044c9 = aVar.f4248d;
                        c0044c9.f4322m = typedArray.getInteger(index, c0044c9.f4323n);
                        break;
                    }
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f4238g.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f4238g.get(index));
                    break;
                case 91:
                    b bVar54 = aVar.f4249e;
                    bVar54.f4301s = p(typedArray, index, bVar54.f4301s);
                    break;
                case 92:
                    b bVar55 = aVar.f4249e;
                    bVar55.f4302t = p(typedArray, index, bVar55.f4302t);
                    break;
                case 93:
                    b bVar56 = aVar.f4249e;
                    bVar56.N = typedArray.getDimensionPixelSize(index, bVar56.N);
                    break;
                case 94:
                    b bVar57 = aVar.f4249e;
                    bVar57.U = typedArray.getDimensionPixelSize(index, bVar57.U);
                    break;
                case 95:
                    q(aVar.f4249e, typedArray, index, 0);
                    break;
                case 96:
                    q(aVar.f4249e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f4249e;
                    bVar58.f4299q0 = typedArray.getInt(index, bVar58.f4299q0);
                    break;
            }
        }
        b bVar59 = aVar.f4249e;
        if (bVar59.f4289l0 != null) {
            bVar59.f4287k0 = null;
        }
    }

    private static void u(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0043a c0043a = new a.C0043a();
        aVar.f4252h = c0043a;
        aVar.f4248d.f4310a = false;
        aVar.f4249e.f4268b = false;
        aVar.f4247c.f4324a = false;
        aVar.f4250f.f4330a = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (f4239h.get(index)) {
                case 2:
                    c0043a.b(2, typedArray.getDimensionPixelSize(index, aVar.f4249e.K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f4238g.get(index));
                    break;
                case 5:
                    c0043a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0043a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f4249e.E));
                    break;
                case 7:
                    c0043a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f4249e.F));
                    break;
                case 8:
                    c0043a.b(8, typedArray.getDimensionPixelSize(index, aVar.f4249e.L));
                    break;
                case 11:
                    c0043a.b(11, typedArray.getDimensionPixelSize(index, aVar.f4249e.R));
                    break;
                case 12:
                    c0043a.b(12, typedArray.getDimensionPixelSize(index, aVar.f4249e.S));
                    break;
                case 13:
                    c0043a.b(13, typedArray.getDimensionPixelSize(index, aVar.f4249e.O));
                    break;
                case 14:
                    c0043a.b(14, typedArray.getDimensionPixelSize(index, aVar.f4249e.Q));
                    break;
                case 15:
                    c0043a.b(15, typedArray.getDimensionPixelSize(index, aVar.f4249e.T));
                    break;
                case 16:
                    c0043a.b(16, typedArray.getDimensionPixelSize(index, aVar.f4249e.P));
                    break;
                case 17:
                    c0043a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f4249e.f4276f));
                    break;
                case 18:
                    c0043a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f4249e.f4278g));
                    break;
                case 19:
                    c0043a.a(19, typedArray.getFloat(index, aVar.f4249e.f4280h));
                    break;
                case 20:
                    c0043a.a(20, typedArray.getFloat(index, aVar.f4249e.f4307y));
                    break;
                case 21:
                    c0043a.b(21, typedArray.getLayoutDimension(index, aVar.f4249e.f4274e));
                    break;
                case 22:
                    c0043a.b(22, f4237f[typedArray.getInt(index, aVar.f4247c.f4325b)]);
                    break;
                case 23:
                    c0043a.b(23, typedArray.getLayoutDimension(index, aVar.f4249e.f4272d));
                    break;
                case 24:
                    c0043a.b(24, typedArray.getDimensionPixelSize(index, aVar.f4249e.H));
                    break;
                case 27:
                    c0043a.b(27, typedArray.getInt(index, aVar.f4249e.G));
                    break;
                case 28:
                    c0043a.b(28, typedArray.getDimensionPixelSize(index, aVar.f4249e.I));
                    break;
                case 31:
                    c0043a.b(31, typedArray.getDimensionPixelSize(index, aVar.f4249e.M));
                    break;
                case 34:
                    c0043a.b(34, typedArray.getDimensionPixelSize(index, aVar.f4249e.J));
                    break;
                case 37:
                    c0043a.a(37, typedArray.getFloat(index, aVar.f4249e.f4308z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f4245a);
                    aVar.f4245a = resourceId;
                    c0043a.b(38, resourceId);
                    break;
                case 39:
                    c0043a.a(39, typedArray.getFloat(index, aVar.f4249e.W));
                    break;
                case 40:
                    c0043a.a(40, typedArray.getFloat(index, aVar.f4249e.V));
                    break;
                case 41:
                    c0043a.b(41, typedArray.getInt(index, aVar.f4249e.X));
                    break;
                case 42:
                    c0043a.b(42, typedArray.getInt(index, aVar.f4249e.Y));
                    break;
                case 43:
                    c0043a.a(43, typedArray.getFloat(index, aVar.f4247c.f4327d));
                    break;
                case 44:
                    c0043a.d(44, true);
                    c0043a.a(44, typedArray.getDimension(index, aVar.f4250f.f4343n));
                    break;
                case 45:
                    c0043a.a(45, typedArray.getFloat(index, aVar.f4250f.f4332c));
                    break;
                case 46:
                    c0043a.a(46, typedArray.getFloat(index, aVar.f4250f.f4333d));
                    break;
                case 47:
                    c0043a.a(47, typedArray.getFloat(index, aVar.f4250f.f4334e));
                    break;
                case 48:
                    c0043a.a(48, typedArray.getFloat(index, aVar.f4250f.f4335f));
                    break;
                case 49:
                    c0043a.a(49, typedArray.getDimension(index, aVar.f4250f.f4336g));
                    break;
                case 50:
                    c0043a.a(50, typedArray.getDimension(index, aVar.f4250f.f4337h));
                    break;
                case 51:
                    c0043a.a(51, typedArray.getDimension(index, aVar.f4250f.f4339j));
                    break;
                case 52:
                    c0043a.a(52, typedArray.getDimension(index, aVar.f4250f.f4340k));
                    break;
                case 53:
                    c0043a.a(53, typedArray.getDimension(index, aVar.f4250f.f4341l));
                    break;
                case 54:
                    c0043a.b(54, typedArray.getInt(index, aVar.f4249e.Z));
                    break;
                case 55:
                    c0043a.b(55, typedArray.getInt(index, aVar.f4249e.f4267a0));
                    break;
                case 56:
                    c0043a.b(56, typedArray.getDimensionPixelSize(index, aVar.f4249e.f4269b0));
                    break;
                case 57:
                    c0043a.b(57, typedArray.getDimensionPixelSize(index, aVar.f4249e.f4271c0));
                    break;
                case 58:
                    c0043a.b(58, typedArray.getDimensionPixelSize(index, aVar.f4249e.f4273d0));
                    break;
                case 59:
                    c0043a.b(59, typedArray.getDimensionPixelSize(index, aVar.f4249e.f4275e0));
                    break;
                case 60:
                    c0043a.a(60, typedArray.getFloat(index, aVar.f4250f.f4331b));
                    break;
                case 62:
                    c0043a.b(62, typedArray.getDimensionPixelSize(index, aVar.f4249e.C));
                    break;
                case 63:
                    c0043a.a(63, typedArray.getFloat(index, aVar.f4249e.D));
                    break;
                case 64:
                    c0043a.b(64, p(typedArray, index, aVar.f4248d.f4311b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0043a.c(65, typedArray.getString(index));
                        break;
                    } else {
                        c0043a.c(65, r0.b.f51284c[typedArray.getInteger(index, 0)]);
                        break;
                    }
                case 66:
                    c0043a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0043a.a(67, typedArray.getFloat(index, aVar.f4248d.f4318i));
                    break;
                case 68:
                    c0043a.a(68, typedArray.getFloat(index, aVar.f4247c.f4328e));
                    break;
                case 69:
                    c0043a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0043a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c0043a.b(72, typedArray.getInt(index, aVar.f4249e.f4281h0));
                    break;
                case 73:
                    c0043a.b(73, typedArray.getDimensionPixelSize(index, aVar.f4249e.f4283i0));
                    break;
                case 74:
                    c0043a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    c0043a.d(75, typedArray.getBoolean(index, aVar.f4249e.f4297p0));
                    break;
                case 76:
                    c0043a.b(76, typedArray.getInt(index, aVar.f4248d.f4314e));
                    break;
                case 77:
                    c0043a.c(77, typedArray.getString(index));
                    break;
                case 78:
                    c0043a.b(78, typedArray.getInt(index, aVar.f4247c.f4326c));
                    break;
                case 79:
                    c0043a.a(79, typedArray.getFloat(index, aVar.f4248d.f4316g));
                    break;
                case 80:
                    c0043a.d(80, typedArray.getBoolean(index, aVar.f4249e.f4293n0));
                    break;
                case 81:
                    c0043a.d(81, typedArray.getBoolean(index, aVar.f4249e.f4295o0));
                    break;
                case 82:
                    c0043a.b(82, typedArray.getInteger(index, aVar.f4248d.f4312c));
                    break;
                case 83:
                    c0043a.b(83, p(typedArray, index, aVar.f4250f.f4338i));
                    break;
                case 84:
                    c0043a.b(84, typedArray.getInteger(index, aVar.f4248d.f4320k));
                    break;
                case 85:
                    c0043a.a(85, typedArray.getFloat(index, aVar.f4248d.f4319j));
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f4248d.f4323n = typedArray.getResourceId(index, -1);
                        c0043a.b(89, aVar.f4248d.f4323n);
                        C0044c c0044c = aVar.f4248d;
                        if (c0044c.f4323n != -1) {
                            c0044c.f4322m = -2;
                            c0043a.b(88, -2);
                            break;
                        } else {
                            break;
                        }
                    } else if (i11 == 3) {
                        aVar.f4248d.f4321l = typedArray.getString(index);
                        c0043a.c(90, aVar.f4248d.f4321l);
                        if (aVar.f4248d.f4321l.indexOf("/") > 0) {
                            aVar.f4248d.f4323n = typedArray.getResourceId(index, -1);
                            c0043a.b(89, aVar.f4248d.f4323n);
                            aVar.f4248d.f4322m = -2;
                            c0043a.b(88, -2);
                            break;
                        } else {
                            aVar.f4248d.f4322m = -1;
                            c0043a.b(88, -1);
                            break;
                        }
                    } else {
                        C0044c c0044c2 = aVar.f4248d;
                        c0044c2.f4322m = typedArray.getInteger(index, c0044c2.f4323n);
                        c0043a.b(88, aVar.f4248d.f4322m);
                        break;
                    }
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f4238g.get(index));
                    break;
                case 93:
                    c0043a.b(93, typedArray.getDimensionPixelSize(index, aVar.f4249e.N));
                    break;
                case 94:
                    c0043a.b(94, typedArray.getDimensionPixelSize(index, aVar.f4249e.U));
                    break;
                case 95:
                    q(c0043a, typedArray, index, 0);
                    break;
                case 96:
                    q(c0043a, typedArray, index, 1);
                    break;
                case 97:
                    c0043a.b(97, typedArray.getInt(index, aVar.f4249e.f4299q0));
                    break;
                case 98:
                    if (MotionLayout.f4023u0) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f4245a);
                        aVar.f4245a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f4246b = typedArray.getString(index);
                            break;
                        } else {
                            break;
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f4246b = typedArray.getString(index);
                        break;
                    } else {
                        aVar.f4245a = typedArray.getResourceId(index, aVar.f4245a);
                        break;
                    }
                case 99:
                    c0043a.d(99, typedArray.getBoolean(index, aVar.f4249e.f4282i));
                    break;
            }
        }
    }

    private String v(int i10) {
        switch (i10) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return AdError.UNDEFINED_DOMAIN;
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(ConstraintLayout constraintLayout, boolean z10) {
        View findViewById;
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f4244e.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f4244e.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.a.b(childAt));
            } else if (this.f4243d && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else {
                if (id2 != -1) {
                    if (this.f4244e.containsKey(Integer.valueOf(id2))) {
                        hashSet.remove(Integer.valueOf(id2));
                        a aVar = this.f4244e.get(Integer.valueOf(id2));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                aVar.f4249e.f4285j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id2);
                                barrier.setType(aVar.f4249e.f4281h0);
                                barrier.setMargin(aVar.f4249e.f4283i0);
                                barrier.setAllowsGoneWidget(aVar.f4249e.f4297p0);
                                b bVar = aVar.f4249e;
                                int[] iArr = bVar.f4287k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.f4289l0;
                                    if (str != null) {
                                        bVar.f4287k0 = k(barrier, str);
                                        barrier.setReferencedIds(aVar.f4249e.f4287k0);
                                    }
                                }
                            }
                            ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                            bVar2.a();
                            aVar.d(bVar2);
                            if (z10) {
                                ConstraintAttribute.e(childAt, aVar.f4251g);
                            }
                            childAt.setLayoutParams(bVar2);
                            d dVar = aVar.f4247c;
                            if (dVar.f4326c == 0) {
                                childAt.setVisibility(dVar.f4325b);
                            }
                            childAt.setAlpha(aVar.f4247c.f4327d);
                            childAt.setRotation(aVar.f4250f.f4331b);
                            childAt.setRotationX(aVar.f4250f.f4332c);
                            childAt.setRotationY(aVar.f4250f.f4333d);
                            childAt.setScaleX(aVar.f4250f.f4334e);
                            childAt.setScaleY(aVar.f4250f.f4335f);
                            e eVar = aVar.f4250f;
                            if (eVar.f4338i != -1) {
                                if (((View) childAt.getParent()).findViewById(aVar.f4250f.f4338i) != null) {
                                    float top = (findViewById.getTop() + findViewById.getBottom()) / 2.0f;
                                    float left = (findViewById.getLeft() + findViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(left - childAt.getLeft());
                                        childAt.setPivotY(top - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f4336g)) {
                                    childAt.setPivotX(aVar.f4250f.f4336g);
                                }
                                if (!Float.isNaN(aVar.f4250f.f4337h)) {
                                    childAt.setPivotY(aVar.f4250f.f4337h);
                                }
                            }
                            childAt.setTranslationX(aVar.f4250f.f4339j);
                            childAt.setTranslationY(aVar.f4250f.f4340k);
                            childAt.setTranslationZ(aVar.f4250f.f4341l);
                            e eVar2 = aVar.f4250f;
                            if (eVar2.f4342m) {
                                childAt.setElevation(eVar2.f4343n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                }
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            a aVar2 = this.f4244e.get(num);
            if (aVar2 != null) {
                if (aVar2.f4249e.f4285j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.f4249e;
                    int[] iArr2 = bVar3.f4287k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f4289l0;
                        if (str2 != null) {
                            bVar3.f4287k0 = k(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f4249e.f4287k0);
                        }
                    }
                    barrier2.setType(aVar2.f4249e.f4281h0);
                    barrier2.setMargin(aVar2.f4249e.f4283i0);
                    ConstraintLayout.b generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.s();
                    aVar2.d(generateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, generateDefaultLayoutParams);
                }
                if (aVar2.f4249e.f4266a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.b generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.d(generateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, generateDefaultLayoutParams2);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof androidx.constraintlayout.widget.a) {
                ((androidx.constraintlayout.widget.a) childAt2).i(constraintLayout);
            }
        }
    }

    public void e(int i10) {
        this.f4244e.remove(Integer.valueOf(i10));
    }

    public void f(Context context, int i10) {
        g((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void g(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f4244e.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f4243d && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f4244e.containsKey(Integer.valueOf(id2))) {
                this.f4244e.put(Integer.valueOf(id2), new a());
            }
            a aVar = this.f4244e.get(Integer.valueOf(id2));
            if (aVar != null) {
                aVar.f4251g = ConstraintAttribute.a(this.f4242c, childAt);
                aVar.f(id2, bVar);
                aVar.f4247c.f4325b = childAt.getVisibility();
                aVar.f4247c.f4327d = childAt.getAlpha();
                aVar.f4250f.f4331b = childAt.getRotation();
                aVar.f4250f.f4332c = childAt.getRotationX();
                aVar.f4250f.f4333d = childAt.getRotationY();
                aVar.f4250f.f4334e = childAt.getScaleX();
                aVar.f4250f.f4335f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f4250f;
                    eVar.f4336g = pivotX;
                    eVar.f4337h = pivotY;
                }
                aVar.f4250f.f4339j = childAt.getTranslationX();
                aVar.f4250f.f4340k = childAt.getTranslationY();
                aVar.f4250f.f4341l = childAt.getTranslationZ();
                e eVar2 = aVar.f4250f;
                if (eVar2.f4342m) {
                    eVar2.f4343n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f4249e.f4297p0 = barrier.getAllowsGoneWidget();
                    aVar.f4249e.f4287k0 = barrier.getReferencedIds();
                    aVar.f4249e.f4281h0 = barrier.getType();
                    aVar.f4249e.f4283i0 = barrier.getMargin();
                }
            }
        }
    }

    public void h(androidx.constraintlayout.widget.d dVar) {
        int childCount = dVar.getChildCount();
        this.f4244e.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = dVar.getChildAt(i10);
            d.a aVar = (d.a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f4243d && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f4244e.containsKey(Integer.valueOf(id2))) {
                this.f4244e.put(Integer.valueOf(id2), new a());
            }
            a aVar2 = this.f4244e.get(Integer.valueOf(id2));
            if (aVar2 != null) {
                if (childAt instanceof androidx.constraintlayout.widget.a) {
                    aVar2.h((androidx.constraintlayout.widget.a) childAt, id2, aVar);
                }
                aVar2.g(id2, aVar);
            }
        }
    }

    public void i(int i10, int i11, int i12, int i13, int i14) {
        if (!this.f4244e.containsKey(Integer.valueOf(i10))) {
            this.f4244e.put(Integer.valueOf(i10), new a());
        }
        a aVar = this.f4244e.get(Integer.valueOf(i10));
        if (aVar == null) {
            return;
        }
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    b bVar = aVar.f4249e;
                    bVar.f4284j = i12;
                    bVar.f4286k = -1;
                } else if (i13 == 2) {
                    b bVar2 = aVar.f4249e;
                    bVar2.f4286k = i12;
                    bVar2.f4284j = -1;
                } else {
                    throw new IllegalArgumentException("Left to " + v(i13) + " undefined");
                }
                aVar.f4249e.H = i14;
                return;
            case 2:
                if (i13 == 1) {
                    b bVar3 = aVar.f4249e;
                    bVar3.f4288l = i12;
                    bVar3.f4290m = -1;
                } else if (i13 == 2) {
                    b bVar4 = aVar.f4249e;
                    bVar4.f4290m = i12;
                    bVar4.f4288l = -1;
                } else {
                    throw new IllegalArgumentException("right to " + v(i13) + " undefined");
                }
                aVar.f4249e.I = i14;
                return;
            case 3:
                if (i13 == 3) {
                    b bVar5 = aVar.f4249e;
                    bVar5.f4292n = i12;
                    bVar5.f4294o = -1;
                    bVar5.f4300r = -1;
                    bVar5.f4301s = -1;
                    bVar5.f4302t = -1;
                } else if (i13 == 4) {
                    b bVar6 = aVar.f4249e;
                    bVar6.f4294o = i12;
                    bVar6.f4292n = -1;
                    bVar6.f4300r = -1;
                    bVar6.f4301s = -1;
                    bVar6.f4302t = -1;
                } else {
                    throw new IllegalArgumentException("right to " + v(i13) + " undefined");
                }
                aVar.f4249e.J = i14;
                return;
            case 4:
                if (i13 == 4) {
                    b bVar7 = aVar.f4249e;
                    bVar7.f4298q = i12;
                    bVar7.f4296p = -1;
                    bVar7.f4300r = -1;
                    bVar7.f4301s = -1;
                    bVar7.f4302t = -1;
                } else if (i13 == 3) {
                    b bVar8 = aVar.f4249e;
                    bVar8.f4296p = i12;
                    bVar8.f4298q = -1;
                    bVar8.f4300r = -1;
                    bVar8.f4301s = -1;
                    bVar8.f4302t = -1;
                } else {
                    throw new IllegalArgumentException("right to " + v(i13) + " undefined");
                }
                aVar.f4249e.K = i14;
                return;
            case 5:
                if (i13 == 5) {
                    b bVar9 = aVar.f4249e;
                    bVar9.f4300r = i12;
                    bVar9.f4298q = -1;
                    bVar9.f4296p = -1;
                    bVar9.f4292n = -1;
                    bVar9.f4294o = -1;
                    return;
                } else if (i13 == 3) {
                    b bVar10 = aVar.f4249e;
                    bVar10.f4301s = i12;
                    bVar10.f4298q = -1;
                    bVar10.f4296p = -1;
                    bVar10.f4292n = -1;
                    bVar10.f4294o = -1;
                    return;
                } else if (i13 == 4) {
                    b bVar11 = aVar.f4249e;
                    bVar11.f4302t = i12;
                    bVar11.f4298q = -1;
                    bVar11.f4296p = -1;
                    bVar11.f4292n = -1;
                    bVar11.f4294o = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + v(i13) + " undefined");
                }
            case 6:
                if (i13 == 6) {
                    b bVar12 = aVar.f4249e;
                    bVar12.f4304v = i12;
                    bVar12.f4303u = -1;
                } else if (i13 == 7) {
                    b bVar13 = aVar.f4249e;
                    bVar13.f4303u = i12;
                    bVar13.f4304v = -1;
                } else {
                    throw new IllegalArgumentException("right to " + v(i13) + " undefined");
                }
                aVar.f4249e.M = i14;
                return;
            case 7:
                if (i13 == 7) {
                    b bVar14 = aVar.f4249e;
                    bVar14.f4306x = i12;
                    bVar14.f4305w = -1;
                } else if (i13 == 6) {
                    b bVar15 = aVar.f4249e;
                    bVar15.f4305w = i12;
                    bVar15.f4306x = -1;
                } else {
                    throw new IllegalArgumentException("right to " + v(i13) + " undefined");
                }
                aVar.f4249e.L = i14;
                return;
            default:
                throw new IllegalArgumentException(v(i11) + " to " + v(i13) + " unknown");
        }
    }

    public void j(int i10, int i11, int i12, float f10) {
        b bVar = m(i10).f4249e;
        bVar.B = i11;
        bVar.C = i12;
        bVar.D = f10;
    }

    public void n(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    if (eventType != 2) {
                        continue;
                    } else {
                        String name = xml.getName();
                        a l10 = l(context, Xml.asAttributeSet(xml), false);
                        if (name.equalsIgnoreCase("Guideline")) {
                            l10.f4249e.f4266a = true;
                        }
                        this.f4244e.put(Integer.valueOf(l10.f4245a), l10);
                        continue;
                    }
                } else {
                    xml.getName();
                    continue;
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x01cb, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void o(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.c.o(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }
}
