package com.lowagie.text;

import java.io.PrintStream;
import java.io.PrintWriter;
/* loaded from: classes4.dex */
public class ExceptionConverter extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private Exception f28826a;

    /* renamed from: b  reason: collision with root package name */
    private String f28827b;

    public ExceptionConverter(Exception exc) {
        String str;
        this.f28826a = exc;
        if (exc instanceof RuntimeException) {
            str = "";
        } else {
            str = "ExceptionConverter: ";
        }
        this.f28827b = str;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.f28826a.getLocalizedMessage();
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f28826a.getMessage();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return this.f28827b + this.f28826a;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        synchronized (printStream) {
            printStream.print(this.f28827b);
            this.f28826a.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        synchronized (printWriter) {
            printWriter.print(this.f28827b);
            this.f28826a.printStackTrace(printWriter);
        }
    }
}
