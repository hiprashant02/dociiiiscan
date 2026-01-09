package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.k;
import androidx.constraintlayout.core.widgets.analyzer.m;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
/* loaded from: classes.dex */
public class ConstraintWidget {
    public static float K0 = 0.5f;
    int A0;
    boolean B0;
    boolean C0;
    public float[] D0;
    protected ConstraintWidget[] E0;
    protected ConstraintWidget[] F0;
    ConstraintWidget G0;
    ConstraintWidget H0;
    public int I0;
    public int J0;
    private boolean K;
    public ConstraintAnchor V;
    public ConstraintAnchor[] W;
    protected ArrayList<ConstraintAnchor> X;
    private boolean[] Y;
    public DimensionBehaviour[] Z;

    /* renamed from: a0  reason: collision with root package name */
    public ConstraintWidget f3804a0;

    /* renamed from: b0  reason: collision with root package name */
    int f3806b0;

    /* renamed from: c  reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.c f3807c;

    /* renamed from: c0  reason: collision with root package name */
    int f3808c0;

    /* renamed from: d  reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.c f3809d;

    /* renamed from: d0  reason: collision with root package name */
    public float f3810d0;

    /* renamed from: e0  reason: collision with root package name */
    protected int f3812e0;

    /* renamed from: f0  reason: collision with root package name */
    protected int f3814f0;

    /* renamed from: g0  reason: collision with root package name */
    protected int f3816g0;

    /* renamed from: h0  reason: collision with root package name */
    int f3818h0;

    /* renamed from: i0  reason: collision with root package name */
    int f3820i0;

    /* renamed from: j0  reason: collision with root package name */
    protected int f3822j0;

    /* renamed from: k0  reason: collision with root package name */
    protected int f3824k0;

    /* renamed from: l0  reason: collision with root package name */
    int f3826l0;

    /* renamed from: m0  reason: collision with root package name */
    protected int f3828m0;

    /* renamed from: n0  reason: collision with root package name */
    protected int f3830n0;

    /* renamed from: o  reason: collision with root package name */
    public String f3831o;

    /* renamed from: o0  reason: collision with root package name */
    float f3832o0;

    /* renamed from: p0  reason: collision with root package name */
    float f3834p0;

    /* renamed from: q0  reason: collision with root package name */
    private Object f3836q0;

    /* renamed from: r0  reason: collision with root package name */
    private int f3838r0;

    /* renamed from: s0  reason: collision with root package name */
    private int f3840s0;

    /* renamed from: t0  reason: collision with root package name */
    private boolean f3842t0;

    /* renamed from: u0  reason: collision with root package name */
    private String f3844u0;

    /* renamed from: v0  reason: collision with root package name */
    private String f3846v0;

    /* renamed from: w0  reason: collision with root package name */
    boolean f3848w0;

    /* renamed from: x0  reason: collision with root package name */
    boolean f3850x0;

    /* renamed from: y0  reason: collision with root package name */
    boolean f3852y0;

    /* renamed from: z0  reason: collision with root package name */
    int f3854z0;

    /* renamed from: a  reason: collision with root package name */
    public boolean f3803a = false;

    /* renamed from: b  reason: collision with root package name */
    public WidgetRun[] f3805b = new WidgetRun[2];

    /* renamed from: e  reason: collision with root package name */
    public k f3811e = null;

    /* renamed from: f  reason: collision with root package name */
    public m f3813f = null;

    /* renamed from: g  reason: collision with root package name */
    public boolean[] f3815g = {true, true};

    /* renamed from: h  reason: collision with root package name */
    boolean f3817h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f3819i = true;

    /* renamed from: j  reason: collision with root package name */
    private boolean f3821j = false;

    /* renamed from: k  reason: collision with root package name */
    private boolean f3823k = true;

    /* renamed from: l  reason: collision with root package name */
    private int f3825l = -1;

    /* renamed from: m  reason: collision with root package name */
    private int f3827m = -1;

    /* renamed from: n  reason: collision with root package name */
    public s0.a f3829n = new s0.a(this);

    /* renamed from: p  reason: collision with root package name */
    private boolean f3833p = false;

    /* renamed from: q  reason: collision with root package name */
    private boolean f3835q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f3837r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f3839s = false;

    /* renamed from: t  reason: collision with root package name */
    public int f3841t = -1;

    /* renamed from: u  reason: collision with root package name */
    public int f3843u = -1;

    /* renamed from: v  reason: collision with root package name */
    private int f3845v = 0;

    /* renamed from: w  reason: collision with root package name */
    public int f3847w = 0;

    /* renamed from: x  reason: collision with root package name */
    public int f3849x = 0;

    /* renamed from: y  reason: collision with root package name */
    public int[] f3851y = new int[2];

