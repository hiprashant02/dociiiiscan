package com.nineoldandroids.animation;
/* compiled from: FloatEvaluator.java */
/* loaded from: classes2.dex */
public class b implements j<Number> {
    @Override // com.nineoldandroids.animation.j
    /* renamed from: a */
    public Float evaluate(float f10, Number number, Number number2) {
        float floatValue = number.floatValue();
        return Float.valueOf(floatValue + (f10 * (number2.floatValue() - floatValue)));
    }
}
