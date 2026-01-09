package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.r;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.inter.StickerConfigInterface;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler.ImgInputSrc;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ImageBlendModesEnum;
import com.google.gson.Gson;
import com.ironsource.b9;
import i7.m;
import md.a;
import org.opencv.android.LoaderCallbackInterface;
import v6.e;
/* loaded from: classes2.dex */
public class TextDrawModel implements StickerConfigInterface {
    public static final Parcelable.Creator<TextDrawModel> CREATOR = new AnonymousClass1();
    public static final String TEXT_STATE_KEY = "TEXT_STATE_KEY_V2";
    public static final String WATERMARK_STATE_KEY = "WATERMARK_STATE_KEY_V2";
    @a
    Paint.Align align;
    @a
    int backgroundColor;
    @a
    ImageBlendModesEnum blendMode;
    @a
    boolean bold;
    @a
    int color;
    @a
    r font;
    Gson gson;
    m imageTextureModel;
    boolean isWaterMark;
    @a
    boolean italic;
    @a
    float letterSpace;
    @a
    int opacity;
    @a
    float shadow;
    String text;
    @a
    boolean underline;

    /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.TextDrawModel$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 implements Parcelable.Creator<TextDrawModel> {
        AnonymousClass1() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TextDrawModel createFromParcel(Parcel parcel) {
            return new TextDrawModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TextDrawModel[] newArray(int i10) {
            return new TextDrawModel[i10];
        }
    }

    public TextDrawModel(boolean z10) {
        this.text = q3.e(R.string.double_tap_to_edit);
        this.color = -16777216;
        this.font = e.a().get(0);
        this.backgroundColor = 0;
        this.align = Paint.Align.CENTER;
        this.imageTextureModel = null;
        this.blendMode = ImageBlendModesEnum.NONE;
        this.shadow = 0.0f;
        this.letterSpace = 0.0f;
        this.underline = false;
        this.bold = false;
        this.italic = false;
        this.opacity = LoaderCallbackInterface.INIT_FAILED;
        this.isWaterMark = z10;
        if (z10) {
            this.opacity = 65;
        } else {
            this.opacity = LoaderCallbackInterface.INIT_FAILED;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TextDrawModel textDrawModel = (TextDrawModel) obj;
        if (this.color != textDrawModel.color || this.backgroundColor != textDrawModel.backgroundColor) {
            return false;
        }
        String str = this.text;
        if (str == null ? textDrawModel.text != null : !str.equals(textDrawModel.text)) {
            return false;
        }
        r rVar = this.font;
        if (rVar == null ? textDrawModel.font != null : !rVar.equals(textDrawModel.font)) {
            return false;
        }
        if (this.align == textDrawModel.align) {
            return true;
        }
        return false;
    }

    public Paint.Align getAlign() {
        return this.align;
    }

    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    public ImageBlendModesEnum getBlendMode() {
        return this.blendMode;
    }

    public int getColor() {
        return this.color;
    }

    public r getFont() {
        return this.font;
    }

    public m getImageTextureModel() {
        return this.imageTextureModel;
    }

    public float getLetterSpace() {
        return this.letterSpace;
    }

    public String getLogInfo() {
        boolean z10;
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(b9.h.K0);
            sb2.append(b9.i.f23662b);
            sb2.append(this.text);
            sb2.append("\n");
            sb2.append(b9.h.S);
            sb2.append(b9.i.f23662b);
            sb2.append(this.color);
            sb2.append("\n");
            sb2.append("backgroundColor");
            sb2.append(b9.i.f23662b);
            sb2.append(this.backgroundColor);
            sb2.append("\n");
            sb2.append("align");
            sb2.append(b9.i.f23662b);
            sb2.append(this.align);
            sb2.append("\n");
            sb2.append("imageTextureModel");
            sb2.append(b9.i.f23662b);
            if (this.imageTextureModel == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            sb2.append(z10);
            sb2.append("\n");
            sb2.append("opacity");
            sb2.append(b9.i.f23662b);
            sb2.append(this.opacity);
            sb2.append("\n");
            sb2.append("blendMode");
            sb2.append(b9.i.f23662b);
            sb2.append(this.blendMode);
            sb2.append("\n");
            sb2.append("shadow");
            sb2.append(b9.i.f23662b);
            sb2.append(this.shadow);
            sb2.append("\n");
            sb2.append("letterSpace");
            sb2.append(b9.i.f23662b);
            sb2.append(this.letterSpace);
            sb2.append("\n");
            sb2.append("underline");
            sb2.append(b9.i.f23662b);
            sb2.append(this.underline);
            sb2.append("\n");
            sb2.append("bold");
            sb2.append(b9.i.f23662b);
            sb2.append(this.bold);
            sb2.append("\n");
            sb2.append("italic");
            sb2.append(b9.i.f23662b);
            sb2.append(this.italic);
            sb2.append("\n");
            sb2.append("isWaterMark");
            sb2.append(b9.i.f23662b);
            sb2.append(this.isWaterMark);
            sb2.append("\n");
            return sb2.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public int getOpacity() {
        return this.opacity;
    }

    public String getSafeText() {
        if (this.text == null) {
            this.text = "";
        }
        return this.text;
    }

    public float getShadow() {
        return this.shadow;
    }

    public String getStateKey() {
        if (this.isWaterMark) {
            return WATERMARK_STATE_KEY;
        }
        return TEXT_STATE_KEY;
    }

    public ImgInputSrc getStickerSource() {
        return null;
    }

    public StickerConfigInterface.STICKER_TYPE getStickerType() {
        return null;
    }

    public String getText() {
        return this.text;
    }

    public Typeface getTypeface() {
        r rVar = this.font;
        if (rVar == null) {
            return null;
        }
        return rVar.f();
    }

    public int hashCode() {
        int i10;
        int i11;
        String str = this.text;
        int i12 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = i10 * 31;
        r rVar = this.font;
        if (rVar != null) {
            i11 = rVar.hashCode();
        } else {
            i11 = 0;
        }
        int i14 = (((((i13 + i11) * 31) + this.color) * 31) + this.backgroundColor) * 31;
        Paint.Align align = this.align;
        if (align != null) {
            i12 = align.hashCode();
        }
        return i14 + i12;
    }

    public boolean isBold() {
        return this.bold;
    }

    public boolean isItalic() {
        return this.italic;
    }

    public boolean isUnderline() {
        return this.underline;
    }

    public boolean isWaterMark() {
        return this.isWaterMark;
    }

    public void readPreviousState() {
        try {
            String i10 = c.d().f().i(getStateKey());
            if (TextUtils.isEmpty(i10)) {
                return;
            }
            Gson j02 = w4.j0(this);
            this.gson = j02;
            j02.o(i10, getClass());
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public void saveToDefaultValue() {
        try {
            if (this.gson == null) {
                this.gson = w4.j0(this);
            }
            c.d().f().o(getStateKey(), this.gson.x(this));
            r2.n("Saving Default Value to Preference " + getClass().getName());
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public void setAlign(Paint.Align align) {
        this.align = align;
    }

    public void setBackgroundColor(int i10) {
        this.backgroundColor = i10;
    }

    public void setBlendMode(ImageBlendModesEnum imageBlendModesEnum) {
        this.blendMode = imageBlendModesEnum;
    }

    public void setBold(boolean z10) {
        this.bold = z10;
    }

    public void setColor(int i10) {
        this.color = i10;
    }

    public void setFont(r rVar) {
        this.font = rVar;
    }

    public void setImageTextureModel(m mVar) {
        this.imageTextureModel = mVar;
    }

    public void setItalic(boolean z10) {
        this.italic = z10;
    }

    public void setLetterSpace(float f10) {
        this.letterSpace = f10;
    }

    public void setOpacity(int i10) {
        this.opacity = i10;
    }

    public void setShadow(float f10) {
        this.shadow = f10;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setUnderline(boolean z10) {
        this.underline = z10;
    }

    public void setWaterMark(boolean z10) {
        this.isWaterMark = z10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        parcel.writeString(this.text);
        parcel.writeParcelable(this.font, i10);
        parcel.writeInt(this.color);
        parcel.writeInt(this.backgroundColor);
        Paint.Align align = this.align;
        int i11 = -1;
        if (align == null) {
            ordinal = -1;
        } else {
            ordinal = align.ordinal();
        }
        parcel.writeInt(ordinal);
        parcel.writeParcelable(this.imageTextureModel, i10);
        parcel.writeInt(this.opacity);
        ImageBlendModesEnum imageBlendModesEnum = this.blendMode;
        if (imageBlendModesEnum != null) {
            i11 = imageBlendModesEnum.ordinal();
        }
        parcel.writeInt(i11);
        parcel.writeFloat(this.shadow);
        parcel.writeFloat(this.letterSpace);
        parcel.writeByte(this.underline ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.bold ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.italic ? (byte) 1 : (byte) 0);
    }

    public void setText(String str, Paint.Align align) {
        this.text = str;
        this.align = align;
    }

    protected TextDrawModel(Parcel parcel) {
        this.text = parcel.readString();
        this.font = (r) parcel.readParcelable(r.class.getClassLoader());
        this.color = parcel.readInt();
        this.backgroundColor = parcel.readInt();
        int readInt = parcel.readInt();
        this.align = readInt == -1 ? null : Paint.Align.values()[readInt];
        this.imageTextureModel = (m) parcel.readParcelable(m.class.getClassLoader());
        this.opacity = parcel.readInt();
        int readInt2 = parcel.readInt();
        this.blendMode = readInt2 != -1 ? ImageBlendModesEnum.values()[readInt2] : null;
        this.shadow = parcel.readFloat();
        this.letterSpace = parcel.readFloat();
        this.underline = parcel.readByte() != 0;
        this.bold = parcel.readByte() != 0;
        this.italic = parcel.readByte() != 0;
    }
}
