package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.g1;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class AlertController {
    NestedScrollView A;
    private Drawable C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    ListAdapter H;
    private int J;
    private int K;
    int L;
    int M;
    int N;
    int O;
    private boolean P;
    Handler R;

    /* renamed from: a  reason: collision with root package name */
    private final Context f717a;

    /* renamed from: b  reason: collision with root package name */
    final p f718b;

    /* renamed from: c  reason: collision with root package name */
    private final Window f719c;

    /* renamed from: d  reason: collision with root package name */
    private final int f720d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f721e;

    /* renamed from: f  reason: collision with root package name */
    private CharSequence f722f;

    /* renamed from: g  reason: collision with root package name */
    ListView f723g;

    /* renamed from: h  reason: collision with root package name */
    private View f724h;

    /* renamed from: i  reason: collision with root package name */
    private int f725i;

    /* renamed from: j  reason: collision with root package name */
    private int f726j;

    /* renamed from: k  reason: collision with root package name */
    private int f727k;

    /* renamed from: l  reason: collision with root package name */
    private int f728l;

    /* renamed from: m  reason: collision with root package name */
    private int f729m;

    /* renamed from: o  reason: collision with root package name */
    Button f731o;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f732p;

    /* renamed from: q  reason: collision with root package name */
    Message f733q;

    /* renamed from: r  reason: collision with root package name */
    private Drawable f734r;

    /* renamed from: s  reason: collision with root package name */
    Button f735s;

    /* renamed from: t  reason: collision with root package name */
    private CharSequence f736t;

    /* renamed from: u  reason: collision with root package name */
    Message f737u;

    /* renamed from: v  reason: collision with root package name */
    private Drawable f738v;

    /* renamed from: w  reason: collision with root package name */
    Button f739w;

    /* renamed from: x  reason: collision with root package name */
    private CharSequence f740x;

    /* renamed from: y  reason: collision with root package name */
    Message f741y;

    /* renamed from: z  reason: collision with root package name */
    private Drawable f742z;

    /* renamed from: n  reason: collision with root package name */
    private boolean f730n = false;
    private int B = 0;
    int I = -1;
    private int Q = 0;
    private final View.OnClickListener S = new a();

    /* loaded from: classes.dex */
    public static class RecycleListView extends ListView {

        /* renamed from: a  reason: collision with root package name */
        private final int f743a;

        /* renamed from: b  reason: collision with root package name */
        private final int f744b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecycleListView);
            this.f744b = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.RecycleListView_paddingBottomNoButtons, -1);
            this.f743a = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.RecycleListView_paddingTopNoTitle, -1);
        }

        public void a(boolean z10, boolean z11) {
            int i10;
            int i11;
            if (!z11 || !z10) {
                int paddingLeft = getPaddingLeft();
                if (z10) {
                    i10 = getPaddingTop();
                } else {
                    i10 = this.f743a;
                }
                int paddingRight = getPaddingRight();
                if (z11) {
                    i11 = getPaddingBottom();
                } else {
                    i11 = this.f744b;
                }
                setPadding(paddingLeft, i10, paddingRight, i11);
            }
        }
    }

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            Message message4;
            AlertController alertController = AlertController.this;
            if (view == alertController.f731o && (message4 = alertController.f733q) != null) {
                message = Message.obtain(message4);
            } else if (view == alertController.f735s && (message3 = alertController.f737u) != null) {
                message = Message.obtain(message3);
            } else if (view == alertController.f739w && (message2 = alertController.f741y) != null) {
                message = Message.obtain(message2);
            } else {
                message = null;
            }
            if (message != null) {
                message.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.R.obtainMessage(1, alertController2.f718b).sendToTarget();
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean[] F;
        public boolean G;
        public boolean H;
        public DialogInterface.OnMultiChoiceClickListener J;
        public Cursor K;
        public String L;
        public String M;
        public AdapterView.OnItemSelectedListener N;

        /* renamed from: a  reason: collision with root package name */
        public final Context f746a;

        /* renamed from: b  reason: collision with root package name */
        public final LayoutInflater f747b;

        /* renamed from: d  reason: collision with root package name */
        public Drawable f749d;

        /* renamed from: f  reason: collision with root package name */
        public CharSequence f751f;

        /* renamed from: g  reason: collision with root package name */
        public View f752g;

        /* renamed from: h  reason: collision with root package name */
        public CharSequence f753h;

        /* renamed from: i  reason: collision with root package name */
        public CharSequence f754i;

        /* renamed from: j  reason: collision with root package name */
        public Drawable f755j;

        /* renamed from: k  reason: collision with root package name */
        public DialogInterface.OnClickListener f756k;

        /* renamed from: l  reason: collision with root package name */
        public CharSequence f757l;

        /* renamed from: m  reason: collision with root package name */
        public Drawable f758m;

        /* renamed from: n  reason: collision with root package name */
        public DialogInterface.OnClickListener f759n;

        /* renamed from: o  reason: collision with root package name */
        public CharSequence f760o;

        /* renamed from: p  reason: collision with root package name */
        public Drawable f761p;

        /* renamed from: q  reason: collision with root package name */
        public DialogInterface.OnClickListener f762q;

        /* renamed from: s  reason: collision with root package name */
        public DialogInterface.OnCancelListener f764s;

        /* renamed from: t  reason: collision with root package name */
        public DialogInterface.OnDismissListener f765t;

        /* renamed from: u  reason: collision with root package name */
        public DialogInterface.OnKeyListener f766u;

        /* renamed from: v  reason: collision with root package name */
        public CharSequence[] f767v;

        /* renamed from: w  reason: collision with root package name */
        public ListAdapter f768w;

        /* renamed from: x  reason: collision with root package name */
        public DialogInterface.OnClickListener f769x;

        /* renamed from: y  reason: collision with root package name */
        public int f770y;

        /* renamed from: z  reason: collision with root package name */
        public View f771z;

        /* renamed from: c  reason: collision with root package name */
        public int f748c = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f750e = 0;
        public boolean E = false;
        public int I = -1;
        public boolean O = true;

        /* renamed from: r  reason: collision with root package name */
        public boolean f763r = true;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a extends ArrayAdapter<CharSequence> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ RecycleListView f772a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f772a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = b.this.F;
                if (zArr != null && zArr[i10]) {
                    this.f772a.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.appcompat.app.AlertController$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0015b extends CursorAdapter {

            /* renamed from: a  reason: collision with root package name */
            private final int f774a;

            /* renamed from: b  reason: collision with root package name */
            private final int f775b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ RecycleListView f776c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ AlertController f777d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0015b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f776c = recycleListView;
                this.f777d = alertController;
                Cursor cursor2 = getCursor();
                this.f774a = cursor2.getColumnIndexOrThrow(b.this.L);
                this.f775b = cursor2.getColumnIndexOrThrow(b.this.M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(16908308)).setText(cursor.getString(this.f774a));
                RecycleListView recycleListView = this.f776c;
                int position = cursor.getPosition();
                boolean z10 = true;
                if (cursor.getInt(this.f775b) != 1) {
                    z10 = false;
                }
                recycleListView.setItemChecked(position, z10);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.f747b.inflate(this.f777d.M, viewGroup, false);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class c implements AdapterView.OnItemClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AlertController f779a;

            c(AlertController alertController) {
                this.f779a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                b.this.f769x.onClick(this.f779a.f718b, i10);
                if (!b.this.H) {
                    this.f779a.f718b.dismiss();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class d implements AdapterView.OnItemClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ RecycleListView f781a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AlertController f782b;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f781a = recycleListView;
                this.f782b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                boolean[] zArr = b.this.F;
                if (zArr != null) {
                    zArr[i10] = this.f781a.isItemChecked(i10);
                }
                b.this.J.onClick(this.f782b.f718b, i10, this.f781a.isItemChecked(i10));
            }
        }

        public b(Context context) {
            this.f746a = context;
            this.f747b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            int i10;
            ListAdapter listAdapter;
            RecycleListView recycleListView = (RecycleListView) this.f747b.inflate(alertController.L, (ViewGroup) null);
            if (this.G) {
                if (this.K == null) {
                    listAdapter = new a(this.f746a, alertController.M, 16908308, this.f767v, recycleListView);
                } else {
                    listAdapter = new C0015b(this.f746a, this.K, false, recycleListView, alertController);
                }
            } else {
                if (this.H) {
                    i10 = alertController.N;
                } else {
                    i10 = alertController.O;
                }
                int i11 = i10;
                if (this.K != null) {
                    listAdapter = new SimpleCursorAdapter(this.f746a, i11, this.K, new String[]{this.L}, new int[]{16908308});
                } else {
                    listAdapter = this.f768w;
                    if (listAdapter == null) {
                        listAdapter = new d(this.f746a, i11, 16908308, this.f767v);
                    }
                }
            }
            alertController.H = listAdapter;
            alertController.I = this.I;
            if (this.f769x != null) {
                recycleListView.setOnItemClickListener(new c(alertController));
            } else if (this.J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.H) {
                recycleListView.setChoiceMode(1);
            } else if (this.G) {
                recycleListView.setChoiceMode(2);
            }
            alertController.f723g = recycleListView;
        }

        public void a(AlertController alertController) {
            View view = this.f752g;
            if (view != null) {
                alertController.l(view);
            } else {
                CharSequence charSequence = this.f751f;
                if (charSequence != null) {
                    alertController.q(charSequence);
                }
                Drawable drawable = this.f749d;
                if (drawable != null) {
                    alertController.n(drawable);
                }
                int i10 = this.f748c;
                if (i10 != 0) {
                    alertController.m(i10);
                }
                int i11 = this.f750e;
                if (i11 != 0) {
                    alertController.m(alertController.d(i11));
                }
            }
            CharSequence charSequence2 = this.f753h;
            if (charSequence2 != null) {
                alertController.o(charSequence2);
            }
            CharSequence charSequence3 = this.f754i;
            if (charSequence3 != null || this.f755j != null) {
                alertController.k(-1, charSequence3, this.f756k, null, this.f755j);
            }
            CharSequence charSequence4 = this.f757l;
            if (charSequence4 != null || this.f758m != null) {
                alertController.k(-2, charSequence4, this.f759n, null, this.f758m);
            }
            CharSequence charSequence5 = this.f760o;
            if (charSequence5 != null || this.f761p != null) {
                alertController.k(-3, charSequence5, this.f762q, null, this.f761p);
            }
            if (this.f767v != null || this.K != null || this.f768w != null) {
                b(alertController);
            }
            View view2 = this.f771z;
            if (view2 != null) {
                if (this.E) {
                    alertController.t(view2, this.A, this.B, this.C, this.D);
                    return;
                } else {
                    alertController.s(view2);
                    return;
                }
            }
            int i12 = this.f770y;
            if (i12 != 0) {
                alertController.r(i12);
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class c extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<DialogInterface> f784a;

        public c(DialogInterface dialogInterface) {
            this.f784a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 != -3 && i10 != -2 && i10 != -1) {
                if (i10 == 1) {
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
                return;
            }
            ((DialogInterface.OnClickListener) message.obj).onClick(this.f784a.get(), message.what);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, p pVar, Window window) {
        this.f717a = context;
        this.f718b = pVar;
        this.f719c = window;
        this.R = new c(pVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.AlertDialog, R$attr.alertDialogStyle, 0);
        this.J = obtainStyledAttributes.getResourceId(R$styleable.AlertDialog_android_layout, 0);
        this.K = obtainStyledAttributes.getResourceId(R$styleable.AlertDialog_buttonPanelSideLayout, 0);
        this.L = obtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listLayout, 0);
        this.M = obtainStyledAttributes.getResourceId(R$styleable.AlertDialog_multiChoiceItemLayout, 0);
        this.N = obtainStyledAttributes.getResourceId(R$styleable.AlertDialog_singleChoiceItemLayout, 0);
        this.O = obtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listItemLayout, 0);
        this.P = obtainStyledAttributes.getBoolean(R$styleable.AlertDialog_showTitle, true);
        this.f720d = obtainStyledAttributes.getDimensionPixelSize(R$styleable.AlertDialog_buttonIconDimen, 0);
        obtainStyledAttributes.recycle();
        pVar.supportRequestWindowFeature(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    private ViewGroup i(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int j() {
        int i10 = this.K;
        if (i10 == 0) {
            return this.J;
        }
        if (this.Q == 1) {
            return i10;
        }
        return this.J;
    }

    private void p(ViewGroup viewGroup, View view, int i10, int i11) {
        View findViewById = this.f719c.findViewById(R$id.scrollIndicatorUp);
        View findViewById2 = this.f719c.findViewById(R$id.scrollIndicatorDown);
        g1.H0(view, i10, i11);
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
        }
        if (findViewById2 != null) {
            viewGroup.removeView(findViewById2);
        }
    }

    private void u(ViewGroup viewGroup) {
        boolean z10;
        Button button = (Button) viewGroup.findViewById(16908313);
        this.f731o = button;
        button.setOnClickListener(this.S);
        boolean z11 = true;
        if (TextUtils.isEmpty(this.f732p) && this.f734r == null) {
            this.f731o.setVisibility(8);
            z10 = false;
        } else {
            this.f731o.setText(this.f732p);
            Drawable drawable = this.f734r;
            if (drawable != null) {
                int i10 = this.f720d;
                drawable.setBounds(0, 0, i10, i10);
                this.f731o.setCompoundDrawables(this.f734r, null, null, null);
            }
            this.f731o.setVisibility(0);
            z10 = true;
        }
        Button button2 = (Button) viewGroup.findViewById(16908314);
        this.f735s = button2;
        button2.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f736t) && this.f738v == null) {
            this.f735s.setVisibility(8);
        } else {
            this.f735s.setText(this.f736t);
            Drawable drawable2 = this.f738v;
            if (drawable2 != null) {
                int i11 = this.f720d;
                drawable2.setBounds(0, 0, i11, i11);
                this.f735s.setCompoundDrawables(this.f738v, null, null, null);
            }
            this.f735s.setVisibility(0);
            z10 |= true;
        }
        Button button3 = (Button) viewGroup.findViewById(16908315);
        this.f739w = button3;
        button3.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f740x) && this.f742z == null) {
            this.f739w.setVisibility(8);
        } else {
            this.f739w.setText(this.f740x);
            Drawable drawable3 = this.f742z;
            if (drawable3 != null) {
                int i12 = this.f720d;
                drawable3.setBounds(0, 0, i12, i12);
                this.f739w.setCompoundDrawables(this.f742z, null, null, null);
            }
            this.f739w.setVisibility(0);
            z10 |= true;
        }
        if (z(this.f717a)) {
            if (z10) {
                b(this.f731o);
            } else if (z10) {
                b(this.f735s);
            } else if (z10) {
                b(this.f739w);
            }
        }
        if (!z10) {
            z11 = false;
        }
        if (!z11) {
            viewGroup.setVisibility(8);
        }
    }

    private void v(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f719c.findViewById(R$id.scrollView);
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(16908299);
        this.F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f722f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.A.removeView(this.F);
        if (this.f723g != null) {
            ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
            int indexOfChild = viewGroup2.indexOfChild(this.A);
            viewGroup2.removeViewAt(indexOfChild);
            viewGroup2.addView(this.f723g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void w(ViewGroup viewGroup) {
        View view = this.f724h;
        boolean z10 = false;
        if (view == null) {
            if (this.f725i != 0) {
                view = LayoutInflater.from(this.f717a).inflate(this.f725i, viewGroup, false);
            } else {
                view = null;
            }
        }
        if (view != null) {
            z10 = true;
        }
        if (!z10 || !a(view)) {
            this.f719c.setFlags(131072, 131072);
        }
        if (z10) {
            FrameLayout frameLayout = (FrameLayout) this.f719c.findViewById(R$id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (this.f730n) {
                frameLayout.setPadding(this.f726j, this.f727k, this.f728l, this.f729m);
            }
            if (this.f723g != null) {
                ((LinearLayout.LayoutParams) ((LinearLayoutCompat.a) viewGroup.getLayoutParams())).weight = 0.0f;
                return;
            }
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void x(ViewGroup viewGroup) {
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f719c.findViewById(R$id.title_template).setVisibility(8);
            return;
        }
        this.D = (ImageView) this.f719c.findViewById(16908294);
        if ((!TextUtils.isEmpty(this.f721e)) && this.P) {
            TextView textView = (TextView) this.f719c.findViewById(R$id.alertTitle);
            this.E = textView;
            textView.setText(this.f721e);
            int i10 = this.B;
            if (i10 != 0) {
                this.D.setImageResource(i10);
                return;
            }
            Drawable drawable = this.C;
            if (drawable != null) {
                this.D.setImageDrawable(drawable);
                return;
            }
            this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
            this.D.setVisibility(8);
            return;
        }
        this.f719c.findViewById(R$id.title_template).setVisibility(8);
        this.D.setVisibility(8);
        viewGroup.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void y() {
        boolean z10;
        boolean z11;
        boolean z12;
        View findViewById;
        ListAdapter listAdapter;
        View findViewById2;
        View findViewById3;
        View findViewById4 = this.f719c.findViewById(R$id.parentPanel);
        int i10 = R$id.topPanel;
        View findViewById5 = findViewById4.findViewById(i10);
        int i11 = R$id.contentPanel;
        View findViewById6 = findViewById4.findViewById(i11);
        int i12 = R$id.buttonPanel;
        View findViewById7 = findViewById4.findViewById(i12);
        ViewGroup viewGroup = (ViewGroup) findViewById4.findViewById(R$id.customPanel);
        w(viewGroup);
        View findViewById8 = viewGroup.findViewById(i10);
        View findViewById9 = viewGroup.findViewById(i11);
        View findViewById10 = viewGroup.findViewById(i12);
        ViewGroup i13 = i(findViewById8, findViewById5);
        ViewGroup i14 = i(findViewById9, findViewById6);
        ViewGroup i15 = i(findViewById10, findViewById7);
        v(i14);
        u(i15);
        x(i13);
        int i16 = 0;
        if (viewGroup.getVisibility() != 8) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i13 != null && i13.getVisibility() != 8) {
            z11 = 1;
        } else {
            z11 = false;
        }
        if (i15 != null && i15.getVisibility() != 8) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z12 && i14 != null && (findViewById3 = i14.findViewById(R$id.textSpacerNoButtons)) != null) {
            findViewById3.setVisibility(0);
        }
        if (z11) {
            NestedScrollView nestedScrollView = this.A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            if (this.f722f == null && this.f723g == null) {
                findViewById2 = null;
            } else {
                findViewById2 = i13.findViewById(R$id.titleDividerNoCustom);
            }
            if (findViewById2 != null) {
                findViewById2.setVisibility(0);
            }
        } else if (i14 != null && (findViewById = i14.findViewById(R$id.textSpacerNoTitle)) != null) {
            findViewById.setVisibility(0);
        }
        ListView listView = this.f723g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z11, z12);
        }
        if (!z10) {
            View view = this.f723g;
            if (view == null) {
                view = this.A;
            }
            if (view != null) {
                if (z12) {
                    i16 = 2;
                }
                p(i14, view, z11 | i16, 3);
            }
        }
        ListView listView2 = this.f723g;
        if (listView2 != null && (listAdapter = this.H) != null) {
            listView2.setAdapter(listAdapter);
            int i17 = this.I;
            if (i17 > -1) {
                listView2.setItemChecked(i17, true);
                listView2.setSelection(i17);
            }
        }
    }

    private static boolean z(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            return true;
        }
        return false;
    }

    public Button c(int i10) {
        if (i10 != -3) {
            if (i10 != -2) {
                if (i10 != -1) {
                    return null;
                }
                return this.f731o;
            }
            return this.f735s;
        }
        return this.f739w;
    }

    public int d(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f717a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView e() {
        return this.f723g;
    }

    public void f() {
        this.f718b.setContentView(j());
        y();
    }

    public boolean g(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        if (nestedScrollView != null && nestedScrollView.s(keyEvent)) {
            return true;
        }
        return false;
    }

    public boolean h(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        if (nestedScrollView != null && nestedScrollView.s(keyEvent)) {
            return true;
        }
        return false;
    }

    public void k(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i10, onClickListener);
        }
        if (i10 != -3) {
            if (i10 != -2) {
                if (i10 == -1) {
                    this.f732p = charSequence;
                    this.f733q = message;
                    this.f734r = drawable;
                    return;
                }
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f736t = charSequence;
            this.f737u = message;
            this.f738v = drawable;
            return;
        }
        this.f740x = charSequence;
        this.f741y = message;
        this.f742z = drawable;
    }

    public void l(View view) {
        this.G = view;
    }

    public void m(int i10) {
        this.C = null;
        this.B = i10;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (i10 != 0) {
                imageView.setVisibility(0);
                this.D.setImageResource(this.B);
                return;
            }
            imageView.setVisibility(8);
        }
    }

    public void n(Drawable drawable) {
        this.C = drawable;
        this.B = 0;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setVisibility(0);
                this.D.setImageDrawable(drawable);
                return;
            }
            imageView.setVisibility(8);
        }
    }

    public void o(CharSequence charSequence) {
        this.f722f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(CharSequence charSequence) {
        this.f721e = charSequence;
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void r(int i10) {
        this.f724h = null;
        this.f725i = i10;
        this.f730n = false;
    }

    public void s(View view) {
        this.f724h = view;
        this.f725i = 0;
        this.f730n = false;
    }

    public void t(View view, int i10, int i11, int i12, int i13) {
        this.f724h = view;
        this.f725i = 0;
        this.f730n = true;
        this.f726j = i10;
        this.f727k = i11;
        this.f728l = i12;
        this.f729m = i13;
    }
}
