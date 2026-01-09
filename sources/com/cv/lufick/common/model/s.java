package com.cv.lufick.common.model;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* compiled from: HeaderText.java */
/* loaded from: classes2.dex */
public class s extends com.mikepenz.fastadapter.items.a<s, a> {

    /* renamed from: a  reason: collision with root package name */
    public String f13978a;

    /* renamed from: b  reason: collision with root package name */
    public String f13979b;

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_layout_header;
    }

    @Override // sg.l
    public int getType() {
        return 123421;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isEnabled() {
        return false;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isSelectable() {
        return false;
    }

    /* compiled from: HeaderText.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<s> {

        /* renamed from: b  reason: collision with root package name */
        protected View f13980b;

        /* renamed from: c  reason: collision with root package name */
        TextView f13981c;

        /* renamed from: d  reason: collision with root package name */
        TextView f13982d;

        public a(View view) {
            super(view);
            this.f13980b = view;
            this.f13981c = (TextView) view.findViewById(R.id.header_title);
            this.f13982d = (TextView) view.findViewById(R.id.photo_size);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(s sVar, List<Object> list) {
            this.f13981c.setText(sVar.f13978a);
            this.f13982d.setText(sVar.f13979b);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(s sVar) {
        }
    }
}
