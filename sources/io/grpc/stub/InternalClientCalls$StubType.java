package io.grpc.stub;

import io.grpc.stub.ClientCalls;
/* loaded from: classes5.dex */
public enum InternalClientCalls$StubType {
    BLOCKING(ClientCalls.StubType.BLOCKING),
    ASYNC(ClientCalls.StubType.ASYNC),
    FUTURE(ClientCalls.StubType.FUTURE);
    
    private final ClientCalls.StubType internalType;

    InternalClientCalls$StubType(ClientCalls.StubType stubType) {
        this.internalType = stubType;
    }

    public static InternalClientCalls$StubType of(ClientCalls.StubType stubType) {
        InternalClientCalls$StubType[] values;
        for (InternalClientCalls$StubType internalClientCalls$StubType : values()) {
            if (internalClientCalls$StubType.internalType == stubType) {
                return internalClientCalls$StubType;
            }
        }
        throw new AssertionError("Unknown StubType: " + stubType.name());
    }
}
