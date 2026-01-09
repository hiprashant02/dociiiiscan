package i7;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.TextSettingsOptionEnum;
import java.util.List;
import sg.b;
/* compiled from: TextSettingsModel.java */
/* loaded from: classes2.dex */
public class r extends com.mikepenz.fastadapter.items.a<r, b> implements Parcelable {
    public static final Parcelable.Creator<r> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public final TextSettingsOptionEnum f44978a;

    /* compiled from: TextSettingsModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<r> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public r createFromParcel(Parcel parcel) {
            return new r(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public r[] newArray(int i10) {
            return new r[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: TextSettingsModel.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<r> {

        /* renamed from: b  reason: collision with root package name */
        TextView f44979b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f44980c;

        public b(View view) {
            super(view);
            this.f44979b = (TextView) view.findViewById(R.id.label);
            this.f44980c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(r rVar, List<Object> list) {
            this.f44979b.setText(rVar.f44978a.getName());
            this.f44980c.setImageDrawable(k2.i(rVar.f44978a.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30222f));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(r rVar) {
            this.f44979b.setText((CharSequence) null);
        }
    }

    public r(TextSettingsOptionEnum textSettingsOptionEnum) {
        this.f44978a = textSettingsOptionEnum;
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
        if (obj != null && getClass() == obj.getClass() && super.equals(obj) && this.f44978a == ((r) obj).f44978a) {
            return true;
        }
        return false;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public b getViewHolder(View view) {
        return new b(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_component_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.contentHolder;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public int hashCode() {
        int i10;
        int hashCode = super.hashCode() * 31;
        TextSettingsOptionEnum textSettingsOptionEnum = this.f44978a;
        if (textSettingsOptionEnum != null) {
            i10 = textSettingsOptionEnum.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        TextSettingsOptionEnum textSettingsOptionEnum = this.f44978a;
        if (textSettingsOptionEnum == null) {
            ordinal = -1;
        } else {
            ordinal = textSettingsOptionEnum.ordinal();
        }
        parcel.writeInt(ordinal);
    }

    protected r(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f44978a = readInt == -1 ? null : TextSettingsOptionEnum.values()[readInt];
    }
}
