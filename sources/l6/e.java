package l6;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: BSGridItem.java */
/* loaded from: classes2.dex */
public class e extends l6.a {

    /* renamed from: a  reason: collision with root package name */
    public c f48289a;

    public e(c cVar) {
        this.f48289a = cVar;
        this.isActive = true;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // l6.a
    public c getBSDataModel() {
        return this.f48289a;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottomsheetbuilder_grid_adapter_custom;
    }

    @Override // sg.l
    public int getType() {
        return R.id.bs_grid_container;
    }

    public e(c cVar, boolean z10) {
        this.f48289a = cVar;
        this.isActive = z10;
    }

    /* compiled from: BSGridItem.java */
    /* loaded from: classes2.dex */
    public class a extends b.f<e> {

        /* renamed from: b  reason: collision with root package name */
        public AppCompatImageView f48290b;

        /* renamed from: c  reason: collision with root package name */
        public TextView f48291c;

        /* renamed from: d  reason: collision with root package name */
        public IconicsImageView f48292d;

        a(View view) {
            super(view);
            this.f48290b = (AppCompatImageView) view.findViewById(R.id.imageView);
            this.f48291c = (TextView) view.findViewById(R.id.textView);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.online_img);
            this.f48292d = iconicsImageView;
            iconicsImageView.setIcon(k2.r(CommunityMaterial.Icon.cmd_circle, R.color.green_500));
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(e eVar, List<Object> list) {
            float f10;
            this.f48290b.setImageDrawable(eVar.f48289a.f48279e);
            this.f48291c.setText(eVar.f48289a.f48276b);
            if (eVar.f48289a.f48281g) {
                this.f48292d.setVisibility(0);
            } else {
                this.f48292d.setVisibility(8);
            }
            TextView textView = this.f48291c;
            float f11 = 1.0f;
            if (eVar.isActive) {
                f10 = 1.0f;
            } else {
                f10 = 0.5f;
            }
            textView.setAlpha(f10);
            AppCompatImageView appCompatImageView = this.f48290b;
            if (!eVar.isActive) {
                f11 = 0.5f;
            }
            appCompatImageView.setAlpha(f11);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(e eVar) {
        }
    }
}
