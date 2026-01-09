package l6;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.g1;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
import sg.g;
import sg.l;
import sg.p;
/* compiled from: BSListItem.java */
/* loaded from: classes2.dex */
public class g<Parent extends l & sg.g, SubItem extends l & p> extends l6.a {

    /* renamed from: a  reason: collision with root package name */
    c f48299a;

    /* renamed from: b  reason: collision with root package name */
    private xg.h<g> f48300b;

    /* renamed from: c  reason: collision with root package name */
    public final xg.h<g<Parent, SubItem>> f48301c = new a();

    /* compiled from: BSListItem.java */
    /* loaded from: classes2.dex */
    class a implements xg.h<g<Parent, SubItem>> {
        a() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c cVar, g gVar, int i10) {
            if (gVar.getSubItems() != null) {
                if (!gVar.isExpanded()) {
                    g1.e(view.findViewById(R.id.expand_icon)).f(180.0f).m();
                } else {
                    g1.e(view.findViewById(R.id.expand_icon)).f(0.0f).m();
                }
                if (g.this.f48300b == null || g.this.f48300b.k(view, cVar, gVar, i10)) {
                    return true;
                }
                return false;
            } else if (g.this.f48300b != null && g.this.f48300b.k(view, cVar, gVar, i10)) {
                return true;
            } else {
                return false;
            }
        }
    }

    public g(c cVar) {
        this.f48299a = cVar;
        this.isActive = true;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public b getViewHolder(View view) {
        return new b(view);
    }

    @Override // l6.a
    public c getBSDataModel() {
        return this.f48299a;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottomsheetbuilder_list_adapter_custom;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.f
    public xg.h<g<Parent, SubItem>> getOnItemClickListener() {
        return this.f48301c;
    }

    @Override // sg.l
    public int getType() {
        return R.id.bs_list_container;
    }

    public g(c cVar, boolean z10) {
        this.f48299a = cVar;
        this.isActive = z10;
    }

    /* compiled from: BSListItem.java */
    /* loaded from: classes2.dex */
    public class b extends b.f<g> implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public AppCompatImageView f48303b;

        /* renamed from: c  reason: collision with root package name */
        public TextView f48304c;

        /* renamed from: d  reason: collision with root package name */
        IconicsImageView f48305d;

        /* renamed from: e  reason: collision with root package name */
        RelativeLayout f48306e;

        /* renamed from: f  reason: collision with root package name */
        public TextView f48307f;

        /* renamed from: g  reason: collision with root package name */
        View f48308g;

        b(View view) {
            super(view);
            this.f48303b = (AppCompatImageView) view.findViewById(R.id.imageView);
            this.f48304c = (TextView) view.findViewById(R.id.textView);
            this.f48305d = (IconicsImageView) view.findViewById(R.id.expand_icon);
            this.f48306e = (RelativeLayout) view.findViewById(R.id.bs_list_container);
            this.f48307f = (TextView) view.findViewById(R.id.subtitle_textView);
            this.f48308g = view.findViewById(R.id.bottom_divider);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(g gVar, List<Object> list) {
            float f10;
            this.f48303b.setImageDrawable(gVar.f48299a.f48279e);
            c cVar = gVar.f48299a;
            SpannableString spannableString = cVar.f48277c;
            if (spannableString != null) {
                this.f48304c.setText(spannableString);
            } else {
                this.f48304c.setText(cVar.f48276b);
            }
            TextView textView = this.f48304c;
            float f11 = 1.0f;
            if (gVar.isActive) {
                f10 = 1.0f;
            } else {
                f10 = 0.5f;
            }
            textView.setAlpha(f10);
            AppCompatImageView appCompatImageView = this.f48303b;
            if (!gVar.isActive) {
                f11 = 0.5f;
            }
            appCompatImageView.setAlpha(f11);
            if (gVar.getSubItems() != null && gVar.getSubItems().size() != 0) {
                this.f48305d.setVisibility(0);
            } else {
                this.f48305d.setVisibility(8);
            }
            if (gVar.isExpanded()) {
                this.f48305d.setRotation(0.0f);
            } else {
                this.f48305d.setRotation(180.0f);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f48306e.getLayoutParams();
            if (gVar.f48299a.f48280f) {
                marginLayoutParams.leftMargin = q3.c(24);
            } else {
                marginLayoutParams.leftMargin = 0;
            }
            if (TextUtils.isEmpty(gVar.f48299a.f48278d)) {
                this.f48307f.setVisibility(8);
                return;
            }
            this.f48307f.setVisibility(0);
            this.f48307f.setSelected(true);
            this.f48307f.setText(gVar.f48299a.f48278d);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(g gVar) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}
