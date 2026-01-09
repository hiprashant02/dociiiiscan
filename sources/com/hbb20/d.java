package com.hbb20;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CountryCodeAdapter.java */
/* loaded from: classes2.dex */
public class d extends RecyclerView.Adapter<e> implements com.futuremind.recyclerviewfastscroll.b {

    /* renamed from: d  reason: collision with root package name */
    List<com.hbb20.a> f20641d;

    /* renamed from: e  reason: collision with root package name */
    List<com.hbb20.a> f20642e;

    /* renamed from: f  reason: collision with root package name */
    TextView f20643f;

    /* renamed from: g  reason: collision with root package name */
    CountryCodePicker f20644g;

    /* renamed from: h  reason: collision with root package name */
    LayoutInflater f20645h;

    /* renamed from: i  reason: collision with root package name */
    EditText f20646i;

    /* renamed from: j  reason: collision with root package name */
    Dialog f20647j;

    /* renamed from: k  reason: collision with root package name */
    Context f20648k;

    /* renamed from: l  reason: collision with root package name */
    RelativeLayout f20649l;

    /* renamed from: m  reason: collision with root package name */
    ImageView f20650m;

    /* renamed from: n  reason: collision with root package name */
    int f20651n = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CountryCodeAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.f20646i.setText("");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CountryCodeAdapter.java */
    /* loaded from: classes2.dex */
    public class c implements TextView.OnEditorActionListener {
        c() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            if (i10 != 3) {
                return false;
            }
            ((InputMethodManager) d.this.f20648k.getSystemService("input_method")).hideSoftInputFromWindow(d.this.f20646i.getWindowToken(), 0);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CountryCodeAdapter.java */
    /* renamed from: com.hbb20.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC0383d implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f20655a;

        View$OnClickListenerC0383d(int i10) {
            this.f20655a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            List<com.hbb20.a> list;
            List<com.hbb20.a> list2 = d.this.f20641d;
            if (list2 != null) {
                int size = list2.size();
                int i10 = this.f20655a;
                if (size > i10) {
                    d dVar = d.this;
                    dVar.f20644g.A(dVar.f20641d.get(i10));
                }
            }
            if (view != null && (list = d.this.f20641d) != null) {
                int size2 = list.size();
                int i11 = this.f20655a;
                if (size2 > i11 && d.this.f20641d.get(i11) != null) {
                    ((InputMethodManager) d.this.f20648k.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                    d.this.f20647j.dismiss();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CountryCodeAdapter.java */
    /* loaded from: classes2.dex */
    public class e extends RecyclerView.e0 {

        /* renamed from: b  reason: collision with root package name */
        RelativeLayout f20657b;

        /* renamed from: c  reason: collision with root package name */
        TextView f20658c;

        /* renamed from: d  reason: collision with root package name */
        TextView f20659d;

        /* renamed from: e  reason: collision with root package name */
        ImageView f20660e;

        /* renamed from: f  reason: collision with root package name */
        LinearLayout f20661f;

        /* renamed from: g  reason: collision with root package name */
        View f20662g;

