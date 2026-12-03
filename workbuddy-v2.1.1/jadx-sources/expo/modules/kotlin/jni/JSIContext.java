package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import defpackage.a21;
import defpackage.ao1;
import defpackage.bs;
import defpackage.eq2;
import defpackage.fq;
import defpackage.i9;
import defpackage.ir2;
import defpackage.pk2;
import defpackage.qk0;
import defpackage.r63;
import defpackage.sa0;
import defpackage.sq;
import defpackage.us;
import defpackage.wa;
import defpackage.xa;
import defpackage.xn1;
import defpackage.xp;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u001f\b\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0086 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086 ¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aH\u0086 ¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u001aH\u0086 ¢\u0006\u0004\b\u001d\u0010\u001cJ\u0018\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0086 ¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\rH\u0086 ¢\u0006\u0004\b\"\u0010#J \u0010'\u001a\u00020\r2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001aH\u0086 ¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\rH\u0086 ¢\u0006\u0004\b)\u0010#J\u001d\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\u0006\u0010*\u001a\u00020$H\u0007¢\u0006\u0004\b,\u0010-J\u001d\u00100\u001a\u0004\u0018\u00010/2\n\u0010.\u001a\u0006\u0012\u0002\b\u00030+H\u0007¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u0004\u0018\u0001032\u0006\u00102\u001a\u00020\u0013H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u00102\u001a\u00020\u0013H\u0007¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001309H\u0007¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020<2\u0006\u0010&\u001a\u00020\u001aH\u0007¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u0004\u0018\u00010\u001a2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\bB\u0010CJ#\u0010D\u001a\u00020\r2\n\u0010=\u001a\u0006\u0012\u0002\b\u00030+2\u0006\u0010&\u001a\u00020\u001aH\u0007¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u0004\u0018\u00010\u001a2\n\u0010=\u001a\u0006\u0012\u0002\b\u00030+H\u0007¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010HR\u0018\u0010I\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lexpo/modules/kotlin/jni/JSIContext;", "Lexpo/modules/kotlin/jni/Destructible;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/facebook/jni/HybridData;", "mHybridData", "Ljava/lang/ref/WeakReference;", "Lpk2;", "runtimeHolder", "<init>", "(Lcom/facebook/jni/HybridData;Ljava/lang/ref/WeakReference;)V", "Lexpo/modules/kotlin/jni/JSHeapAccessExecutor;", "executor", "", "setJSHeapAccessExecutor$expo_modules_core_release", "(Lexpo/modules/kotlin/jni/JSHeapAccessExecutor;)V", "setJSHeapAccessExecutor", "getJSHeapAccessExecutor", "()Lexpo/modules/kotlin/jni/JSHeapAccessExecutor;", "", "script", "Lexpo/modules/kotlin/jni/JavaScriptValue;", "evaluateScript", "(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptValue;", "evaluateVoidScript", "(Ljava/lang/String;)V", "Lexpo/modules/kotlin/jni/JavaScriptObject;", "global", "()Lexpo/modules/kotlin/jni/JavaScriptObject;", "createObject", "Ljava/lang/Runnable;", "runnable", "scheduleOnJSThread", "(Ljava/lang/Runnable;)V", "drainJSEventLoop", "()V", "", "id", "js", "setNativeStateForSharedObject", "(ILexpo/modules/kotlin/jni/JavaScriptObject;)V", "installModuleClasses", "objectId", "Ljava/lang/Class;", "getNativeSharedObjectClass", "(I)Ljava/lang/Class;", "nativeClass", "Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "buildClassDecorator", "(Ljava/lang/Class;)Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "name", "Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "getJavaScriptModuleObject", "(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "", "hasModule", "(Ljava/lang/String;)Z", "", "getJavaScriptModulesName", "()[Ljava/lang/String;", "", "native", "registerSharedObject", "(Ljava/lang/Object;Lexpo/modules/kotlin/jni/JavaScriptObject;)V", "getSharedObject", "(I)Lexpo/modules/kotlin/jni/JavaScriptObject;", "deleteSharedObject", "(I)V", "registerClass", "(Ljava/lang/Class;Lexpo/modules/kotlin/jni/JavaScriptObject;)V", "getJavascriptClass", "(Ljava/lang/Class;)Lexpo/modules/kotlin/jni/JavaScriptObject;", "Lcom/facebook/jni/HybridData;", "jsHeapAccessExecutor", "Lexpo/modules/kotlin/jni/JSHeapAccessExecutor;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class JSIContext implements Destructible, AutoCloseable {
    public final WeakReference h;
    private JSHeapAccessExecutor jsHeapAccessExecutor;
    private final HybridData mHybridData;

    public JSIContext(HybridData hybridData, WeakReference<pk2> weakReference) {
        hybridData.getClass();
        weakReference.getClass();
        this.mHybridData = hybridData;
        this.h = weakReference;
    }

    @Override // expo.modules.kotlin.jni.Destructible
    /* renamed from: b, reason: from getter */
    public final HybridData getMHybridData() {
        return this.mHybridData;
    }

    public final JSDecoratorsBridgingObject buildClassDecorator(Class<?> nativeClass) {
        xa a;
        Object obj;
        nativeClass.getClass();
        pk2 pk2Var = (pk2) this.h.get();
        if (pk2Var != null && (a = pk2Var.a()) != null) {
            sa0 sa0Var = new sa0(new qk0(us.b0(a.i), new xp(11), eq2.h));
            while (true) {
                if (!sa0Var.hasNext()) {
                    obj = null;
                    break;
                }
                obj = sa0Var.next();
                r63 r63Var = ((fq) obj).b.d;
                if (a21.h(r63Var != null ? r63Var.a.a() : null, nativeClass)) {
                    break;
                }
            }
            fq fqVar = (fq) obj;
            if (fqVar != null) {
                JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(pk2Var.c());
                jSDecoratorsBridgingObject.a(fqVar, a, pk2Var);
                return jSDecoratorsBridgingObject;
            }
        }
        return null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        JSHeapAccessExecutor jSHeapAccessExecutor = this.jsHeapAccessExecutor;
        if (jSHeapAccessExecutor != null) {
            jSHeapAccessExecutor.invalidate();
        }
        this.jsHeapAccessExecutor = null;
        this.mHybridData.resetNative();
    }

    public final native JavaScriptObject createObject();

    public final void deleteSharedObject(int id) {
        i9 e;
        SharedObject sharedObject;
        Pair pair;
        pk2 pk2Var = (pk2) this.h.get();
        if (pk2Var == null || (e = pk2Var.e()) == null) {
            return;
        }
        synchronized (e) {
            Pair pair2 = (Pair) ((LinkedHashMap) e.d).get(new ir2(id));
            sharedObject = pair2 != null ? (SharedObject) pair2.h : null;
        }
        if (sharedObject == null) {
            return;
        }
        synchronized (e) {
            pair = (Pair) ((LinkedHashMap) e.d).remove(new ir2(id));
        }
        if (pair != null) {
            SharedObject sharedObject2 = (SharedObject) pair.h;
            sharedObject2.h = 0;
            sharedObject2.n();
        }
    }

    public final native void drainJSEventLoop();

    public final native JavaScriptValue evaluateScript(String script);

    public final native void evaluateVoidScript(String script);

    public final void finalize() {
        close();
    }

    /* renamed from: getJSHeapAccessExecutor, reason: from getter */
    public final JSHeapAccessExecutor getJsHeapAccessExecutor() {
        return this.jsHeapAccessExecutor;
    }

    public final JavaScriptModuleObject getJavaScriptModuleObject(String name) {
        xa a;
        ao1 ao1Var;
        xn1 h;
        name.getClass();
        pk2 pk2Var = (pk2) this.h.get();
        if (pk2Var == null || (a = pk2Var.a()) == null || (ao1Var = a.i) == null || (h = ao1Var.h(name)) == null) {
            return null;
        }
        return (JavaScriptModuleObject) h.e.getValue();
    }

    public final String[] getJavaScriptModulesName() {
        xa a;
        ao1 ao1Var;
        LinkedHashMap linkedHashMap;
        Set keySet;
        String[] strArr;
        pk2 pk2Var = (pk2) this.h.get();
        return (pk2Var == null || (a = pk2Var.a()) == null || (ao1Var = a.i) == null || (linkedHashMap = ao1Var.i) == null || (keySet = linkedHashMap.keySet()) == null || (strArr = (String[]) keySet.toArray(new String[0])) == null) ? new String[0] : strArr;
    }

    public final JavaScriptObject getJavascriptClass(Class<?> r1) {
        sq b;
        r1.getClass();
        pk2 pk2Var = (pk2) this.h.get();
        if (pk2Var == null || (b = pk2Var.b()) == null) {
            return null;
        }
        return (JavaScriptObject) b.a.get(r1);
    }

    public final Class<?> getNativeSharedObjectClass(int objectId) {
        xa a;
        SharedObject l;
        pk2 pk2Var = (pk2) this.h.get();
        if (pk2Var == null || (a = pk2Var.a()) == null || (l = a.b.f.l(objectId)) == null) {
            return null;
        }
        return l.getClass();
    }

    public final JavaScriptObject getSharedObject(int id) {
        SharedObject l;
        JavaScriptWeakObject javaScriptWeakObject;
        pk2 pk2Var = (pk2) this.h.get();
        JavaScriptObject javaScriptObject = null;
        if (pk2Var == null || (l = pk2Var.e().l(id)) == null) {
            return null;
        }
        i9 e = pk2Var.e();
        e.getClass();
        synchronized (e) {
            Pair pair = (Pair) ((LinkedHashMap) e.d).get(new ir2(l.h));
            if (pair != null && (javaScriptWeakObject = (JavaScriptWeakObject) pair.i) != null) {
                javaScriptObject = javaScriptWeakObject.lock();
            }
        }
        return javaScriptObject;
    }

    public final native JavaScriptObject global();

    public final boolean hasModule(String name) {
        xa a;
        ao1 ao1Var;
        name.getClass();
        pk2 pk2Var = (pk2) this.h.get();
        if (pk2Var == null || (a = pk2Var.a()) == null || (ao1Var = a.i) == null) {
            return false;
        }
        return ao1Var.i.containsKey(name);
    }

    public final native void installModuleClasses();

    public final void registerClass(Class<?> r3, JavaScriptObject js) {
        sq b;
        r3.getClass();
        js.getClass();
        pk2 pk2Var = (pk2) this.h.get();
        if (pk2Var == null || (b = pk2Var.b()) == null) {
            return;
        }
        js.a(new wa(b, 1, r3));
        b.a.put(r3, js);
    }

    public final void registerSharedObject(Object r5, JavaScriptObject js) {
        i9 e;
        int i;
        r5.getClass();
        js.getClass();
        pk2 pk2Var = (pk2) this.h.get();
        if (pk2Var == null || (e = pk2Var.e()) == null) {
            return;
        }
        SharedObject sharedObject = (SharedObject) r5;
        synchronized (e) {
            i = e.b;
            e.b = i + 1;
        }
        sharedObject.h = i;
        JavaScriptObject.d(i, js);
        pk2 pk2Var2 = (pk2) ((WeakReference) e.c).get();
        if (pk2Var2 == null) {
            throw new bs(10);
        }
        pk2Var2.d().setNativeStateForSharedObject(i, js);
        if (sharedObject instanceof SharedRef) {
            JavaScriptObject.e(((SharedRef) sharedObject).k, js);
        }
        JavaScriptWeakObject createWeak = js.createWeak();
        synchronized (e) {
            ((LinkedHashMap) e.d).put(new ir2(i), new Pair(sharedObject, createWeak));
        }
        if (sharedObject.i.get() == null) {
            sharedObject.i = new WeakReference(pk2Var2);
        }
    }

    public final native void scheduleOnJSThread(Runnable runnable);

    public final void setJSHeapAccessExecutor$expo_modules_core_release(JSHeapAccessExecutor executor) {
        this.jsHeapAccessExecutor = executor;
    }

    public final native void setNativeStateForSharedObject(int id, JavaScriptObject js);
}
