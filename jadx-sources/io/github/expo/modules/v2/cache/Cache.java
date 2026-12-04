package io.github.expo.modules.v2.cache;

import defpackage.jr0;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0001¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lio/github/expo/modules/v2/cache/Cache;", "", "Key", "Value", "<init>", "()V", "key", "value", "", "put", "(Ljava/lang/Object;Ljava/lang/Object;)V", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/Function0;", "defaultValue", "getOrPut", "(Ljava/lang/Object;Ljr0;)Ljava/lang/Object;", "Ljava/util/concurrent/ConcurrentHashMap;", "store", "Ljava/util/concurrent/ConcurrentHashMap;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Cache<Key, Value> {
    private final ConcurrentHashMap<Key, Value> store = new ConcurrentHashMap<>();

    public final Value get(Key key) {
        key.getClass();
        return this.store.get(key);
    }

    public final Value getOrPut(Key key, jr0 defaultValue) {
        key.getClass();
        defaultValue.getClass();
        Value value = get(key);
        if (value != null) {
            return value;
        }
        Value value2 = (Value) defaultValue.invoke();
        this.store.put(key, value2);
        return value2;
    }

    public final void put(Key key, Value value) {
        key.getClass();
        value.getClass();
        this.store.put(key, value);
    }
}
