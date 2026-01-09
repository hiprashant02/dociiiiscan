package h6;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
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
/* compiled from: FolderListCompact.java */
/* loaded from: classes2.dex */
public class h extends com.cv.lufick.common.model.q {
    public static final Parcelable.Creator<h> CREATOR = new a();
    public ViewLayout B;
    private e C;

    /* compiled from: FolderListCompact.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<h> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public h[] newArray(int i10) {
            return new h[i10];
        }
    }

    public h() {
        this.B = h6.a.i(com.cv.lufick.common.helper.c.d(), "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
    }

    public static int r0(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return androidx.core.content.b.getColor(context, typedValue.resourceId);
    }

    @Override // com.cv.lufick.common.model.q, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.cv.lufick.common.model.q, sg.l
    public int getLayoutRes() {
        if (this.B == ViewLayout.LIST_VIEW_COMPACT) {
            return R.layout.folder_list_compact;
        }
        ViewLayout viewLayout = ViewLayout.LIST_VIEW_COMPACT;
        return R.layout.folder_list_normal;
    }

    @Override // com.cv.lufick.common.model.q, sg.l
    public int getType() {
        if (this.B == ViewLayout.LIST_VIEW_COMPACT) {
            return R.id.folder_list_compact_id;
        }
        ViewLayout viewLayout = ViewLayout.LIST_VIEW_COMPACT;
        return R.id.folder_list_normal_id;
    }

    @Override // com.cv.lufick.common.model.q, com.mikepenz.fastadapter.items.a
    /* renamed from: t0 */
    public b getViewHolder(View view) {
        return new b(view);
    }

