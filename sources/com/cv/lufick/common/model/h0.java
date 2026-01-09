package com.cv.lufick.common.model;

import android.view.View;
import android.view.ViewGroup;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.p4;
import java.util.List;
import sg.b;
/* compiled from: VerticalHeightDeviderModel.java */
/* loaded from: classes2.dex */
public class h0 extends com.mikepenz.fastadapter.items.a<h0, a> implements p4, bh.a {

    /* renamed from: a  reason: collision with root package name */
    int f13871a;

    public h0(int i10) {
        this.f13871a = i10;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_vertical_height_devider_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.deviderContainer;
    }

    @Override // bh.a
    public boolean isDraggable() {
        return false;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isEnabled() {
        return false;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isSelectable() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: VerticalHeightDeviderModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<h0> {

        /* renamed from: b  reason: collision with root package name */
        View f13872b;

        public a(View view) {
            super(view);
            this.f13872b = view;
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(h0 h0Var, List<Object> list) {
            this.f13872b.setLayoutParams(new ViewGroup.LayoutParams(-1, rh.b.b(h0Var.f13871a).a(this.f13872b.getContext())));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(h0 h0Var) {
        }
    }
}
