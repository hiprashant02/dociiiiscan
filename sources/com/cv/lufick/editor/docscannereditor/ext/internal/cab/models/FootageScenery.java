package com.cv.lufick.editor.docscannereditor.ext.internal.cab.models;

import com.ironsource.b9;
/* loaded from: classes2.dex */
public enum FootageScenery {
    SC_PORTRAIT(b9.h.D),
    SC_LANDSCAPE(b9.h.C),
    SC_SELF_ACTING("auto"),
    SC_ACTION("action"),
    SC_THEATRE("theatre"),
    SC_NIGHT("night"),
    SC_NIGHT_PORTRAIT("night-portrait"),
    SC_BEACH("beach"),
    SC_STEADY_PHOTO("steadyphoto"),
    SC_SNOW("snow"),
    SC_SUNSET("sunset"),
    SC_PARTY("party"),
    SC_FIREWORKS("fireworks"),
    SC_SPORTS("sports"),
    SC_HDR("hdr"),
    SC_CANDLELIGHT("candlelight"),
    SC_BARCODE("barcode");
    
    public final String value;

    FootageScenery(String str) {
        this.value = str;
    }

    public static FootageScenery get(String str) {
        FootageScenery[] values;
        for (FootageScenery footageScenery : values()) {
            if (footageScenery.value.equals(str)) {
                return footageScenery;
            }
        }
        return null;
    }
}
