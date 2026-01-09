package com.mikepenz.materialize.color;

import android.graphics.Color;
import com.mikepenz.materialize.R$color;
/* loaded from: classes2.dex */
public enum Material$LightBlue {
    _50("#E1F5FE", R$color.md_light_blue_50),
    _100("#B3E5FC", R$color.md_light_blue_100),
    _200("#81D4FA", R$color.md_light_blue_200),
    _300("#4FC3F7", R$color.md_light_blue_300),
    _400("#29B6F6", R$color.md_light_blue_400),
    _500("#03A9F4", R$color.md_light_blue_500),
    _600("#039BE5", R$color.md_light_blue_600),
    _700("#0288D1", R$color.md_light_blue_700),
    _800("#0277BD", R$color.md_light_blue_800),
    _900("#01579B", R$color.md_light_blue_900),
    _A100("#80D8FF", R$color.md_light_blue_A100),
    _A200("#40C4FF", R$color.md_light_blue_A200),
    _A400("#00B0FF", R$color.md_light_blue_A400),
    _A700("#0091EA", R$color.md_light_blue_A700);
    
    String color;
    int resource;

    Material$LightBlue(String str, int i10) {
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
