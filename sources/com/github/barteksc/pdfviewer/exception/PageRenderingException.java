package com.github.barteksc.pdfviewer.exception;
/* loaded from: classes2.dex */
public class PageRenderingException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final int f16271a;

    public PageRenderingException(int i10, Throwable th2) {
        super(th2);
        this.f16271a = i10;
    }

    public int a() {
        return this.f16271a;
    }
}
