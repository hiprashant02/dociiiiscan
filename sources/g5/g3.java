package g5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.NewBatchEditorActivity;
import com.cv.docscanner.model.FilterBatchModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.mikepenz.iconics.view.IconicsImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: ColorFilterUIHelperClass.java */
/* loaded from: classes2.dex */
public class g3 {

    /* renamed from: a */
    public LinearLayout f43048a;

    /* renamed from: b */
    public LinearLayout f43049b;

    /* renamed from: c */
    RecyclerView f43050c;

    /* renamed from: d */
    RecyclerView f43051d;

    /* renamed from: e */
    LinearLayout f43052e;

    /* renamed from: f */
    public LinearLayout f43053f;

    /* renamed from: g */
    IconicsImageView f43054g;

    /* renamed from: h */
    IconicsImageView f43055h;

    /* renamed from: i */
    SeekBar f43056i;

    /* renamed from: j */
    SeekBar f43057j;

    /* renamed from: k */
    TextView f43058k;

    /* renamed from: l */
    public ug.a<FilterBatchModel> f43059l;

    /* renamed from: m */
    public ug.a<s4.s> f43060m;

    /* renamed from: n */
    NewBatchEditorActivity f43061n;

    /* renamed from: o */
    Object f43062o;

    /* renamed from: p */
    public ArrayList<q7> f43063p;

    /* renamed from: q */
    yg.a<FilterBatchModel> f43064q;

    /* renamed from: r */
    yg.a<s4.s> f43065r;

    /* renamed from: t */
    ColorOptionEnum f43067t;

    /* renamed from: u */
    TextView f43068u;

    /* renamed from: v */
    TextView f43069v;

    /* renamed from: w */
    float f43070w;

    /* renamed from: x */
    float f43071x;

    /* renamed from: s */
    public int f43066s = 0;

    /* renamed from: y */
    float f43072y = 0.0f;

    /* renamed from: z */
    float f43073z = 0.0f;
    float A = 0.0f;
    float B = 0.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorFilterUIHelperClass.java */
    /* loaded from: classes2.dex */
    public class a extends xg.a<FilterBatchModel> {

        /* renamed from: a */
        final /* synthetic */ ArrayList f43074a;

        a(ArrayList arrayList) {
            g3.this = r1;
            this.f43074a = arrayList;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof FilterBatchModel.Viewholder) {
                return ((FilterBatchModel.Viewholder) e0Var).seekbarLayout;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<FilterBatchModel> bVar, FilterBatchModel filterBatchModel) {
            p7 p7Var;
            g3 g3Var = g3.this;
            NewBatchEditorActivity newBatchEditorActivity = g3Var.f43061n;
            if (newBatchEditorActivity != null && (p7Var = newBatchEditorActivity.f11272r) != null && p7Var.f43309b) {
                Toast.makeText(newBatchEditorActivity, (int) R.string.filter_in_progress, 0).show();
                return;
            }
            Object obj = g3Var.f43062o;
            if (obj == null || !(obj instanceof com.cv.docscanner.cameraX.r) || !((com.cv.docscanner.cameraX.r) obj).f11724n) {
                g3Var.W();
                g3 g3Var2 = g3.this;
                g3Var2.P((q7) this.f43074a.get(g3Var2.f43066s));
                return;
            }
            Toast.makeText(((com.cv.docscanner.cameraX.r) obj).getActivity(), (int) R.string.filter_in_progress, 0).show();
        }
    }

    /* compiled from: ColorFilterUIHelperClass.java */
    /* loaded from: classes2.dex */
    public class b implements f8 {

        /* renamed from: a */
        final /* synthetic */ q7 f43076a;

        b(q7 q7Var) {
            g3.this = r1;
            this.f43076a = q7Var;
        }

