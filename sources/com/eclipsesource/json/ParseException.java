package com.eclipsesource.json;
/* loaded from: classes2.dex */
public class ParseException extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private final int f15871a;

    /* renamed from: b  reason: collision with root package name */
    private final int f15872b;

    /* renamed from: c  reason: collision with root package name */
    private final int f15873c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ParseException(String str, int i10, int i11, int i12) {
        super(str + " at " + i11 + ":" + i12);
        this.f15871a = i10;
        this.f15872b = i11;
        this.f15873c = i12;
    }
}
