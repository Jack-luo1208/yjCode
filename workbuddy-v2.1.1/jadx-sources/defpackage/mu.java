package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mu extends jo0 {
    public final Function1 i;
    public final ConcurrentHashMap j = new ConcurrentHashMap();

    public mu(Function1 function1) {
        this.i = function1;
    }

    @Override // defpackage.jo0
    public final Object t(Class cls) {
        ConcurrentHashMap concurrentHashMap = this.j;
        Object obj = concurrentHashMap.get(cls);
        if (obj == null) {
            Object invoke = this.i.invoke(cls);
            Object putIfAbsent = concurrentHashMap.putIfAbsent(cls, invoke);
            obj = putIfAbsent == null ? invoke : putIfAbsent;
        }
        obj.getClass();
        return obj;
    }
}
