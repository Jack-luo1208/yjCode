package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r42 extends ad2 {
    public List D;
    public List E;
    public LinkedHashSet F;
    public LinkedHashSet G;
    public LinkedHashSet H;
    public LinkedHashMap I;
    public int J;
    public long K;
    public long L;

    private final v23 getReactContext() {
        Context context = getContext();
        context.getClass();
        return (v23) context;
    }

    public static /* synthetic */ void r(r42 r42Var, List list) {
        r42Var.q(list, r42Var.getId(), 5, r42Var.G);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        super.addView(view, i, layoutParams);
        if (!this.F.isEmpty()) {
            getChildCount();
        }
        v(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        b52 b52Var;
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.K = motionEvent.getDownTime();
        } else if (actionMasked == 3) {
            this.L = motionEvent.getEventTime();
            c52 c52Var = null;
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof c52) {
                    c52Var = (c52) parent;
                    if (c52Var.E) {
                        break;
                    }
                }
            }
            if (c52Var != null && (b52Var = c52Var.G) != null && b52Var.h) {
                b52Var.j = true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.J != -1) {
            r(this, this.D);
            s(this.E);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        t();
        super.onDetachedFromWindow();
    }

    public final void q(List list, final int i, final int i2, Set set) {
        Map map;
        ut0 ut0Var;
        RNGestureHandlerModule.Companion.getClass();
        map = RNGestureHandlerModule.registries;
        z42 z42Var = (z42) map.get(Integer.valueOf(this.J));
        if (z42Var == null) {
            throw new Exception("Tried to access a non-existent registry");
        }
        Set J0 = us.J0(set);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            J0.remove(Integer.valueOf(intValue));
            if (!set.contains(Integer.valueOf(intValue))) {
                Function1 function1 = new Function1() { // from class: p42
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Map map2;
                        ut0 ut0Var2 = (ut0) obj;
                        ut0Var2.getClass();
                        RNGestureHandlerModule.Companion.getClass();
                        map2 = RNGestureHandlerModule.registries;
                        r42 r42Var = r42.this;
                        z42 z42Var2 = (z42) map2.get(Integer.valueOf(r42Var.J));
                        if (z42Var2 == null) {
                            throw new Exception("Tried to access a non-existent registry");
                        }
                        boolean z = ut0Var2 instanceof uq1;
                        int i3 = i2;
                        if (z && i3 == 5) {
                            r42Var.getChildCount();
                            r42Var.F.add(Integer.valueOf(ut0Var2.d));
                            if (r42Var.getChildCount() != 0) {
                                View childAt = r42Var.getChildAt(0);
                                childAt.getClass();
                                r42Var.v(childAt);
                            }
                        } else {
                            z42Var2.a(ut0Var2.d, i, i3, r42Var);
                            if (i3 == 6) {
                                ut0Var2.g = r42Var;
                            }
                            r42Var.H.add(Integer.valueOf(ut0Var2.d));
                        }
                        return Unit.INSTANCE;
                    }
                };
                synchronized (z42Var) {
                    try {
                        LinkedHashMap linkedHashMap = z42Var.d;
                        Integer valueOf = Integer.valueOf(intValue);
                        Object obj = linkedHashMap.get(valueOf);
                        if (obj == null) {
                            obj = new LinkedHashMap();
                            linkedHashMap.put(valueOf, obj);
                        }
                        ((Map) obj).put(this, function1);
                        ut0Var = (ut0) z42Var.a.get(intValue);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (ut0Var != null) {
                    function1.invoke(ut0Var);
                }
                set.add(Integer.valueOf(intValue));
            }
        }
        Iterator it2 = J0.iterator();
        while (it2.hasNext()) {
            int intValue2 = ((Number) it2.next()).intValue();
            z42Var.b(this, intValue2);
            if (this.H.contains(Integer.valueOf(intValue2))) {
                z42Var.c(this, intValue2);
                this.H.remove(Integer.valueOf(intValue2));
            }
            set.remove(Integer.valueOf(intValue2));
            this.F.remove(Integer.valueOf(intValue2));
        }
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        Map map;
        LinkedHashSet linkedHashSet = this.H;
        RNGestureHandlerModule.Companion.getClass();
        map = RNGestureHandlerModule.registries;
        z42 z42Var = (z42) map.get(Integer.valueOf(this.J));
        if (z42Var != null) {
            Iterator it = this.F.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(intValue))) {
                    z42Var.c(this, intValue);
                    linkedHashSet.remove(Integer.valueOf(intValue));
                }
            }
        }
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        wt0 orchestrator;
        Map map;
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            c52 c52Var = null;
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof c52) {
                    c52Var = (c52) parent;
                    if (c52Var.E) {
                        break;
                    }
                }
            }
            if (c52Var == null || (orchestrator = c52Var.getOrchestrator()) == null || orchestrator.l) {
                return;
            }
            RNGestureHandlerModule.Companion.getClass();
            map = RNGestureHandlerModule.registries;
            z42 z42Var = (z42) map.get(Integer.valueOf(this.J));
            if (z42Var == null) {
                return;
            }
            Iterator it = this.H.iterator();
            while (it.hasNext()) {
                ut0 f = z42Var.f(((Number) it.next()).intValue());
                if (f != null) {
                    if (f.f == null) {
                        f = null;
                    }
                    if (f != null) {
                        f.e();
                    }
                }
            }
        }
    }

    public final void s(List list) {
        Map map;
        LinkedHashSet linkedHashSet = this.H;
        LinkedHashMap linkedHashMap = this.I;
        Set J0 = us.J0(linkedHashMap.keySet());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            J0.remove(Integer.valueOf(((q42) it.next()).b));
        }
        RNGestureHandlerModule.Companion.getClass();
        map = RNGestureHandlerModule.registries;
        z42 z42Var = (z42) map.get(Integer.valueOf(this.J));
        if (z42Var == null) {
            throw new Exception("Tried to access a non-existent registry");
        }
        Iterator it2 = J0.iterator();
        while (it2.hasNext()) {
            int intValue = ((Number) it2.next()).intValue();
            Object obj = linkedHashMap.get(Integer.valueOf(intValue));
            obj.getClass();
            Iterator it3 = ((Set) obj).iterator();
            while (it3.hasNext()) {
                int intValue2 = ((Number) it3.next()).intValue();
                z42Var.b(this, intValue2);
                if (linkedHashSet.contains(Integer.valueOf(intValue2))) {
                    z42Var.c(this, intValue2);
                    linkedHashSet.remove(Integer.valueOf(intValue2));
                }
            }
            linkedHashMap.remove(Integer.valueOf(intValue));
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            q42 q42Var = (q42) it4.next();
            int i = q42Var.b;
            if (!linkedHashMap.containsKey(Integer.valueOf(i))) {
                linkedHashMap.put(Integer.valueOf(i), new LinkedHashSet());
            }
            List list2 = q42Var.a;
            Object obj2 = linkedHashMap.get(Integer.valueOf(i));
            obj2.getClass();
            q(list2, i, 6, (Set) obj2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [zc0] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    public final void setHandlerTags(ReadableArray readableArray) {
        ?? r0;
        ArrayList<Object> arrayList;
        if (readableArray == null || (arrayList = readableArray.toArrayList()) == null) {
            r0 = zc0.h;
        } else {
            r0 = new ArrayList(ws.T(arrayList));
            for (Object obj : arrayList) {
                obj.getClass();
                r0.add(Integer.valueOf((int) ((Double) obj).doubleValue()));
            }
        }
        this.D = r0;
        if (this.J != -1) {
            r(this, r0);
        }
    }

    public final void setModuleId(int i) {
        if (this.J == i) {
            return;
        }
        this.J = i;
        r(this, this.D);
        s(this.E);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    public final void setVirtualChildren(ReadableArray readableArray) {
        ?? r9;
        q42 q42Var;
        zc0 zc0Var = zc0.h;
        ?? r1 = 0;
        if (readableArray != null) {
            int size = readableArray.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                ReadableMap map = readableArray.getMap(i);
                if (map == null) {
                    q42Var = null;
                } else {
                    ReadableArray array = map.getArray("handlerTags");
                    if (array != null) {
                        int size2 = array.size();
                        r9 = new ArrayList(size2);
                        for (int i2 = 0; i2 < size2; i2++) {
                            r9.add(Integer.valueOf(array.getInt(i2)));
                        }
                    } else {
                        r9 = 0;
                    }
                    if (r9 == 0) {
                        r9 = zc0Var;
                    }
                    q42Var = new q42(map.getInt("viewTag"), r9);
                }
                arrayList.add(q42Var);
            }
            r1 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null) {
                    r1.add(next);
                }
            }
        }
        if (r1 != 0) {
            zc0Var = r1;
        }
        this.E = zc0Var;
        if (this.J != -1) {
            s(zc0Var);
        }
    }

    public final void t() {
        Map map;
        RNGestureHandlerModule.Companion.getClass();
        map = RNGestureHandlerModule.registries;
        z42 z42Var = (z42) map.get(Integer.valueOf(this.J));
        if (z42Var != null) {
            synchronized (z42Var) {
                Iterator it = z42Var.d.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    ((Map) entry.getValue()).remove(this);
                    if (((Map) entry.getValue()).isEmpty()) {
                        it.remove();
                    }
                }
            }
            Iterator it2 = this.H.iterator();
            while (it2.hasNext()) {
                z42Var.c(this, ((Number) it2.next()).intValue());
            }
        }
        this.H.clear();
        this.I.clear();
        this.G.clear();
        this.F.clear();
    }

    public final void u(me0 me0Var) {
        v23 reactContext = getReactContext();
        getId();
        reactContext.getClass();
        a21.x(reactContext).a(me0Var);
    }

    public final void v(View view) {
        Map map;
        LinkedHashSet linkedHashSet = this.F;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        getChildCount();
        RNGestureHandlerModule.Companion.getClass();
        map = RNGestureHandlerModule.registries;
        z42 z42Var = (z42) map.get(Integer.valueOf(this.J));
        if (z42Var == null) {
            throw new Exception("Tried to access a non-existent registry");
        }
        int id = view instanceof yb2 ? ((yb2) view).getChildAt(0).getId() : view.getId();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            if (z42Var.f(intValue) != null) {
                z42Var.a(intValue, id, 5, this);
                this.H.add(Integer.valueOf(intValue));
            }
        }
    }
}
