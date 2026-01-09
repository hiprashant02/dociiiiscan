package com.lowagie.text.pdf;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
/* compiled from: PdfBoolean.java */
/* loaded from: classes4.dex */
public class q0 extends h2 {

    /* renamed from: e  reason: collision with root package name */
    public static final q0 f29843e = new q0(true);

    /* renamed from: f  reason: collision with root package name */
    public static final q0 f29844f = new q0(false);

    /* renamed from: d  reason: collision with root package name */
    private boolean f29845d;

    public q0(boolean z10) {
        super(1);
        if (z10) {
            n("true");
        } else {
            n(TelemetryEventStrings.Value.FALSE);
        }
        this.f29845d = z10;
    }

    public boolean r() {
        return this.f29845d;
    }

    @Override // com.lowagie.text.pdf.h2
    public String toString() {
        if (this.f29845d) {
            return "true";
        }
        return TelemetryEventStrings.Value.FALSE;
    }

    public q0(String str) {
        super(1, str);
        if (str.equals("true")) {
            this.f29845d = true;
        } else if (str.equals(TelemetryEventStrings.Value.FALSE)) {
            this.f29845d = false;
        } else {
            throw new BadPdfFormatException(p003if.a.c("the.value.has.to.be.true.of.false.instead.of.1", str));
        }
    }
}
