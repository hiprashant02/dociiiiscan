package com.cv.lufick.common.model;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.m3;
import com.cv.lufick.common.helper.q2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: BucketDataModel.java */
/* loaded from: classes2.dex */
public class e extends com.mikepenz.fastadapter.items.a<e, b> implements com.cv.lufick.common.misc.a, bh.a, q2, Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public ViewLayout f13823a;

    /* renamed from: b  reason: collision with root package name */
    private long f13824b;

    /* renamed from: c  reason: collision with root package name */
    private long f13825c;

    /* renamed from: d  reason: collision with root package name */
    private String f13826d;

    /* renamed from: e  reason: collision with root package name */
    private String f13827e;

    /* renamed from: f  reason: collision with root package name */
    private String f13828f;

    /* renamed from: g  reason: collision with root package name */
    private int f13829g;

    /* renamed from: h  reason: collision with root package name */
    private String f13830h;

    /* renamed from: i  reason: collision with root package name */
    private String f13831i;

    /* renamed from: j  reason: collision with root package name */
    private int f13832j;

    /* renamed from: k  reason: collision with root package name */
    private String f13833k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f13834l;

    /* renamed from: m  reason: collision with root package name */
    int f13835m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f13836n;

    /* compiled from: BucketDataModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<e> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e() {
        this.f13834l = false;
        this.f13836n = false;
        this.f13823a = h6.a.i(com.cv.lufick.common.helper.c.d(), "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
    }

    public void A(String str) {
        if (TextUtils.equals("null", str)) {
            this.f13833k = null;
        } else {
            this.f13833k = str;
        }
    }

    public void B(long j10) {
        this.f13824b = j10;
    }

    public void C(String str) {
        this.f13828f = str;
    }

    public void D(int i10) {
        this.f13832j = i10;
    }

    public void E(int i10) {
        this.f13829g = i10;
    }

    public void F(String str) {
        this.f13827e = str;
    }

    public void G(String str) {
        this.f13826d = str;
    }

    public void H(long j10) {
        this.f13825c = j10;
    }

    public void I(int i10) {
        this.f13835m = i10;
    }

    @Override // com.cv.lufick.common.helper.q2
    public long a() {
        return this.f13824b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.cv.lufick.common.helper.q2
    public boolean e() {
        if (this.f13832j == 1) {
            return true;
        }
        return false;
    }

    @Override // sg.l
    public int getLayoutRes() {
        if (this.f13834l) {
            return R.layout.bucket_list;
        }
        ViewLayout viewLayout = this.f13823a;
        if (viewLayout == ViewLayout.GRID_VIEW) {
            return R.layout.bucket_grid;
        }
        if (viewLayout == ViewLayout.GRID_VIEW_COMPAT) {
            return R.layout.bucket_grid_compact;
        }
        if (viewLayout == ViewLayout.LIST_VIEW_COMPACT) {
            return R.layout.bucket_list_compact;
        }
        ViewLayout viewLayout2 = ViewLayout.LIST_VIEW_COMPACT;
        return R.layout.bucket_list;
    }

    @Override // sg.l
    public int getType() {
        if (this.f13834l) {
            return R.id.bucket_list;
        }
        ViewLayout viewLayout = this.f13823a;
        if (viewLayout == ViewLayout.GRID_VIEW) {
            return R.id.bucket_grid;
        }
        if (viewLayout != ViewLayout.GRID_VIEW_COMPAT && viewLayout != ViewLayout.GRID_VIEW_3X3) {
            if (viewLayout == ViewLayout.LIST_VIEW_COMPACT) {
                return R.id.bucket_list_compact;
            }
            ViewLayout viewLayout2 = ViewLayout.LIST_VIEW_COMPACT;
            return R.id.bucket_list;
        }
        return R.id.bucket_grid_compact;
    }

    public String h() {
        return this.f13833k;
    }

    public long i() {
        return this.f13824b;
    }

    @Override // bh.a
    public boolean isDraggable() {
        return true;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isSelectable() {
        return false;
    }

    public String j() {
        return this.f13828f;
    }

    public int l() {
        return this.f13829g;
    }

    public String m() {
        return this.f13827e;
    }

    public String n() {
        return this.f13826d;
    }

    public long o() {
        return this.f13825c;
    }

    public int p() {
        return this.f13835m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f13824b);
        parcel.writeLong(this.f13825c);
        parcel.writeString(this.f13826d);
        parcel.writeString(this.f13827e);
        parcel.writeString(this.f13828f);
        parcel.writeInt(this.f13829g);
        parcel.writeString(this.f13830h);
        parcel.writeString(this.f13831i);
        parcel.writeInt(this.f13832j);
        parcel.writeString(this.f13833k);
        parcel.writeByte(this.f13834l ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f13835m);
        parcel.writeByte(this.f13836n ? (byte) 1 : (byte) 0);
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: z */
    public b getViewHolder(View view) {
        return new b(view);
    }

    protected e(Parcel parcel) {
        this.f13834l = false;
        this.f13836n = false;
        this.f13824b = parcel.readLong();
        this.f13825c = parcel.readLong();
        this.f13826d = parcel.readString();
        this.f13827e = parcel.readString();
        this.f13828f = parcel.readString();
        this.f13829g = parcel.readInt();
        this.f13830h = parcel.readString();
        this.f13831i = parcel.readString();
        this.f13832j = parcel.readInt();
        this.f13833k = parcel.readString();
        this.f13834l = parcel.readByte() != 0;
        this.f13835m = parcel.readInt();
        this.f13836n = parcel.readByte() != 0;
    }

    /* compiled from: BucketDataModel.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<e> {

        /* renamed from: b  reason: collision with root package name */
        public ViewLayout f13837b;

        /* renamed from: c  reason: collision with root package name */
        public ImageView f13838c;

        /* renamed from: d  reason: collision with root package name */
        public IconicsImageView f13839d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f13840e;

        /* renamed from: f  reason: collision with root package name */
        public TextView f13841f;

        /* renamed from: g  reason: collision with root package name */
        public TextView f13842g;

        /* renamed from: h  reason: collision with root package name */
        MaterialCardView f13843h;

        /* renamed from: i  reason: collision with root package name */
        public ImageView f13844i;

        public b(View view) {
            super(view);
            this.f13837b = h6.a.i(com.cv.lufick.common.helper.c.d(), "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
            this.f13838c = (ImageView) view.findViewById(R.id.bucket_picture_icon);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.bucket_properties);
            this.f13839d = iconicsImageView;
            ViewLayout viewLayout = this.f13837b;
            if (viewLayout != ViewLayout.LIST_VIEW_COMPACT && viewLayout != ViewLayout.LIST_VIEW) {
                iconicsImageView.setIcon(k2.q(CommunityMaterial.Icon.cmd_dots_horizontal).m(R.color.white));
            } else {
                iconicsImageView.setIcon(k2.q(CommunityMaterial.Icon.cmd_dots_horizontal).k(com.lufick.globalappsmodule.theme.b.f30222f));
            }
            this.f13840e = (TextView) view.findViewById(R.id.bucket_firstline);
            this.f13841f = (TextView) view.findViewById(R.id.bucket_date);
            this.f13842g = (TextView) view.findViewById(R.id.bucket_secondLine);
            this.f13843h = (MaterialCardView) view.findViewById(R.id.new_in_file_layout);
            this.f13844i = (ImageView) view.findViewById(R.id.lock_image_view);
            MaterialCardView materialCardView = this.f13843h;
            if (materialCardView != null) {
                materialCardView.setVisibility(8);
            }
        }

        private void d(e eVar) {
            CommunityMaterial.Icon2 icon2;
            if (this.f13844i == null) {
                return;
            }
            if (m3.i(eVar)) {
                this.f13844i.setVisibility(0);
                if (m3.f(eVar.i())) {
                    icon2 = CommunityMaterial.Icon2.cmd_lock_open_outline;
                } else {
                    icon2 = CommunityMaterial.Icon2.cmd_lock;
                }
                this.f13844i.setImageDrawable(new dh.c(com.cv.lufick.common.helper.c.d()).v(icon2).k(q3.b(R.color.white)).D(4).L(24));
                return;
            }
            this.f13844i.setVisibility(8);
        }

        private void e(e eVar) {
            if (eVar.f13836n) {
                this.f13839d.setVisibility(8);
            } else {
                this.f13839d.setVisibility(0);
            }
        }

        private void f() {
            int i10;
            int r02 = h6.h.r0(this.itemView.getContext(), R.attr.colorSurface);
            MaterialCardView materialCardView = (MaterialCardView) this.itemView;
            if (r2.a.g(r02)) {
                i10 = 3;
            } else {
                i10 = 1;
            }
            materialCardView.setStrokeWidth(i10);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(e eVar, List<Object> list) {
            this.f13840e.setText(eVar.n());
            f();
            ViewLayout viewLayout = eVar.f13823a;
            if (viewLayout != ViewLayout.LIST_VIEW_COMPACT && viewLayout != ViewLayout.LIST_VIEW) {
                TextView textView = this.f13841f;
                if (textView != null) {
                    textView.setText(w4.w0(eVar.f13828f));
                }
                this.f13838c.setImageDrawable(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon2.cmd_folder).k(h6.k.b(eVar)).u(this.f13838c).J(2.0f, 1.0f, 1.0f, Color.argb(110, 0, 0, 0)).D(8).L(62));
            } else {
                this.f13838c.setImageDrawable(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon2.cmd_folder).k(h6.k.b(eVar)).u(this.f13838c).J(2.0f, 1.0f, 1.0f, Color.argb(110, 0, 0, 0)).D(10).L(62));
                TextView textView2 = this.f13841f;
                if (textView2 != null) {
                    textView2.setText(w4.w0(eVar.f13828f));
                }
            }
            k Z0 = CVDatabaseHandler.c2().Z0(new n6.c(eVar.f13824b, 0));
            this.f13842g.setText(String.valueOf(Z0.f13895a + CVDatabaseHandler.c2().C1(new n6.a(eVar.f13824b, 0))));
            MaterialCardView materialCardView = this.f13843h;
            if (materialCardView != null) {
                if (Z0.f13896b > 0) {
                    materialCardView.setVisibility(0);
                } else {
                    materialCardView.setVisibility(8);
                }
            }
            d(eVar);
            e(eVar);
        }

        @Override // sg.b.f
        /* renamed from: g */
        public void unbindView(e eVar) {
        }
    }
}
