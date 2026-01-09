package com.cv.lufick.common.model;

import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import sg.b;
/* compiled from: FontStyleModel.java */
/* loaded from: classes2.dex */
public class r extends com.mikepenz.fastadapter.items.a<r, b> implements Parcelable {
    public static final Parcelable.Creator<r> CREATOR = new a();
    @md.a

    /* renamed from: a  reason: collision with root package name */
    public String f13974a;

    /* renamed from: b  reason: collision with root package name */
    public String f13975b;

    /* compiled from: FontStyleModel.java */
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
    /* compiled from: FontStyleModel.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<r> {

        /* renamed from: b  reason: collision with root package name */
        TextView f13976b;

        /* renamed from: c  reason: collision with root package name */
        MaterialCardView f13977c;

        public b(View view) {
            super(view);
            this.f13977c = (MaterialCardView) view.findViewById(R.id.font_text_container);
            this.f13976b = (TextView) view.findViewById(R.id.text);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(r rVar, List<Object> list) {
            try {
                this.f13976b.setTypeface(rVar.f());
            } catch (Exception unused) {
            }
            this.f13976b.setText(rVar.f13975b);
            if (rVar.isSelected()) {
                this.f13977c.setStrokeWidth(q3.c(2));
            } else {
                this.f13977c.setStrokeWidth(0);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(r rVar) {
            this.f13976b.setText((CharSequence) null);
        }
    }

    public r() {
        this.f13975b = q3.e(R.string.abc);
        this.f13974a = "text_fonts/AAA_Helvetica.ttf";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Typeface f() {
        return com.cv.lufick.common.misc.k.a(this.f13974a);
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public b getViewHolder(View view) {
        return new b(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_list_item_font;
    }

    @Override // sg.l
    public int getType() {
        return R.id.font_text_container;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f13974a);
    }

    public r(String str) {
        this.f13975b = q3.e(R.string.abc);
        this.f13974a = str;
    }

    protected r(Parcel parcel) {
        this.f13974a = parcel.readString();
    }
}
