package h6;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.cv.docscanner.R;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.ViewSourceMode;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: FileGridCompact.java */
/* loaded from: classes2.dex */
public class b extends com.cv.lufick.common.model.p {
    public static final Parcelable.Creator<b> CREATOR = new a();
    public ViewLayout A;
    public boolean B;
    int C;

    /* renamed from: z */
    public ViewLayout f44193z;

    /* compiled from: FileGridCompact.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* compiled from: FileGridCompact.java */
    /* renamed from: h6.b$b */
    /* loaded from: classes2.dex */
    public static class C0563b extends b.f<b> {

        /* renamed from: b */
        ImageView f44194b;

        /* renamed from: c */
        ImageView f44195c;

        /* renamed from: d */
        IconicsImageView f44196d;

        /* renamed from: e */
        public IconicsImageView f44197e;

        /* renamed from: f */
        View f44198f;

        /* renamed from: g */
        TextView f44199g;

        /* renamed from: h */
        TextView f44200h;

        /* renamed from: i */
        TextView f44201i;

        /* renamed from: j */
        RelativeLayout f44202j;

        /* renamed from: k */
        LinearLayout f44203k;

        /* renamed from: l */
        MaterialCardView f44204l;

        /* renamed from: m */
        MaterialCardView f44205m;

        /* renamed from: n */
        MaterialCardView f44206n;

        /* renamed from: o */
        IconicsImageView f44207o;

        /* renamed from: p */
        IconicsImageView f44208p;

        /* renamed from: q */
        LinearLayout f44209q;

        /* compiled from: FileGridCompact.java */
        /* renamed from: h6.b$b$a */
        /* loaded from: classes2.dex */
        public class a implements com.bumptech.glide.request.g<Drawable> {

            /* renamed from: a */
            final /* synthetic */ b f44210a;

            a(b bVar) {
                C0563b.this = r1;
                this.f44210a = bVar;
            }

            public /* synthetic */ void d(b bVar, float f10) {
                C0563b.this.g(bVar, f10);
            }

            @Override // com.bumptech.glide.request.g
            public boolean c(GlideException glideException, Object obj, q3.h<Drawable> hVar, boolean z10) {
                return false;
            }

            @Override // com.bumptech.glide.request.g
            /* renamed from: e */
            public boolean b(Drawable drawable, Object obj, q3.h<Drawable> hVar, DataSource dataSource, boolean z10) {
                b bVar = this.f44210a;
                if (bVar.B && bVar.f44193z == ViewLayout.FULL_PAGE) {
                    float intrinsicHeight = drawable.getIntrinsicHeight() / drawable.getIntrinsicWidth();
                    b bVar2 = this.f44210a;
                    if (bVar2.C == 0) {
                        C0563b.this.f44206n.post(new c(this, bVar2, intrinsicHeight));
                        return false;
                    }
                    return false;
                }
                return false;
            }
        }

        public C0563b(View view) {
            super(view);
            this.f44198f = view.findViewById(R.id.multi_selection_row_layout);
            this.f44194b = (ImageView) view.findViewById(R.id.thumbnail);
            this.f44195c = (ImageView) view.findViewById(R.id.lock_image_view);
            this.f44197e = (IconicsImageView) this.itemView.findViewById(R.id.properties);
            this.f44205m = (MaterialCardView) this.itemView.findViewById(R.id.file_grid_compact_id);
            this.f44206n = (MaterialCardView) this.itemView.findViewById(R.id.file_full_page_id);
            this.f44197e.setIcon(k2.a(CommunityMaterial.Icon.cmd_dots_horizontal));
            this.f44199g = (TextView) view.findViewById(R.id.text_first_line);
            this.f44200h = (TextView) view.findViewById(R.id.text_second_line_one);
            this.f44201i = (TextView) view.findViewById(R.id.text_second_line_two);
            this.f44196d = (IconicsImageView) view.findViewById(R.id.favourite_star);
            this.f44202j = (RelativeLayout) view.findViewById(R.id.top_header);
            this.f44203k = (LinearLayout) view.findViewById(R.id.yellow_color_linearlayout);
            this.f44204l = (MaterialCardView) view.findViewById(R.id.new_in_file_layout);
            this.f44207o = (IconicsImageView) view.findViewById(R.id.sync_icon);
            this.f44208p = (IconicsImageView) view.findViewById(R.id.note_icon);
            this.f44209q = (LinearLayout) view.findViewById(R.id.center_item);
        }

        private void e(b bVar) {
            if (bVar.C > 0 && bVar.f44193z == ViewLayout.FULL_PAGE) {
                ViewGroup.LayoutParams layoutParams = this.f44206n.getLayoutParams();
                layoutParams.height = bVar.C;
                this.f44206n.setLayoutParams(layoutParams);
            }
            com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).s(bVar.Q()).m0(w4.B0(bVar.Q())).V0(0.1f).K0(new a(bVar)).I0(this.f44194b);
        }

