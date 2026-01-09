package o2;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j;
import androidx.fragment.app.w;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.Theme;
import com.afollestad.materialdialogs.commons.R$attr;
import com.afollestad.materialdialogs.commons.R$drawable;
import com.afollestad.materialdialogs.commons.R$string;
import java.io.Serializable;
import java.util.Locale;
/* compiled from: ColorChooserDialog.java */
/* loaded from: classes.dex */
public class b extends androidx.fragment.app.e implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    private int[] f49330a;

    /* renamed from: b  reason: collision with root package name */
    private int[][] f49331b;

    /* renamed from: c  reason: collision with root package name */
    private int f49332c;

    /* renamed from: d  reason: collision with root package name */
    private h f49333d;

    /* renamed from: e  reason: collision with root package name */
    private GridView f49334e;

    /* renamed from: f  reason: collision with root package name */
    private View f49335f;

    /* renamed from: g  reason: collision with root package name */
    private EditText f49336g;

    /* renamed from: h  reason: collision with root package name */
    private View f49337h;

    /* renamed from: i  reason: collision with root package name */
    private TextWatcher f49338i;

    /* renamed from: j  reason: collision with root package name */
    private SeekBar f49339j;

    /* renamed from: k  reason: collision with root package name */
    private TextView f49340k;

    /* renamed from: l  reason: collision with root package name */
    private SeekBar f49341l;

    /* renamed from: m  reason: collision with root package name */
    private TextView f49342m;

    /* renamed from: n  reason: collision with root package name */
    private SeekBar f49343n;

    /* renamed from: o  reason: collision with root package name */
    private TextView f49344o;

    /* renamed from: p  reason: collision with root package name */
    private SeekBar f49345p;

    /* renamed from: q  reason: collision with root package name */
    private TextView f49346q;

    /* renamed from: r  reason: collision with root package name */
    private SeekBar.OnSeekBarChangeListener f49347r;

    /* renamed from: s  reason: collision with root package name */
    private int f49348s;

    /* compiled from: ColorChooserDialog.java */
    /* loaded from: classes.dex */
    class a implements DialogInterface.OnShowListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            b.this.Z();
        }
    }

    /* compiled from: ColorChooserDialog.java */
    /* renamed from: o2.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0647b implements MaterialDialog.k {
        C0647b() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            b.this.f0(materialDialog);
        }
    }

    /* compiled from: ColorChooserDialog.java */
    /* loaded from: classes.dex */
    class c implements MaterialDialog.k {
        c() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            if (b.this.b0()) {
                materialDialog.w(DialogAction.NEGATIVE, b.this.V().f49363i);
                b.this.a0(false);
                b.this.e0(-1);
                b.this.Y();
                return;
            }
            materialDialog.cancel();
        }
    }

    /* compiled from: ColorChooserDialog.java */
    /* loaded from: classes.dex */
    class d implements MaterialDialog.k {
        d() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            h hVar = b.this.f49333d;
            b bVar = b.this;
            hVar.e(bVar, bVar.W());
            b.this.dismiss();
        }
    }

    /* compiled from: ColorChooserDialog.java */
    /* loaded from: classes.dex */
    public static class g implements Serializable {

        /* renamed from: a  reason: collision with root package name */
        final transient Context f49355a;

        /* renamed from: b  reason: collision with root package name */
        String f49356b;

        /* renamed from: c  reason: collision with root package name */
        String f49357c;

        /* renamed from: d  reason: collision with root package name */
        final int f49358d;

        /* renamed from: e  reason: collision with root package name */
        int f49359e;

        /* renamed from: f  reason: collision with root package name */
        int f49360f;

        /* renamed from: l  reason: collision with root package name */
        int[] f49366l;

        /* renamed from: m  reason: collision with root package name */
        int[][] f49367m;

        /* renamed from: n  reason: collision with root package name */
        Theme f49368n;

        /* renamed from: g  reason: collision with root package name */
        int f49361g = R$string.md_done_label;

        /* renamed from: h  reason: collision with root package name */
        int f49362h = R$string.md_back_label;

        /* renamed from: i  reason: collision with root package name */
        int f49363i = R$string.md_cancel_label;

        /* renamed from: j  reason: collision with root package name */
        int f49364j = R$string.md_custom_label;

        /* renamed from: k  reason: collision with root package name */
        int f49365k = R$string.md_presets_label;

        /* renamed from: o  reason: collision with root package name */
        boolean f49369o = false;

        /* renamed from: p  reason: collision with root package name */
        boolean f49370p = true;

        /* renamed from: q  reason: collision with root package name */
        boolean f49371q = true;

        /* renamed from: r  reason: collision with root package name */
        boolean f49372r = true;

        /* renamed from: s  reason: collision with root package name */
        boolean f49373s = false;

        public g(Context context, int i10) {
            this.f49355a = context;
            this.f49358d = i10;
        }

        public g a(boolean z10) {
            this.f49369o = z10;
            return this;
        }

        public g b(int i10) {
            this.f49362h = i10;
            return this;
        }

        public b c() {
            b bVar = new b();
            Bundle bundle = new Bundle();
            bundle.putSerializable("builder", this);
            bVar.setArguments(bundle);
            return bVar;
        }

        public g d(int i10) {
            this.f49363i = i10;
            return this;
        }

        public g e(int[] iArr, int[][] iArr2) {
            this.f49366l = iArr;
            this.f49367m = iArr2;
            return this;
        }

        public g f(int i10) {
            this.f49361g = i10;
            return this;
        }

        public g g(boolean z10) {
            this.f49370p = z10;
            return this;
        }

        public b h(j jVar) {
            return i(jVar.getSupportFragmentManager());
        }

        public b i(w wVar) {
            b c10 = c();
            c10.c0(wVar);
            return c10;
        }
    }

    /* compiled from: ColorChooserDialog.java */
    /* loaded from: classes.dex */
    public interface h {
        void e(b bVar, int i10);

        void z(b bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ColorChooserDialog.java */
    /* loaded from: classes.dex */
    public class i extends BaseAdapter {
        i() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (b.this.b0()) {
                return b.this.f49331b[b.this.g0()].length;
            }
            return b.this.f49330a.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            if (b.this.b0()) {
                return Integer.valueOf(b.this.f49331b[b.this.g0()][i10]);
            }
            return Integer.valueOf(b.this.f49330a[i10]);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            int i11;
            boolean z10;
            boolean z11;
            if (view == null) {
                view = new o2.a(b.this.getContext());
                view.setLayoutParams(new AbsListView.LayoutParams(b.this.f49332c, b.this.f49332c));
            }
            o2.a aVar = (o2.a) view;
            if (b.this.b0()) {
                i11 = b.this.f49331b[b.this.g0()][i10];
            } else {
                i11 = b.this.f49330a[i10];
            }
            aVar.setBackgroundColor(i11);
            if (b.this.b0()) {
                if (b.this.d0() == i10) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                aVar.setSelected(z11);
            } else {
                if (b.this.g0() == i10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                aVar.setSelected(z10);
            }
            aVar.setTag(String.format("%d:%d", Integer.valueOf(i10), Integer.valueOf(i11)));
            aVar.setOnClickListener(b.this);
            aVar.setOnLongClickListener(b.this);
            return view;
        }
    }

    private void S(w wVar, String str) {
        Fragment k02 = wVar.k0(str);
        if (k02 != null) {
            ((androidx.fragment.app.e) k02).dismiss();
            wVar.q().r(k02).i();
        }
    }

    private void T(int i10, int i11) {
        int[][] iArr = this.f49331b;
        if (iArr != null && iArr.length - 1 >= i10) {
            int[] iArr2 = iArr[i10];
            for (int i12 = 0; i12 < iArr2.length; i12++) {
                if (iArr2[i12] == i11) {
                    e0(i12);
                    return;
                }
            }
        }
    }

    private void U() {
        g V = V();
        int[] iArr = V.f49366l;
        if (iArr != null) {
            this.f49330a = iArr;
            this.f49331b = V.f49367m;
        } else if (V.f49369o) {
            this.f49330a = o2.c.f49377c;
            this.f49331b = o2.c.f49378d;
        } else {
            this.f49330a = o2.c.f49375a;
            this.f49331b = o2.c.f49376b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public g V() {
        if (getArguments() != null && getArguments().containsKey("builder")) {
            return (g) getArguments().getSerializable("builder");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int W() {
        int i10;
        View view = this.f49335f;
        if (view != null && view.getVisibility() == 0) {
            return this.f49348s;
        }
        if (d0() > -1) {
            i10 = this.f49331b[g0()][d0()];
        } else if (g0() > -1) {
            i10 = this.f49330a[g0()];
        } else {
            i10 = 0;
        }
        if (i10 == 0) {
            return r2.a.m(getActivity(), R$attr.colorAccent, r2.a.l(getActivity(), 16843829));
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        if (this.f49334e.getAdapter() == null) {
            this.f49334e.setAdapter((ListAdapter) new i());
            this.f49334e.setSelector(androidx.core.content.res.h.f(getResources(), R$drawable.md_transparent, null));
        } else {
            ((BaseAdapter) this.f49334e.getAdapter()).notifyDataSetChanged();
        }
        if (getDialog() != null) {
            getDialog().setTitle(X());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        MaterialDialog materialDialog = (MaterialDialog) getDialog();
        if (materialDialog != null && V().f49370p) {
            int W = W();
            if (Color.alpha(W) < 64 || (Color.red(W) > 247 && Color.green(W) > 247 && Color.blue(W) > 247)) {
                W = Color.parseColor("#DEDEDE");
            }
            if (V().f49370p) {
                materialDialog.e(DialogAction.POSITIVE).setTextColor(W);
                materialDialog.e(DialogAction.NEGATIVE).setTextColor(W);
                materialDialog.e(DialogAction.NEUTRAL).setTextColor(W);
            }
            if (this.f49341l != null) {
                if (this.f49339j.getVisibility() == 0) {
                    p2.b.h(this.f49339j, W);
                }
                p2.b.h(this.f49341l, W);
                p2.b.h(this.f49343n, W);
                p2.b.h(this.f49345p, W);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(boolean z10) {
        getArguments().putBoolean("in_sub", z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b0() {
        return getArguments().getBoolean("in_sub", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int d0() {
        if (this.f49331b == null) {
            return -1;
        }
        return getArguments().getInt("sub_index", -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(int i10) {
        if (this.f49331b == null) {
            return;
        }
        getArguments().putInt("sub_index", i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(MaterialDialog materialDialog) {
        if (materialDialog == null) {
            materialDialog = (MaterialDialog) getDialog();
        }
        if (this.f49334e.getVisibility() == 0) {
            materialDialog.setTitle(V().f49364j);
            materialDialog.w(DialogAction.NEUTRAL, V().f49365k);
            materialDialog.w(DialogAction.NEGATIVE, V().f49363i);
            this.f49334e.setVisibility(4);
            this.f49335f.setVisibility(0);
            e eVar = new e();
            this.f49338i = eVar;
            this.f49336g.addTextChangedListener(eVar);
            f fVar = new f();
            this.f49347r = fVar;
            this.f49341l.setOnSeekBarChangeListener(fVar);
            this.f49343n.setOnSeekBarChangeListener(this.f49347r);
            this.f49345p.setOnSeekBarChangeListener(this.f49347r);
            if (this.f49339j.getVisibility() == 0) {
                this.f49339j.setOnSeekBarChangeListener(this.f49347r);
                this.f49336g.setText(String.format("%08X", Integer.valueOf(this.f49348s)));
                return;
            }
            this.f49336g.setText(String.format("%06X", Integer.valueOf(16777215 & this.f49348s)));
            return;
        }
        materialDialog.setTitle(V().f49358d);
        materialDialog.w(DialogAction.NEUTRAL, V().f49364j);
        if (b0()) {
            materialDialog.w(DialogAction.NEGATIVE, V().f49362h);
        } else {
            materialDialog.w(DialogAction.NEGATIVE, V().f49363i);
        }
        this.f49334e.setVisibility(0);
        this.f49335f.setVisibility(8);
        this.f49336g.removeTextChangedListener(this.f49338i);
        this.f49338i = null;
        this.f49341l.setOnSeekBarChangeListener(null);
        this.f49343n.setOnSeekBarChangeListener(null);
        this.f49345p.setOnSeekBarChangeListener(null);
        this.f49347r = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int g0() {
        return getArguments().getInt("top_index", -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(int i10) {
        if (i10 > -1) {
            T(i10, this.f49330a[i10]);
        }
        getArguments().putInt("top_index", i10);
    }

    public int X() {
        int i10;
        g V = V();
        if (b0()) {
            i10 = V.f49359e;
        } else {
            i10 = V.f49358d;
        }
        if (i10 == 0) {
            return V.f49358d;
        }
        return i10;
    }

    public b c0(w wVar) {
        int[] iArr = V().f49366l;
        S(wVar, "[MD_COLOR_CHOOSER]");
        show(wVar, "[MD_COLOR_CHOOSER]");
        return this;
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getActivity() instanceof h) {
            this.f49333d = (h) getActivity();
        } else if (getParentFragment() instanceof h) {
            this.f49333d = (h) getParentFragment();
        } else {
            throw new IllegalStateException("ColorChooserDialog needs to be shown from an Activity/Fragment implementing ColorCallback.");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getTag() != null) {
            int parseInt = Integer.parseInt(((String) view.getTag()).split(":")[0]);
            MaterialDialog materialDialog = (MaterialDialog) getDialog();
            g V = V();
            if (b0()) {
                e0(parseInt);
            } else {
                h0(parseInt);
                int[][] iArr = this.f49331b;
                if (iArr != null && parseInt < iArr.length) {
                    materialDialog.w(DialogAction.NEGATIVE, V.f49362h);
                    a0(true);
                }
            }
            if (V.f49371q) {
                this.f49348s = W();
            }
            Z();
            Y();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x007f, code lost:
        r8 = r3;
     */
    @Override // androidx.fragment.app.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.app.Dialog onCreateDialog(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.b.onCreateDialog(android.os.Bundle):android.app.Dialog");
    }

    @Override // androidx.fragment.app.e, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        h hVar = this.f49333d;
        if (hVar != null) {
            hVar.z(this);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (view.getTag() != null) {
            ((o2.a) view).e(Integer.parseInt(((String) view.getTag()).split(":")[1]));
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        boolean z10;
        super.onSaveInstanceState(bundle);
        bundle.putInt("top_index", g0());
        bundle.putBoolean("in_sub", b0());
        bundle.putInt("sub_index", d0());
        View view = this.f49335f;
        if (view != null && view.getVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        bundle.putBoolean("in_custom", z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorChooserDialog.java */
    /* loaded from: classes.dex */
    public class e implements TextWatcher {
        e() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            try {
                b bVar = b.this;
                bVar.f49348s = Color.parseColor("#" + charSequence.toString());
            } catch (IllegalArgumentException unused) {
                b.this.f49348s = -16777216;
            }
            b.this.f49337h.setBackgroundColor(b.this.f49348s);
            if (b.this.f49339j.getVisibility() == 0) {
                int alpha = Color.alpha(b.this.f49348s);
                b.this.f49339j.setProgress(alpha);
                b.this.f49340k.setText(String.format(Locale.US, "%d", Integer.valueOf(alpha)));
            }
            b.this.f49341l.setProgress(Color.red(b.this.f49348s));
            b.this.f49343n.setProgress(Color.green(b.this.f49348s));
            b.this.f49345p.setProgress(Color.blue(b.this.f49348s));
            b.this.a0(false);
            b.this.h0(-1);
            b.this.e0(-1);
            b.this.Z();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorChooserDialog.java */
    /* loaded from: classes.dex */
    public class f implements SeekBar.OnSeekBarChangeListener {
        f() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (z10) {
                if (b.this.V().f49372r) {
                    b.this.f49336g.setText(String.format("%08X", Integer.valueOf(Color.argb(b.this.f49339j.getProgress(), b.this.f49341l.getProgress(), b.this.f49343n.getProgress(), b.this.f49345p.getProgress()))));
                } else {
                    b.this.f49336g.setText(String.format("%06X", Integer.valueOf(Color.rgb(b.this.f49341l.getProgress(), b.this.f49343n.getProgress(), b.this.f49345p.getProgress()) & 16777215)));
                }
            }
            b.this.f49340k.setText(String.format("%d", Integer.valueOf(b.this.f49339j.getProgress())));
            b.this.f49342m.setText(String.format("%d", Integer.valueOf(b.this.f49341l.getProgress())));
            b.this.f49344o.setText(String.format("%d", Integer.valueOf(b.this.f49343n.getProgress())));
            b.this.f49346q.setText(String.format("%d", Integer.valueOf(b.this.f49345p.getProgress())));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
