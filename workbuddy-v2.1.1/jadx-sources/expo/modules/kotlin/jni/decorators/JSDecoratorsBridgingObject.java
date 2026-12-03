package expo.modules.kotlin.jni.decorators;

import android.os.Trace;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import defpackage.b7;
import defpackage.dd;
import defpackage.dj1;
import defpackage.ed3;
import defpackage.ej;
import defpackage.f00;
import defpackage.fq;
import defpackage.iu;
import defpackage.jf;
import defpackage.o02;
import defpackage.ot1;
import defpackage.pk2;
import defpackage.pz2;
import defpackage.r63;
import defpackage.xa;
import defpackage.zu;
import expo.modules.kotlin.jni.Destructible;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIAsyncFunctionBody;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.JNINoArgsFunctionBody;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\b\u0010\tJF\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0086 ¢\u0006\u0004\b\u0016\u0010\u0017J>\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0015\u001a\u00020\u0018H\u0086 ¢\u0006\u0004\b\u0019\u0010\u001aJX\u0010!\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u0014H\u0086 ¢\u0006\u0004\b!\u0010\"J\"\u0010$\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010#H\u0086 ¢\u0006\u0004\b$\u0010%J \u0010'\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0000H\u0086 ¢\u0006\u0004\b'\u0010(J\\\u0010.\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\f\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\u0006\u0010-\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0086 ¢\u0006\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "Lexpo/modules/kotlin/jni/Destructible;", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "Lcom/facebook/react/bridge/NativeMap;", "constants", "", "registerConstants", "(Lcom/facebook/react/bridge/NativeMap;)V", "", "name", "", "takesOwner", "enumerable", "", "Lexpo/modules/kotlin/jni/ExpectedType;", "desiredTypes", "", "cppReturnType", "Lexpo/modules/kotlin/jni/JNIFunctionBody;", "body", "registerSyncFunction", "(Ljava/lang/String;ZZ[Lexpo/modules/kotlin/jni/ExpectedType;ILexpo/modules/kotlin/jni/JNIFunctionBody;)V", "Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;", "registerAsyncFunction", "(Ljava/lang/String;ZZ[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;)V", "getterTakesOwner", "getterExpectedType", "getter", "setterTakesOwner", "setterExpectedType", "setter", "registerProperty", "(Ljava/lang/String;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V", "Lexpo/modules/kotlin/jni/JNINoArgsFunctionBody;", "registerConstant", "(Ljava/lang/String;Lexpo/modules/kotlin/jni/JNINoArgsFunctionBody;)V", "jsDecoratorsBridgingObject", "registerObject", "(Ljava/lang/String;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;)V", "prototypeDecorator", "constructorDecorator", "Ljava/lang/Class;", "ownerClass", "isSharedRef", "registerClass", "(Ljava/lang/String;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;ZLjava/lang/Class;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class JSDecoratorsBridgingObject implements Destructible {
    private final HybridData mHybridData;

    public JSDecoratorsBridgingObject(JNIDeallocator jNIDeallocator) {
        jNIDeallocator.getClass();
        this.mHybridData = initHybrid();
        jNIDeallocator.addReference(this);
    }

    private final native HybridData initHybrid();

    public final void a(fq fqVar, xa xaVar, pk2 pk2Var) {
        fqVar.getClass();
        ot1 ot1Var = fqVar.e;
        String str = fqVar.a;
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat("Attaching class " + str)));
        try {
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(pk2Var.c());
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject2 = new JSDecoratorsBridgingObject(pk2Var.c());
            jSDecoratorsBridgingObject.c(ot1Var);
            jSDecoratorsBridgingObject.d(ot1Var, str, xaVar);
            jSDecoratorsBridgingObject.e(ot1Var, xaVar);
            jSDecoratorsBridgingObject2.f(fqVar, str, xaVar);
            pz2 pz2Var = fqVar.b;
            r63 r63Var = pz2Var.d;
            registerClass(fqVar.a, jSDecoratorsBridgingObject, jSDecoratorsBridgingObject2, pz2Var.d(), r63Var != null ? r63Var.a.a() : null, fqVar.f, (ExpectedType[]) pz2Var.c().toArray(new ExpectedType[0]), new dd(pz2Var, str, xaVar));
        } finally {
            Trace.endSection();
        }
    }

    @Override // expo.modules.kotlin.jni.Destructible
    /* renamed from: b, reason: from getter */
    public final HybridData getMHybridData() {
        return this.mHybridData;
    }

    public final void c(ot1 ot1Var) {
        Map map = (Map) ot1Var.a.invoke();
        LinkedHashMap linkedHashMap = ot1Var.f;
        if (linkedHashMap.isEmpty() && map.isEmpty()) {
            return;
        }
        Trace.beginSection(f00.p0("[ExpoModulesCore] Exporting constants"));
        try {
            if (!map.isEmpty()) {
                registerConstants(Arguments.makeNativeMap((Map<String, ? extends Object>) map));
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                zu zuVar = (zu) ((Map.Entry) it.next()).getValue();
                zuVar.getClass();
                registerConstant(zuVar.a, new ej(1, zuVar));
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void d(ot1 ot1Var, String str, xa xaVar) {
        str.getClass();
        iu a = ot1Var.a();
        if (a.hasNext()) {
            Trace.beginSection(f00.p0("[ExpoModulesCore] Attaching functions"));
            while (a.hasNext()) {
                try {
                    ((b7) a.next()).a(xaVar, this, str);
                } finally {
                    Trace.endSection();
                }
            }
        }
    }

    public final void e(ot1 ot1Var, xa xaVar) {
        LinkedHashMap linkedHashMap = ot1Var.e;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        Trace.beginSection(f00.p0("[ExpoModulesCore] Attaching properties"));
        try {
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((o02) ((Map.Entry) it.next()).getValue()).a(xaVar, this);
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void f(fq fqVar, String str, xa xaVar) {
        fqVar.getClass();
        str.getClass();
        Iterator it = fqVar.c.values().iterator();
        Iterator it2 = fqVar.d.values().iterator();
        it.getClass();
        it2.getClass();
        if (!it.hasNext() && !it2.hasNext()) {
            return;
        }
        Trace.beginSection(f00.p0("[ExpoModulesCore] Attaching static functions"));
        while (true) {
            try {
                if (!it.hasNext() && !it2.hasNext()) {
                    return;
                } else {
                    ((b7) (it.hasNext() ? it.next() : it2.next())).a(xaVar, this, str);
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void finalize() {
        this.mHybridData.resetNative();
    }

    public final void g(ed3 ed3Var, String str, String str2, xa xaVar, dj1 dj1Var) {
        ed3Var.getClass();
        String str3 = ed3Var.d;
        str2.getClass();
        List list = ed3Var.h;
        if (list.isEmpty()) {
            return;
        }
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat("Attaching view prototype for " + str3)));
        try {
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(dj1Var.e);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((jf) it.next()).a(xaVar, jSDecoratorsBridgingObject, str3);
            }
            if (!str2.equals("DEFAULT_MODULE_VIEW")) {
                str = str + "_" + str3;
            }
            registerObject(str, jSDecoratorsBridgingObject);
        } finally {
            Trace.endSection();
        }
    }

    public final native void registerAsyncFunction(String name, boolean takesOwner, boolean enumerable, ExpectedType[] desiredTypes, JNIAsyncFunctionBody body);

    public final native void registerClass(String name, JSDecoratorsBridgingObject prototypeDecorator, JSDecoratorsBridgingObject constructorDecorator, boolean takesOwner, Class<?> ownerClass, boolean isSharedRef, ExpectedType[] desiredTypes, JNIFunctionBody body);

    public final native void registerConstant(String name, JNINoArgsFunctionBody getter);

    public final native void registerConstants(NativeMap constants);

    public final native void registerObject(String name, JSDecoratorsBridgingObject jsDecoratorsBridgingObject);

    public final native void registerProperty(String name, boolean getterTakesOwner, ExpectedType[] getterExpectedType, JNIFunctionBody getter, boolean setterTakesOwner, ExpectedType[] setterExpectedType, JNIFunctionBody setter);

    public final native void registerSyncFunction(String name, boolean takesOwner, boolean enumerable, ExpectedType[] desiredTypes, int cppReturnType, JNIFunctionBody body);
}