    @Override // com.cv.lufick.common.model.q, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
    }

    protected h(Parcel parcel) {
        super(parcel);
    }

    /* compiled from: FolderListCompact.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<h> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f44251b;

        /* renamed from: c  reason: collision with root package name */
        IconicsImageView f44252c;

        /* renamed from: d  reason: collision with root package name */
        IconicsImageView f44253d;

        /* renamed from: e  reason: collision with root package name */
        public IconicsImageView f44254e;

        /* renamed from: f  reason: collision with root package name */
        View f44255f;

        /* renamed from: g  reason: collision with root package name */
        View f44256g;

        /* renamed from: h  reason: collision with root package name */
        TextView f44257h;

        /* renamed from: i  reason: collision with root package name */
        TextView f44258i;

        /* renamed from: j  reason: collision with root package name */
        TextView f44259j;

        /* renamed from: k  reason: collision with root package name */
        MaterialCardView f44260k;

        /* renamed from: l  reason: collision with root package name */
        ImageView f44261l;

        /* renamed from: m  reason: collision with root package name */
        ImageView f44262m;

        /* renamed from: n  reason: collision with root package name */
        public View f44263n;

        /* renamed from: o  reason: collision with root package name */
        IconicsImageView f44264o;

        /* renamed from: p  reason: collision with root package name */
        MaterialCardView f44265p;

        /* renamed from: q  reason: collision with root package name */
        final ColorStateList f44266q;

        public b(View view) {
            super(view);
            this.f44251b = (ImageView) view.findViewById(R.id.thumbnail);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.properties);
            this.f44254e = iconicsImageView;
            iconicsImageView.setIcon(k2.q(CommunityMaterial.Icon.cmd_dots_horizontal).k(com.lufick.globalappsmodule.theme.b.f30222f));
            this.f44257h = (TextView) view.findViewById(R.id.text_first_line);
            this.f44258i = (TextView) view.findViewById(R.id.text_second_line_one);
            this.f44259j = (TextView) view.findViewById(R.id.text_second_line_two);
            this.f44256g = view.findViewById(R.id.second_text_lin);
            this.f44255f = view.findViewById(R.id.multi_selection_row_layout);
            this.f44252c = (IconicsImageView) view.findViewById(R.id.favourite_star);
            this.f44253d = (IconicsImageView) view.findViewById(R.id.document_type_image);
            this.f44260k = (MaterialCardView) view.findViewById(R.id.new_in_file_layout);
            this.f44261l = (ImageView) view.findViewById(R.id.lock_image_view);
            this.f44262m = (ImageView) view.findViewById(R.id.unlock_image_view);
            this.f44263n = view.findViewById(R.id.disabled_view);
            this.f44264o = (IconicsImageView) view.findViewById(R.id.sync_icon);
            this.f44265p = (MaterialCardView) view.findViewById(view.getId());
            this.f44266q = ((MaterialCardView) this.itemView).getCardBackgroundColor();
        }

        public static void e(com.cv.lufick.common.model.q qVar, ColorStateList colorStateList, View view, long j10) {
            if (view instanceof MaterialCardView) {
                ((MaterialCardView) view).setCardBackgroundColor(q3.b(R.color.blue_100));
                new Handler(Looper.getMainLooper()).postDelayed(new i(view, colorStateList, qVar), j10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void f(View view, ColorStateList colorStateList, com.cv.lufick.common.model.q qVar) {
            h(view, colorStateList);
            com.cv.lufick.common.model.q.A.remove(Long.valueOf(qVar.A()));
        }

        private void g(h hVar) {
            this.f44253d.setImageDrawable(k.c(hVar, false));
        }

        public static void h(View view, ColorStateList colorStateList) {
            int i10;
            int r02 = h.r0(view.getContext(), R.attr.colorSurface);
            MaterialCardView materialCardView = (MaterialCardView) view;
            materialCardView.setCardBackgroundColor(colorStateList);
            if (r2.a.g(r02)) {
                i10 = 3;
            } else {
                i10 = 1;
            }
            materialCardView.setStrokeWidth(i10);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void bindView(h hVar, List<Object> list) {
            boolean z10;
            Boolean bool;
            if (hVar.f13973z == null) {
                if (hVar.B() == 1) {
                    hVar.f13973z = Boolean.TRUE;
                } else {
                    hVar.f13973z = Boolean.valueOf(com.cv.lufick.common.model.q.K(hVar.g()));
                }
            }
            g(hVar);
            if (com.cv.lufick.common.model.q.A.contains(Long.valueOf(hVar.A()))) {
                e(hVar, this.f44266q, this.itemView, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
            } else {
                h(this.itemView, this.f44266q);
            }
            if (hVar.C == null) {
                hVar.C = k.d(new com.cv.lufick.common.db.a(hVar.A(), Boolean.FALSE));
            }
            if (hVar.G() == null || hVar.G().isEmpty()) {
                hVar.k0(hVar.C.b());
            }
            k.m(hVar, this.f44251b, 0);
            if (hVar.f13972y != ViewSourceMode.FAV && s6.a.f52285a.f13850a == 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            k.k(hVar, this.f44261l, this.f44262m, this.f44251b, z10);
            k.l(hVar, this.f44254e);
            this.f44257h.setText(hVar.o());
            this.f44258i.setText(w4.w0(hVar.j()));
            hVar.O(hVar, hVar.C, this.f44259j, this.f44256g);
            if (hVar.C.f44232d > 0) {
                this.f44260k.setVisibility(0);
            } else if (hVar.E() == 1) {
                this.f44260k.setVisibility(0);
            } else {
                this.f44260k.setVisibility(8);
            }
            if (hVar.isSelected()) {
                this.f44255f.setVisibility(0);
            } else {
                this.f44255f.setVisibility(8);
            }
            if (!hVar.f13963p && ((bool = hVar.f13973z) == null || !bool.booleanValue())) {
                this.f44263n.setVisibility(8);
            } else {
                this.f44263n.setVisibility(0);
            }
            x.b(this.f44252c, hVar.z());
            x.a(this.f44264o, hVar.C, hVar);
        }

        @Override // sg.b.f
        /* renamed from: i */
        public void unbindView(h hVar) {
        }
    }
}
