package com.sun.mail.smtp;

import javax.mail.MessagingException;
import javax.mail.internet.InternetAddress;
/* loaded from: classes3.dex */
public class SMTPAddressSucceededException extends MessagingException {
    private static final long serialVersionUID = -1168335848623096749L;
    protected InternetAddress addr;
    protected String cmd;

    /* renamed from: rc  reason: collision with root package name */
    protected int f40683rc;

    public SMTPAddressSucceededException(InternetAddress internetAddress, String str, int i10, String str2) {
        super(str2);
        this.addr = internetAddress;
        this.cmd = str;
        this.f40683rc = i10;
    }

    public InternetAddress getAddress() {
        return this.addr;
    }

    public String getCommand() {
        return this.cmd;
    }

    public int getReturnCode() {
        return this.f40683rc;
    }
}