        public e(View view) {
            super(view);
            RelativeLayout relativeLayout = (RelativeLayout) view;
            this.f20657b = relativeLayout;
            this.f20658c = (TextView) relativeLayout.findViewById(R$id.textView_countryName);
            this.f20659d = (TextView) this.f20657b.findViewById(R$id.textView_code);
            this.f20660e = (ImageView) this.f20657b.findViewById(R$id.image_flag);
            this.f20661f = (LinearLayout) this.f20657b.findViewById(R$id.linear_flag_holder);
            this.f20662g = this.f20657b.findViewById(R$id.preferenceDivider);
            if (d.this.f20644g.getDialogTextColor() != 0) {
                this.f20658c.setTextColor(d.this.f20644g.getDialogTextColor());
                this.f20659d.setTextColor(d.this.f20644g.getDialogTextColor());
                this.f20662g.setBackgroundColor(d.this.f20644g.getDialogTextColor());
            }
            try {
                if (d.this.f20644g.getDialogTypeFace() != null) {
                    if (d.this.f20644g.getDialogTypeFaceStyle() != -99) {
                        this.f20659d.setTypeface(d.this.f20644g.getDialogTypeFace(), d.this.f20644g.getDialogTypeFaceStyle());
                        this.f20658c.setTypeface(d.this.f20644g.getDialogTypeFace(), d.this.f20644g.getDialogTypeFaceStyle());
                        return;
                    }
                    this.f20659d.setTypeface(d.this.f20644g.getDialogTypeFace());
                    this.f20658c.setTypeface(d.this.f20644g.getDialogTypeFace());
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        public RelativeLayout c() {
            return this.f20657b;
        }

        public void d(com.hbb20.a aVar) {
            if (aVar != null) {
                this.f20662g.setVisibility(8);
                this.f20658c.setVisibility(0);
                this.f20659d.setVisibility(0);
                if (d.this.f20644g.q()) {
                    this.f20659d.setVisibility(0);
                } else {
                    this.f20659d.setVisibility(8);
                }
                String str = "";
                if (d.this.f20644g.getCcpDialogShowFlag() && d.this.f20644g.M) {
                    str = "" + com.hbb20.a.m(aVar) + "   ";
                }
                String str2 = str + aVar.r();
                if (d.this.f20644g.getCcpDialogShowNameCode()) {
                    str2 = str2 + " (" + aVar.s().toUpperCase() + ")";
                }
                this.f20658c.setText(str2);
                this.f20659d.setText("+" + aVar.u());
                if (d.this.f20644g.getCcpDialogShowFlag() && !d.this.f20644g.M) {
                    this.f20661f.setVisibility(0);
                    this.f20660e.setImageResource(aVar.n());
                    return;
                }
                this.f20661f.setVisibility(8);
                return;
            }
            this.f20662g.setVisibility(0);
            this.f20658c.setVisibility(8);
            this.f20659d.setVisibility(8);
            this.f20661f.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context, List<com.hbb20.a> list, CountryCodePicker countryCodePicker, RelativeLayout relativeLayout, EditText editText, TextView textView, Dialog dialog, ImageView imageView) {
        this.f20641d = null;
        this.f20648k = context;
        this.f20642e = list;
        this.f20644g = countryCodePicker;
        this.f20647j = dialog;
        this.f20643f = textView;
        this.f20646i = editText;
        this.f20649l = relativeLayout;
        this.f20650m = imageView;
        this.f20645h = LayoutInflater.from(context);
        this.f20641d = l("");
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str) {
        this.f20643f.setVisibility(8);
        String lowerCase = str.toLowerCase();
        if (lowerCase.length() > 0 && lowerCase.charAt(0) == '+') {
            lowerCase = lowerCase.substring(1);
        }
        List<com.hbb20.a> l10 = l(lowerCase);
        this.f20641d = l10;
        if (l10.size() == 0) {
            this.f20643f.setVisibility(0);
        }
        notifyDataSetChanged();
    }

    private List<com.hbb20.a> l(String str) {
        ArrayList arrayList = new ArrayList();
        this.f20651n = 0;
        List<com.hbb20.a> list = this.f20644g.W;
        if (list != null && list.size() > 0) {
            for (com.hbb20.a aVar : this.f20644g.W) {
                if (aVar.w(str)) {
                    arrayList.add(aVar);
                    this.f20651n++;
                }
            }
            if (arrayList.size() > 0) {
                arrayList.add(null);
                this.f20651n++;
            }
        }
        for (com.hbb20.a aVar2 : this.f20642e) {
            if (aVar2.w(str)) {
                arrayList.add(aVar2);
            }
        }
        return arrayList;
    }

    private void o() {
        this.f20650m.setOnClickListener(new a());
    }

    private void p() {
        if (this.f20644g.t()) {
            this.f20650m.setVisibility(8);
            q();
            o();
            return;
        }
        this.f20649l.setVisibility(8);
    }

    private void q() {
        EditText editText = this.f20646i;
        if (editText != null) {
            editText.addTextChangedListener(new b());
            this.f20646i.setOnEditorActionListener(new c());
        }
    }

    @Override // com.futuremind.recyclerviewfastscroll.b
    public String d(int i10) {
        com.hbb20.a aVar = this.f20641d.get(i10);
        if (this.f20651n > i10) {
            return "★";
        }
        if (aVar != null) {
            return aVar.r().substring(0, 1);
        }
        return "☺";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f20641d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: m */
    public void onBindViewHolder(e eVar, int i10) {
        eVar.d(this.f20641d.get(i10));
        if (this.f20641d.size() > i10 && this.f20641d.get(i10) != null) {
            eVar.c().setOnClickListener(new View$OnClickListenerC0383d(i10));
        } else {
            eVar.c().setOnClickListener(null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: n */
    public e onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new e(this.f20645h.inflate(R$layout.layout_recycler_country_tile, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CountryCodeAdapter.java */
    /* loaded from: classes2.dex */
    public class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            d.this.k(charSequence.toString());
            if (charSequence.toString().trim().equals("")) {
                d.this.f20650m.setVisibility(8);
            } else {
                d.this.f20650m.setVisibility(0);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
