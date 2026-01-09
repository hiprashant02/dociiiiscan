package com.nimbusds.jose.shaded.json.parser;

import com.nimbusds.jose.shaded.json.JSONArray;
import com.nimbusds.jose.shaded.json.JSONObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public interface ContainerFactory {
    public static final ContainerFactory FACTORY_SIMPLE = new AnonymousClass1();
    public static final ContainerFactory FACTORY_ORDERED = new AnonymousClass2();

    /* renamed from: com.nimbusds.jose.shaded.json.parser.ContainerFactory$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 implements ContainerFactory {
        AnonymousClass1() {
        }

        @Override // com.nimbusds.jose.shaded.json.parser.ContainerFactory
        public List<Object> createArrayContainer() {
            return new JSONArray();
        }

        @Override // com.nimbusds.jose.shaded.json.parser.ContainerFactory
        public Map<String, Object> createObjectContainer() {
            return new JSONObject();
        }
    }

    /* renamed from: com.nimbusds.jose.shaded.json.parser.ContainerFactory$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass2 implements ContainerFactory {
        AnonymousClass2() {
        }

        @Override // com.nimbusds.jose.shaded.json.parser.ContainerFactory
        public List<Object> createArrayContainer() {
            return new JSONArray();
        }

        @Override // com.nimbusds.jose.shaded.json.parser.ContainerFactory
        public Map<String, Object> createObjectContainer() {
            return new LinkedHashMap();
        }
    }

    List<Object> createArrayContainer();

    Map<String, Object> createObjectContainer();
}
