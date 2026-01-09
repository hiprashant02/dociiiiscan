package com.mikepenz.materialize.color;

import android.graphics.Color;
import com.mikepenz.materialize.R$color;
/* loaded from: classes2.dex */
public enum Material$Yellow {
    _50("#FFFDE7", R$color.md_yellow_50),
    _100("#FFF9C4", R$color.md_yellow_100),
    _200("#FFF59D", R$color.md_yellow_200),
    _300("#FFF176", R$color.md_yellow_300),
    _400("#FFEE58", R$color.md_yellow_400),
    _500("#FFEB3B", R$color.md_yellow_500),
    _600("#FDD835", R$color.md_yellow_600),
    _700("#FBC02D", R$color.md_yellow_700),
    _800("#F9A825", R$color.md_yellow_800),
    _900("#F57F17", R$color.md_yellow_900),
    _A100("#FFFF8D", R$color.md_yellow_A100),
    _A200("#FFFF00", R$color.md_yellow_A200),
    _A400("#FFEA00", R$color.md_yellow_A400),
    _A700("#FFD600", R$color.md_yellow_A700);
    
    String color;
    int resource;

    Material$Yellow(String str, int i10) {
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
