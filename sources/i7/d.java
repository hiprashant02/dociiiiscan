package i7;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.BlendTextureEnum;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.List;
import sg.b;
/* compiled from: BlendTextureModel.java */
/* loaded from: classes2.dex */
public class d extends com.mikepenz.fastadapter.items.a<d, b> implements Parcelable {

    /* renamed from: a  reason: collision with root package name */
    int f44910a;

    /* renamed from: b  reason: collision with root package name */
    float f44911b;

    /* renamed from: c  reason: collision with root package name */
    BlendTextureEnum f44912c;

    /* renamed from: d  reason: collision with root package name */
    int f44913d;

    /* renamed from: e  reason: collision with root package name */
    String f44914e;

    /* renamed from: f  reason: collision with root package name */
    public static d f44909f = new d(-1, q3.e(R.string.none), -1, BlendTextureEnum.NORMAL, 1.0f);
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* compiled from: BlendTextureModel.java */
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

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: BlendTextureModel.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<d> {

        /* renamed from: b  reason: collision with root package name */
        TextView f44915b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f44916c;

        public b(View view) {
            super(view);
            this.f44915b = (TextView) view.findViewById(R.id.label);
            this.f44916c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(d dVar, List<Object> list) {
            this.f44915b.setText(dVar.f44914e);
            if (dVar.f44913d == -1) {
                this.f44916c.setImageDrawable(k2.i(CommunityMaterial.Icon.cmd_do_not_disturb));
            } else {
                com.bumptech.glide.b.u(this.itemView.getContext()).t(Integer.valueOf(dVar.f44913d)).I0(this.f44916c);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(d dVar) {
            this.f44915b.setText((CharSequence) null);
        }
    }

    public d(int i10, String str, int i11, BlendTextureEnum blendTextureEnum, float f10) {
        this.f44910a = i10;
        this.f44914e = str;
        this.f44913d = i11;
        this.f44912c = blendTextureEnum;
        this.f44911b = f10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f44910a == dVar.f44910a && this.f44912c == dVar.f44912c) {
            return true;
        }
        return false;
    }

    public BlendTextureEnum f() {
        return this.f44912c;
    }

    public int g() {
        return this.f44913d;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_filter_item;
    }

    @Override // sg.l
    public int getType() {
        return this.f44910a;
    }

    public float h() {
        return this.f44911b;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public int hashCode() {
        int i10;
        int hashCode = ((super.hashCode() * 31) + this.f44910a) * 31;
        BlendTextureEnum blendTextureEnum = this.f44912c;
        if (blendTextureEnum != null) {
            i10 = blendTextureEnum.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: i */
    public b getViewHolder(View view) {
        return new b(view);
    }

    public void j(BlendTextureEnum blendTextureEnum) {
        this.f44912c = blendTextureEnum;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        parcel.writeInt(this.f44910a);
        parcel.writeFloat(this.f44911b);
        BlendTextureEnum blendTextureEnum = this.f44912c;
        if (blendTextureEnum == null) {
            ordinal = -1;
        } else {
            ordinal = blendTextureEnum.ordinal();
        }
        parcel.writeInt(ordinal);
        parcel.writeInt(this.f44913d);
        parcel.writeString(this.f44914e);
    }

    public d() {
    }

    public d(int i10, int i11, BlendTextureEnum blendTextureEnum, float f10) {
        this(i10, w4.g0(i10), i11, blendTextureEnum, f10);
    }

    protected d(Parcel parcel) {
        this.f44910a = parcel.readInt();
        this.f44911b = parcel.readFloat();
        int readInt = parcel.readInt();
        this.f44912c = readInt == -1 ? null : BlendTextureEnum.values()[readInt];
        this.f44913d = parcel.readInt();
        this.f44914e = parcel.readString();
    }
}
