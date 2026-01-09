package com.cv.lufick.common.model;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.BrushOptions;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import java.util.List;
import sg.b;
/* compiled from: CommonToolModel.java */
/* loaded from: classes2.dex */
public class j extends com.mikepenz.fastadapter.items.a<j, b> {

    /* renamed from: a  reason: collision with root package name */
    public final a f13883a;

    /* renamed from: b  reason: collision with root package name */
    public Integer f13884b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f13885c = false;

    /* compiled from: CommonToolModel.java */
    /* loaded from: classes2.dex */
    public interface a {
        hh.a getIcon();

        int getName();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: CommonToolModel.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<j> {

        /* renamed from: b  reason: collision with root package name */
        TextView f13886b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f13887c;

        /* renamed from: d  reason: collision with root package name */
        View f13888d;

        /* renamed from: e  reason: collision with root package name */
        View f13889e;

        /* renamed from: f  reason: collision with root package name */
        View f13890f;

        public b(View view) {
            super(view);
            this.f13886b = (TextView) view.findViewById(R.id.label);
            this.f13887c = (ImageView) view.findViewById(R.id.image);
            this.f13888d = view.findViewById(R.id.selected_view);
            this.f13889e = view.findViewById(R.id.contentHolder);
            this.f13890f = view.findViewById(R.id.new_ui_indicator);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(j jVar, List<Object> list) {
            this.f13886b.setText(jVar.f13883a.getName());
            if (jVar.f13883a == BrushOptions.COLOR) {
                this.f13886b.setTextColor(com.lufick.globalappsmodule.theme.b.f30221e);
                if (jVar.f13884b == null) {
                    this.f13887c.setImageDrawable(k2.i(jVar.f13883a.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30222f));
                } else {
                    this.f13887c.setImageDrawable(k2.i(jVar.f13883a.getIcon()).k(jVar.f13884b.intValue()).D(4).n(-7829368).p(1));
                }
            } else if (jVar.isSelected()) {
                this.f13887c.setImageDrawable(k2.i(jVar.f13883a.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30219c));
                this.f13886b.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                this.f13888d.setVisibility(0);
                this.f13889e.setBackgroundColor(com.lufick.globalappsmodule.theme.b.f30230n);
            } else {
                this.f13887c.setImageDrawable(k2.i(jVar.f13883a.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30222f));
                this.f13886b.setTextColor(com.lufick.globalappsmodule.theme.b.f30221e);
                this.f13888d.setVisibility(8);
                this.f13889e.setBackgroundColor(q3.b(R.color.transparent));
            }
            if (jVar.f13885c) {
                this.f13890f.setVisibility(0);
            } else {
                this.f13890f.setVisibility(8);
            }
            this.f13886b.setSelected(true);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(j jVar) {
            this.f13886b.setText((CharSequence) null);
        }
    }

    public j(a aVar) {
        this.f13883a = aVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public b getViewHolder(View view) {
        return new b(view);
    }

    public j g(boolean z10) {
        this.f13885c = z10;
        return this;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_common_component_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.contentHolder;
    }
}
