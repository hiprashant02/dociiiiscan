package cz.msebera.android.httpclient.impl.auth;
/* loaded from: classes5.dex */
enum NTLMScheme$State {
    UNINITIATED,
    CHALLENGE_RECEIVED,
    MSG_TYPE1_GENERATED,
    MSG_TYPE2_RECEVIED,
    MSG_TYPE3_GENERATED,
    FAILED
}
