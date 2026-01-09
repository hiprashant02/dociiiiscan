package h6;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.ViewSourceMode;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.io.File;
import java.util.List;
import sg.b;
/* compiled from: FileListCompact.java */
/* loaded from: classes2.dex */
public class d extends com.cv.lufick.common.model.p {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* compiled from: FileListCompact.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<d> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public d() {
    }

    @Override // com.cv.lufick.common.model.p, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.cv.lufick.common.model.p, sg.l
    public int getLayoutRes() {
        return R.layout.file_list_compact;
    }

    @Override // com.cv.lufick.common.model.p, sg.l
    public int getType() {
        return R.id.file_details_container;
    }

    @Override // com.cv.lufick.common.model.p, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
    }

    @Override // com.cv.lufick.common.model.p, com.mikepenz.fastadapter.items.a
    /* renamed from: z0 */
    public b getViewHolder(View view) {
        return new b(view);
    }

    protected d(Parcel parcel) {
        super(parcel);
    }

    /* compiled from: FileListCompact.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<d> {

        /* renamed from: b  reason: collision with root package name */
        ViewDataBinding f44215b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f44216c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f44217d;

        /* renamed from: e  reason: collision with root package name */
        IconicsImageView f44218e;

        /* renamed from: f  reason: collision with root package name */
        public IconicsImageView f44219f;

        /* renamed from: g  reason: collision with root package name */
        View f44220g;

        /* renamed from: h  reason: collision with root package name */
        TextView f44221h;

        /* renamed from: i  reason: collision with root package name */
        TextView f44222i;

        /* renamed from: j  reason: collision with root package name */
        TextView f44223j;

        /* renamed from: k  reason: collision with root package name */
        RelativeLayout f44224k;

        /* renamed from: l  reason: collision with root package name */
        MaterialCardView f44225l;

        /* renamed from: m  reason: collision with root package name */
        MaterialCardView f44226m;

        /* renamed from: n  reason: collision with root package name */
        IconicsImageView f44227n;

        /* renamed from: o  reason: collision with root package name */
        IconicsImageView f44228o;

        public b(View view) {
            super(view);
            this.f44215b = androidx.databinding.f.a(view);
            this.f44216c = (ImageView) view.findViewById(R.id.thumbnail);
            this.f44217d = (ImageView) view.findViewById(R.id.lock_image_view);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.properties);
            this.f44219f = iconicsImageView;
            iconicsImageView.setIcon(k2.q(CommunityMaterial.Icon.cmd_dots_horizontal).k(com.lufick.globalappsmodule.theme.b.f30222f));
            this.f44221h = (TextView) view.findViewById(R.id.text_first_line);
            this.f44222i = (TextView) view.findViewById(R.id.text_second_line_one);
            this.f44223j = (TextView) view.findViewById(R.id.text_second_line_two);
            this.f44220g = view.findViewById(R.id.multi_selection_row_layout);
            this.f44218e = (IconicsImageView) view.findViewById(R.id.favourite_star);
            this.f44224k = (RelativeLayout) view.findViewById(R.id.top_header);
            this.f44225l = (MaterialCardView) view.findViewById(R.id.file_details_container);
            this.f44226m = (MaterialCardView) view.findViewById(R.id.new_in_file_layout);
            this.f44227n = (IconicsImageView) view.findViewById(R.id.sync_icon);
            this.f44228o = (IconicsImageView) view.findViewById(R.id.note_icon);
        }

        private void d(View view) {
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
        /* renamed from: c */
        public void bindView(d dVar, List<Object> list) {
            String valueOf;
            MaterialCardView materialCardView;
            if (dVar.f13935m) {
                this.f44219f.setVisibility(8);
            } else {
                this.f44219f.setVisibility(0);
            }
            if (dVar.A() && (materialCardView = this.f44225l) != null) {
                materialCardView.setCardBackgroundColor(q3.b(R.color.blue_100));
            } else {
                MaterialCardView materialCardView2 = this.f44225l;
                if (materialCardView2 != null) {
                    materialCardView2.setCardBackgroundColor(com.lufick.globalappsmodule.theme.b.f30225i);
                }
            }
            d(this.itemView);
            File Q = dVar.Q();
            if (Q != null) {
                com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).s(Q).m0(w4.B0(Q)).I0(this.f44216c);
                this.f44223j.setText(Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), Q.length()));
                if (dVar.f13931i == ViewSourceMode.FAV) {
                    com.cv.lufick.common.model.q p10 = com.cv.lufick.common.model.q.p(this.f44216c.getContext(), dVar.z());
                    ImageView imageView = this.f44217d;
                    k.k(p10, imageView, imageView, this.f44216c, true);
                }
            } else {
                this.f44216c.setImageDrawable(k2.u(CommunityMaterial.Icon2.cmd_folder, R.color.colorPrimary, 48));
            }
            if (TextUtils.isEmpty(((com.cv.lufick.common.model.p) dVar).f13924b)) {
                if (dVar.f13935m) {
                    valueOf = String.valueOf(getAdapterPosition());
                } else {
                    valueOf = String.valueOf(getAdapterPosition() + 1);
                }
                this.f44221h.setText(valueOf);
            } else {
                this.f44221h.setText(((com.cv.lufick.common.model.p) dVar).f13924b);
            }
            this.f44222i.setText(w4.w0(dVar.j()));
            if (dVar.isSelected()) {
                this.f44220g.setVisibility(0);
            } else {
                this.f44220g.setVisibility(8);
            }
            if (dVar.D() > 0) {
                this.f44226m.setVisibility(0);
            } else {
                this.f44226m.setVisibility(8);
            }
            x.b(this.f44218e, dVar.C());
            x.d(this.f44227n, dVar.g());
            x.c(this.f44228o, dVar.J());
            this.f44215b.i();
        }

        @Override // sg.b.f
        /* renamed from: e */
        public void unbindView(d dVar) {
        }
    }
}
