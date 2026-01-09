package l6;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.g1;
import com.cv.docscanner.R;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
import sg.g;
import sg.l;
import sg.p;
/* compiled from: BSColorListItem.java */
/* loaded from: classes2.dex */
public class b<Parent extends l & sg.g, SubItem extends l & p> extends l6.a {

    /* renamed from: a  reason: collision with root package name */
    c f48260a;

    /* renamed from: b  reason: collision with root package name */
    boolean f48261b;

    /* renamed from: e  reason: collision with root package name */
    private xg.h<b> f48264e;

    /* renamed from: c  reason: collision with root package name */
    boolean f48262c = true;

    /* renamed from: d  reason: collision with root package name */
    boolean f48263d = false;

    /* renamed from: f  reason: collision with root package name */
    public final xg.h<b<Parent, SubItem>> f48265f = new a();

    /* compiled from: BSColorListItem.java */
    /* loaded from: classes2.dex */
    class a implements xg.h<b<Parent, SubItem>> {
        a() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c cVar, b bVar, int i10) {
            if (bVar.getSubItems() != null) {
                if (!bVar.isExpanded()) {
                    g1.e(view.findViewById(R.id.expand_icon)).f(180.0f).m();
                } else {
                    g1.e(view.findViewById(R.id.expand_icon)).f(0.0f).m();
                }
                if (b.this.f48264e == null || b.this.f48264e.k(view, cVar, bVar, i10)) {
                    return true;
                }
                return false;
            } else if (b.this.f48264e != null && b.this.f48264e.k(view, cVar, bVar, i10)) {
                return true;
            } else {
                return false;
            }
        }
    }

    public b(c cVar) {
        this.f48260a = cVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public View$OnClickListenerC0618b getViewHolder(View view) {
        return new View$OnClickListenerC0618b(view);
    }

    @Override // l6.a
    public c getBSDataModel() {
        return this.f48260a;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottomsheetbuilder_colored_list_adapter_custom;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.f
    public xg.h<b<Parent, SubItem>> getOnItemClickListener() {
        return this.f48265f;
    }

    @Override // sg.l
    public int getType() {
        return R.id.bs_colored_list_container;
    }

    public b h(boolean z10) {
        this.f48263d = z10;
        return this;
    }

    /* compiled from: BSColorListItem.java */
    /* renamed from: l6.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC0618b extends b.f<b> implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public AppCompatImageView f48267b;

        /* renamed from: c  reason: collision with root package name */
        public TextView f48268c;

        /* renamed from: d  reason: collision with root package name */
        IconicsImageView f48269d;

        /* renamed from: e  reason: collision with root package name */
        RelativeLayout f48270e;

        /* renamed from: f  reason: collision with root package name */
        public TextView f48271f;

        /* renamed from: g  reason: collision with root package name */
        IconicsImageView f48272g;

        /* renamed from: h  reason: collision with root package name */
        IconicsImageView f48273h;

        View$OnClickListenerC0618b(View view) {
            super(view);
            this.f48267b = (AppCompatImageView) view.findViewById(R.id.imageView);
            this.f48268c = (TextView) view.findViewById(R.id.textView);
            this.f48269d = (IconicsImageView) view.findViewById(R.id.expand_icon);
            this.f48270e = (RelativeLayout) view.findViewById(R.id.bs_list_container);
            this.f48271f = (TextView) view.findViewById(R.id.subtitle_textView);
            this.f48272g = (IconicsImageView) view.findViewById(R.id.new_tag_icon);
            this.f48273h = (IconicsImageView) view.findViewById(R.id.right_arrow_icon);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(b bVar, List<Object> list) {
            if (bVar.f48263d) {
                this.f48267b.setScaleX(1.1f);
                this.f48267b.setScaleY(1.1f);
            } else {
                this.f48267b.setScaleX(1.0f);
                this.f48267b.setScaleY(1.0f);
            }
            c cVar = bVar.f48260a;
            dh.c cVar2 = cVar.f48279e;
            if (cVar2 == null) {
                this.f48267b.setImageResource(cVar.f48282h);
            } else {
                this.f48267b.setImageDrawable(cVar2);
            }
            c cVar3 = bVar.f48260a;
            SpannableString spannableString = cVar3.f48277c;
            if (spannableString != null) {
                this.f48268c.setText(spannableString);
            } else {
                this.f48268c.setText(cVar3.f48276b);
            }
            if (bVar.getSubItems() != null && bVar.getSubItems().size() != 0) {
                this.f48269d.setVisibility(0);
            } else {
                this.f48269d.setVisibility(8);
            }
            if (bVar.isExpanded()) {
                this.f48269d.setRotation(0.0f);
            } else {
                this.f48269d.setRotation(180.0f);
            }
            if (TextUtils.isEmpty(bVar.f48260a.f48278d)) {
                this.f48271f.setVisibility(8);
            } else {
                this.f48271f.setVisibility(0);
                this.f48271f.setText(bVar.f48260a.f48278d);
            }
            if (bVar.f48261b) {
                this.f48272g.setImageResource(R.drawable.new_icon);
                this.f48272g.setVisibility(0);
            } else {
                this.f48272g.setVisibility(8);
            }
            if (!bVar.f48262c) {
                this.f48273h.setVisibility(8);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(b bVar) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}
