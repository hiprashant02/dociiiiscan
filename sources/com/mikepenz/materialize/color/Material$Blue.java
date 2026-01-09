package com.mikepenz.materialize.color;

import android.graphics.Color;
import com.mikepenz.materialize.R$color;
/* loaded from: classes2.dex */
public enum Material$Blue {
    _50("#E3F2FD", R$color.md_blue_50),
    _100("#BBDEFB", R$color.md_blue_100),
    _200("#90CAF9", R$color.md_blue_200),
    _300("#64B5F6", R$color.md_blue_300),
    _400("#42A5F5", R$color.md_blue_400),
    _500("#2196F3", R$color.md_blue_500),
    _600("#1E88E5", R$color.md_blue_600),
    _700("#1976D2", R$color.md_blue_700),
    _800("#1565C0", R$color.md_blue_800),
    _900("#0D47A1", R$color.md_blue_900),
    _A100("#82B1FF", R$color.md_blue_A100),
    _A200("#448AFF", R$color.md_blue_A200),
    _A400("#2979FF", R$color.md_blue_A400),
    _A700("#2962FF", R$color.md_blue_A700);
    
    String color;
    int resource;

    Material$Blue(String str, int i10) {
        this.color = str;
        this.resource = i10;
    }

    public int getAsColor() {
        return Color.parseColor(this.color);
    }

    public int getAsResource() {
        return this.resource;
    }

    public String getAsString() {
        return this.color;
    }
}
