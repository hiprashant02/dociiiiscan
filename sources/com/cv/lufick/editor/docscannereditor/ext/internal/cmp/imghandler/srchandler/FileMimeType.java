package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler;

import android.content.res.Resources;
import android.net.Uri;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.dec.b;
/* loaded from: classes2.dex */
public enum FileMimeType {
    UNSUPPORTED(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.extra.a.class),
    GIF(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.dec.a.class),
    BMP(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.dec.a.class),
    TIFF(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.extra.a.class),
    PNG(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.dec.a.class),
    JPEG(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.dec.a.class),
    WEBP(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.dec.a.class),
    XML_DRAWABLE(b.class);
    
    private Class<? extends MainAbstractDecoder> decoderClass;

    FileMimeType(Class cls) {
        this.decoderClass = cls;
    }

    public MainAbstractDecoder getDecoder(int i10) {
        try {
            return this.decoderClass.getConstructor(Resources.class, Integer.TYPE).newInstance(c.e(), Integer.valueOf(i10));
        } catch (Exception e10) {
            o6.a.h(e10);
            throw new RuntimeException("Decod: " + this.decoderClass.getName() + " is failed");
        }
    }

    public String getMimeType() {
        switch (ordinal()) {
            case 1:
                return "image/gif";
            case 2:
                return "image/bmp";
            case 3:
                return "image/tiff";
            case 4:
                return "image/png";
            case 5:
                return "image/jpeg";
            case 6:
                return " image/webp";
            case 7:
                return "text/xml";
            default:
                return "unsuppored";
        }
    }

    public MainAbstractDecoder getDecoder(Uri uri) {
        try {
            return this.decoderClass.getConstructor(Resources.class, Uri.class).newInstance(c.e(), uri);
        } catch (Exception e10) {
            o6.a.h(e10);
            throw new RuntimeException("Decod: " + this.decoderClass.getName() + " is failed");
        }
    }
}
