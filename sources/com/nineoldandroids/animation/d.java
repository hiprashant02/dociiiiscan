package com.nineoldandroids.animation;
/* compiled from: IntEvaluator.java */
/* loaded from: classes2.dex */
public class d implements j<Integer> {
    @Override // com.nineoldandroids.animation.j
    /* renamed from: a */
    public Integer evaluate(float f10, Integer num, Integer num2) {
        int intValue = num.intValue();
        return Integer.valueOf((int) (intValue + (f10 * (num2.intValue() - intValue))));
    }
}
