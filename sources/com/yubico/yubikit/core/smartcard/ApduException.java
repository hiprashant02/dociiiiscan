package com.yubico.yubikit.core.smartcard;

import com.yubico.yubikit.core.application.CommandException;
import java.util.Locale;
/* loaded from: classes5.dex */
public class ApduException extends CommandException {

    /* renamed from: a  reason: collision with root package name */
    private final short f41212a;

    public ApduException(short s10) {
        this(s10, String.format(Locale.ROOT, "APDU error: 0x%04x", Short.valueOf(s10)));
    }

    public short a() {
        return this.f41212a;
    }

    public ApduException(short s10, String str) {
        super(str);
        this.f41212a = s10;
    }
}