    /* renamed from: z  reason: collision with root package name */
    public int f3853z = 0;
    public int A = 0;
    public float B = 1.0f;
    public int C = 0;
    public int D = 0;
    public float E = 1.0f;
    int F = -1;
    float G = 1.0f;
    private int[] H = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    private float I = 0.0f;
    private boolean J = false;
    private boolean L = false;
    private int M = 0;
    private int N = 0;
    public ConstraintAnchor O = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
    public ConstraintAnchor P = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
    public ConstraintAnchor Q = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
    public ConstraintAnchor R = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
    public ConstraintAnchor S = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
    ConstraintAnchor T = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
    ConstraintAnchor U = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);

    /* loaded from: classes.dex */
    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3855a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f3856b;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            f3856b = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3856b[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3856b[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3856b[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            f3855a = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3855a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3855a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3855a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3855a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3855a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3855a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3855a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3855a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public ConstraintWidget() {
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.V = constraintAnchor;
        this.W = new ConstraintAnchor[]{this.O, this.Q, this.P, this.R, this.S, constraintAnchor};
        this.X = new ArrayList<>();
        this.Y = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.Z = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f3804a0 = null;
        this.f3806b0 = 0;
        this.f3808c0 = 0;
        this.f3810d0 = 0.0f;
        this.f3812e0 = -1;
        this.f3814f0 = 0;
        this.f3816g0 = 0;
        this.f3818h0 = 0;
        this.f3820i0 = 0;
        this.f3822j0 = 0;
        this.f3824k0 = 0;
        this.f3826l0 = 0;
        float f10 = K0;
        this.f3832o0 = f10;
        this.f3834p0 = f10;
        this.f3838r0 = 0;
        this.f3840s0 = 0;
        this.f3842t0 = false;
        this.f3844u0 = null;
        this.f3846v0 = null;
        this.f3852y0 = false;
        this.f3854z0 = 0;
        this.A0 = 0;
        this.D0 = new float[]{-1.0f, -1.0f};
        this.E0 = new ConstraintWidget[]{null, null};
        this.F0 = new ConstraintWidget[]{null, null};
        this.G0 = null;
        this.H0 = null;
        this.I0 = -1;
        this.J0 = -1;
        d();
    }

    private void P(StringBuilder sb2, String str, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11) {
        sb2.append(str);
        sb2.append(" :  {\n");
        y0(sb2, "      size", i10, 0);
        y0(sb2, "      min", i11, 0);
        y0(sb2, "      max", i12, Integer.MAX_VALUE);
        y0(sb2, "      matchMin", i14, 0);
        y0(sb2, "      matchDef", i15, 0);
        x0(sb2, "      matchPercent", f10, 1.0f);
        sb2.append("    },\n");
    }

    private void Q(StringBuilder sb2, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.f3798f == null) {
            return;
        }
        sb2.append("    ");
        sb2.append(str);
        sb2.append(" : [ '");
        sb2.append(constraintAnchor.f3798f);
        sb2.append("'");
        if (constraintAnchor.f3800h != Integer.MIN_VALUE || constraintAnchor.f3799g != 0) {
            sb2.append(SchemaConstants.SEPARATOR_COMMA);
            sb2.append(constraintAnchor.f3799g);
            if (constraintAnchor.f3800h != Integer.MIN_VALUE) {
                sb2.append(SchemaConstants.SEPARATOR_COMMA);
                sb2.append(constraintAnchor.f3800h);
                sb2.append(SchemaConstants.SEPARATOR_COMMA);
            }
        }
        sb2.append(" ] ,\n");
    }

    private void d() {
        this.X.add(this.O);
        this.X.add(this.P);
        this.X.add(this.Q);
        this.X.add(this.R);
        this.X.add(this.T);
        this.X.add(this.U);
        this.X.add(this.V);
        this.X.add(this.S);
    }

    private boolean f0(int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i11 = i10 * 2;
        ConstraintAnchor[] constraintAnchorArr = this.W;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i11];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3798f;
        if (constraintAnchor4 != null && constraintAnchor4.f3798f != constraintAnchor3 && (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i11 + 1]).f3798f) != null && constraintAnchor2.f3798f == constraintAnchor) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:268:0x049c, code lost:
        if ((r4 instanceof androidx.constraintlayout.core.widgets.a) != false) goto L211;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x053f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x055b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0592 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:386:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:389:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void i(androidx.constraintlayout.core.d r38, boolean r39, boolean r40, boolean r41, boolean r42, androidx.constraintlayout.core.SolverVariable r43, androidx.constraintlayout.core.SolverVariable r44, androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour r45, boolean r46, androidx.constraintlayout.core.widgets.ConstraintAnchor r47, androidx.constraintlayout.core.widgets.ConstraintAnchor r48, int r49, int r50, int r51, int r52, float r53, boolean r54, boolean r55, boolean r56, boolean r57, boolean r58, int r59, int r60, int r61, int r62, float r63, boolean r64) {
        /*
            Method dump skipped, instructions count: 1485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.i(androidx.constraintlayout.core.d, boolean, boolean, boolean, boolean, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour, boolean, androidx.constraintlayout.core.widgets.ConstraintAnchor, androidx.constraintlayout.core.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    private void x0(StringBuilder sb2, String str, float f10, float f11) {
        if (f10 == f11) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(f10);
        sb2.append(",\n");
    }

    private void y0(StringBuilder sb2, String str, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(i10);
        sb2.append(",\n");
    }

    private void z0(StringBuilder sb2, String str, float f10, int i10) {
        if (f10 == 0.0f) {
            return;
        }
        sb2.append(str);
        sb2.append(" :  [");
        sb2.append(f10);
        sb2.append(SchemaConstants.SEPARATOR_COMMA);
        sb2.append(i10);
        sb2.append("");
        sb2.append("],\n");
    }

    public DimensionBehaviour A() {
        return this.Z[0];
    }

    public void A0(int i10) {
        boolean z10;
        this.f3826l0 = i10;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.J = z10;
    }

    public int B() {
        ConstraintAnchor constraintAnchor = this.O;
        int i10 = 0;
        if (constraintAnchor != null) {
            i10 = 0 + constraintAnchor.f3799g;
        }
        ConstraintAnchor constraintAnchor2 = this.Q;
        if (constraintAnchor2 != null) {
            return i10 + constraintAnchor2.f3799g;
        }
        return i10;
    }

    public void B0(Object obj) {
        this.f3836q0 = obj;
    }

    public int C() {
        return this.M;
    }

    public void C0(String str) {
        this.f3844u0 = str;
    }

    public int D() {
        return this.N;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please submit an issue!!! */
    public void D0(String str) {
        float f10;
        int i10 = 0;
        if (str != null && str.length() != 0) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i11 = 0;
            int i12 = -1;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (!substring.equalsIgnoreCase("W")) {
                    if (substring.equalsIgnoreCase("H")) {
                        i11 = 1;
                    } else {
                        i11 = -1;
                    }
                }
                i12 = i11;
                i11 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            if (indexOf2 >= 0 && indexOf2 < length - 1) {
                String substring2 = str.substring(i11, indexOf2);
                String substring3 = str.substring(indexOf2 + 1);
                if (substring2.length() > 0 && substring3.length() > 0) {
                    float parseFloat = Float.parseFloat(substring2);
                    float parseFloat2 = Float.parseFloat(substring3);
                    if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                        if (i12 == 1) {
                            f10 = Math.abs(parseFloat2 / parseFloat);
                        } else {
                            f10 = Math.abs(parseFloat / parseFloat2);
                        }
                    }
                }
                f10 = i10;
            } else {
                String substring4 = str.substring(i11);
                if (substring4.length() > 0) {
                    f10 = Float.parseFloat(substring4);
                }
                f10 = i10;
            }
            i10 = (f10 > i10 ? 1 : (f10 == i10 ? 0 : -1));
            if (i10 > 0) {
                this.f3810d0 = f10;
                this.f3812e0 = i12;
                return;
            }
            return;
        }
        this.f3810d0 = 0.0f;
    }

    public int E(int i10) {
        if (i10 == 0) {
            return W();
        }
        if (i10 == 1) {
            return x();
        }
        return 0;
    }

    public void E0(int i10) {
        if (!this.J) {
            return;
        }
        int i11 = i10 - this.f3826l0;
        int i12 = this.f3808c0 + i11;
        this.f3816g0 = i11;
        this.P.t(i11);
        this.R.t(i12);
        this.S.t(i10);
        this.f3835q = true;
    }

    public int F() {
        return this.H[1];
    }

    public void F0(int i10, int i11) {
        if (this.f3833p) {
            return;
        }
        this.O.t(i10);
        this.Q.t(i11);
        this.f3814f0 = i10;
        this.f3806b0 = i11 - i10;
        this.f3833p = true;
    }

    public int G() {
        return this.H[0];
    }

    public void G0(int i10) {
        this.O.t(i10);
        this.f3814f0 = i10;
    }

    public int H() {
        return this.f3830n0;
    }

    public void H0(int i10) {
        this.P.t(i10);
        this.f3816g0 = i10;
    }

    public int I() {
        return this.f3828m0;
    }

    public void I0(int i10, int i11) {
        if (this.f3835q) {
            return;
        }
        this.P.t(i10);
        this.R.t(i11);
        this.f3816g0 = i10;
        this.f3808c0 = i11 - i10;
        if (this.J) {
            this.S.t(i10 + this.f3826l0);
        }
        this.f3835q = true;
    }

    public ConstraintWidget J(int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i10 == 0) {
            ConstraintAnchor constraintAnchor3 = this.Q;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3798f;
            if (constraintAnchor4 != null && constraintAnchor4.f3798f == constraintAnchor3) {
                return constraintAnchor4.f3796d;
            }
            return null;
        } else if (i10 == 1 && (constraintAnchor2 = (constraintAnchor = this.R).f3798f) != null && constraintAnchor2.f3798f == constraintAnchor) {
            return constraintAnchor2.f3796d;
        } else {
            return null;
        }
    }

    public void J0(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        this.f3814f0 = i10;
        this.f3816g0 = i11;
        if (this.f3840s0 == 8) {
            this.f3806b0 = 0;
            this.f3808c0 = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.Z;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i16 < (i15 = this.f3806b0)) {
            i16 = i15;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i17 < (i14 = this.f3808c0)) {
            i17 = i14;
        }
        this.f3806b0 = i16;
        this.f3808c0 = i17;
        int i18 = this.f3830n0;
        if (i17 < i18) {
            this.f3808c0 = i18;
        }
        int i19 = this.f3828m0;
        if (i16 < i19) {
            this.f3806b0 = i19;
        }
        int i20 = this.A;
        if (i20 > 0 && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f3806b0 = Math.min(this.f3806b0, i20);
        }
        int i21 = this.D;
        if (i21 > 0 && this.Z[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f3808c0 = Math.min(this.f3808c0, i21);
        }
        int i22 = this.f3806b0;
        if (i16 != i22) {
            this.f3825l = i22;
        }
        int i23 = this.f3808c0;
        if (i17 != i23) {
            this.f3827m = i23;
        }
    }

    public ConstraintWidget K() {
        return this.f3804a0;
    }

    public void K0(boolean z10) {
        this.J = z10;
    }

    public ConstraintWidget L(int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i10 == 0) {
            ConstraintAnchor constraintAnchor3 = this.O;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3798f;
            if (constraintAnchor4 != null && constraintAnchor4.f3798f == constraintAnchor3) {
                return constraintAnchor4.f3796d;
            }
            return null;
        } else if (i10 == 1 && (constraintAnchor2 = (constraintAnchor = this.P).f3798f) != null && constraintAnchor2.f3798f == constraintAnchor) {
            return constraintAnchor2.f3796d;
        } else {
            return null;
        }
    }

    public void L0(int i10) {
        this.f3808c0 = i10;
        int i11 = this.f3830n0;
        if (i10 < i11) {
            this.f3808c0 = i11;
        }
    }

    public int M() {
        return X() + this.f3806b0;
    }

    public void M0(float f10) {
        this.f3832o0 = f10;
    }

    public WidgetRun N(int i10) {
        if (i10 == 0) {
            return this.f3811e;
        }
        if (i10 == 1) {
            return this.f3813f;
        }
        return null;
    }

    public void N0(int i10) {
        this.f3854z0 = i10;
    }

    public void O(StringBuilder sb2) {
        sb2.append("  " + this.f3831o + ":{\n");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("    actualWidth:");
        sb3.append(this.f3806b0);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("    actualHeight:" + this.f3808c0);
        sb2.append("\n");
        sb2.append("    actualLeft:" + this.f3814f0);
        sb2.append("\n");
        sb2.append("    actualTop:" + this.f3816g0);
        sb2.append("\n");
        Q(sb2, "left", this.O);
        Q(sb2, "top", this.P);
        Q(sb2, "right", this.Q);
        Q(sb2, "bottom", this.R);
        Q(sb2, "baseline", this.S);
        Q(sb2, "centerX", this.T);
        Q(sb2, "centerY", this.U);
        P(sb2, "    width", this.f3806b0, this.f3828m0, this.H[0], this.f3825l, this.f3853z, this.f3847w, this.B, this.D0[0]);
        P(sb2, "    height", this.f3808c0, this.f3830n0, this.H[1], this.f3827m, this.C, this.f3849x, this.E, this.D0[1]);
        z0(sb2, "    dimensionRatio", this.f3810d0, this.f3812e0);
        x0(sb2, "    horizontalBias", this.f3832o0, K0);
        x0(sb2, "    verticalBias", this.f3834p0, K0);
        y0(sb2, "    horizontalChainStyle", this.f3854z0, 0);
        y0(sb2, "    verticalChainStyle", this.A0, 0);
        sb2.append("  }");
    }

    public void O0(int i10, int i11) {
        this.f3814f0 = i10;
        int i12 = i11 - i10;
        this.f3806b0 = i12;
        int i13 = this.f3828m0;
        if (i12 < i13) {
            this.f3806b0 = i13;
        }
    }

    public void P0(DimensionBehaviour dimensionBehaviour) {
        this.Z[0] = dimensionBehaviour;
    }

    public void Q0(int i10, int i11, int i12, float f10) {
        this.f3847w = i10;
        this.f3853z = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.A = i12;
        this.B = f10;
        if (f10 > 0.0f && f10 < 1.0f && i10 == 0) {
            this.f3847w = 2;
        }
    }

    public float R() {
        return this.f3834p0;
    }

    public void R0(float f10) {
        this.D0[0] = f10;
    }

    public int S() {
        return this.A0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void S0(int i10, boolean z10) {
        this.Y[i10] = z10;
    }

    public DimensionBehaviour T() {
        return this.Z[1];
    }

    public void T0(boolean z10) {
        this.K = z10;
    }

    public int U() {
        int i10 = 0;
        if (this.O != null) {
            i10 = 0 + this.P.f3799g;
        }
        if (this.Q != null) {
            return i10 + this.R.f3799g;
        }
        return i10;
    }

    public void U0(boolean z10) {
        this.L = z10;
    }

    public int V() {
        return this.f3840s0;
    }

    public void V0(int i10, int i11) {
        this.M = i10;
        this.N = i11;
        Y0(false);
    }

    public int W() {
        if (this.f3840s0 == 8) {
            return 0;
        }
        return this.f3806b0;
    }

    public void W0(int i10) {
        this.H[1] = i10;
    }

    public int X() {
        ConstraintWidget constraintWidget = this.f3804a0;
        if (constraintWidget != null && (constraintWidget instanceof d)) {
            return ((d) constraintWidget).S0 + this.f3814f0;
        }
        return this.f3814f0;
    }

    public void X0(int i10) {
        this.H[0] = i10;
    }

    public int Y() {
        ConstraintWidget constraintWidget = this.f3804a0;
        if (constraintWidget != null && (constraintWidget instanceof d)) {
            return ((d) constraintWidget).T0 + this.f3816g0;
        }
        return this.f3816g0;
    }

    public void Y0(boolean z10) {
        this.f3819i = z10;
    }

    public boolean Z() {
        return this.J;
    }

    public void Z0(int i10) {
        if (i10 < 0) {
            this.f3830n0 = 0;
        } else {
            this.f3830n0 = i10;
        }
    }

    public boolean a0(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (i10 == 0) {
            if (this.O.f3798f != null) {
                i14 = 1;
            } else {
                i14 = 0;
            }
            if (this.Q.f3798f != null) {
                i15 = 1;
            } else {
                i15 = 0;
            }
            if (i14 + i15 < 2) {
                return true;
            }
            return false;
        }
        if (this.P.f3798f != null) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        if (this.R.f3798f != null) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        int i16 = i11 + i12;
        if (this.S.f3798f != null) {
            i13 = 1;
        } else {
            i13 = 0;
        }
        if (i16 + i13 < 2) {
            return true;
        }
        return false;
    }

    public void a1(int i10) {
        if (i10 < 0) {
            this.f3828m0 = 0;
        } else {
            this.f3828m0 = i10;
        }
    }

    public boolean b0() {
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.X.get(i10).m()) {
                return true;
            }
        }
        return false;
    }

    public void b1(int i10, int i11) {
        this.f3814f0 = i10;
        this.f3816g0 = i11;
    }

    public boolean c0() {
        if (this.f3825l == -1 && this.f3827m == -1) {
            return false;
        }
        return true;
    }

    public void c1(ConstraintWidget constraintWidget) {
        this.f3804a0 = constraintWidget;
    }

    public boolean d0(int i10, int i11) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i10 == 0) {
            ConstraintAnchor constraintAnchor3 = this.O.f3798f;
            if (constraintAnchor3 != null && constraintAnchor3.n() && (constraintAnchor2 = this.Q.f3798f) != null && constraintAnchor2.n() && (this.Q.f3798f.e() - this.Q.f()) - (this.O.f3798f.e() + this.O.f()) >= i11) {
                return true;
            }
            return false;
        }
        ConstraintAnchor constraintAnchor4 = this.P.f3798f;
        if (constraintAnchor4 != null && constraintAnchor4.n() && (constraintAnchor = this.R.f3798f) != null && constraintAnchor.n() && (this.R.f3798f.e() - this.R.f()) - (this.P.f3798f.e() + this.P.f()) >= i11) {
            return true;
        }
        return false;
        return false;
    }

    public void d1(float f10) {
        this.f3834p0 = f10;
    }

    public void e(d dVar, androidx.constraintlayout.core.d dVar2, HashSet<ConstraintWidget> hashSet, int i10, boolean z10) {
        if (z10) {
            if (!hashSet.contains(this)) {
                return;
            }
            g.a(dVar, dVar2, this);
            hashSet.remove(this);
            g(dVar2, dVar.T1(64));
        }
        if (i10 == 0) {
            HashSet<ConstraintAnchor> d10 = this.O.d();
            if (d10 != null) {
                Iterator<ConstraintAnchor> it2 = d10.iterator();
                while (it2.hasNext()) {
                    it2.next().f3796d.e(dVar, dVar2, hashSet, i10, true);
                }
            }
            HashSet<ConstraintAnchor> d11 = this.Q.d();
            if (d11 != null) {
                Iterator<ConstraintAnchor> it3 = d11.iterator();
                while (it3.hasNext()) {
                    it3.next().f3796d.e(dVar, dVar2, hashSet, i10, true);
                }
                return;
            }
            return;
        }
        HashSet<ConstraintAnchor> d12 = this.P.d();
        if (d12 != null) {
            Iterator<ConstraintAnchor> it4 = d12.iterator();
            while (it4.hasNext()) {
                it4.next().f3796d.e(dVar, dVar2, hashSet, i10, true);
            }
        }
        HashSet<ConstraintAnchor> d13 = this.R.d();
        if (d13 != null) {
            Iterator<ConstraintAnchor> it5 = d13.iterator();
            while (it5.hasNext()) {
                it5.next().f3796d.e(dVar, dVar2, hashSet, i10, true);
            }
        }
        HashSet<ConstraintAnchor> d14 = this.S.d();
        if (d14 != null) {
            Iterator<ConstraintAnchor> it6 = d14.iterator();
            while (it6.hasNext()) {
                it6.next().f3796d.e(dVar, dVar2, hashSet, i10, true);
            }
        }
    }

    public void e0(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i10, int i11) {
        o(type).b(constraintWidget.o(type2), i10, i11, true);
    }

    public void e1(int i10) {
        this.A0 = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        if (!(this instanceof h) && !(this instanceof f)) {
            return false;
        }
        return true;
    }

    public void f1(int i10, int i11) {
        this.f3816g0 = i10;
        int i12 = i11 - i10;
        this.f3808c0 = i12;
        int i13 = this.f3830n0;
        if (i12 < i13) {
            this.f3808c0 = i13;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(androidx.constraintlayout.core.d r54, boolean r55) {
        /*
            Method dump skipped, instructions count: 1509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.g(androidx.constraintlayout.core.d, boolean):void");
    }

    public boolean g0() {
        return this.f3837r;
    }

    public void g1(DimensionBehaviour dimensionBehaviour) {
        this.Z[1] = dimensionBehaviour;
    }

    public boolean h() {
        if (this.f3840s0 != 8) {
            return true;
        }
        return false;
    }

    public boolean h0(int i10) {
        return this.Y[i10];
    }

    public void h1(int i10, int i11, int i12, float f10) {
        this.f3849x = i10;
        this.C = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.D = i12;
        this.E = f10;
        if (f10 > 0.0f && f10 < 1.0f && i10 == 0) {
            this.f3849x = 2;
        }
    }

    public boolean i0() {
        ConstraintAnchor constraintAnchor = this.O;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f3798f;
        if (constraintAnchor2 == null || constraintAnchor2.f3798f != constraintAnchor) {
            ConstraintAnchor constraintAnchor3 = this.Q;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3798f;
            if (constraintAnchor4 != null && constraintAnchor4.f3798f == constraintAnchor3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void i1(float f10) {
        this.D0[1] = f10;
    }

    public void j(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i10) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z10;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 == type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                ConstraintAnchor o10 = o(type6);
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.RIGHT;
                ConstraintAnchor o11 = o(type7);
                ConstraintAnchor.Type type8 = ConstraintAnchor.Type.TOP;
                ConstraintAnchor o12 = o(type8);
                ConstraintAnchor.Type type9 = ConstraintAnchor.Type.BOTTOM;
                ConstraintAnchor o13 = o(type9);
                boolean z11 = true;
                if ((o10 != null && o10.o()) || (o11 != null && o11.o())) {
                    z10 = false;
                } else {
                    j(type6, constraintWidget, type6, 0);
                    j(type7, constraintWidget, type7, 0);
                    z10 = true;
                }
                if ((o12 != null && o12.o()) || (o13 != null && o13.o())) {
                    z11 = false;
                } else {
                    j(type8, constraintWidget, type8, 0);
                    j(type9, constraintWidget, type9, 0);
                }
                if (z10 && z11) {
                    o(type5).a(constraintWidget.o(type5), 0);
                    return;
                } else if (z10) {
                    ConstraintAnchor.Type type10 = ConstraintAnchor.Type.CENTER_X;
                    o(type10).a(constraintWidget.o(type10), 0);
                    return;
                } else if (z11) {
                    ConstraintAnchor.Type type11 = ConstraintAnchor.Type.CENTER_Y;
                    o(type11).a(constraintWidget.o(type11), 0);
                    return;
                } else {
                    return;
                }
            }
            ConstraintAnchor.Type type12 = ConstraintAnchor.Type.LEFT;
            if (type2 != type12 && type2 != ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor.Type type13 = ConstraintAnchor.Type.TOP;
                if (type2 == type13 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    j(type13, constraintWidget, type2, 0);
                    j(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    o(type5).a(constraintWidget.o(type2), 0);
                    return;
                }
                return;
            }
            j(type12, constraintWidget, type2, 0);
            j(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
            o(type5).a(constraintWidget.o(type2), 0);
            return;
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor o14 = o(type4);
            ConstraintAnchor o15 = constraintWidget.o(type2);
            ConstraintAnchor o16 = o(ConstraintAnchor.Type.RIGHT);
            o14.a(o15, 0);
            o16.a(o15, 0);
            o(type14).a(o15, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor o17 = constraintWidget.o(type2);
            o(type3).a(o17, 0);
            o(ConstraintAnchor.Type.BOTTOM).a(o17, 0);
            o(type15).a(o17, 0);
        } else if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            o(type16).a(constraintWidget.o(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            o(type17).a(constraintWidget.o(type17), 0);
            o(type14).a(constraintWidget.o(type2), 0);
        } else if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            o(type18).a(constraintWidget.o(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            o(type19).a(constraintWidget.o(type19), 0);
            o(type15).a(constraintWidget.o(type2), 0);
        } else {
            ConstraintAnchor o18 = o(type);
            ConstraintAnchor o19 = constraintWidget.o(type2);
            if (o18.p(o19)) {
                ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
                if (type == type20) {
                    ConstraintAnchor o20 = o(ConstraintAnchor.Type.TOP);
                    ConstraintAnchor o21 = o(ConstraintAnchor.Type.BOTTOM);
                    if (o20 != null) {
                        o20.q();
                    }
                    if (o21 != null) {
                        o21.q();
                    }
                } else if (type != ConstraintAnchor.Type.TOP && type != ConstraintAnchor.Type.BOTTOM) {
                    if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                        ConstraintAnchor o22 = o(type5);
                        if (o22.j() != o19) {
                            o22.q();
                        }
                        ConstraintAnchor g10 = o(type).g();
                        ConstraintAnchor o23 = o(type14);
                        if (o23.o()) {
                            g10.q();
                            o23.q();
                        }
                    }
                } else {
                    ConstraintAnchor o24 = o(type20);
                    if (o24 != null) {
                        o24.q();
                    }
                    ConstraintAnchor o25 = o(type5);
                    if (o25.j() != o19) {
                        o25.q();
                    }
                    ConstraintAnchor g11 = o(type).g();
                    ConstraintAnchor o26 = o(type15);
                    if (o26.o()) {
                        g11.q();
                        o26.q();
                    }
                }
                o18.a(o19, i10);
            }
        }
    }

    public boolean j0() {
        return this.K;
    }

    public void j1(int i10) {
        this.f3840s0 = i10;
    }

    public void k(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        if (constraintAnchor.h() == this) {
            j(constraintAnchor.k(), constraintAnchor2.h(), constraintAnchor2.k(), i10);
        }
    }

    public boolean k0() {
        ConstraintAnchor constraintAnchor = this.P;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f3798f;
        if (constraintAnchor2 == null || constraintAnchor2.f3798f != constraintAnchor) {
            ConstraintAnchor constraintAnchor3 = this.R;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3798f;
            if (constraintAnchor4 != null && constraintAnchor4.f3798f == constraintAnchor3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void k1(int i10) {
        this.f3806b0 = i10;
        int i11 = this.f3828m0;
        if (i10 < i11) {
            this.f3806b0 = i11;
        }
    }

    public void l(ConstraintWidget constraintWidget, float f10, int i10) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        e0(type, constraintWidget, type, i10, 0);
        this.I = f10;
    }

    public boolean l0() {
        return this.L;
    }

    public void l1(int i10) {
        if (i10 >= 0 && i10 <= 3) {
            this.f3845v = i10;
        }
    }

    public void m(androidx.constraintlayout.core.d dVar) {
        dVar.q(this.O);
        dVar.q(this.P);
        dVar.q(this.Q);
        dVar.q(this.R);
        if (this.f3826l0 > 0) {
            dVar.q(this.S);
        }
    }

    public boolean m0() {
        if (this.f3819i && this.f3840s0 != 8) {
            return true;
        }
        return false;
    }

    public void m1(int i10) {
        this.f3814f0 = i10;
    }

    public void n() {
        if (this.f3811e == null) {
            this.f3811e = new k(this);
        }
        if (this.f3813f == null) {
            this.f3813f = new m(this);
        }
    }

    public boolean n0() {
        if (!this.f3833p && (!this.O.n() || !this.Q.n())) {
            return false;
        }
        return true;
    }

    public void n1(int i10) {
        this.f3816g0 = i10;
    }

    public ConstraintAnchor o(ConstraintAnchor.Type type) {
        switch (a.f3855a[type.ordinal()]) {
            case 1:
                return this.O;
            case 2:
                return this.P;
            case 3:
                return this.Q;
            case 4:
                return this.R;
            case 5:
                return this.S;
            case 6:
                return this.V;
            case 7:
                return this.T;
            case 8:
                return this.U;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public boolean o0() {
        if (!this.f3835q && (!this.P.n() || !this.R.n())) {
            return false;
        }
        return true;
    }

    public void o1(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (this.F == -1) {
            if (z12 && !z13) {
                this.F = 0;
            } else if (!z12 && z13) {
                this.F = 1;
                if (this.f3812e0 == -1) {
                    this.G = 1.0f / this.G;
                }
            }
        }
        if (this.F == 0 && (!this.P.o() || !this.R.o())) {
            this.F = 1;
        } else if (this.F == 1 && (!this.O.o() || !this.Q.o())) {
            this.F = 0;
        }
        if (this.F == -1 && (!this.P.o() || !this.R.o() || !this.O.o() || !this.Q.o())) {
            if (this.P.o() && this.R.o()) {
                this.F = 0;
            } else if (this.O.o() && this.Q.o()) {
                this.G = 1.0f / this.G;
                this.F = 1;
            }
        }
        if (this.F == -1) {
            int i10 = this.f3853z;
            if (i10 > 0 && this.C == 0) {
                this.F = 0;
            } else if (i10 == 0 && this.C > 0) {
                this.G = 1.0f / this.G;
                this.F = 1;
            }
        }
    }

    public int p() {
        return this.f3826l0;
    }

    public boolean p0() {
        return this.f3839s;
    }

    public void p1(boolean z10, boolean z11) {
        int i10;
        int i11;
        boolean k10 = z10 & this.f3811e.k();
        boolean k11 = z11 & this.f3813f.k();
        k kVar = this.f3811e;
        int i12 = kVar.f3876h.f3863g;
        m mVar = this.f3813f;
        int i13 = mVar.f3876h.f3863g;
        int i14 = kVar.f3877i.f3863g;
        int i15 = mVar.f3877i.f3863g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i12 = 0;
            i15 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (k10) {
            this.f3814f0 = i12;
        }
        if (k11) {
            this.f3816g0 = i13;
        }
        if (this.f3840s0 == 8) {
            this.f3806b0 = 0;
            this.f3808c0 = 0;
            return;
        }
        if (k10) {
            if (this.Z[0] == DimensionBehaviour.FIXED && i17 < (i11 = this.f3806b0)) {
                i17 = i11;
            }
            this.f3806b0 = i17;
            int i19 = this.f3828m0;
            if (i17 < i19) {
                this.f3806b0 = i19;
            }
        }
        if (k11) {
            if (this.Z[1] == DimensionBehaviour.FIXED && i18 < (i10 = this.f3808c0)) {
                i18 = i10;
            }
            this.f3808c0 = i18;
            int i20 = this.f3830n0;
            if (i18 < i20) {
                this.f3808c0 = i20;
            }
        }
    }

    public float q(int i10) {
        if (i10 == 0) {
            return this.f3832o0;
        }
        if (i10 == 1) {
            return this.f3834p0;
        }
        return -1.0f;
    }

    public void q0() {
        this.f3837r = true;
    }

    public void q1(androidx.constraintlayout.core.d dVar, boolean z10) {
        m mVar;
        k kVar;
        int x10 = dVar.x(this.O);
        int x11 = dVar.x(this.P);
        int x12 = dVar.x(this.Q);
        int x13 = dVar.x(this.R);
        if (z10 && (kVar = this.f3811e) != null) {
            DependencyNode dependencyNode = kVar.f3876h;
            if (dependencyNode.f3866j) {
                DependencyNode dependencyNode2 = kVar.f3877i;
                if (dependencyNode2.f3866j) {
                    x10 = dependencyNode.f3863g;
                    x12 = dependencyNode2.f3863g;
                }
            }
        }
        if (z10 && (mVar = this.f3813f) != null) {
            DependencyNode dependencyNode3 = mVar.f3876h;
            if (dependencyNode3.f3866j) {
                DependencyNode dependencyNode4 = mVar.f3877i;
                if (dependencyNode4.f3866j) {
                    x11 = dependencyNode3.f3863g;
                    x13 = dependencyNode4.f3863g;
                }
            }
        }
        int i10 = x13 - x11;
        if (x12 - x10 < 0 || i10 < 0 || x10 == Integer.MIN_VALUE || x10 == Integer.MAX_VALUE || x11 == Integer.MIN_VALUE || x11 == Integer.MAX_VALUE || x12 == Integer.MIN_VALUE || x12 == Integer.MAX_VALUE || x13 == Integer.MIN_VALUE || x13 == Integer.MAX_VALUE) {
            x10 = 0;
            x13 = 0;
            x11 = 0;
            x12 = 0;
        }
        J0(x10, x11, x12, x13);
    }

    public int r() {
        return Y() + this.f3808c0;
    }

    public void r0() {
        this.f3839s = true;
    }

    public Object s() {
        return this.f3836q0;
    }

    public boolean s0() {
        DimensionBehaviour[] dimensionBehaviourArr = this.Z;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour != dimensionBehaviour2 || dimensionBehaviourArr[1] != dimensionBehaviour2) {
            return false;
        }
        return true;
    }

    public String t() {
        return this.f3844u0;
    }

    public void t0() {
        this.O.q();
        this.P.q();
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.f3804a0 = null;
        this.I = 0.0f;
        this.f3806b0 = 0;
        this.f3808c0 = 0;
        this.f3810d0 = 0.0f;
        this.f3812e0 = -1;
        this.f3814f0 = 0;
        this.f3816g0 = 0;
        this.f3822j0 = 0;
        this.f3824k0 = 0;
        this.f3826l0 = 0;
        this.f3828m0 = 0;
        this.f3830n0 = 0;
        float f10 = K0;
        this.f3832o0 = f10;
        this.f3834p0 = f10;
        DimensionBehaviour[] dimensionBehaviourArr = this.Z;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.f3836q0 = null;
        this.f3838r0 = 0;
        this.f3840s0 = 0;
        this.f3846v0 = null;
        this.f3848w0 = false;
        this.f3850x0 = false;
        this.f3854z0 = 0;
        this.A0 = 0;
        this.B0 = false;
        this.C0 = false;
        float[] fArr = this.D0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f3841t = -1;
        this.f3843u = -1;
        int[] iArr = this.H;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f3847w = 0;
        this.f3849x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.f3853z = 0;
        this.C = 0;
        this.f3817h = false;
        this.F = -1;
        this.G = 1.0f;
        this.f3852y0 = false;
        boolean[] zArr = this.f3815g;
        zArr[0] = true;
        zArr[1] = true;
        this.L = false;
        boolean[] zArr2 = this.Y;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f3819i = true;
        int[] iArr2 = this.f3851y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f3825l = -1;
        this.f3827m = -1;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (this.f3846v0 == null) {
            str = "";
        } else {
            str = "type: " + this.f3846v0 + TokenAuthenticationScheme.SCHEME_DELIMITER;
        }
        sb2.append(str);
        if (this.f3844u0 != null) {
            str2 = "id: " + this.f3844u0 + TokenAuthenticationScheme.SCHEME_DELIMITER;
        }
        sb2.append(str2);
        sb2.append("(");
        sb2.append(this.f3814f0);
        sb2.append(", ");
        sb2.append(this.f3816g0);
        sb2.append(") - (");
        sb2.append(this.f3806b0);
        sb2.append(" x ");
        sb2.append(this.f3808c0);
        sb2.append(")");
        return sb2.toString();
    }

    public DimensionBehaviour u(int i10) {
        if (i10 == 0) {
            return A();
        }
        if (i10 == 1) {
            return T();
        }
        return null;
    }

    public void u0() {
        ConstraintWidget K = K();
        if (K != null && (K instanceof d) && ((d) K()).L1()) {
            return;
        }
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.X.get(i10).q();
        }
    }

    public float v() {
        return this.f3810d0;
    }

    public void v0() {
        this.f3833p = false;
        this.f3835q = false;
        this.f3837r = false;
        this.f3839s = false;
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.X.get(i10).r();
        }
    }

    public int w() {
        return this.f3812e0;
    }

    public void w0(androidx.constraintlayout.core.c cVar) {
        this.O.s(cVar);
        this.P.s(cVar);
        this.Q.s(cVar);
        this.R.s(cVar);
        this.S.s(cVar);
        this.V.s(cVar);
        this.T.s(cVar);
        this.U.s(cVar);
    }

    public int x() {
        if (this.f3840s0 == 8) {
            return 0;
        }
        return this.f3808c0;
    }

    public float y() {
        return this.f3832o0;
    }

    public int z() {
        return this.f3854z0;
    }
}
