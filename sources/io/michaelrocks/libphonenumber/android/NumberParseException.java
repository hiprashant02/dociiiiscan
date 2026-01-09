package io.michaelrocks.libphonenumber.android;
/* loaded from: classes5.dex */
public class NumberParseException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private ErrorType f46602a;

    /* renamed from: b  reason: collision with root package name */
    private String f46603b;

    /* loaded from: classes5.dex */
    public enum ErrorType {
        INVALID_COUNTRY_CODE,
        NOT_A_NUMBER,
        TOO_SHORT_AFTER_IDD,
        TOO_SHORT_NSN,
        TOO_LONG
    }

    public NumberParseException(ErrorType errorType, String str) {
        super(str);
        this.f46603b = str;
        this.f46602a = errorType;
    }

    public ErrorType a() {
        return this.f46602a;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "Error type: " + this.f46602a + ". " + this.f46603b;
    }
}
