package at.grabner.circleprogress;

import android.graphics.Paint;
/* loaded from: classes.dex */
public enum StrokeCap {
    BUTT(Paint.Cap.BUTT),
    ROUND(Paint.Cap.ROUND),
    SQUARE(Paint.Cap.SQUARE);
    
    final Paint.Cap paintCap;

    StrokeCap(Paint.Cap cap) {
        this.paintCap = cap;
    }
}
