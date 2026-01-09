package com.mikepenz.materialize.color;

import android.graphics.Color;
import com.mikepenz.materialize.R$color;
/* loaded from: classes2.dex */
public enum Material$Purple {
    _50("#F3E5F5", R$color.md_purple_50),
    _100("#E1BEE7", R$color.md_purple_100),
    _200("#CE93D8", R$color.md_purple_200),
    _300("#BA68C8", R$color.md_purple_300),
    _400("#AB47BC", R$color.md_purple_400),
    _500("#9C27B0", R$color.md_purple_500),
    _600("#8E24AA", R$color.md_purple_600),
    _700("#7B1FA2", R$color.md_purple_700),
    _800("#6A1B9A", R$color.md_purple_800),
    _900("#4A148C", R$color.md_purple_900),
    _A100("#EA80FC", R$color.md_purple_A100),
    _A200("#E040FB", R$color.md_purple_A200),
    _A400("#D500F9", R$color.md_purple_A400),
    _A700("#AA00FF", R$color.md_purple_A700);
    
    String color;
    int resource;

    Material$Purple(String str, int i10) {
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
