package q7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q1;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.FilterCategoryEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l;
import java.util.List;
import l7.i;
import sg.b;
/* compiled from: FastImageFilter.java */
/* loaded from: classes2.dex */
public abstract class b extends com.mikepenz.fastadapter.items.a<b, a> implements Parcelable {

    /* renamed from: a  reason: collision with root package name */
    public FilterCategoryEnum f50956a;

    /* renamed from: b  reason: collision with root package name */
    public String f50957b;

    /* renamed from: c  reason: collision with root package name */
    public int f50958c;

    public b(int i10, String str, FilterCategoryEnum filterCategoryEnum) {
        this.f50958c = i10;
        this.f50957b = str;
        this.f50956a = filterCategoryEnum;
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
        b bVar = (b) obj;
        if (this.f50958c != bVar.f50958c || this.f50956a != bVar.f50956a) {
            return false;
        }
        String str = this.f50957b;
        String str2 = bVar.f50957b;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public abstract Bitmap f(int i10);

    public Bitmap g(int i10) {
        Resources e10 = com.cv.lufick.common.helper.c.e();
        Bitmap p10 = l.p();
        if (p10 == null) {
            p10 = q1.d(e10, R.drawable.default_image);
        }
        if (p10 != null) {
            return p10;
        }
        throw new RuntimeException("Not able to load Preview image for filter");
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_filter_item;
    }

    @Override // sg.l
    public int getType() {
        return this.f50958c;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: h */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // com.mikepenz.fastadapter.items.a
    public int hashCode() {
        int i10;
        int hashCode = super.hashCode() * 31;
        FilterCategoryEnum filterCategoryEnum = this.f50956a;
        int i11 = 0;
        if (filterCategoryEnum != null) {
            i10 = filterCategoryEnum.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = (hashCode + i10) * 31;
        String str = this.f50957b;
        if (str != null) {
            i11 = str.hashCode();
        }
        return ((i12 + i11) * 31) + this.f50958c;
    }

    public boolean i() {
        if (f(100) != null) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        FilterCategoryEnum filterCategoryEnum = this.f50956a;
        if (filterCategoryEnum == null) {
            ordinal = -1;
        } else {
            ordinal = filterCategoryEnum.ordinal();
        }
        parcel.writeInt(ordinal);
        parcel.writeString(this.f50957b);
        parcel.writeInt(this.f50958c);
    }

    public b(int i10, String str) {
        this.f50958c = i10;
        this.f50957b = str;
        this.f50956a = FilterCategoryEnum.NORMAL;
    }

    public b() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f50956a = readInt == -1 ? null : FilterCategoryEnum.values()[readInt];
        this.f50957b = parcel.readString();
        this.f50958c = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: FastImageFilter.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<b> {

        /* renamed from: b  reason: collision with root package name */
        public View f50959b;

        /* renamed from: c  reason: collision with root package name */
        public TextView f50960c;

        /* renamed from: d  reason: collision with root package name */
        public ImageView f50961d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: FastImageFilter.java */
        /* renamed from: q7.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class RunnableC0678a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f50962a;

            /* compiled from: FastImageFilter.java */
            /* renamed from: q7.b$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            class C0679a extends i.b {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Bitmap f50964a;

                C0679a(Bitmap bitmap) {
                    this.f50964a = bitmap;
                }

                @Override // l7.i.b, java.lang.Runnable
                public void run() {
                    Bitmap bitmap = this.f50964a;
                    if (bitmap != null) {
                        a.this.f50961d.setImageBitmap(bitmap);
                        return;
                    }
                    RunnableC0678a runnableC0678a = RunnableC0678a.this;
                    a.this.f50961d.setImageBitmap(runnableC0678a.f50962a.g(80));
                }
            }

            RunnableC0678a(b bVar) {
                this.f50962a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                i.h(new C0679a(this.f50962a.f(100)));
            }
        }

        public a(View view) {
            super(view);
            this.f50959b = view.findViewById(R.id.contentHolder);
            this.f50961d = (ImageView) view.findViewById(R.id.image);
            this.f50960c = (TextView) view.findViewById(R.id.label);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(b bVar, List<Object> list) {
            this.f50960c.setText(bVar.f50957b);
            AsyncTask.execute(new RunnableC0678a(bVar));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(b bVar) {
        }
    }
}
