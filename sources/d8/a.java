package d8;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.editor.signature.enums.ModelEnum;
import java.util.List;
import sg.b;
/* compiled from: SignatureBottomModel.java */
/* loaded from: classes2.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, b> implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0503a();

    /* renamed from: a  reason: collision with root package name */
    public String f41394a;

    /* renamed from: b  reason: collision with root package name */
    public ModelEnum f41395b;

    /* renamed from: c  reason: collision with root package name */
    public hh.a f41396c;

    /* compiled from: SignatureBottomModel.java */
    /* renamed from: d8.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0503a implements Parcelable.Creator<a> {
        C0503a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(ModelEnum modelEnum) {
        this.f41395b = modelEnum;
        this.f41394a = modelEnum.getText();
        this.f41396c = modelEnum.getIcon();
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
        return R.layout.bottom_list;
    }

    @Override // sg.l
    public int getType() {
        return R.id.bottom_list_layout;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f41394a);
    }

    protected a(Parcel parcel) {
        this.f41394a = parcel.readString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: SignatureBottomModel.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f41397b;

        /* renamed from: c  reason: collision with root package name */
        TextView f41398c;

        public b(View view) {
            super(view);
            this.f41397b = (ImageView) view.findViewById(R.id.bottom_list_image);
            this.f41398c = (TextView) view.findViewById(R.id.bottom_list_text);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            this.f41398c.setText(aVar.f41394a);
            this.f41397b.setImageDrawable(new dh.c(this.f41398c.getContext(), aVar.f41396c).k(com.lufick.globalappsmodule.theme.b.f30222f));
            if (aVar.isSelected()) {
                this.f41398c.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                this.f41397b.setImageDrawable(new dh.c(this.f41398c.getContext(), aVar.f41396c).k(com.lufick.globalappsmodule.theme.b.f30219c));
                return;
            }
            this.f41398c.setTextColor(com.lufick.globalappsmodule.theme.b.f30221e);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
        }
    }
}
