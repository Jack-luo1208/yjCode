package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.JavaScriptModuleRegistry;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.runtime.ReactHostImpl;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yj implements InvocationHandler {
    public final ReactHostImpl a;
    public final Class b;

    public yj(ReactHostImpl reactHostImpl, Class cls) {
        reactHostImpl.getClass();
        this.a = reactHostImpl;
        this.b = cls;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        obj.getClass();
        method.getClass();
        WritableNativeArray fromJavaArgs = objArr != null ? Arguments.fromJavaArgs(objArr) : null;
        String jSModuleName = JavaScriptModuleRegistry.INSTANCE.getJSModuleName(this.b);
        String name = method.getName();
        name.getClass();
        this.a.a(jSModuleName, name, fromJavaArgs);
        return null;
    }
}
