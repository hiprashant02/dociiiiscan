package com.cv.docscanner.model;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes2.dex */
public class IntroInfoDialogModel implements Parcelable {
    public static final Parcelable.Creator<IntroInfoDialogModel> CREATOR = new Parcelable.Creator<IntroInfoDialogModel>() { // from class: com.cv.docscanner.model.IntroInfoDialogModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IntroInfoDialogModel createFromParcel(Parcel parcel) {
            return new IntroInfoDialogModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IntroInfoDialogModel[] newArray(int i10) {
            return new IntroInfoDialogModel[i10];
        }
    };
    public int color;
    public String dialogDescription;
    public int dialogImage;
    public String dialogTitle;

    public IntroInfoDialogModel() {
    }

    protected IntroInfoDialogModel(Parcel parcel) {
        this.dialogTitle = parcel.readString();
        this.dialogDescription = parcel.readString();
        this.dialogImage = parcel.readInt();
        this.color = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.dialogTitle);
        parcel.writeString(this.dialogDescription);
        parcel.writeInt(this.dialogImage);
        parcel.writeInt(this.color);
    }
}
