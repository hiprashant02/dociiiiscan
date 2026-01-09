package com.afollestad.materialdialogs;

import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DefaultRvAdapter.java */
/* loaded from: classes.dex */
public class a extends RecyclerView.Adapter<b> {

    /* renamed from: d  reason: collision with root package name */
    private final MaterialDialog f8398d;

    /* renamed from: e  reason: collision with root package name */
    private final int f8399e;

    /* renamed from: f  reason: collision with root package name */
    private final GravityEnum f8400f;

    /* renamed from: g  reason: collision with root package name */
    private c f8401g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultRvAdapter.java */
    /* renamed from: com.afollestad.materialdialogs.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0143a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8402a;

        static {
            int[] iArr = new int[MaterialDialog.ListType.values().length];
            f8402a = iArr;
            try {
                iArr[MaterialDialog.ListType.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8402a[MaterialDialog.ListType.MULTI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultRvAdapter.java */
    /* loaded from: classes.dex */
    public static class b extends RecyclerView.e0 implements View.OnClickListener, View.OnLongClickListener {

        /* renamed from: b  reason: collision with root package name */
        final CompoundButton f8403b;

        /* renamed from: c  reason: collision with root package name */
        final TextView f8404c;

        /* renamed from: d  reason: collision with root package name */
        final a f8405d;

        b(View view, a aVar) {
            super(view);
            this.f8403b = (CompoundButton) view.findViewById(R$id.md_control);
            this.f8404c = (TextView) view.findViewById(R$id.md_title);
            this.f8405d = aVar;
            view.setOnClickListener(this);
            aVar.f8398d.f8320c.getClass();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CharSequence charSequence;
            if (this.f8405d.f8401g != null && getAdapterPosition() != -1) {
                if (this.f8405d.f8398d.f8320c.f8368l != null && getAdapterPosition() < this.f8405d.f8398d.f8320c.f8368l.size()) {
                    charSequence = this.f8405d.f8398d.f8320c.f8368l.get(getAdapterPosition());
                } else {
                    charSequence = null;
                }
                this.f8405d.f8401g.a(this.f8405d.f8398d, view, getAdapterPosition(), charSequence, false);
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            CharSequence charSequence;
            if (this.f8405d.f8401g != null && getAdapterPosition() != -1) {
                if (this.f8405d.f8398d.f8320c.f8368l != null && getAdapterPosition() < this.f8405d.f8398d.f8320c.f8368l.size()) {
                    charSequence = this.f8405d.f8398d.f8320c.f8368l.get(getAdapterPosition());
                } else {
                    charSequence = null;
                }
                return this.f8405d.f8401g.a(this.f8405d.f8398d, view, getAdapterPosition(), charSequence, true);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultRvAdapter.java */
    /* loaded from: classes.dex */
    public interface c {
        boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence, boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(MaterialDialog materialDialog, int i10) {
        this.f8398d = materialDialog;
        this.f8399e = i10;
        this.f8400f = materialDialog.f8320c.f8356f;
    }

    private boolean l() {
        if (this.f8398d.f().q().getResources().getConfiguration().getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    private void p(ViewGroup viewGroup) {
        ((LinearLayout) viewGroup).setGravity(this.f8400f.getGravityInt() | 16);
        if (viewGroup.getChildCount() == 2) {
            if (this.f8400f == GravityEnum.END && !l() && (viewGroup.getChildAt(0) instanceof CompoundButton)) {
                View view = (CompoundButton) viewGroup.getChildAt(0);
                viewGroup.removeView(view);
                TextView textView = (TextView) viewGroup.getChildAt(0);
                viewGroup.removeView(textView);
                textView.setPadding(textView.getPaddingRight(), textView.getPaddingTop(), textView.getPaddingLeft(), textView.getPaddingBottom());
                viewGroup.addView(textView);
                viewGroup.addView(view);
            } else if (this.f8400f == GravityEnum.START && l() && (viewGroup.getChildAt(1) instanceof CompoundButton)) {
                View view2 = (CompoundButton) viewGroup.getChildAt(1);
                viewGroup.removeView(view2);
                TextView textView2 = (TextView) viewGroup.getChildAt(0);
                viewGroup.removeView(textView2);
                textView2.setPadding(textView2.getPaddingRight(), textView2.getPaddingTop(), textView2.getPaddingRight(), textView2.getPaddingBottom());
                viewGroup.addView(view2);
                viewGroup.addView(textView2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<CharSequence> arrayList = this.f8398d.f8320c.f8368l;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: m */
    public void onBindViewHolder(b bVar, int i10) {
        int i11;
        boolean z10;
        View view = bVar.itemView;
        boolean h10 = r2.a.h(Integer.valueOf(i10), this.f8398d.f8320c.O);
        if (h10) {
            i11 = r2.a.a(this.f8398d.f8320c.f8357f0, 0.4f);
        } else {
            i11 = this.f8398d.f8320c.f8357f0;
        }
        bVar.itemView.setEnabled(!h10);
        int i12 = C0143a.f8402a[this.f8398d.f8337t.ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                CheckBox checkBox = (CheckBox) bVar.f8403b;
                boolean contains = this.f8398d.f8338u.contains(Integer.valueOf(i10));
                MaterialDialog.e eVar = this.f8398d.f8320c;
                ColorStateList colorStateList = eVar.f8386u;
                if (colorStateList != null) {
                    p2.b.d(checkBox, colorStateList);
                } else {
                    p2.b.c(checkBox, eVar.f8384t);
                }
                checkBox.setChecked(contains);
                checkBox.setEnabled(!h10);
            }
        } else {
            RadioButton radioButton = (RadioButton) bVar.f8403b;
            MaterialDialog.e eVar2 = this.f8398d.f8320c;
            if (eVar2.M == i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            ColorStateList colorStateList2 = eVar2.f8386u;
            if (colorStateList2 != null) {
                p2.b.g(radioButton, colorStateList2);
            } else {
                p2.b.f(radioButton, eVar2.f8384t);
            }
            radioButton.setChecked(z10);
            radioButton.setEnabled(!h10);
        }
        bVar.f8404c.setText(this.f8398d.f8320c.f8368l.get(i10));
        bVar.f8404c.setTextColor(i11);
        MaterialDialog materialDialog = this.f8398d;
        materialDialog.D(bVar.f8404c, materialDialog.f8320c.Q);
        ViewGroup viewGroup = (ViewGroup) view;
        p(viewGroup);
        int[] iArr = this.f8398d.f8320c.f8385t0;
        if (iArr != null) {
            if (i10 < iArr.length) {
                view.setId(iArr[i10]);
            } else {
                view.setId(-1);
            }
        }
        if (viewGroup.getChildCount() == 2) {
            if (viewGroup.getChildAt(0) instanceof CompoundButton) {
                viewGroup.getChildAt(0).setBackground(null);
            } else if (viewGroup.getChildAt(1) instanceof CompoundButton) {
                viewGroup.getChildAt(1).setBackground(null);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: n */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(this.f8399e, viewGroup, false);
        r2.a.t(inflate, this.f8398d.l());
        return new b(inflate, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(c cVar) {
        this.f8401g = cVar;
    }
}
