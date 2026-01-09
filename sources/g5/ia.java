package g5;

import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.common.app_enums.TRANSFER_TYPE;
import com.cv.lufick.common.db.CVDatabaseHandler;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: TransferModel.java */
/* loaded from: classes2.dex */
public class ia implements Parcelable {
    public static final Parcelable.Creator<ia> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public com.cv.lufick.common.model.e f43157a;

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<com.cv.lufick.common.model.q> f43158b;

    /* renamed from: c  reason: collision with root package name */
    private ArrayList<com.cv.lufick.common.model.p> f43159c;

    /* renamed from: d  reason: collision with root package name */
    public ArrayList<Long> f43160d;

    /* renamed from: e  reason: collision with root package name */
    public ArrayList<Long> f43161e;

    /* renamed from: f  reason: collision with root package name */
    public long f43162f;

    /* renamed from: g  reason: collision with root package name */
    public TRANSFER_TYPE f43163g;

    /* compiled from: TransferModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<ia> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ia createFromParcel(Parcel parcel) {
            return new ia(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public ia[] newArray(int i10) {
            return new ia[i10];
        }
    }

    public ia() {
        this.f43162f = 0L;
    }

    public void a() {
        ArrayList<Long> arrayList;
        if (this.f43159c == null && ((arrayList = this.f43161e) == null || arrayList.isEmpty())) {
            this.f43159c = new ArrayList<>();
        }
        if (this.f43158b == null) {
            ArrayList<Long> arrayList2 = this.f43160d;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                this.f43158b = new ArrayList<>();
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ArrayList<com.cv.lufick.common.model.p> e() {
        if (this.f43159c == null) {
            this.f43159c = new ArrayList<>();
            ArrayList<Long> arrayList = this.f43161e;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<Long> it2 = this.f43161e.iterator();
                while (it2.hasNext()) {
                    com.cv.lufick.common.model.p O1 = CVDatabaseHandler.c2().O1(it2.next().longValue(), false);
                    if (O1 != null) {
                        this.f43159c.add(O1);
                    }
                }
            }
        }
        return this.f43159c;
    }

    public ArrayList<com.cv.lufick.common.model.q> f() {
        if (this.f43158b == null) {
            this.f43158b = new ArrayList<>();
            ArrayList<Long> arrayList = this.f43160d;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<Long> it2 = this.f43160d.iterator();
                while (it2.hasNext()) {
                    com.cv.lufick.common.model.q S1 = CVDatabaseHandler.c2().S1(it2.next().longValue());
                    if (S1 != null) {
                        this.f43158b.add(S1);
                    }
                }
            }
        }
        return this.f43158b;
    }

    public void g(ArrayList<Long> arrayList) {
        this.f43161e = arrayList;
    }

    public void h(ArrayList<Long> arrayList) {
        this.f43160d = arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f43163g.ordinal());
        parcel.writeParcelable(this.f43157a, i10);
        parcel.writeList(this.f43160d);
        parcel.writeList(this.f43161e);
        parcel.writeLong(this.f43162f);
    }

    protected ia(Parcel parcel) {
        this.f43162f = 0L;
        this.f43163g = TRANSFER_TYPE.values()[parcel.readInt()];
        this.f43157a = (com.cv.lufick.common.model.e) parcel.readParcelable(com.cv.lufick.common.model.e.class.getClassLoader());
        ArrayList<Long> arrayList = new ArrayList<>();
        this.f43160d = arrayList;
        parcel.readList(arrayList, Long.class.getClassLoader());
        ArrayList<Long> arrayList2 = new ArrayList<>();
        this.f43161e = arrayList2;
        parcel.readList(arrayList2, Long.class.getClassLoader());
        this.f43162f = parcel.readLong();
    }
}
