package i7;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.BlendTextureEnum;
import java.util.List;
import sg.b;
/* compiled from: BlendModesModel.java */
/* loaded from: classes2.dex */
public class c extends com.mikepenz.fastadapter.items.a<c, b> implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private int f44905a;

    /* renamed from: b  reason: collision with root package name */
    private BlendTextureEnum f44906b;

    /* compiled from: BlendModesModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: BlendModesModel.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<c> {

        /* renamed from: b  reason: collision with root package name */
        TextView f44907b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f44908c;

        public b(View view) {
            super(view);
            this.f44907b = (TextView) view.findViewById(R.id.label);
            this.f44908c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(c cVar, List<Object> list) {
            this.f44907b.setText(cVar.f44906b.getName());
            if (cVar.isSelected()) {
                this.f44908c.setImageDrawable(k2.i(cVar.f44906b.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30219c));
            } else {
                this.f44908c.setImageDrawable(k2.i(cVar.f44906b.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30222f));
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(c cVar) {
            this.f44907b.setText((CharSequence) null);
        }
    }

    public c(int i10, BlendTextureEnum blendTextureEnum) {
        this.f44905a = i10;
        this.f44906b = blendTextureEnum;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BlendTextureEnum g() {
        return this.f44906b;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_component_item;
    }

    @Override // sg.l
    public int getType() {
        return this.f44905a;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: h */
    public b getViewHolder(View view) {
        return new b(view);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        parcel.writeInt(this.f44905a);
        BlendTextureEnum blendTextureEnum = this.f44906b;
        if (blendTextureEnum == null) {
            ordinal = -1;
        } else {
            ordinal = blendTextureEnum.ordinal();
        }
        parcel.writeInt(ordinal);
    }

    protected c(Parcel parcel) {
        this.f44905a = parcel.readInt();
        int readInt = parcel.readInt();
        this.f44906b = readInt == -1 ? null : BlendTextureEnum.values()[readInt];
    }
}