        private void f(float f10) {
            try {
                RecyclerView.p pVar = (RecyclerView.p) this.f44205m.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) pVar).height = (int) ((f10 * this.itemView.getContext().getResources().getDisplayMetrics().density) + 0.5f);
                this.f44205m.setLayoutParams(pVar);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        public void g(b bVar, float f10) {
            boolean z10;
            int i10;
            MaterialCardView materialCardView = this.f44206n;
            if (materialCardView != null) {
                int width = (int) (materialCardView.getWidth() * f10);
                int i11 = Resources.getSystem().getDisplayMetrics().heightPixels;
                if (com.cv.lufick.common.helper.c.d().getResources().getConfiguration().orientation == 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (width > i11 && !z10) {
                    i10 = i11;
                } else {
                    i10 = width;
                }
                if (width <= i11 * 1.5d) {
                    i11 = i10;
                }
                bVar.C = i11;
                ViewGroup.LayoutParams layoutParams = this.f44206n.getLayoutParams();
                if (layoutParams.height != i11) {
                    layoutParams.height = i11;
                    this.f44206n.setLayoutParams(layoutParams);
                }
            }
        }

        private void h(View view, int i10) {
            try {
                RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) pVar).height = (int) ((this.itemView.getContext().getResources().getDisplayMetrics().widthPixels / i10) * 1.5f);
                view.setLayoutParams(pVar);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        private void i(View view) {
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
        public void bindView(b bVar, List<Object> list) {
            int i10;
            int i11;
            if (!bVar.B && bVar.A == ViewLayout.GRID_VIEW_COMPAT) {
                f(185.0f);
            }
            ViewLayout viewLayout = bVar.f44193z;
            ViewLayout viewLayout2 = ViewLayout.GRID_VIEW_3X3;
            if (viewLayout == viewLayout2) {
                if (h6.a.j(this.itemView.getContext()) == 2) {
                    i11 = h6.a.c(this.itemView.getContext());
                } else {
                    i11 = 3;
                }
                h(this.f44205m, i11);
            } else if (viewLayout == ViewLayout.GRID_VIEW_4X4) {
                if (h6.a.j(this.itemView.getContext()) == 2) {
                    i10 = h6.a.c(this.itemView.getContext());
                } else {
                    i10 = 4;
                }
                h(this.f44205m, i10);
            }
            if (bVar.f13935m) {
                this.f44197e.setVisibility(8);
            } else {
                this.f44197e.setVisibility(0);
            }
            i(this.itemView);
            if (this.f44203k != null) {
                if (bVar.A()) {
                    this.f44203k.setVisibility(0);
                    this.f44203k.setBackgroundColor(Color.parseColor("#45BBDEFB"));
                } else {
                    this.f44203k.setVisibility(8);
                    this.f44203k.setBackgroundColor(Color.parseColor("#ffffff"));
                }
            } else if (this.f44202j != null) {
                if (bVar.A()) {
                    this.f44202j.setBackgroundColor(Color.parseColor("#45CDDC39"));
                } else {
                    this.f44202j.setBackgroundColor(Color.parseColor("#ffffff"));
                }
            }
            e(bVar);
            if (bVar.f13931i == ViewSourceMode.FAV) {
                com.cv.lufick.common.model.q p10 = com.cv.lufick.common.model.q.p(this.f44194b.getContext(), bVar.z());
                ImageView imageView = this.f44195c;
                k.k(p10, imageView, imageView, this.f44194b, true);
            }
            if (TextUtils.isEmpty(((com.cv.lufick.common.model.p) bVar).f13924b)) {
                this.f44199g.setText(String.valueOf(getBindingAdapterPosition() + 1));
            } else {
                this.f44199g.setText(((com.cv.lufick.common.model.p) bVar).f13924b);
            }
            if (bVar.isSelected()) {
                this.f44198f.setVisibility(0);
            } else {
                this.f44198f.setVisibility(8);
            }
            if (bVar.D() > 0) {
                this.f44204l.setVisibility(0);
            } else {
                this.f44204l.setVisibility(8);
            }
            x.b(this.f44196d, bVar.C());
            x.d(this.f44207o, bVar.g());
            x.c(this.f44208p, bVar.J());
            ViewLayout viewLayout3 = bVar.f44193z;
            if (viewLayout3 == ViewLayout.GRID_VIEW || viewLayout3 == viewLayout2 || viewLayout3 == ViewLayout.GRID_VIEW_4X4) {
                if (this.f44208p.getVisibility() != 0 && this.f44207o.getVisibility() != 0 && this.f44204l.getVisibility() != 0 && this.f44196d.getVisibility() != 0) {
                    this.f44209q.setVisibility(8);
                } else {
                    this.f44209q.setVisibility(0);
                }
            }
        }

        @Override // sg.b.f
        /* renamed from: j */
        public void unbindView(b bVar) {
            this.f44194b.setImageDrawable(null);
        }
    }

    public b() {
        this.f44193z = h6.a.i(com.cv.lufick.common.helper.c.d(), "IMAGE_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        this.A = h6.a.i(com.cv.lufick.common.helper.c.d(), "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        this.B = com.cv.lufick.common.helper.c.d().f().d("fav_file_view_mode", true);
        this.C = 0;
    }

    @Override // com.cv.lufick.common.model.p, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.cv.lufick.common.model.p, sg.l
    public int getLayoutRes() {
        if (this.f44193z == ViewLayout.FULL_PAGE && this.B) {
            return R.layout.file_full_page;
        }
        return R.layout.file_grid_compact;
    }

    @Override // com.cv.lufick.common.model.p, sg.l
    public int getType() {
        if (this.f44193z == ViewLayout.FULL_PAGE && this.B) {
            return R.id.file_full_page_id;
        }
        return R.id.file_grid_compact_id;
    }

    @Override // com.cv.lufick.common.model.p, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
    }

    @Override // com.cv.lufick.common.model.p, com.mikepenz.fastadapter.items.a
    /* renamed from: z0 */
    public C0563b getViewHolder(View view) {
        return new C0563b(view);
    }

    protected b(Parcel parcel) {
        super(parcel);
        this.f44193z = h6.a.i(com.cv.lufick.common.helper.c.d(), "IMAGE_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        this.A = h6.a.i(com.cv.lufick.common.helper.c.d(), "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        this.B = com.cv.lufick.common.helper.c.d().f().d("fav_file_view_mode", true);
        this.C = 0;
    }
}
