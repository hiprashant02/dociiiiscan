package com.google.common.util.concurrent;
/* loaded from: classes3.dex */
enum ClosingFuture$State {
    OPEN,
    SUBSUMED,
    WILL_CLOSE,
    CLOSING,
    CLOSED,
    WILL_CREATE_VALUE_AND_CLOSER
}
