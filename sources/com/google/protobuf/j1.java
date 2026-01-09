package com.google.protobuf;

import com.google.protobuf.m0;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Reader.java */
/* loaded from: classes2.dex */
public interface j1 {
    public static final int READ_DONE = Integer.MAX_VALUE;
    public static final int TAG_UNKNOWN = 0;

    int getFieldNumber();

    int getTag();

    <T> void mergeGroupField(T t10, l1<T> l1Var, r rVar);

    <T> void mergeMessageField(T t10, l1<T> l1Var, r rVar);

    boolean readBool();

    void readBoolList(List<Boolean> list);

    k readBytes();

    void readBytesList(List<k> list);

    double readDouble();

    void readDoubleList(List<Double> list);

    int readEnum();

    void readEnumList(List<Integer> list);

    int readFixed32();

    void readFixed32List(List<Integer> list);

    long readFixed64();

    void readFixed64List(List<Long> list);

    float readFloat();

    void readFloatList(List<Float> list);

    @Deprecated
    <T> T readGroup(Class<T> cls, r rVar);

    @Deprecated
    <T> T readGroupBySchemaWithCheck(l1<T> l1Var, r rVar);

    @Deprecated
    <T> void readGroupList(List<T> list, l1<T> l1Var, r rVar);

    @Deprecated
    <T> void readGroupList(List<T> list, Class<T> cls, r rVar);

    int readInt32();

    void readInt32List(List<Integer> list);

    long readInt64();

    void readInt64List(List<Long> list);

    <K, V> void readMap(Map<K, V> map, m0.b<K, V> bVar, r rVar);

    <T> T readMessage(Class<T> cls, r rVar);

    <T> T readMessageBySchemaWithCheck(l1<T> l1Var, r rVar);

    <T> void readMessageList(List<T> list, l1<T> l1Var, r rVar);

    <T> void readMessageList(List<T> list, Class<T> cls, r rVar);

    int readSFixed32();

    void readSFixed32List(List<Integer> list);

    long readSFixed64();

    void readSFixed64List(List<Long> list);

    int readSInt32();

    void readSInt32List(List<Integer> list);

    long readSInt64();

    void readSInt64List(List<Long> list);

    String readString();

    void readStringList(List<String> list);

    void readStringListRequireUtf8(List<String> list);

    String readStringRequireUtf8();

    int readUInt32();

    void readUInt32List(List<Integer> list);

    long readUInt64();

    void readUInt64List(List<Long> list);

    boolean shouldDiscardUnknownFields();

    boolean skipField();
}
