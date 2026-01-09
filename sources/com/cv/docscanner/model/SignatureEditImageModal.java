package com.cv.docscanner.model;

import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.ColorSubMenuOptionEnum;
/* loaded from: classes2.dex */
public class SignatureEditImageModal {
    int DPI;
    String color;
    public ColorSubMenuOptionEnum colorSubMenuOptionEnum;
    float darkenValue = 0.0f;
    int height;
    String path;
    int rotationDegree;
    int width;

    public SignatureEditImageModal(String str) {
        this.path = str;
    }

    public String getColor() {
        return this.color;
    }

    public int getDPI() {
        return this.DPI;
    }

    public float getDarkenValue() {
        return this.darkenValue;
    }

    public int getHeight() {
        return this.height;
    }

    public String getPath() {
        return this.path;
    }

    public int getRotationDegree() {
        return this.rotationDegree;
    }

    public int getWidth() {
        return this.width;
    }

    public void setColor(String str) {
        this.color = str;
    }

    public void setDPI(int i10) {
        this.DPI = i10;
    }

    public void setDarkenValue(float f10) {
        this.darkenValue = f10;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setRotationDegree(int i10) {
        this.rotationDegree = i10;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }
}
