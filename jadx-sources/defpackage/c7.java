package defpackage;

import ai.workbuddy.mobile.MainApplication;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Trace;
import android.util.Base64;
import androidx.activity.b;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.defaults.DefaultComponentsRegistry;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.hermes.HermesInstance;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.ReanimatedPackage;
import com.swmansion.worklets.WorkletsPackage;
import com.swmansion.worklets.networking.Networking;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.kotlin.ExpoBridgeModule;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JavaScriptModuleObject;
import expo.modules.kotlin.jni.JavaScriptTypedArray;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.converters.TypeConverter;
import io.github.expo.modules.v2.react.ReactRuntime;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.io.BufferedOutputStream;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class c7 implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ c7(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        n63 a;
        Object obj;
        Unit schemeChangeListener$lambda$0;
        String string;
        boolean installModules$lambda$0;
        long longValue;
        Object obj2;
        Object obj3;
        vt1 mClient_delegate$lambda$1;
        Unit attach$lambda$3;
        b a2;
        TypeConverter converter_delegate$lambda$0;
        TypeConverter converter_delegate$lambda$02;
        int i = this.h;
        int i2 = 5;
        int i3 = 1;
        int i4 = 0;
        Object obj4 = this.i;
        switch (i) {
            case 0:
                d7 d7Var = (d7) obj4;
                p63 p63Var = d7Var.b;
                r63 r63Var = d7Var.a;
                return (p63Var == null || (a = p63Var.a(r63Var)) == null) ? p63.a.a(r63Var) : a;
            case 1:
                Iterator it = ((xa) obj4).i.i.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        if (((xn1) obj).a instanceof t21) {
                        }
                    } else {
                        obj = null;
                    }
                }
                xn1 xn1Var = (xn1) obj;
                qn1 qn1Var = xn1Var != null ? xn1Var.a : null;
                if (!(qn1Var instanceof t21)) {
                    qn1Var = null;
                }
                t21 t21Var = (t21) qn1Var;
                if (t21Var != null) {
                    return t21Var.c;
                }
                return null;
            case 2:
                schemeChangeListener$lambda$0 = AppearanceModule.schemeChangeListener$lambda$0((AppearanceModule) obj4);
                return schemeChangeListener$lambda$0;
            case 3:
                return new e0((Object[]) obj4);
            case 4:
                ((BufferedOutputStream) obj4).flush();
                return Unit.INSTANCE;
            case BinaryTag.DOUBLE /* 5 */:
                File file = new File(((zr) obj4).f().getCacheDir(), ".clipboard");
                file.mkdirs();
                return file;
            case BinaryTag.LIST /* 6 */:
                return ((Iterable) obj4).iterator();
            case BinaryTag.MAP /* 7 */:
                ((x7) obj4).reportFullyDrawn();
                return null;
            case 8:
                return Long.valueOf(((zh2) ((ny) obj4).c).contentLength());
            case 9:
                Bundle bundle = new Bundle();
                SharedPreferences sharedPreferences = (SharedPreferences) ((rz) obj4).i;
                if (sharedPreferences.getLong("expire", 0L) > new Date().getTime() && (string = sharedPreferences.getString("bundle", null)) != null) {
                    byte[] decode = Base64.decode(string, 0);
                    Parcel obtain = Parcel.obtain();
                    obtain.unmarshall(decode, 0, decode.length);
                    obtain.setDataPosition(0);
                    Bundle readBundle = obtain.readBundle(rz.class.getClassLoader());
                    obtain.recycle();
                    if (readBundle != null) {
                        bundle = readBundle;
                    }
                }
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.clear();
                edit.commit();
                return bundle;
            case 10:
                installModules$lambda$0 = ExpoBridgeModule.installModules$lambda$0((ExpoBridgeModule) obj4);
                return Boolean.valueOf(installModules$lambda$0);
            case 11:
                n93 n93Var = (n93) obj4;
                ParcelFileDescriptor h = n93Var.h("r");
                if (h != null) {
                    try {
                        long statSize = h.getStatSize();
                        h.close();
                        Long valueOf = statSize >= 0 ? Long.valueOf(statSize) : null;
                        if (valueOf != null) {
                            longValue = valueOf.longValue();
                            return Long.valueOf(longValue);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            wu1.h(h, th);
                            throw th2;
                        }
                    }
                }
                longValue = n93Var.length();
                return Long.valueOf(longValue);
            case 12:
                li liVar = ((xn0) obj4).i;
                v91 v91Var = xn0.j[0];
                liVar.getClass();
                v91Var.getClass();
                bo0 bo0Var = (bo0) liVar.a;
                if (bo0Var != null) {
                    ((EventDispatcher) bo0Var.c).a(new z90(a21.C((ReactContext) bo0Var.b), bo0Var.a, i2));
                }
                return Unit.INSTANCE;
            case 13:
                go0 go0Var = (go0) obj4;
                ho0 ho0Var = go0Var.f;
                if (ho0Var != ho0.i && ho0Var != ho0.h) {
                    go0Var.d.invoke();
                    go0Var.g = false;
                    go0Var.a();
                }
                return Unit.INSTANCE;
            case 14:
                return Integer.valueOf((int) ((JavaScriptTypedArray) obj4).getProperty("length").getDouble());
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return new zf0(((qa1) obj4).b());
            case 16:
                int i5 = MainApplication.i;
                Context applicationContext = ((MainApplication) obj4).getApplicationContext();
                applicationContext.getClass();
                ArrayList arrayList = new ArrayList(Arrays.asList(new cj1(), new d42(), new dg0(), new y42(), new ReanimatedPackage(), new g52(i3), new g52(i4), new WorkletsPackage()));
                if (f00.m == null) {
                    List u = ij.u();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = u.iterator();
                    while (it2.hasNext()) {
                        ((yv1) it2.next()).a();
                        List list = Collections.EMPTY_LIST;
                        list.getClass();
                        at.W(arrayList2, list);
                    }
                    Iterator it3 = arrayList2.iterator();
                    if (it3.hasNext()) {
                        throw st2.d(it3);
                    }
                    hg0 hg0Var = new hg0(new WeakReference(applicationContext), arrayList, ".expo/.virtual-metro-entry", "index.android.bundle", arrayList2, new HermesInstance(HermesInstance.initHybrid(false)));
                    ComponentFactory componentFactory = new ComponentFactory();
                    DefaultComponentsRegistry.register(componentFactory);
                    Iterator it4 = arrayList2.iterator();
                    if (it4.hasNext()) {
                        throw st2.d(it4);
                    }
                    ReactHostImpl reactHostImpl = new ReactHostImpl(applicationContext, hg0Var, componentFactory);
                    Iterator it5 = arrayList2.iterator();
                    if (it5.hasNext()) {
                        throw st2.d(it5);
                    }
                    reactHostImpl.r.add(new ig0(arrayList2));
                    f00.m = reactHostImpl;
                }
                ReactHostImpl reactHostImpl2 = f00.m;
                reactHostImpl2.getClass();
                return reactHostImpl2;
            case 17:
                qn1 qn1Var2 = (qn1) obj4;
                xa b = qn1Var2.b();
                ao1 ao1Var = b.i;
                try {
                    obj2 = b.a.a.get(pe0.class);
                } catch (Exception unused) {
                    obj2 = null;
                }
                pe0 pe0Var = (pe0) obj2;
                if (pe0Var == null) {
                    return null;
                }
                ao1Var.getClass();
                LinkedHashMap linkedHashMap = ao1Var.i;
                Iterator it6 = linkedHashMap.values().iterator();
                while (true) {
                    if (it6.hasNext()) {
                        obj3 = it6.next();
                        if (((xn1) obj3).a == qn1Var2) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                xn1 xn1Var2 = obj3 instanceof xn1 ? (xn1) obj3 : null;
                if (xn1Var2 != null) {
                    return new o81(xn1Var2, pe0Var, b.b.a);
                }
                String o0 = us.o0(linkedHashMap.keySet(), ", ", null, null, null, 62);
                throw new IllegalArgumentException(("Cannot create an event emitter for module " + qn1Var2.getClass() + " that isn't present in the module registry. Available modules: [" + o0 + "].").toString());
            case 18:
                xn1 xn1Var3 = (xn1) obj4;
                xn1Var3.d = true;
                qn1 qn1Var3 = xn1Var3.a;
                Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(xn1Var3.c().concat(".jsObject"))));
                try {
                    xa b2 = qn1Var3.b();
                    xa xaVar = (xa) qn1Var3.a.get();
                    dj1 dj1Var = xaVar != null ? xaVar.b : null;
                    if (dj1Var == null) {
                        throw new IllegalArgumentException("The module wasn't created! You can't access the hosting runtime.");
                    }
                    JNIDeallocator jNIDeallocator = dj1Var.e;
                    JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(jNIDeallocator);
                    xn1.a(xn1Var3, jSDecoratorsBridgingObject, b2, dj1Var);
                    JavaScriptModuleObject javaScriptModuleObject = new JavaScriptModuleObject(jNIDeallocator, xn1Var3.c());
                    javaScriptModuleObject.decorate(jSDecoratorsBridgingObject);
                    return javaScriptModuleObject;
                } finally {
                    Trace.endSection();
                }
            case 19:
                mClient_delegate$lambda$1 = Networking.mClient_delegate$lambda$1((Networking) obj4);
                return mClient_delegate$lambda$1;
            case 20:
                final yx1 yx1Var = (yx1) obj4;
                return new ke0() { // from class: wx1
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code restructure failed: missing block: B:10:0x0058, code lost:
                    
                        if (r2 == null) goto L44;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:11:0x005a, code lost:
                    
                        r2 = r2.f.get(java.lang.Integer.valueOf(r2.b));
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:12:0x0066, code lost:
                    
                        if (r2 == null) goto L42;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:13:0x0068, code lost:
                    
                        r2 = ((java.util.List) r2).iterator();
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:15:0x0072, code lost:
                    
                        if (r2.hasNext() == false) goto L48;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:17:0x007c, code lost:
                    
                        if (((defpackage.o43) r2.next()).a != r3) goto L50;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
                    
                        return true;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
                    
                        defpackage.w82.r("Required value was null.");
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
                    
                        return false;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
                    
                        defpackage.w82.r("Required value was null.");
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:26:0x0088, code lost:
                    
                        return false;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:28:0x0029, code lost:
                    
                        if (r4.equals("topPointerCancel") == false) goto L27;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:30:0x0032, code lost:
                    
                        if (r4.equals("topPointerUp") == false) goto L27;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:32:0x003b, code lost:
                    
                        if (r4.equals("topPointerOver") != false) goto L30;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:34:0x0044, code lost:
                    
                        if (r4.equals("topPointerMove") == false) goto L27;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:36:0x004d, code lost:
                    
                        if (r4.equals("topPointerDown") == false) goto L27;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
                    
                        if (r4.equals("topPointerOut") == false) goto L27;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:9:0x0054, code lost:
                    
                        r2 = r2.i;
                     */
                    @Override // defpackage.ke0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean a(int r3, java.lang.String r4) {
                        /*
                            r2 = this;
                            r4.getClass()
                            yx1 r2 = defpackage.yx1.this
                            java.lang.String r0 = r2.f
                            if (r0 == 0) goto L89
                            boolean r0 = r4.equals(r0)
                            r1 = 0
                            if (r0 != 0) goto L12
                            goto L80
                        L12:
                            int r0 = r4.hashCode()
                            switch(r0) {
                                case -1304584214: goto L47;
                                case -1304316135: goto L3e;
                                case -1304250340: goto L35;
                                case -1065042973: goto L2c;
                                case 383186882: goto L23;
                                case 1343400710: goto L1a;
                                default: goto L19;
                            }
                        L19:
                            goto L4f
                        L1a:
                            java.lang.String r0 = "topPointerOut"
                            boolean r4 = r4.equals(r0)
                            if (r4 != 0) goto L54
                            goto L4f
                        L23:
                            java.lang.String r0 = "topPointerCancel"
                            boolean r4 = r4.equals(r0)
                            if (r4 != 0) goto L54
                            goto L4f
                        L2c:
                            java.lang.String r0 = "topPointerUp"
                            boolean r4 = r4.equals(r0)
                            if (r4 != 0) goto L54
                            goto L4f
                        L35:
                            java.lang.String r0 = "topPointerOver"
                            boolean r4 = r4.equals(r0)
                            if (r4 == 0) goto L4f
                            goto L54
                        L3e:
                            java.lang.String r0 = "topPointerMove"
                            boolean r4 = r4.equals(r0)
                            if (r4 != 0) goto L54
                            goto L4f
                        L47:
                            java.lang.String r0 = "topPointerDown"
                            boolean r4 = r4.equals(r0)
                            if (r4 != 0) goto L54
                        L4f:
                            int r2 = r2.b
                            if (r2 != r3) goto L80
                            goto L7e
                        L54:
                            xx1 r2 = r2.i
                            java.lang.String r4 = "Required value was null."
                            if (r2 == 0) goto L85
                            java.util.HashMap r0 = r2.f
                            int r2 = r2.b
                            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                            java.lang.Object r2 = r0.get(r2)
                            if (r2 == 0) goto L81
                            java.util.List r2 = (java.util.List) r2
                            java.util.Iterator r2 = r2.iterator()
                        L6e:
                            boolean r4 = r2.hasNext()
                            if (r4 == 0) goto L80
                            java.lang.Object r4 = r2.next()
                            o43 r4 = (defpackage.o43) r4
                            int r4 = r4.a
                            if (r4 != r3) goto L6e
                        L7e:
                            r2 = 1
                            return r2
                        L80:
                            return r1
                        L81:
                            defpackage.w82.r(r4)
                            return r1
                        L85:
                            defpackage.w82.r(r4)
                            return r1
                        L89:
                            java.lang.String r2 = "_eventName"
                            defpackage.a21.Z(r2)
                            r2 = 0
                            throw r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx1.a(int, java.lang.String):boolean");
                    }
                };
            case 21:
                attach$lambda$3 = ReactRuntime.Companion.attach$lambda$3((ReactRuntime) obj4);
                return attach$lambda$3;
            case 22:
                return new rr2((pm2) obj4);
            case 23:
                return obj4;
            case 24:
                Context context = ((ev2) obj4).E.getContext();
                ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
                Object currentActivity = reactContext != null ? reactContext.getCurrentActivity() : null;
                ju1 ju1Var = currentActivity instanceof ju1 ? (ju1) currentActivity : null;
                if (ju1Var != null && (a2 = ju1Var.a()) != null) {
                    a2.c();
                }
                return Unit.INSTANCE;
            case 25:
                converter_delegate$lambda$0 = TypeDescriptor.Parametrized.converter_delegate$lambda$0((TypeDescriptor.Parametrized) obj4);
                return converter_delegate$lambda$0;
            case 26:
                converter_delegate$lambda$02 = TypeDescriptor.Simple.converter_delegate$lambda$0((TypeDescriptor.Simple) obj4);
                return converter_delegate$lambda$02;
            default:
                return (da1) obj4;
        }
    }
}
