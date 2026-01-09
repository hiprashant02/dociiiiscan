package com.box.androidsdk.content.models;

import com.eclipsesource.json.d;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class BoxError extends BoxJsonObject {
    public static final String FIELD_CODE = "code";
    public static final String FIELD_CONTEXT_INFO = "context_info";
    public static final String FIELD_ERROR = "error";
    public static final String FIELD_ERROR_DESCRIPTION = "error_description";
    public static final String FIELD_HELP_URL = "help_url";
    public static final String FIELD_MESSAGE = "message";
    public static final String FIELD_REQUEST_ID = "request_id";
    public static final String FIELD_STATUS = "status";
    public static final String FIELD_TYPE = "type";

    /* loaded from: classes.dex */
    public static class ErrorContext extends BoxJsonObject {
        public static final String FIELD_CONFLICTING_PART = "conflicting_part";
        public static final String FIELD_CONFLICTS = "conflicts";

        public BoxUploadSessionPart getConflictingPart() {
            return (BoxUploadSessionPart) getPropertyAsJsonObject(BoxJsonObject.getBoxJsonObjectCreator(BoxUploadSessionPart.class), FIELD_CONFLICTING_PART);
        }

        public ArrayList<BoxEntity> getConflicts() {
            return getPropertyAsJsonObjectArray(BoxEntity.getBoxJsonObjectCreator(), FIELD_CONFLICTS);
        }
    }

    public BoxError() {
    }

    public String getCode() {
        return getPropertyAsString("code");
    }

    public ErrorContext getContextInfo() {
        return (ErrorContext) getPropertyAsJsonObject(BoxJsonObject.getBoxJsonObjectCreator(ErrorContext.class), FIELD_CONTEXT_INFO);
    }

    public String getError() {
        String propertyAsString = getPropertyAsString("error");
        if (propertyAsString == null) {
            return getCode();
        }
        return propertyAsString;
    }

    public String getErrorDescription() {
        return getPropertyAsString("error_description");
    }

    public String getFieldHelpUrl() {
        return getPropertyAsString(FIELD_HELP_URL);
    }

    public String getMessage() {
        return getPropertyAsString("message");
    }

    public String getRequestId() {
        return getPropertyAsString(FIELD_REQUEST_ID);
    }

    public Integer getStatus() {
        return getPropertyAsInt("status");
    }

    public String getType() {
        return getPropertyAsString("type");
    }

    public BoxError(d dVar) {
        super(dVar);
    }
}
