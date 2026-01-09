package h6;

import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.ViewSourceMode;
import com.google.android.material.card.MaterialCardView;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: FolderGridCompact.java */
/* loaded from: classes2.dex */
public class f extends com.cv.lufick.common.model.q {
    public static final Parcelable.Creator<f> CREATOR = new a();
    public ViewLayout B;
    private e C;

    /* compiled from: FolderGridCompact.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<f> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public f() {
        this.B = h6.a.i(com.cv.lufick.common.helper.c.d(), "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
    }

    @Override // com.cv.lufick.common.model.q, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.cv.lufick.common.model.q, sg.l
    public int getLayoutRes() {
        ViewLayout viewLayout = this.B;
        if (viewLayout == ViewLayout.GRID_VIEW) {
            return R.layout.folder_grid_normal;
        }
        if (viewLayout != ViewLayout.GRID_VIEW_COMPAT && viewLayout != ViewLayout.GRID_VIEW_3X3) {
            return R.layout.folder_grid_normal;
        }
        return R.layout.folder_grid_compact;
    }

    @Override // com.cv.lufick.common.model.q, sg.l
    public int getType() {
        if (this.B == ViewLayout.GRID_VIEW) {
            return R.id.folder_grid_normal_id;
        }
        ViewLayout viewLayout = ViewLayout.LIST_VIEW_COMPACT;
        return R.id.folder_grid_compact_id;
    }

    @Override // com.cv.lufick.common.model.q, com.mikepenz.fastadapter.items.a
    /* renamed from: r0 */
    public b getViewHolder(View view) {
        return new b(view);
    }

    @Override // com.cv.lufick.common.model.q, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
    }

    protected f(Parcel parcel) {
        super(parcel);
    }

    /* compiled from: FolderGridCompact.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<f> {

        /* renamed from: b */
        ImageView f44234b;

        /* renamed from: c */
        IconicsImageView f44235c;

        /* renamed from: d */
        IconicsImageView f44236d;

        /* renamed from: e */
        public IconicsImageView f44237e;

        /* renamed from: f */
        View f44238f;

        /* renamed from: g */
        View f44239g;

        /* renamed from: h */
        TextView f44240h;

        /* renamed from: i */
        TextView f44241i;

        /* renamed from: j */
        TextView f44242j;

        /* renamed from: k */
        MaterialCardView f44243k;

        /* renamed from: l */
        ImageView f44244l;

        /* renamed from: m */
        ImageView f44245m;

        /* renamed from: n */
        IconicsImageView f44246n;

        /* renamed from: o */
        public View f44247o;

        /* renamed from: p */
        LinearLayout f44248p;

        public b(View view) {
            super(view);
            this.f44238f = view.findViewById(R.id.multi_selection_row_layout);
            this.f44234b = (ImageView) view.findViewById(R.id.thumbnail);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.properties);
            this.f44237e = iconicsImageView;
            iconicsImageView.setIcon(k2.l(CommunityMaterial.Icon.cmd_dots_horizontal).m(R.color.white));
            this.f44240h = (TextView) view.findViewById(R.id.text_first_line);
            this.f44242j = (TextView) view.findViewById(R.id.text_second_line_two);
            this.f44239g = view.findViewById(R.id.second_text_lin);
            this.f44241i = (TextView) view.findViewById(R.id.text_second_line_one);
            this.f44235c = (IconicsImageView) view.findViewById(R.id.favourite_star);
            this.f44243k = (MaterialCardView) view.findViewById(R.id.new_in_file_layout);
            this.f44244l = (ImageView) view.findViewById(R.id.lock_image_view);
            this.f44245m = (ImageView) view.findViewById(R.id.unlock_image_view);
            this.f44246n = (IconicsImageView) view.findViewById(R.id.sync_icon);
            this.f44236d = (IconicsImageView) view.findViewById(R.id.document_type_image);
            this.f44247o = view.findViewById(R.id.disabled_view);
            this.f44248p = (LinearLayout) view.findViewById(R.id.header);
        }

        public /* synthetic */ void e(f fVar) {
            this.f44248p.setBackgroundColor(com.lufick.globalappsmodule.theme.b.f30224h);
            com.cv.lufick.common.model.q.A.remove(Long.valueOf(fVar.A()));
        }

        private void f(f fVar) {
            this.f44236d.setImageDrawable(k.c(fVar, false));
        }

        private void g(View view) {
            int i10;
            MaterialCardView materialCardView = (MaterialCardView) view;
            if (r2.a.g(h.r0(view.getContext(), R.attr.colorSurface))) {
                i10 = 3;
            } else {
                i10 = 1;
            }
            materialCardView.setStrokeWidth(i10);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void bindView(f fVar, List<Object> list) {
            boolean z10;
            Boolean bool;
            if (fVar.f13973z == null) {
                if (fVar.B() == 1) {
                    fVar.f13973z = Boolean.TRUE;
                } else {
                    fVar.f13973z = Boolean.valueOf(com.cv.lufick.common.model.q.K(fVar.g()));
                }
            }
            f(fVar);
            g(this.itemView);
            if (fVar.C == null) {
                fVar.C = k.d(new com.cv.lufick.common.db.a(fVar.A(), Boolean.FALSE));
            }
            fVar.k0(fVar.C.b());
            k.m(fVar, this.f44234b, 0);
            if (fVar.f13972y != ViewSourceMode.FAV && s6.a.f52285a.f13850a == 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            k.k(fVar, this.f44244l, this.f44245m, this.f44234b, z10);
            k.l(fVar, this.f44237e);
            this.f44240h.setText(fVar.o());
            this.f44241i.setText(w4.w0(fVar.j()));
            fVar.O(fVar, fVar.C, this.f44242j, this.f44239g);
            if (fVar.C.f44232d > 0) {
                this.f44243k.setVisibility(0);
            } else if (fVar.E() == 1) {
                this.f44243k.setVisibility(0);
            } else {
                this.f44243k.setVisibility(8);
            }
            if (fVar.isSelected()) {
                this.f44238f.setVisibility(0);
            } else {
                this.f44238f.setVisibility(8);
            }
            if (!fVar.f13963p && ((bool = fVar.f13973z) == null || !bool.booleanValue())) {
                this.f44247o.setVisibility(8);
            } else {
                this.f44247o.setVisibility(0);
            }
            x.b(this.f44235c, fVar.z());
            x.a(this.f44246n, fVar.C, fVar);
            if (com.cv.lufick.common.model.q.A.contains(Long.valueOf(fVar.A()))) {
                this.f44248p.setBackgroundColor(q3.b(R.color.blue_100));
                new Handler(Looper.getMainLooper()).postDelayed(new g(this, fVar), TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
                return;
            }
            this.f44248p.setBackgroundColor(com.lufick.globalappsmodule.theme.b.f30224h);
        }

        @Override // sg.b.f
        /* renamed from: h */
        public void unbindView(f fVar) {
        }
    }
}
