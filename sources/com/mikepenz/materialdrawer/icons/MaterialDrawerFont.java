package com.mikepenz.materialdrawer.icons;

import android.content.Context;
import android.graphics.Typeface;
import hh.a;
import hh.b;
/* loaded from: classes2.dex */
public class MaterialDrawerFont implements b {

    /* renamed from: a  reason: collision with root package name */
    private static Typeface f40242a;

    /* loaded from: classes2.dex */
    public enum Icon implements a {
        mdf_arrow_drop_down(58821),
        mdf_arrow_drop_up(58823),
        mdf_expand_less(58830),
        mdf_expand_more(58831),
        mdf_person(59389);
        
        private static b typeface;
        char character;

        Icon(char c10) {
            this.character = c10;
        }

        @Override // hh.a
        public char getCharacter() {
            return this.character;
        }

        public String getFormattedName() {
            return "{" + name() + "}";
        }

        public String getName() {
            return name();
        }

        @Override // hh.a
        public b getTypeface() {
            if (typeface == null) {
                typeface = new MaterialDrawerFont();
            }
            return typeface;
        }
    }

    @Override // hh.b
    public a a(String str) {
        return Icon.valueOf(str);
    }

    @Override // hh.b
    public String b() {
        return "mdf";
    }

    @Override // hh.b
    public Typeface c(Context context) {
        if (f40242a == null) {
            try {
                f40242a = Typeface.createFromAsset(context.getAssets(), "fonts/materialdrawerfont-font-v5.0.0.ttf");
            } catch (Exception unused) {
                return null;
            }
        }
        return f40242a;
    }
}
