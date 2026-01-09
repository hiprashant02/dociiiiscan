package com.google.firebase.remoteconfig;

import com.google.firebase.FirebaseException;
/* loaded from: classes2.dex */
public class FirebaseRemoteConfigException extends FirebaseException {

    /* renamed from: a  reason: collision with root package name */
    private final Code f19671a;

    /* loaded from: classes2.dex */
    public enum Code {
        UNKNOWN(0),
        CONFIG_UPDATE_STREAM_ERROR(1),
        CONFIG_UPDATE_MESSAGE_INVALID(2),
        CONFIG_UPDATE_NOT_FETCHED(3),
        CONFIG_UPDATE_UNAVAILABLE(4);
        
        private final int value;

        Code(int i10) {
            this.value = i10;
        }

        public int value() {
            return this.value;
        }
    }

    public FirebaseRemoteConfigException(String str) {
        super(str);
        this.f19671a = Code.UNKNOWN;
    }

    public FirebaseRemoteConfigException(String str, Throwable th2) {
        super(str, th2);
        this.f19671a = Code.UNKNOWN;
    }

    public FirebaseRemoteConfigException(String str, Code code) {
        super(str);
        this.f19671a = code;
    }

    public FirebaseRemoteConfigException(String str, Throwable th2, Code code) {
        super(str, th2);
        this.f19671a = code;
    }
}
