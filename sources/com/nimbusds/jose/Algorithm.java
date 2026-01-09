package com.nimbusds.jose;

import com.nimbusds.jose.util.JSONStringUtils;
import java.io.Serializable;
/* loaded from: classes2.dex */
public class Algorithm implements Serializable {
    public static final Algorithm NONE = new Algorithm("none", Requirement.REQUIRED);
    private static final long serialVersionUID = 1;
    private final String name;
    private final Requirement requirement;

    public Algorithm(String str, Requirement requirement) {
        if (str != null) {
            this.name = str;
            this.requirement = requirement;
            return;
        }
        throw new IllegalArgumentException("The algorithm name must not be null");
    }

    public static Algorithm parse(String str) {
        if (str == null) {
            return null;
        }
        return new Algorithm(str);
    }

    public boolean equals(Object obj) {
        if ((obj instanceof Algorithm) && toString().equals(obj.toString())) {
            return true;
        }
        return false;
    }

    public final String getName() {
        return this.name;
    }

    public final Requirement getRequirement() {
        return this.requirement;
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final String toJSONString() {
        return JSONStringUtils.toJSONString(this.name);
    }

    public final String toString() {
        return this.name;
    }

    public Algorithm(String str) {
        this(str, null);
    }
}
