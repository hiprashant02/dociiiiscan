package cz.msebera.android.httpclient;

import java.nio.charset.CharacterCodingException;
/* loaded from: classes5.dex */
public class MessageConstraintException extends CharacterCodingException {

    /* renamed from: a  reason: collision with root package name */
    private final String f41254a;

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f41254a;
    }
}
