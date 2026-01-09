package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.inter.StickerConfigInterface;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler.ImgInputSrc;
import java.io.File;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class StickerModel extends com.mikepenz.fastadapter.items.a<StickerModel, b> implements StickerConfigInterface {
    public static final Parcelable.Creator<StickerModel> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    int f14114a;

    /* renamed from: b  reason: collision with root package name */
    int f14115b;

    /* renamed from: c  reason: collision with root package name */
    ImgInputSrc f14116c;

    /* renamed from: d  reason: collision with root package name */
    OPTION_MODE f14117d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f14118e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f14119f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f14120g;

    /* loaded from: classes2.dex */
    public enum OPTION_MODE {
        NON_OPTIONS,
        INK_STICKER,
        TINT_STICKER,
        ADJUSTMENT_OPTIONS
    }

    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<StickerModel> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public StickerModel createFromParcel(Parcel parcel) {
            return new StickerModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public StickerModel[] newArray(int i10) {
            return new StickerModel[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static class b extends b.f<StickerModel> {

        /* renamed from: b  reason: collision with root package name */
        TextView f14121b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f14122c;

        public b(View view) {
            super(view);
            this.f14121b = (TextView) view.findViewById(R.id.label);
            this.f14122c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(StickerModel stickerModel, List<Object> list) {
            this.f14121b.setVisibility(8);
            ImageView imageView = this.f14122c;
            imageView.setImageDrawable(g.a.b(imageView.getContext(), stickerModel.f14115b));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(StickerModel stickerModel) {
            this.f14121b.setText((CharSequence) null);
        }
    }

    public StickerModel(File file) {
        this.f14118e = true;
        this.f14119f = true;
        this.f14120g = false;
        this.f14116c = ImgInputSrc.e(file);
        this.f14117d = OPTION_MODE.NON_OPTIONS;
        if (w4.s(file.getPath(), "pr_sticker")) {
            this.f14120g = true;
        }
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
        StickerModel stickerModel = (StickerModel) obj;
        if (this.f14114a != stickerModel.f14114a || this.f14115b != stickerModel.f14115b) {
            return false;
        }
        ImgInputSrc imgInputSrc = this.f14116c;
        if (imgInputSrc == null ? stickerModel.f14116c != null : !imgInputSrc.equals(stickerModel.f14116c)) {
            return false;
        }
        if (this.f14117d == stickerModel.f14117d) {
            return true;
        }
        return false;
    }

    public ImgInputSrc f() {
        return this.f14116c;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public b getViewHolder(View view) {
        return new b(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_item_sticker;
    }

    @Override // sg.l
    public int getType() {
        return R.id.contentHolder;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public int hashCode() {
        int i10;
        int hashCode = ((((super.hashCode() * 31) + this.f14114a) * 31) + this.f14115b) * 31;
        ImgInputSrc imgInputSrc = this.f14116c;
        int i11 = 0;
        if (imgInputSrc != null) {
            i10 = imgInputSrc.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = (hashCode + i10) * 31;
        OPTION_MODE option_mode = this.f14117d;
        if (option_mode != null) {
            i11 = option_mode.hashCode();
        }
        return i12 + i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        parcel.writeInt(this.f14114a);
        parcel.writeInt(this.f14115b);
        parcel.writeParcelable(this.f14116c, i10);
        OPTION_MODE option_mode = this.f14117d;
        if (option_mode == null) {
            ordinal = -1;
        } else {
            ordinal = option_mode.ordinal();
        }
        parcel.writeInt(ordinal);
    }

    public StickerModel() {
        this.f14118e = true;
        this.f14119f = true;
        this.f14120g = false;
        this.f14117d = OPTION_MODE.NON_OPTIONS;
    }

    public StickerModel(int i10, int i11, OPTION_MODE option_mode) {
        this.f14118e = true;
        this.f14119f = true;
        this.f14120g = false;
        this.f14115b = i11;
        this.f14114a = i10;
        this.f14116c = ImgInputSrc.a(i11);
        this.f14117d = option_mode;
    }

    protected StickerModel(Parcel parcel) {
        this.f14118e = true;
        this.f14119f = true;
        this.f14120g = false;
        this.f14114a = parcel.readInt();
        this.f14115b = parcel.readInt();
        this.f14116c = (ImgInputSrc) parcel.readParcelable(ImgInputSrc.class.getClassLoader());
        int readInt = parcel.readInt();
        this.f14117d = readInt == -1 ? null : OPTION_MODE.values()[readInt];
    }
}
