package com.mikepenz.materialdrawer.model;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.materialdrawer.R$attr;
import com.mikepenz.materialdrawer.R$color;
import com.mikepenz.materialdrawer.R$dimen;
import com.mikepenz.materialdrawer.R$id;
import com.mikepenz.materialdrawer.R$layout;
import java.util.List;
import kh.c;
/* loaded from: classes2.dex */
public class ContainerDrawerItem extends lh.b<ContainerDrawerItem, b> {

    /* renamed from: j  reason: collision with root package name */
    private c f40243j;

    /* renamed from: k  reason: collision with root package name */
    private View f40244k;

    /* renamed from: l  reason: collision with root package name */
    private Position f40245l = Position.TOP;

    /* renamed from: m  reason: collision with root package name */
    private boolean f40246m = true;

    /* loaded from: classes2.dex */
    public enum Position {
        TOP,
        BOTTOM,
        NONE
    }

    /* loaded from: classes2.dex */
    public static class b extends RecyclerView.e0 {

        /* renamed from: b  reason: collision with root package name */
        private View f40247b;

        private b(View view) {
            super(view);
            this.f40247b = view;
        }
    }

    @Override // mh.a, sg.l
    public int getLayoutRes() {
        return R$layout.material_drawer_item_container;
    }

    @Override // sg.l
    public int getType() {
        return R$id.material_drawer_item_container;
    }

    @Override // lh.b, sg.l
    /* renamed from: j */
    public void bindView(b bVar, List list) {
        int i10;
        super.bindView(bVar, list);
        Context context = bVar.itemView.getContext();
        bVar.itemView.setId(hashCode());
        bVar.f40247b.setEnabled(false);
        if (this.f40244k.getParent() != null) {
            ((ViewGroup) this.f40244k.getParent()).removeView(this.f40244k);
        }
        if (this.f40243j != null) {
            RecyclerView.p pVar = (RecyclerView.p) bVar.f40247b.getLayoutParams();
            i10 = this.f40243j.a(context);
            ((ViewGroup.MarginLayoutParams) pVar).height = i10;
            bVar.f40247b.setLayoutParams(pVar);
        } else {
            i10 = -2;
        }
        ((ViewGroup) bVar.f40247b).removeAllViews();
        boolean z10 = this.f40246m;
        View view = new View(context);
        view.setMinimumHeight(z10 ? 1 : 0);
        view.setBackgroundColor(sh.a.m(context, R$attr.material_drawer_divider, R$color.material_drawer_divider));
        float f10 = z10 ? 1.0f : 0.0f;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) sh.a.a(f10, context));
        if (this.f40243j != null) {
            i10 -= (int) sh.a.a(f10, context);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, i10);
        Position position = this.f40245l;
        if (position == Position.TOP) {
            ((ViewGroup) bVar.f40247b).addView(this.f40244k, layoutParams2);
            layoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R$dimen.material_drawer_padding);
            ((ViewGroup) bVar.f40247b).addView(view, layoutParams);
        } else if (position == Position.BOTTOM) {
            layoutParams.topMargin = context.getResources().getDimensionPixelSize(R$dimen.material_drawer_padding);
            ((ViewGroup) bVar.f40247b).addView(view, layoutParams);
            ((ViewGroup) bVar.f40247b).addView(this.f40244k, layoutParams2);
        } else {
            ((ViewGroup) bVar.f40247b).addView(this.f40244k, layoutParams2);
        }
        e(this, bVar.itemView);
    }

    @Override // lh.b
    /* renamed from: k */
    public b c(View view) {
        return new b(view);
    }

    public ContainerDrawerItem l(boolean z10) {
        this.f40246m = z10;
        return this;
    }

    public ContainerDrawerItem m(c cVar) {
        this.f40243j = cVar;
        return this;
    }

    public ContainerDrawerItem n(View view) {
        this.f40244k = view;
        return this;
    }

    public ContainerDrawerItem o(Position position) {
        this.f40245l = position;
        return this;
    }
}
