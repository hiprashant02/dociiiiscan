package com.lufick.globalappsmodule.exception;
/* loaded from: classes4.dex */
public class GlobalException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    public boolean f30215a;

    /* loaded from: classes4.dex */
    public static class PendingPurchaseException extends GlobalException {

        /* renamed from: b  reason: collision with root package name */
        public String f30216b;

        public PendingPurchaseException(String str, String str2) {
            super(str2, false);
            this.f30216b = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class PurchaseItemAlreadyOwnedException extends GlobalException {
        public PurchaseItemAlreadyOwnedException(String str) {
            super(str, false);
        }
    }

    public GlobalException(String str, Throwable th2, boolean z10) {
        super(str, th2);
        this.f30215a = z10;
    }

    public GlobalException(String str, boolean z10) {
        super(str);
        this.f30215a = z10;
    }
}
