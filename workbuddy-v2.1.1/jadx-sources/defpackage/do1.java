package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.adapters.react.FabricComponentsRegistry;
import expo.modules.adapters.react.ModuleRegistryReadyNotifier;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.adapters.react.ReactAdapterPackage;
import expo.modules.kotlin.ExpoBridgeModule;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class do1 implements ha2 {
    public jp0 a;
    public ReactAdapterPackage b;
    public NativeModulesProxy c;
    public ArrayList d;
    public FabricComponentsRegistry e;

    public final synchronized NativeModulesProxy a(ReactApplicationContext reactApplicationContext, bo1 bo1Var) {
        try {
            NativeModulesProxy nativeModulesProxy = this.c;
            if (nativeModulesProxy != null && nativeModulesProxy.getReactContext() != reactApplicationContext) {
                this.c = null;
            }
            if (this.c == null) {
                NativeModulesProxy nativeModulesProxy2 = new NativeModulesProxy(reactApplicationContext, bo1Var != null ? bo1Var : this.a.N0(reactApplicationContext));
                this.c = nativeModulesProxy2;
                xc1 kotlinInteropModuleRegistry = nativeModulesProxy2.getKotlinInteropModuleRegistry();
                NativeModulesProxy nativeModulesProxy3 = this.c;
                kotlinInteropModuleRegistry.getClass();
                nativeModulesProxy3.getClass();
                kotlinInteropModuleRegistry.a.k = new WeakReference(nativeModulesProxy3);
            }
            if (bo1Var != null && bo1Var != this.c.getModuleRegistry()) {
                di1 di1Var = ix.a;
                di1Var.getClass();
                di1Var.a(bi1.Error, "❌ NativeModuleProxy was configured with a different instance of the modules registry.", null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    @Override // defpackage.ha2
    public final List createNativeModules(ReactApplicationContext reactApplicationContext) {
        NativeModulesProxy a = a(reactApplicationContext, null);
        bo1 moduleRegistry = a.getModuleRegistry();
        for (l11 l11Var : this.b.d(reactApplicationContext)) {
            moduleRegistry.getClass();
            Iterator it = l11Var.a().iterator();
            while (it.hasNext()) {
                moduleRegistry.a.put((Class) it.next(), l11Var);
            }
        }
        ArrayList arrayList = new ArrayList(2);
        NativeModulesProxy a2 = a(reactApplicationContext, moduleRegistry);
        arrayList.add(a2);
        arrayList.add(new ModuleRegistryReadyNotifier(moduleRegistry));
        Iterator it2 = ((na2) moduleRegistry.a.get(na2.class)).a.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(((ha2) it2.next()).createNativeModules(reactApplicationContext));
        }
        arrayList.add(new ExpoBridgeModule(reactApplicationContext, new WeakReference(a2)));
        if (this.d == null) {
            return arrayList;
        }
        xc1 kotlinInteropModuleRegistry = a.getKotlinInteropModuleRegistry();
        ArrayList arrayList2 = this.d;
        kotlinInteropModuleRegistry.getClass();
        arrayList2.getClass();
        Trace.beginSection(f00.p0("[ExpoModulesCore] KotlinInteropModuleRegistry.updateModuleHoldersInViewDelegates"));
        try {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                qd3 qd3Var = (qd3) it3.next();
                xn1 h = kotlinInteropModuleRegistry.a.i.h(qd3Var.a.c());
                if (h == null) {
                    throw new IllegalArgumentException(("Cannot update the module holder for " + qd3Var.a.c() + ".").toString());
                }
                qd3Var.a = h;
            }
            return arrayList;
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.ha2
    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        jp0 jp0Var = this.a;
        HashSet hashSet = (HashSet) jp0Var.j;
        if (hashSet == null) {
            jp0Var.j = new HashSet();
            for (yv1 yv1Var : (List) jp0Var.i) {
                if (yv1Var instanceof ha2) {
                    ((HashSet) jp0Var.j).addAll(((ha2) yv1Var).createViewManagers(reactApplicationContext));
                }
            }
            hashSet = (HashSet) jp0Var.j;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        NativeModulesProxy a = a(reactApplicationContext, null);
        Objects.requireNonNull(a);
        xc1 kotlinInteropModuleRegistry = a.getKotlinInteropModuleRegistry();
        kotlinInteropModuleRegistry.getClass();
        Trace.beginSection(f00.p0("[ExpoModulesCore] KotlinInteropModuleRegistry.exportViewManagerDelegates"));
        try {
            ao1 ao1Var = kotlinInteropModuleRegistry.a.i;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ao1Var.iterator();
            while (it.hasNext()) {
                xn1 xn1Var = (xn1) it.next();
                Map map = xn1Var.c.c;
                ArrayList arrayList3 = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    arrayList3.add(new qd3(xn1Var, (ed3) entry.getValue(), a21.h((String) entry.getKey(), "DEFAULT_MODULE_VIEW") ? xn1Var.c() : null));
                }
                at.W(arrayList2, arrayList3);
            }
            Trace.endSection();
            this.d = arrayList2;
            arrayList.addAll((List) arrayList2.stream().map(new co1()).collect(Collectors.toList()));
            this.e = new FabricComponentsRegistry(arrayList2);
            return arrayList;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
