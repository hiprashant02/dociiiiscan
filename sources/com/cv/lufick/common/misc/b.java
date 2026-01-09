package com.cv.lufick.common.misc;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import java.util.Arrays;
import java.util.List;
/* compiled from: ArrayAdapterWithIcon.java */
/* loaded from: classes2.dex */
public class b extends ArrayAdapter<String> {

    /* renamed from: a  reason: collision with root package name */
    private List<dh.c> f13711a;

    /* renamed from: b  reason: collision with root package name */
    private List<String> f13712b;

    /* renamed from: c  reason: collision with root package name */
    private C0283b f13713c;

    /* compiled from: ArrayAdapterWithIcon.java */
    /* renamed from: com.cv.lufick.common.misc.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private class C0283b {

        /* renamed from: a  reason: collision with root package name */
        ImageView f13714a;

        /* renamed from: b  reason: collision with root package name */
        TextView f13715b;

        private C0283b() {
        }
    }

    public b(Context context, String[] strArr, dh.c[] cVarArr) {
        super(context, 17367057, strArr);
        this.f13711a = Arrays.asList(cVarArr);
        this.f13712b = Arrays.asList(strArr);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        if (view == null) {
            view = layoutInflater.inflate(R.layout.dialog_list_item, (ViewGroup) null);
            C0283b c0283b = new C0283b();
            this.f13713c = c0283b;
            c0283b.f13714a = (ImageView) view.findViewById(R.id.icon);
            this.f13713c.f13715b = (TextView) view.findViewById(R.id.title);
            view.setTag(this.f13713c);
        } else {
            this.f13713c = (C0283b) view.getTag();
        }
        this.f13713c.f13715b.setText(this.f13712b.get(i10));
        this.f13713c.f13714a.setImageDrawable(this.f13711a.get(i10));
        return view;
    }
}
