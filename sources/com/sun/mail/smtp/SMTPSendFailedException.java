package com.sun.mail.smtp;

import javax.mail.Address;
import javax.mail.SendFailedException;
import javax.mail.internet.InternetAddress;
/* loaded from: classes3.dex */
public class SMTPSendFailedException extends SendFailedException {
    private static final long serialVersionUID = 8049122628728932894L;
    protected InternetAddress addr;
    protected String cmd;

    /* renamed from: rc  reason: collision with root package name */
    protected int f40684rc;

    public SMTPSendFailedException(String str, int i10, String str2, Exception exc, Address[] addressArr, Address[] addressArr2, Address[] addressArr3) {
        super(str2, exc, addressArr, addressArr2, addressArr3);
        this.cmd = str;
        this.f40684rc = i10;
    }

    public String getCommand() {
        return this.cmd;
    }

    public int getReturnCode() {
        return this.f40684rc;
    }
}
