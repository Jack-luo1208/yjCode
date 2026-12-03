package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class al0 implements ReadableMap {
    public final ReadableMap h;
    public final ArrayList i;
    public final yk0 j;

    public al0(ReadableMap readableMap, ArrayList arrayList) {
        readableMap.getClass();
        this.h = readableMap;
        this.i = arrayList;
        this.j = new yk0(readableMap.getEntryIterator(), new zk0(this, 1));
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final ReadableArray getArray(String str) {
        str.getClass();
        return this.h.getArray(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final boolean getBoolean(String str) {
        str.getClass();
        return this.h.getBoolean(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final double getDouble(String str) {
        str.getClass();
        return this.h.getDouble(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final Dynamic getDynamic(String str) {
        str.getClass();
        return this.h.getDynamic(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final Iterator getEntryIterator() {
        return this.j;
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final int getInt(String str) {
        str.getClass();
        return this.h.getInt(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final long getLong(String str) {
        str.getClass();
        return this.h.getLong(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final ReadableMap getMap(String str) {
        str.getClass();
        return this.h.getMap(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final String getString(String str) {
        str.getClass();
        return this.h.getString(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final ReadableType getType(String str) {
        str.getClass();
        return this.h.getType(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final boolean hasKey(String str) {
        str.getClass();
        return this.h.hasKey(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final boolean isNull(String str) {
        str.getClass();
        return this.h.isNull(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final ReadableMapKeySetIterator keySetIterator() {
        return new rz(this.h.keySetIterator(), new zk0(this, 0));
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final HashMap toHashMap() {
        return this.h.toHashMap();
    }
}
