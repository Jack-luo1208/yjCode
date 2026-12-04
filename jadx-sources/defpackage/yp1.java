package defpackage;

import android.util.SparseArray;
import com.facebook.react.animated.EventAnimationDriver;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yp1 implements ne0 {
    public final ReactApplicationContext a;
    public int f;
    public boolean h;
    public boolean i;
    public final SparseArray b = new SparseArray();
    public final SparseArray c = new SparseArray();
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final LinkedList g = new LinkedList();

    public yp1(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
    }

    public final void a(int i, String str, ReadableMap readableMap) {
        int i2 = readableMap.getInt("animatedValueTag");
        l5 l5Var = (l5) this.b.get(i2);
        if (l5Var == null) {
            w82.g(st2.g("addAnimatedEventToView: Animated node with tag [", i2, "] does not exist"));
            return;
        }
        if (!(l5Var instanceof sa3)) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node on view [" + i + "] connected to event handler (" + str + ") should be of type ValueAnimatedNode");
        }
        ReadableArray array = readableMap.getArray("nativeEventPath");
        if (array == null) {
            w82.r("Required value was null.");
            return;
        }
        ArrayList arrayList = new ArrayList(array.size());
        int size = array.size();
        for (int i3 = 0; i3 < size; i3++) {
            String string = array.getString(i3);
            if (string == null) {
                w82.r("Required value was null.");
                return;
            }
            arrayList.add(string);
        }
        if (gy2.D0(str, "on", false)) {
            str = "top".concat(str.substring(2));
        }
        this.e.add(new EventAnimationDriver(str, i, arrayList, (sa3) l5Var));
        if (str.equals("topScroll")) {
            a(i, "topScrollEnded", readableMap);
        }
    }

    public final void b(int i, int i2) {
        l5 l5Var = (l5) this.b.get(i);
        if (l5Var == null) {
            w82.g(st2.g("connectAnimatedNodeToView: Animated node with tag [", i, "] does not exist"));
            return;
        }
        if (!(l5Var instanceof y02)) {
            w82.g(st2.g("connectAnimatedNodeToView: Animated node connected to view [", i2, "] should be of type PropsAnimatedNode"));
            return;
        }
        UIManager E = a21.E(this.a);
        if (E == null) {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(jv1.d(i2, "connectAnimatedNodeToView: Animated node could not be connected to UIManager - uiManager disappeared for tag: ")));
            return;
        }
        y02 y02Var = (y02) l5Var;
        int i3 = y02Var.f;
        if (i3 != -1) {
            w82.g(st2.e(y02Var.d, i3, "Animated node ", " is already attached to a view: "));
            return;
        }
        y02Var.f = i2;
        y02Var.i = E;
        this.d.put(i, l5Var);
    }

    public final void c(int i, int i2) {
        SparseArray sparseArray = this.b;
        l5 l5Var = (l5) sparseArray.get(i);
        if (l5Var == null) {
            w82.g(st2.g("connectAnimatedNodes: Animated node with tag (parent) [", i, "] does not exist"));
            return;
        }
        l5 l5Var2 = (l5) sparseArray.get(i2);
        if (l5Var2 == null) {
            w82.g(st2.g("connectAnimatedNodes: Animated node with tag (child) [", i2, "] does not exist"));
            return;
        }
        ArrayList arrayList = l5Var.a;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            l5Var.a = arrayList;
        }
        arrayList.add(l5Var2);
        l5Var2.a(l5Var);
        this.d.put(i2, l5Var2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void d(int i, ReadableMap readableMap) {
        l5 w3Var;
        SparseArray sparseArray = this.b;
        if (sparseArray.get(i) != null) {
            w82.g(st2.g("createAnimatedNode: Animated node [", i, "] already exists"));
            return;
        }
        String string = readableMap.getString("type");
        if (string != null) {
            switch (string.hashCode()) {
                case -1774341004:
                    if (string.equals("subtraction")) {
                        w3Var = new w3(readableMap, this, 3);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case -1226589444:
                    if (string.equals("addition")) {
                        w3Var = new w3(readableMap, this, 0);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case -1023368385:
                    if (string.equals("object")) {
                        w3Var = new mt1(readableMap, this);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case 94842723:
                    if (string.equals("color")) {
                        w3Var = new ct(readableMap, this, this.a);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case 106940784:
                    if (string.equals("props")) {
                        w3Var = new y02(readableMap, this);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case 109780401:
                    if (string.equals("style")) {
                        w3Var = new hy2(readableMap, this);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case 111972721:
                    if (string.equals("value")) {
                        w3Var = new sa3(readableMap);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case 364720301:
                    if (string.equals("division")) {
                        w3Var = new w3(readableMap, this, 1);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case 559331748:
                    if (string.equals("interpolation")) {
                        w3Var = new u11(readableMap);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case 668845958:
                    if (string.equals("multiplication")) {
                        w3Var = new w3(readableMap, this, 2);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case 1052666732:
                    if (string.equals("transform")) {
                        w3Var = new z43(readableMap, this);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case 1227434359:
                    if (string.equals("modulus")) {
                        w3Var = new go1(readableMap, this);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case 1270488759:
                    if (string.equals("tracking")) {
                        w3Var = new u43(readableMap, this);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
                case 1300649942:
                    if (string.equals("diffclamp")) {
                        w3Var = new z60(readableMap, this);
                        w3Var.d = i;
                        sparseArray.put(i, w3Var);
                        this.d.put(i, w3Var);
                        return;
                    }
                    break;
            }
        }
        w82.g(st2.j("Unsupported node type: ", string));
    }

    public final void e(int i, int i2) {
        l5 l5Var = (l5) this.b.get(i);
        if (l5Var == null) {
            w82.g(st2.g("disconnectAnimatedNodeFromView: Animated node with tag [", i, "] does not exist"));
            return;
        }
        if (!(l5Var instanceof y02)) {
            w82.g(st2.g("disconnectAnimatedNodeFromView: Animated node connected to view [", i2, "] should be of type PropsAnimatedNode"));
            return;
        }
        y02 y02Var = (y02) l5Var;
        int i3 = y02Var.f;
        if (i3 == i2 || i3 == -1) {
            y02Var.f = -1;
        } else {
            w82.g(st2.e(i2, i3, "Attempting to disconnect view that has not been connected with the given animated node: ", " but is connected to view "));
        }
    }

    public final void f(int i, int i2) {
        SparseArray sparseArray = this.b;
        l5 l5Var = (l5) sparseArray.get(i);
        if (l5Var == null) {
            w82.g(st2.g("disconnectAnimatedNodes: Animated node with tag (parent) [", i, "] does not exist"));
            return;
        }
        l5 l5Var2 = (l5) sparseArray.get(i2);
        if (l5Var2 == null) {
            w82.g(st2.g("disconnectAnimatedNodes: Animated node with tag (child) [", i2, "] does not exist"));
            return;
        }
        ArrayList arrayList = l5Var.a;
        if (arrayList != null) {
            l5Var2.b(l5Var);
            arrayList.remove(l5Var2);
        }
        this.d.put(i2, l5Var2);
    }

    public final void g(int i) {
        l5 l5Var = (l5) this.b.get(i);
        if (l5Var == null || !(l5Var instanceof sa3)) {
            w82.g(st2.g("extractAnimatedNodeOffset: Animated node [", i, "] does not exist, or is not a 'value' node"));
            return;
        }
        sa3 sa3Var = (sa3) l5Var;
        sa3Var.f += sa3Var.e;
        sa3Var.e = 0.0d;
    }

    public final void h(int i) {
        l5 l5Var = (l5) this.b.get(i);
        if (l5Var == null || !(l5Var instanceof sa3)) {
            w82.g(st2.g("flattenAnimatedNodeOffset: Animated node [", i, "] does not exist, or is not a 'value' node"));
            return;
        }
        sa3 sa3Var = (sa3) l5Var;
        sa3Var.e += sa3Var.f;
        sa3Var.f = 0.0d;
    }

    public final l5 i(int i) {
        return (l5) this.b.get(i);
    }

    public final void j(int i, Callback callback) {
        l5 l5Var = (l5) this.b.get(i);
        if (l5Var == null || !(l5Var instanceof sa3)) {
            w82.g(st2.g("getValue: Animated node with tag [", i, "] does not exist or is not a 'value' node"));
            return;
        }
        double f = ((sa3) l5Var).f();
        if (callback != null) {
            callback.invoke(Double.valueOf(f));
            return;
        }
        WritableMap createMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("tag", i);
        readableMapBuilder.put("value", f);
        this.a.emitDeviceEvent("onNativeAnimatedModuleGetValue", createMap);
    }

    public final void k(me0 me0Var) {
        LinkedList linkedList;
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ke0 f = me0Var.f();
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (true) {
            boolean hasNext = it.hasNext();
            linkedList = this.g;
            if (!hasNext) {
                break;
            }
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) it.next();
            if (f != null && f.a(eventAnimationDriver.viewTag, eventAnimationDriver.eventName)) {
                s(eventAnimationDriver.valueNode);
                me0Var.c(eventAnimationDriver);
                linkedList.add(eventAnimationDriver.valueNode);
                z = true;
            }
        }
        if (z) {
            v(linkedList);
            linkedList.clear();
        }
    }

    public final void l(int i, int i2, String str) {
        Object obj;
        if (gy2.D0(str, "on", false)) {
            str = "top".concat(str.substring(2));
        }
        ArrayList arrayList = this.e;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) obj;
            if (str.equals(eventAnimationDriver.eventName) && i == eventAnimationDriver.viewTag && i2 == eventAnimationDriver.valueNode.d) {
                break;
            }
        }
        EventAnimationDriver eventAnimationDriver2 = (EventAnimationDriver) obj;
        if (eventAnimationDriver2 != null) {
            arrayList.remove(eventAnimationDriver2);
        }
        if (str.equals("topScroll")) {
            l(i, i2, "topScrollEnded");
        }
    }

    public final void m(long j) {
        LinkedList linkedList;
        UiThreadUtil.assertOnUiThread();
        SparseArray sparseArray = this.d;
        int size = sparseArray.size();
        int i = 0;
        while (true) {
            linkedList = this.g;
            if (i >= size) {
                break;
            }
            l5 l5Var = (l5) sparseArray.valueAt(i);
            l5Var.getClass();
            linkedList.add(l5Var);
            i++;
        }
        sparseArray.clear();
        SparseArray sparseArray2 = this.c;
        int size2 = sparseArray2.size();
        boolean z = false;
        for (int i2 = 0; i2 < size2; i2++) {
            v5 v5Var = (v5) sparseArray2.valueAt(i2);
            v5Var.b(j);
            sa3 sa3Var = v5Var.b;
            if (sa3Var != null) {
                linkedList.add(sa3Var);
            }
            if (v5Var.a) {
                z = true;
            }
        }
        v(linkedList);
        linkedList.clear();
        if (z) {
            WritableArray writableArray = null;
            for (int size3 = sparseArray2.size() - 1; -1 < size3; size3--) {
                v5 v5Var2 = (v5) sparseArray2.valueAt(size3);
                if (v5Var2.a) {
                    sa3 sa3Var2 = v5Var2.b;
                    if (sa3Var2 == null) {
                        w82.r("Required value was null.");
                        return;
                    }
                    if (v5Var2.c != null) {
                        WritableMap createMap = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
                        readableMapBuilder.put("finished", true);
                        readableMapBuilder.put("value", sa3Var2.e);
                        readableMapBuilder.put("offset", sa3Var2.f);
                        Callback callback = v5Var2.c;
                        if (callback != null) {
                            callback.invoke(createMap);
                        }
                    } else {
                        WritableMap createMap2 = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
                        readableMapBuilder2.put("animationId", v5Var2.d);
                        readableMapBuilder2.put("finished", true);
                        readableMapBuilder2.put("value", sa3Var2.e);
                        readableMapBuilder2.put("offset", sa3Var2.f);
                        if (writableArray == null) {
                            writableArray = Arguments.createArray();
                        }
                        writableArray.pushMap(createMap2);
                    }
                    sparseArray2.removeAt(size3);
                }
            }
            if (writableArray != null) {
                this.a.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArray);
            }
        }
    }

    public final void n(int i, double d) {
        l5 l5Var = (l5) this.b.get(i);
        if (l5Var == null || !(l5Var instanceof sa3)) {
            w82.g(st2.g("setAnimatedNodeOffset: Animated node [", i, "] does not exist, or is not a 'value' node"));
        } else {
            ((sa3) l5Var).f = d;
            this.d.put(i, l5Var);
        }
    }

    public final void o(int i, double d) {
        l5 l5Var = (l5) this.b.get(i);
        if (l5Var == null || !(l5Var instanceof sa3)) {
            w82.g(st2.g("setAnimatedNodeValue: Animated node [", i, "] does not exist, or is not a 'value' node"));
            return;
        }
        s(l5Var);
        ((sa3) l5Var).e = d;
        this.d.put(i, l5Var);
    }

    @Override // defpackage.ne0
    public final void onEventDispatch(me0 me0Var) {
        me0Var.getClass();
        if (UiThreadUtil.isOnUiThread()) {
            k(me0Var);
        } else {
            UiThreadUtil.runOnUiThread(new z7(this, 9, me0Var));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v4, types: [nu2] */
    /* JADX WARN: Type inference failed for: r9v5, types: [j00, java.lang.Object] */
    public final void p(int i, int i2, ReadableMap readableMap, Callback callback) {
        tq0 tq0Var;
        readableMap.getClass();
        l5 l5Var = (l5) this.b.get(i2);
        if (l5Var == null) {
            w82.g(st2.g("startAnimatingNode: Animated node [", i2, "] does not exist"));
            return;
        }
        if (!(l5Var instanceof sa3)) {
            w82.g(st2.g("startAnimatingNode: Animated node [", i2, "] should be of type ValueAnimatedNode"));
            return;
        }
        SparseArray sparseArray = this.c;
        v5 v5Var = (v5) sparseArray.get(i);
        if (v5Var != null) {
            v5Var.a(readableMap);
            return;
        }
        String string = readableMap.getString("type");
        if (string != null) {
            int hashCode = string.hashCode();
            if (hashCode != -1266514778) {
                if (hashCode != -895679987) {
                    if (hashCode == 95459258 && string.equals("decay")) {
                        ?? j00Var = new j00();
                        j00Var.g = -1L;
                        j00Var.j = 1;
                        j00Var.k = 1;
                        j00Var.a(readableMap);
                        tq0Var = j00Var;
                        tq0Var.d = i;
                        tq0Var.c = callback;
                        tq0Var.b = (sa3) l5Var;
                        sparseArray.put(i, tq0Var);
                        return;
                    }
                } else if (string.equals("spring")) {
                    tq0Var = new nu2(readableMap);
                    tq0Var.d = i;
                    tq0Var.c = callback;
                    tq0Var.b = (sa3) l5Var;
                    sparseArray.put(i, tq0Var);
                    return;
                }
            } else if (string.equals("frames")) {
                tq0 tq0Var2 = new tq0();
                tq0Var2.e = -1L;
                tq0Var2.f = new double[0];
                tq0Var2.i = 1;
                tq0Var2.j = 1;
                tq0Var2.a(readableMap);
                tq0Var = tq0Var2;
                tq0Var.d = i;
                tq0Var.c = callback;
                tq0Var.b = (sa3) l5Var;
                sparseArray.put(i, tq0Var);
                return;
            }
        }
        throw new JSApplicationIllegalArgumentException("startAnimatingNode: Unsupported animation type [" + i2 + "]: " + string);
    }

    public final void q(int i, kp1 kp1Var) {
        l5 l5Var = (l5) this.b.get(i);
        if (l5Var == null || !(l5Var instanceof sa3)) {
            w82.g(st2.g("startListeningToAnimatedNodeValue: Animated node [", i, "] does not exist, or is not a 'value' node"));
        } else {
            ((sa3) l5Var).g = kp1Var;
        }
    }

    public final void r(int i) {
        WritableArray writableArray;
        SparseArray sparseArray = this.c;
        int size = sparseArray.size();
        int i2 = 0;
        while (true) {
            writableArray = null;
            if (i2 >= size) {
                break;
            }
            v5 v5Var = (v5) sparseArray.valueAt(i2);
            if (v5Var.d == i) {
                if (v5Var.c != null) {
                    WritableMap createMap = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
                    readableMapBuilder.put("finished", false);
                    sa3 sa3Var = v5Var.b;
                    if (sa3Var == null) {
                        w82.r("Required value was null.");
                        return;
                    }
                    readableMapBuilder.put("value", sa3Var.e);
                    sa3 sa3Var2 = v5Var.b;
                    if (sa3Var2 == null) {
                        w82.r("Required value was null.");
                        return;
                    }
                    readableMapBuilder.put("offset", sa3Var2.f);
                    Callback callback = v5Var.c;
                    if (callback == null) {
                        w82.r("Required value was null.");
                        return;
                    }
                    callback.invoke(createMap);
                } else {
                    WritableMap createMap2 = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
                    readableMapBuilder2.put("animationId", v5Var.d);
                    readableMapBuilder2.put("finished", false);
                    sa3 sa3Var3 = v5Var.b;
                    if (sa3Var3 == null) {
                        w82.r("Required value was null.");
                        return;
                    }
                    readableMapBuilder2.put("value", sa3Var3.e);
                    sa3 sa3Var4 = v5Var.b;
                    if (sa3Var4 == null) {
                        w82.r("Required value was null.");
                        return;
                    } else {
                        readableMapBuilder2.put("offset", sa3Var4.f);
                        writableArray = Arguments.createArray();
                        writableArray.pushMap(createMap2);
                    }
                }
                sparseArray.removeAt(i2);
            } else {
                i2++;
            }
        }
        if (writableArray != null) {
            this.a.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArray);
        }
    }

    public final void s(l5 l5Var) {
        WritableArray writableArray = null;
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                if (writableArray != null) {
                    this.a.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArray);
                    return;
                }
                return;
            }
            v5 v5Var = (v5) sparseArray.valueAt(i);
            if (a21.h(l5Var, v5Var.b)) {
                sa3 sa3Var = v5Var.b;
                if (sa3Var == null) {
                    w82.r("Required value was null.");
                    return;
                }
                if (v5Var.c != null) {
                    WritableMap createMap = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
                    readableMapBuilder.put("finished", false);
                    readableMapBuilder.put("value", sa3Var.e);
                    readableMapBuilder.put("offset", sa3Var.f);
                    Callback callback = v5Var.c;
                    if (callback != null) {
                        callback.invoke(createMap);
                    }
                } else {
                    WritableMap createMap2 = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
                    readableMapBuilder2.put("animationId", v5Var.d);
                    readableMapBuilder2.put("finished", false);
                    readableMapBuilder2.put("value", sa3Var.e);
                    readableMapBuilder2.put("offset", sa3Var.f);
                    if (writableArray == null) {
                        writableArray = Arguments.createArray();
                    }
                    writableArray.pushMap(createMap2);
                }
                sparseArray.removeAt(i);
                i--;
            }
            i++;
        }
    }

    public final void t(int i) {
        l5 l5Var = (l5) this.b.get(i);
        if (l5Var == null || !(l5Var instanceof sa3)) {
            w82.g(st2.g("startListeningToAnimatedNodeValue: Animated node [", i, "] does not exist, or is not a 'value' node"));
        } else {
            ((sa3) l5Var).g = null;
        }
    }

    public final void u(int i, ReadableMap readableMap) {
        l5 l5Var = (l5) this.b.get(i);
        if (l5Var == null) {
            w82.g(st2.g("updateAnimatedNode: Animated node [", i, "] does not exist"));
        } else if (l5Var instanceof ct) {
            s(l5Var);
            ((ct) l5Var).f(readableMap);
            this.d.put(i, l5Var);
        }
    }

    public final void v(LinkedList linkedList) {
        ArrayList arrayList;
        sa3 sa3Var;
        kp1 kp1Var;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        ArrayList arrayList2;
        int i = this.f;
        int i2 = i + 1;
        this.f = i2;
        if (i2 == 0) {
            this.f = i + 2;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        Iterator it = linkedList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            l5 l5Var = (l5) it.next();
            int i4 = l5Var.c;
            int i5 = this.f;
            if (i4 != i5) {
                l5Var.c = i5;
                i3++;
                arrayDeque.add(l5Var);
            }
        }
        while (!arrayDeque.isEmpty()) {
            l5 l5Var2 = (l5) arrayDeque.poll();
            if (l5Var2 != null && (arrayList2 = l5Var2.a) != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    l5 l5Var3 = (l5) it2.next();
                    l5Var3.b++;
                    int i6 = l5Var3.c;
                    int i7 = this.f;
                    if (i6 != i7) {
                        l5Var3.c = i7;
                        i3++;
                        arrayDeque.add(l5Var3);
                    }
                }
            }
        }
        int i8 = this.f;
        int i9 = i8 + 1;
        this.f = i9;
        if (i9 == 0) {
            this.f = i8 + 2;
        }
        Iterator it3 = linkedList.iterator();
        int i10 = 0;
        while (it3.hasNext()) {
            l5 l5Var4 = (l5) it3.next();
            if (l5Var4.b == 0) {
                int i11 = l5Var4.c;
                int i12 = this.f;
                if (i11 != i12) {
                    l5Var4.c = i12;
                    i10++;
                    arrayDeque.add(l5Var4);
                }
            }
        }
        int i13 = 0;
        while (!arrayDeque.isEmpty()) {
            l5 l5Var5 = (l5) arrayDeque.poll();
            if (l5Var5 != null) {
                try {
                    l5Var5.d();
                } catch (JSApplicationCausedNativeException e) {
                    wg0.h("NativeAnimatedNodesManager", "Native animation workaround, frame lost as result of race condition", e);
                }
            }
            if (l5Var5 instanceof y02) {
                ((y02) l5Var5).e();
            }
            if ((l5Var5 instanceof sa3) && (kp1Var = (sa3Var = (sa3) l5Var5).g) != null) {
                double f = sa3Var.f();
                double d = sa3Var.f;
                double d2 = f - d;
                switch (kp1Var.h) {
                    case 0:
                        NativeAnimatedModule.startListeningToAnimatedNodeValue$lambda$4((NativeAnimatedModule) kp1Var.i, kp1Var.j, d2, d);
                        break;
                    default:
                        NativeAnimatedModule nativeAnimatedModule = (NativeAnimatedModule) kp1Var.i;
                        int i14 = kp1Var.j;
                        WritableMap createMap = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
                        readableMapBuilder.put("tag", i14);
                        readableMapBuilder.put("value", d2);
                        readableMapBuilder.put("offset", d);
                        reactApplicationContextIfActiveOrWarn = nativeAnimatedModule.getReactApplicationContextIfActiveOrWarn();
                        if (reactApplicationContextIfActiveOrWarn != null) {
                            reactApplicationContextIfActiveOrWarn.emitDeviceEvent("onAnimatedValueUpdate", createMap);
                            break;
                        }
                        break;
                }
            }
            if (l5Var5 != null && (arrayList = l5Var5.a) != null) {
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    l5 l5Var6 = (l5) it4.next();
                    int i15 = l5Var6.b - 1;
                    l5Var6.b = i15;
                    int i16 = l5Var6.c;
                    int i17 = this.f;
                    if (i16 != i17 && i15 == 0) {
                        l5Var6.c = i17;
                        i10++;
                        arrayDeque.add(l5Var6);
                    } else if (i16 == i17) {
                        i13++;
                    }
                }
            }
        }
        if (i3 == i10) {
            this.i = false;
            return;
        }
        if (this.i) {
            return;
        }
        this.i = true;
        wg0.g("NativeAnimatedNodesManager", "Detected animation cycle or disconnected graph. ");
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            l5 l5Var7 = (l5) it5.next();
            ArrayList arrayList3 = l5Var7.a;
            String o0 = arrayList3 != null ? us.o0(arrayList3, " ", null, null, null, 62) : null;
            wg0.g("NativeAnimatedNodesManager", l5Var7.c().concat((o0 == null || yx2.M0(o0)) ? "" : " children: ".concat(o0)));
        }
        ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(new IllegalStateException("Looks like animated nodes graph has " + (i13 > 0 ? st2.g("cycles (", i13, ")") : "disconnected regions") + ", there are " + i3 + " but toposort visited only " + i10)));
    }
}
