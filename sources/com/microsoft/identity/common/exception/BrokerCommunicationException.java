package com.microsoft.identity.common.exception;

import com.microsoft.identity.common.internal.broker.ipc.IIpcStrategy;
import com.microsoft.identity.common.java.exception.BaseException;
/* loaded from: classes4.dex */
public class BrokerCommunicationException extends BaseException {
    private static final long serialVersionUID = 4959278068787428329L;
    private final Category category;
    private final IIpcStrategy.Type strategyType;

    /* loaded from: classes4.dex */
    public enum Category {
        OPERATION_NOT_SUPPORTED_ON_CLIENT_SIDE("ipc_operation_not_supported_on_client_side"),
        OPERATION_NOT_SUPPORTED_ON_SERVER_SIDE("ipc_operation_not_supported_on_server_side"),
        CONNECTION_ERROR("ipc_connection_error");
        
        final String name;

        Category(String str) {
            this.name = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.name;
        }
    }

    public BrokerCommunicationException(Category category, IIpcStrategy.Type type, String str, Throwable th2) {
        super(category.toString(), str, th2);
        this.category = category;
        this.strategyType = type;
    }

    public Category getCategory() {
        return this.category;
    }

    @Override // com.microsoft.identity.common.java.exception.BaseException, java.lang.Throwable
    public String getMessage() {
        String category;
        Object[] objArr = new Object[3];
        Category category2 = this.category;
        String str = "";
        if (category2 == null) {
            category = "";
        } else {
            category = category2.toString();
        }
        objArr[0] = category;
        IIpcStrategy.Type type = this.strategyType;
        if (type != null) {
            str = type.toString();
        }
        objArr[1] = str;
        objArr[2] = super.getMessage();
        return String.format("[%s] [%s] :%s", objArr);
    }

    public IIpcStrategy.Type getStrategyType() {
        return this.strategyType;
    }

    @Override // com.microsoft.identity.common.java.exception.BaseException
    public boolean isCacheable() {
        if (this.category != Category.CONNECTION_ERROR) {
            return true;
        }
        return false;
    }
}
