package i7;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.List;
import sg.b;
/* compiled from: ImageTextureModel.java */
/* loaded from: classes2.dex */
public class m extends com.mikepenz.fastadapter.items.a<m, b> implements Parcelable {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public int f44967a;

    /* compiled from: ImageTextureModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<m> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public m[] newArray(int i10) {
            return new m[i10];
        }
    }

    public m() {
        this.f44967a = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public b getViewHolder(View view) {
        return new b(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_texture_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.contentHolder;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f44967a);
    }

    public m(int i10) {
        this.f44967a = i10;
    }

    protected m(Parcel parcel) {
        this.f44967a = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: ImageTextureModel.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<m> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f44968b;

        public b(View view) {
            super(view);
            this.f44968b = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(m mVar, List<Object> list) {
            int i10 = mVar.f44967a;
            if (i10 == -1) {
                this.f44968b.setImageDrawable(k2.i(CommunityMaterial.Icon.cmd_do_not_disturb));
            } else {
                this.f44968b.setImageResource(i10);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(m mVar) {
        }
    }
}