        @Override // g5.f8
        public void a() {
            q7 q7Var = this.f43076a;
            q7Var.f43353l = q7Var.f43350i;
            q7Var.f43354m = q7Var.f43351j;
            g3.this.n(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorFilterUIHelperClass.java */
    /* loaded from: classes2.dex */
    public class c implements SeekBar.OnSeekBarChangeListener {

        /* renamed from: a */
        final /* synthetic */ ArrayList f43078a;

        /* compiled from: ColorFilterUIHelperClass.java */
        /* loaded from: classes2.dex */
        class a implements f8 {

            /* renamed from: a */
            final /* synthetic */ q7 f43080a;

            /* renamed from: b */
            final /* synthetic */ float f43081b;

            /* renamed from: c */
            final /* synthetic */ float f43082c;

            a(q7 q7Var, float f10, float f11) {
                c.this = r1;
                this.f43080a = q7Var;
                this.f43081b = f10;
                this.f43082c = f11;
            }

            @Override // g5.f8
            public void a() {
                q7 q7Var = this.f43080a;
                q7Var.f43353l = this.f43081b;
                q7Var.f43354m = this.f43082c;
                g3.this.L();
                g3.this.n(true);
            }
        }

        c(ArrayList arrayList) {
            g3.this = r1;
            this.f43078a = arrayList;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            g3.this.f43068u.setText(String.valueOf(seekBar.getProgress()));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            g3.this.f43057j.setEnabled(false);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            g3 g3Var = g3.this;
            Object obj = g3Var.f43062o;
            if (obj != null && (obj instanceof o5)) {
                q7 q7Var = (q7) this.f43078a.get(g3Var.f43066s);
                float f10 = q7Var.f43353l;
                float f11 = q7Var.f43354m;
                g3.this.n(false);
                g3 g3Var2 = g3.this;
                float l10 = g3.this.l(seekBar.getProgress(), g3Var2.f43072y, g3Var2.f43073z);
                g3 g3Var3 = g3.this;
                float l11 = g3Var3.l(g3Var3.f43071x, g3Var3.A, g3Var3.B);
                g3.this.f43070w = seekBar.getProgress();
                g3.this.f43068u.setText(String.valueOf(seekBar.getProgress()));
                g3 g3Var4 = g3.this;
                ((o5) g3Var4.f43062o).m(g3Var4.f43067t, l10, l11, new a(q7Var, f10, f11));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorFilterUIHelperClass.java */
    /* loaded from: classes2.dex */
    public class d implements SeekBar.OnSeekBarChangeListener {

        /* renamed from: a */
        final /* synthetic */ ArrayList f43084a;

        /* compiled from: ColorFilterUIHelperClass.java */
        /* loaded from: classes2.dex */
        class a implements f8 {

            /* renamed from: a */
            final /* synthetic */ q7 f43086a;

            /* renamed from: b */
            final /* synthetic */ float f43087b;

            /* renamed from: c */
            final /* synthetic */ float f43088c;

            a(q7 q7Var, float f10, float f11) {
                d.this = r1;
                this.f43086a = q7Var;
                this.f43087b = f10;
                this.f43088c = f11;
            }

            @Override // g5.f8
            public void a() {
                q7 q7Var = this.f43086a;
                q7Var.f43353l = this.f43087b;
                q7Var.f43354m = this.f43088c;
                g3.this.L();
                g3.this.n(true);
            }
        }

        d(ArrayList arrayList) {
            g3.this = r1;
            this.f43084a = arrayList;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            g3.this.f43069v.setText(String.valueOf(seekBar.getProgress()));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            g3.this.f43056i.setEnabled(false);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            g3 g3Var = g3.this;
            Object obj = g3Var.f43062o;
            if (obj != null && (obj instanceof o5)) {
                q7 q7Var = (q7) this.f43084a.get(g3Var.f43066s);
                float f10 = q7Var.f43353l;
                float f11 = q7Var.f43354m;
                g3.this.n(false);
                g3 g3Var2 = g3.this;
                float l10 = g3.this.l(seekBar.getProgress(), g3Var2.A, g3Var2.B);
                g3 g3Var3 = g3.this;
                float l11 = g3Var3.l(g3Var3.f43070w, g3Var3.f43072y, g3Var3.f43073z);
                g3.this.f43071x = seekBar.getProgress();
                g3.this.f43069v.setText(String.valueOf(seekBar.getProgress()));
                g3 g3Var4 = g3.this;
                ((o5) g3Var4.f43062o).m(g3Var4.f43067t, l11, l10, new a(q7Var, f10, f11));
            }
        }
    }

    /* compiled from: ColorFilterUIHelperClass.java */
    /* loaded from: classes2.dex */
    public class e extends AnimatorListenerAdapter {
        e() {
            g3.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            g3.this.f43048a.setVisibility(8);
            LinearLayout linearLayout = g3.this.f43053f;
            linearLayout.setTranslationY(linearLayout.getHeight());
            g3.this.f43053f.setVisibility(0);
            g3.this.f43053f.animate().translationY(0.0f).setDuration(300L).setListener(null);
        }
    }

    /* compiled from: ColorFilterUIHelperClass.java */
    /* loaded from: classes2.dex */
    public class f extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f43091a;

        f(boolean z10) {
            g3.this = r1;
            this.f43091a = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            g3.this.f43053f.setVisibility(8);
            LinearLayout linearLayout = g3.this.f43048a;
            linearLayout.setTranslationY(linearLayout.getHeight());
            if (this.f43091a) {
                g3.this.f43048a.setVisibility(0);
            } else {
                g3.this.f43048a.setVisibility(8);
            }
            g3.this.f43048a.animate().translationY(0.0f).setDuration(300L).setListener(null);
        }
    }

    /* compiled from: ColorFilterUIHelperClass.java */
    /* loaded from: classes2.dex */
    public class g extends AnimatorListenerAdapter {
        g() {
            g3.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            g3.this.f43048a.setVisibility(8);
        }
    }

    /* compiled from: ColorFilterUIHelperClass.java */
    /* loaded from: classes2.dex */
    public class h implements f8 {

        /* renamed from: a */
        final /* synthetic */ q7 f43094a;

        /* renamed from: b */
        final /* synthetic */ float f43095b;

        /* renamed from: c */
        final /* synthetic */ float f43096c;

        h(q7 q7Var, float f10, float f11) {
            g3.this = r1;
            this.f43094a = q7Var;
            this.f43095b = f10;
            this.f43096c = f11;
        }

        @Override // g5.f8
        public void a() {
            q7 q7Var = this.f43094a;
            q7Var.f43353l = this.f43095b;
            q7Var.f43354m = this.f43096c;
        }
    }

    /* compiled from: ColorFilterUIHelperClass.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class i {

        /* renamed from: a */
        static final /* synthetic */ int[] f43098a;

        static {
            int[] iArr = new int[ColorOptionEnum.values().length];
            f43098a = iArr;
            try {
                iArr[ColorOptionEnum.ORIGINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43098a[ColorOptionEnum.NEW_BLACK_AND_WHITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43098a[ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43098a[ColorOptionEnum.NATIVE_COLOR_FILTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f43098a[ColorOptionEnum.BW_OPEN_CV_FILTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public g3(NewBatchEditorActivity newBatchEditorActivity) {
        this.f43062o = newBatchEditorActivity;
        this.f43061n = newBatchEditorActivity;
        u(newBatchEditorActivity);
    }

    public /* synthetic */ boolean A(View view, sg.c cVar, s4.s sVar, int i10) {
        p7 p7Var;
        NewBatchEditorActivity newBatchEditorActivity = this.f43061n;
        if (newBatchEditorActivity != null && (p7Var = newBatchEditorActivity.f11272r) != null && p7Var.f43309b) {
            Toast.makeText(newBatchEditorActivity, (int) R.string.filter_in_progress, 0).show();
            return true;
        }
        Object obj = this.f43062o;
        if (obj == null || !(obj instanceof com.cv.docscanner.cameraX.r) || !((com.cv.docscanner.cameraX.r) obj).f11724n) {
            return false;
        }
        Toast.makeText(((com.cv.docscanner.cameraX.r) obj).getActivity(), (int) R.string.filter_in_progress, 0).show();
        return true;
    }

    public /* synthetic */ boolean B(View view, sg.c cVar, s4.s sVar, int i10) {
        float f10 = sVar.f52271b;
        this.f43070w = f10;
        this.f43071x = sVar.f52272c;
        float l10 = l(f10, this.f43072y, this.f43073z);
        float l11 = l(this.f43071x, this.A, this.B);
        sVar.withSetSelected(true);
        this.f43060m.notifyItemChanged(i10);
        q7 q7Var = this.f43063p.get(this.f43066s);
        q7Var.r(l10, l11);
        q7Var.s(this.f43067t);
        F(this.f43067t, l10, l11, new h(q7Var, l10, l11));
        return false;
    }

    public /* synthetic */ void C(View view) {
        s(8, 8);
        m();
        this.f43061n.f11272r.F(true, null);
        this.f43061n.a0();
    }

    private void D(ColorOptionEnum colorOptionEnum) {
        ArrayList<s4.s> q10 = q(colorOptionEnum);
        yg.a<s4.s> aVar = this.f43065r;
        if (aVar != null) {
            aVar.o();
            Iterator<s4.s> it2 = q10.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                s4.s next = it2.next();
                if (colorOptionEnum.getDefaultIntensity() == next.f52271b && colorOptionEnum.getDefaultIntensity2() == next.f52272c) {
                    this.f43065r.y(i10);
                }
                i10++;
            }
        }
    }

    public static float E(float f10, float f11, float f12) {
        return (((f10 - f11) / (f12 - f11)) * 100.0f) + 0.0f;
    }

    private boolean F(ColorOptionEnum colorOptionEnum, float f10, float f11, f8 f8Var) {
        Object obj = this.f43062o;
        if (obj != null && (obj instanceof o5)) {
            return ((o5) obj).m(colorOptionEnum, f10, f11, f8Var);
        }
        return false;
    }

    public void P(q7 q7Var) {
        ColorOptionEnum colorOptionEnum = q7Var.f43346e;
        v(q7Var, colorOptionEnum);
        if (colorOptionEnum == ColorOptionEnum.BW_OPEN_CV_FILTER) {
            this.f43058k.setVisibility(8);
            this.f43069v.setVisibility(8);
            this.f43057j.setVisibility(8);
        } else {
            this.f43058k.setVisibility(0);
            this.f43069v.setVisibility(0);
            this.f43057j.setVisibility(0);
        }
        this.f43056i.setProgress((int) this.f43070w);
        this.f43057j.setProgress((int) this.f43071x);
        this.f43068u.setText(String.valueOf((int) this.f43070w));
        this.f43069v.setText(String.valueOf((int) this.f43071x));
    }

    private void Q() {
        this.f43051d.setLayoutManager(new LinearLayoutManager(this.f43061n, 0, false));
        ug.a<s4.s> aVar = new ug.a<>();
        this.f43060m = aVar;
        this.f43051d.setAdapter(aVar);
        yg.a<s4.s> aVar2 = new yg.a<>();
        this.f43065r = aVar2;
        this.f43060m.r(aVar2);
        this.f43065r.F(false);
        this.f43065r.I(true);
        this.f43065r.E(false);
        this.f43060m.s0(new e3(this));
        this.f43060m.q0(new f3(this));
    }

    private void T(int i10, ColorOptionEnum colorOptionEnum) {
        this.f43051d.setVisibility(i10);
        ug.a<s4.s> aVar = this.f43060m;
        if (aVar != null && aVar.I0().isEmpty()) {
            X(colorOptionEnum);
        } else {
            D(colorOptionEnum);
        }
    }

    private void U() {
        LinearLayout linearLayout = this.f43052e;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new d3(this));
        }
        Q();
    }

    public void W() {
        this.f43048a.animate().translationYBy(this.f43048a.getHeight()).setDuration(300L);
        this.f43048a.animate().setListener(new e());
    }

    public void n(boolean z10) {
        this.f43056i.setEnabled(z10);
        this.f43057j.setEnabled(z10);
    }

    private void t(boolean z10) {
        this.f43053f.animate().translationYBy(this.f43053f.getHeight()).setDuration(300L);
        this.f43053f.animate().setListener(new f(z10));
    }

    private void u(Activity activity) {
        this.f43050c = (RecyclerView) activity.findViewById(R.id.filter_recycler_view);
        this.f43051d = (RecyclerView) activity.findViewById(R.id.sub_filter_recycler_view);
        this.f43048a = (LinearLayout) activity.findViewById(R.id.apply_filter_layout);
        this.f43057j = (SeekBar) activity.findViewById(R.id.contrast_seekBar);
        this.f43058k = (TextView) activity.findViewById(R.id.contras_txt);
        this.f43056i = (SeekBar) activity.findViewById(R.id.brightness_seekBar);
        this.f43055h = (IconicsImageView) activity.findViewById(R.id.close_icon);
        this.f43054g = (IconicsImageView) activity.findViewById(R.id.reset_icon);
        this.f43053f = (LinearLayout) activity.findViewById(R.id.seekbar_layout);
        this.f43052e = (LinearLayout) activity.findViewById(R.id.apply_for_layout);
        this.f43068u = (TextView) activity.findViewById(R.id.b_value);
        this.f43069v = (TextView) activity.findViewById(R.id.c_value);
        U();
    }

    public /* synthetic */ boolean w(View view, sg.c cVar, FilterBatchModel filterBatchModel, int i10) {
        p7 p7Var;
        NewBatchEditorActivity newBatchEditorActivity = this.f43061n;
        if (newBatchEditorActivity != null && (p7Var = newBatchEditorActivity.f11272r) != null && p7Var.f43309b) {
            Toast.makeText(newBatchEditorActivity, (int) R.string.filter_in_progress, 0).show();
            return true;
        }
        Object obj = this.f43062o;
        if (obj == null || !(obj instanceof com.cv.docscanner.cameraX.r) || !((com.cv.docscanner.cameraX.r) obj).f11724n) {
            return false;
        }
        Toast.makeText(((com.cv.docscanner.cameraX.r) obj).getActivity(), (int) R.string.filter_in_progress, 0).show();
        return true;
    }

    public /* synthetic */ boolean x(ArrayList arrayList, View view, sg.c cVar, FilterBatchModel filterBatchModel, int i10) {
        ColorOptionEnum colorOptionEnum = filterBatchModel.colorOptionEnum;
        if (!F(colorOptionEnum, colorOptionEnum.getDefaultIntensity(), filterBatchModel.colorOptionEnum.getDefaultIntensity2(), null)) {
            return false;
        }
        this.f43064q.o();
        this.f43064q.y(i10);
        this.f43067t = filterBatchModel.colorOptionEnum;
        v((q7) arrayList.get(this.f43066s), filterBatchModel.colorOptionEnum);
        ColorOptionEnum colorOptionEnum2 = filterBatchModel.colorOptionEnum;
        if (colorOptionEnum2 != ColorOptionEnum.ORIGINAL && colorOptionEnum2 != ColorOptionEnum.NEW_BLACK_AND_WHITE) {
            T(0, colorOptionEnum2);
            return true;
        }
        T(8, colorOptionEnum2);
        return true;
    }

    public /* synthetic */ void y(View view) {
        t(true);
    }

    public /* synthetic */ void z(ArrayList arrayList, View view) {
        p7 p7Var;
        NewBatchEditorActivity newBatchEditorActivity = this.f43061n;
        if (newBatchEditorActivity != null && (p7Var = newBatchEditorActivity.f11272r) != null && p7Var.f43309b) {
            Toast.makeText(newBatchEditorActivity, (int) R.string.filter_in_progress, 0).show();
            return;
        }
        q7 q7Var = (q7) arrayList.get(this.f43066s);
        q7Var.q(q7Var.f43353l);
        q7Var.t(q7Var.f43354m);
        this.f43056i.setProgress((int) E(q7Var.c(), this.f43072y, this.f43073z));
        this.f43057j.setProgress((int) E(q7Var.g(), this.A, this.B));
        P(q7Var);
        n(false);
        ((o5) this.f43062o).m(this.f43067t, q7Var.f43353l, q7Var.f43354m, new b(q7Var));
    }

    public void G() {
        if (this.f43059l == null) {
            this.f43059l = new ug.a<>();
        }
        this.f43059l.E0();
        this.f43059l.C0(p());
        this.f43059l.T();
    }

    public void H() {
        q7 q7Var = this.f43063p.get(this.f43066s);
        for (FilterBatchModel filterBatchModel : this.f43059l.I0()) {
            filterBatchModel.imageSrc = q7Var.k();
        }
    }

    public void I(int i10) {
        N(i10);
        if (this.f43053f.getVisibility() == 0) {
            t(true);
        }
        if (this.f43048a.getVisibility() == 0) {
            G();
            q7 q7Var = this.f43063p.get(this.f43066s);
            v(q7Var, q7Var.f43346e);
            K();
        }
    }

    public void J(q7 q7Var) {
        try {
            if (this.f43059l == null) {
                return;
            }
            yg.a<FilterBatchModel> aVar = this.f43064q;
            if (aVar != null) {
                aVar.o();
                this.f43064q.z(o(q7Var.f43346e), false);
                v(q7Var, q7Var.f43346e);
            }
            ColorOptionEnum colorOptionEnum = q7Var.f43346e;
            if (colorOptionEnum != ColorOptionEnum.ORIGINAL && colorOptionEnum != ColorOptionEnum.NEW_BLACK_AND_WHITE) {
                T(0, colorOptionEnum);
            } else {
                this.f43051d.setVisibility(8);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void K() {
        q7 q7Var = this.f43063p.get(this.f43066s);
        R();
        J(q7Var);
        this.f43050c.C1(o(q7Var.f43346e));
    }

    void L() {
        ug.a<s4.s> aVar;
        int i10;
        if (this.f43065r != null && (aVar = this.f43060m) != null && aVar.H0() >= 3) {
            float f10 = this.f43071x;
            if (f10 == 25.0f && this.f43070w == 12.0f) {
                i10 = 0;
            } else if (f10 == 50.0f && this.f43070w == 25.0f) {
                i10 = 1;
            } else if (f10 == 75.0f && this.f43070w == 50.0f) {
                i10 = 2;
            } else {
                i10 = -1;
            }
            if (i10 >= 0) {
                this.f43065r.y(i10);
            } else {
                this.f43065r.o();
            }
        }
    }

    public void M() {
        LinearLayout linearLayout = this.f43049b;
        if (linearLayout != null) {
            linearLayout.setBackgroundColor(-16777216);
        }
    }

    public void N(int i10) {
        this.f43066s = i10;
    }

    public void O(ArrayList<q7> arrayList) {
        ug.a<FilterBatchModel> aVar = this.f43059l;
        if (aVar == null) {
            this.f43059l = new ug.a<>();
            yg.a<FilterBatchModel> aVar2 = new yg.a<>();
            this.f43064q = aVar2;
            this.f43059l.r(aVar2);
            this.f43063p = arrayList;
            this.f43067t = arrayList.get(this.f43066s).f43346e;
        } else {
            aVar.E0();
        }
        this.f43050c.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 0, false));
        this.f43059l.C0(p());
        this.f43059l.T();
        this.f43064q.F(false);
        this.f43064q.H(true);
        this.f43064q.E(false);
        this.f43050c.setAdapter(this.f43059l);
        this.f43059l.z0(false);
        this.f43059l.s0(new z2(this));
        this.f43059l.q0(new a3(this, arrayList));
        this.f43059l.n0(new a(arrayList));
        this.f43055h.setOnClickListener(new b3(this));
        this.f43054g.setOnClickListener(new c3(this, arrayList));
        this.f43056i.setOnSeekBarChangeListener(new c(arrayList));
        this.f43057j.setOnSeekBarChangeListener(new d(arrayList));
    }

    public void R() {
        if (this.f43059l.H0() == 0) {
            this.f43059l.C0(p());
        } else {
            H();
        }
        this.f43059l.T();
    }

    public void S() {
        if (this.f43048a.getVisibility() == 8 && this.f43053f.getVisibility() == 8) {
            V();
            return;
        }
        r();
        t(false);
    }

    public void V() {
        LinearLayout linearLayout = this.f43048a;
        linearLayout.setTranslationY(linearLayout.getHeight());
        this.f43048a.setVisibility(0);
        this.f43048a.animate().translationY(0.0f).setDuration(300L).setListener(null);
    }

    public void X(ColorOptionEnum colorOptionEnum) {
        this.f43051d.setVisibility(0);
        ug.a<s4.s> aVar = this.f43060m;
        if (aVar != null) {
            aVar.E0();
            ArrayList<s4.s> q10 = q(colorOptionEnum);
            if (q10 != null && !q10.isEmpty()) {
                this.f43060m.C0(q10);
            }
            this.f43060m.T();
            D(colorOptionEnum);
        }
    }

    public void k(q7 q7Var) {
        try {
            String l10 = q7Var.l();
            Iterator<FilterBatchModel> it2 = p().iterator();
            while (it2.hasNext()) {
                File file = new File(com.cv.lufick.common.helper.x3.w(com.cv.lufick.common.helper.c.d()), it2.next().colorOptionEnum.getName() + "_thumb_filter_" + new File(l10).getName());
                if (file.exists()) {
                    file.delete();
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public float l(float f10, float f11, float f12) {
        return ((f10 / 100.0f) * (f12 - f11)) + f11;
    }

    public void m() {
        try {
            sg.d A = this.f43059l.A(yg.a.class);
            if (A instanceof yg.a) {
                ((yg.a) A).r(((yg.a) A).w());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public int o(ColorOptionEnum colorOptionEnum) {
        try {
            ArrayList<FilterBatchModel> p10 = p();
            for (int i10 = 0; i10 < p10.size(); i10++) {
                if (colorOptionEnum == p10.get(i10).colorOptionEnum) {
                    return i10;
                }
            }
            return 0;
        } catch (Exception e10) {
            o6.a.h(e10);
            return 0;
        }
    }

    public ArrayList<FilterBatchModel> p() {
        q7 q7Var = this.f43063p.get(this.f43066s);
        ArrayList<FilterBatchModel> arrayList = new ArrayList<>();
        arrayList.add(new FilterBatchModel(ColorOptionEnum.ORIGINAL, q7Var.k()));
        arrayList.add(new FilterBatchModel(ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER, q7Var.k()));
        arrayList.add(new FilterBatchModel(ColorOptionEnum.NATIVE_COLOR_FILTER, q7Var.k()));
        arrayList.add(new FilterBatchModel(ColorOptionEnum.NEW_BLACK_AND_WHITE, q7Var.k()));
        arrayList.add(new FilterBatchModel(ColorOptionEnum.BW_OPEN_CV_FILTER, q7Var.k()));
        return arrayList;
    }

    public ArrayList<s4.s> q(ColorOptionEnum colorOptionEnum) {
        ArrayList<s4.s> arrayList = new ArrayList<>();
        if (colorOptionEnum != ColorOptionEnum.ORIGINAL && colorOptionEnum != ColorOptionEnum.NEW_BLACK_AND_WHITE) {
            arrayList.add(new s4.s("Low", colorOptionEnum, 12.0f, 25.0f));
            arrayList.add(new s4.s("Medium", colorOptionEnum, 25.0f, 50.0f));
            arrayList.add(new s4.s("High", colorOptionEnum, 50.0f, 75.0f));
        }
        return arrayList;
    }

    public void r() {
        this.f43048a.animate().translationYBy(this.f43048a.getHeight()).setDuration(300L);
        this.f43048a.animate().setListener(new g());
    }

    public void s(int i10, int i11) {
        this.f43048a.setVisibility(i10);
        this.f43053f.setVisibility(i11);
    }

    public void v(q7 q7Var, ColorOptionEnum colorOptionEnum) {
        int i10 = i.f43098a[colorOptionEnum.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                if (i10 != 4) {
                    if (i10 == 5) {
                        this.f43072y = 9.0f;
                        this.f43073z = 13.0f;
                        this.f43070w = E(q7Var.c(), this.f43072y, this.f43073z);
                        return;
                    }
                    return;
                }
                this.f43072y = 0.0f;
                this.f43073z = 1.5f;
                this.f43070w = E(q7Var.c(), this.f43072y, this.f43073z);
                this.A = 1.0f;
                this.B = 15.0f;
                this.f43071x = E(q7Var.g(), this.A, this.B);
                return;
            }
            this.f43072y = 0.0f;
            this.f43073z = 100.0f;
            this.f43070w = E(q7Var.c(), this.f43072y, this.f43073z);
            this.A = 0.0f;
            this.B = 2.0f;
            this.f43071x = E(q7Var.g(), this.A, this.B);
            return;
        }
        s(0, 8);
    }

    public g3(View view, Object obj) {
        this.f43062o = obj;
        this.f43050c = (RecyclerView) view.findViewById(R.id.filter_recycler_view);
        this.f43051d = (RecyclerView) view.findViewById(R.id.sub_filter_recycler_view);
        this.f43048a = (LinearLayout) view.findViewById(R.id.apply_filter_layout);
        this.f43057j = (SeekBar) view.findViewById(R.id.contrast_seekBar);
        this.f43058k = (TextView) view.findViewById(R.id.contras_txt);
        this.f43056i = (SeekBar) view.findViewById(R.id.brightness_seekBar);
        this.f43055h = (IconicsImageView) view.findViewById(R.id.close_icon);
        this.f43054g = (IconicsImageView) view.findViewById(R.id.reset_icon);
        this.f43053f = (LinearLayout) view.findViewById(R.id.seekbar_layout);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.apply_for_layout);
        this.f43052e = linearLayout;
        linearLayout.setVisibility(8);
        this.f43049b = (LinearLayout) view.findViewById(R.id.filter_layout);
        this.f43068u = (TextView) view.findViewById(R.id.b_value);
        this.f43069v = (TextView) view.findViewById(R.id.c_value);
        U();
    }
}
