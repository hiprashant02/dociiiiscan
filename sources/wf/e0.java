package wf;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import java.util.List;
import sg.b;
/* compiled from: FeaturesViewModel.java */
/* loaded from: classes4.dex */
public class e0 extends com.mikepenz.fastadapter.items.a<e0, a> {

    /* renamed from: a  reason: collision with root package name */
    d0 f54268a;

    public e0(d0 d0Var) {
        this.f54268a = d0Var;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R$layout.feature_item_view_vertical;
    }

    @Override // sg.l
    public int getType() {
        return R$id.feature_item_vertical_container;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: FeaturesViewModel.java */
    /* loaded from: classes4.dex */
    public static class a extends b.f<e0> {

        /* renamed from: b  reason: collision with root package name */
        TextView f54269b;

        /* renamed from: c  reason: collision with root package name */
        TextView f54270c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f54271d;

        public a(View view) {
            super(view);
            this.f54269b = (TextView) view.findViewById(R$id.title);
            this.f54270c = (TextView) view.findViewById(R$id.sub_tile);
            this.f54271d = (ImageView) view.findViewById(R$id.set_icon);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(e0 e0Var, List<Object> list) {
            d0 d0Var = e0Var.f54268a;
            try {
                Drawable drawable = d0Var.f54264d;
                if (drawable != null) {
                    this.f54271d.setImageDrawable(drawable);
                } else {
                    this.f54271d.setImageResource(d0Var.a().intValue());
                }
            } catch (Exception e10) {
                vf.b.a(e10);
            }
            this.f54269b.setText(d0Var.c());
            this.f54270c.setText(d0Var.b());
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(e0 e0Var) {
        }
    }
}
