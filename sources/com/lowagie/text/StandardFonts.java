package com.lowagie.text;

import java.io.IOException;
/* loaded from: classes4.dex */
public enum StandardFonts {
    COURIER(0, 0),
    COURIER_ITALIC(0, 2),
    COURIER_BOLD(0, 1),
    COURIER_BOLDITALIC(0, 3),
    LIBERATION_MONO("font-fallback/LiberationMono-Regular.ttf"),
    LIBERATION_MONO_ITALIC("font-fallback/LiberationMono-Italic.ttf"),
    LIBERATION_MONO_BOLD("font-fallback/LiberationMono-Bold.ttf"),
    LIBERATION_MONO_BOLDITALIC("font-fallback/LiberationMono-BoldItalic.ttf"),
    HELVETICA(1, 0),
    HELVETICA_ITALIC(1, 2),
    HELVETICA_BOLD(1, 1),
    HELVETICA_BOLDITALIC(1, 3),
    LIBERATION_SANS("font-fallback/LiberationSans-Regular.ttf"),
    LIBERATION_SANS_ITALIC("font-fallback/LiberationSans-Italic.ttf"),
    LIBERATION_SANS_BOLD("font-fallback/LiberationSans-Bold.ttf"),
    LIBERATION_SANS_BOLDITALIC("font-fallback/LiberationSans-BoldItalic.ttf"),
    TIMES(2, 0),
    TIMES_ITALIC(2, 2),
    TIMES_BOLD(2, 1),
    TIMES_BOLDITALIC(2, 3),
    LIBERATION_SERIF("font-fallback/LiberationSerif-Regular.ttf"),
    LIBERATION_SERIF_ITALIC("font-fallback/LiberationSerif-Italic.ttf"),
    LIBERATION_SERIF_BOLD("font-fallback/LiberationSerif-Bold.ttf"),
    LIBERATION_SERIF_BOLDITALIC("font-fallback/LiberationSerif-BoldItalic.ttf"),
    SYMBOL(3, -1),
    ZAPFDINGBATS(4, -1);
    
    private int family;
    private int style;
    @Deprecated
    private String trueTypeFile;

    StandardFonts(int i10, int i11) {
        this.family = i10;
        this.style = i11;
    }

    public l create() {
        return create(12);
    }

    public boolean isDeprecated() {
        if (this.trueTypeFile != null) {
            return true;
        }
        return false;
    }

    public l create(int i10) {
        if (this.trueTypeFile == null) {
            int i11 = this.style;
            if (i11 == -1) {
                return new l(this.family, i10);
            }
            return new l(this.family, i10, i11);
        }
        throw new IOException(String.format("%s: Please use fonts from openpdf-fonts-extra (Liberation)", this));
    }

    @Deprecated
    StandardFonts(String str) {
        this.trueTypeFile = str;
    }
}
