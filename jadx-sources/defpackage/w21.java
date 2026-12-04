package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w21 {
    public static final int[] j = {0, 0};
    public static final Rect k = new Rect(0, 0, 1, 1);
    public final ViewGroup a;
    public HashMap b;
    public HashMap c;
    public final HashMap d;
    public final HashSet e;
    public int f;
    public int g;
    public int h;
    public int i;

    public w21(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.d = new HashMap();
        this.e = new HashSet();
        this.f = -1;
        this.g = -1;
    }

    public final void a(int i, xx1 xx1Var, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        List arrayList;
        List arrayList2;
        zx1 zx1Var;
        zx1 zx1Var2;
        int i2;
        int i3 = xx1Var.b;
        HashMap hashMap = xx1Var.f;
        if (i != -1) {
            arrayList = (List) hashMap.get(Integer.valueOf(i3));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
        } else {
            arrayList = new ArrayList();
        }
        HashMap hashMap2 = this.b;
        if (hashMap2 == null) {
            arrayList2 = new ArrayList();
        } else if (hashMap2.containsKey(Integer.valueOf(i3))) {
            arrayList2 = (List) hashMap2.get(Integer.valueOf(i3));
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
        } else {
            arrayList2 = new ArrayList();
        }
        int i4 = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            int min = Math.min(arrayList.size(), arrayList2.size());
            zx1Var = zx1.q;
            zx1Var2 = zx1.o;
            if (i4 >= min || !a21.h(arrayList.get((arrayList.size() - 1) - i4), arrayList2.get((arrayList2.size() - 1) - i4))) {
                break;
            }
            View view = ((o43) arrayList.get((arrayList.size() - 1) - i4)).b;
            if (!z && a21.K(view, zx1Var2)) {
                z = true;
            }
            if (!z2 && a21.K(view, zx1Var)) {
                z2 = true;
            }
            i4++;
        }
        if (i4 < Math.max(arrayList.size(), arrayList2.size())) {
            this.h = (this.h + 1) % Integer.MAX_VALUE;
            if (arrayList2.isEmpty()) {
                i2 = i3;
            } else {
                int i5 = ((o43) arrayList2.get(0)).a;
                i2 = i3;
                if (ls1.n(arrayList2, zx1.v, zx1.w)) {
                    my1 my1Var = yx1.l;
                    eventDispatcher.a(ir0.n0("topPointerOut", i5, xx1Var, motionEvent, null));
                }
                ArrayList m = ls1.m(arrayList2.subList(0, arrayList2.size() - i4), zx1.p, zx1Var, z2);
                if (!m.isEmpty()) {
                    ls1.l("topPointerLeave", xx1Var, motionEvent, m, eventDispatcher);
                }
            }
            if (ls1.n(arrayList, zx1.x, zx1.y)) {
                my1 my1Var2 = yx1.l;
                eventDispatcher.a(ir0.n0("topPointerOver", i, xx1Var, motionEvent, null));
            }
            ArrayList m2 = ls1.m(arrayList.subList(0, arrayList.size() - i4), zx1.n, zx1Var2, z);
            if (!m2.isEmpty()) {
                Collections.reverse(m2);
                ls1.l("topPointerEnter", xx1Var, motionEvent, m2, eventDispatcher);
            }
        } else {
            i2 = i3;
        }
        HashMap hashMap3 = new HashMap(hashMap);
        if (i == -1) {
            hashMap3.remove(Integer.valueOf(i2));
        }
        this.b = hashMap3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z) {
        int[] iArr;
        v92 v92Var;
        boolean z2;
        ViewGroup viewGroup;
        int i;
        o43 o43Var;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3;
        float[] fArr;
        char c;
        v92 v92Var2 = ir0.d;
        motionEvent.getClass();
        eventDispatcher.getClass();
        if (this.f != -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 10 || motionEvent.getButtonState() == 0) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            HashSet hashSet = this.e;
            int i4 = 0;
            if (actionMasked == 0) {
                this.g = motionEvent.getPointerId(0);
            } else if (actionMasked == 7) {
                hashSet.add(Integer.valueOf(pointerId));
            }
            boolean z3 = z && actionMasked == 10;
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            HashMap hashMap4 = new HashMap();
            int pointerCount = motionEvent.getPointerCount();
            while (true) {
                iArr = j;
                v92Var = v92Var2;
                z2 = z3;
                viewGroup = this.a;
                if (i4 >= pointerCount) {
                    break;
                }
                float[] fArr2 = new float[2];
                HashSet hashSet2 = hashSet;
                float[] fArr3 = {motionEvent.getX(i4), motionEvent.getY(i4)};
                int i5 = pointerId;
                ArrayList a = p43.a(fArr3[0], fArr3[1], viewGroup, fArr2);
                int pointerId2 = motionEvent.getPointerId(i4);
                hashMap.put(Integer.valueOf(pointerId2), fArr2);
                hashMap2.put(Integer.valueOf(pointerId2), a);
                hashMap3.put(Integer.valueOf(pointerId2), fArr3);
                Integer valueOf = Integer.valueOf(pointerId2);
                viewGroup.getLocationOnScreen(iArr);
                hashMap4.put(valueOf, new float[]{fArr3[0] + iArr[0], fArr3[1] + iArr[1]});
                i4++;
                z3 = z2;
                v92Var2 = v92Var;
                pointerId = i5;
                hashSet = hashSet2;
            }
            HashSet hashSet3 = hashSet;
            int i6 = pointerId;
            zc0 zc0Var = zc0.h;
            if (z2) {
                hashMap2.put(Integer.valueOf(i6), zc0Var);
            }
            xx1 xx1Var = new xx1(this.g, i6, this.i, a21.D(viewGroup), hashMap, hashMap2, hashMap3, hashMap4, hashSet3);
            if (z2) {
                HashMap hashMap5 = this.b;
                i = 1;
                List list = hashMap5 != null ? (List) hashMap5.get(Integer.valueOf(i6)) : null;
                if (list == null || list.isEmpty()) {
                    return;
                }
                o43Var = (o43) list.get(list.size() - 1);
                i2 = o43Var.a;
            } else {
                i = 1;
                List list2 = (List) hashMap2.get(Integer.valueOf(i6));
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                o43Var = (o43) list2.get(0);
                i2 = o43Var.a;
            }
            View view = o43Var.b;
            a(i2, xx1Var, motionEvent, eventDispatcher);
            zx1 zx1Var = zx1.k;
            zx1 zx1Var2 = zx1.j;
            HashMap hashMap6 = this.d;
            switch (actionMasked) {
                case 0:
                case BinaryTag.DOUBLE /* 5 */:
                    List list3 = (List) hashMap2.get(Integer.valueOf(i6));
                    if (list3 == null) {
                        list3 = zc0Var;
                    }
                    this.h = (this.h + 1) % Integer.MAX_VALUE;
                    if (hashSet3.contains(Integer.valueOf(i6))) {
                        arrayList = null;
                    } else {
                        if (ls1.n(list3, zx1.x, zx1.y)) {
                            my1 my1Var = yx1.l;
                            arrayList = null;
                            eventDispatcher.a(ir0.n0("topPointerOver", i2, xx1Var, motionEvent, null));
                        } else {
                            arrayList = null;
                        }
                        ArrayList m = ls1.m(list3, zx1.n, zx1.o, false);
                        Collections.reverse(m);
                        ls1.l("topPointerEnter", xx1Var, motionEvent, m, eventDispatcher);
                    }
                    if (ls1.n(list3, zx1Var2, zx1Var)) {
                        hashMap6.put(Integer.valueOf(i6), new ArrayList(list3));
                    }
                    if (ls1.n(list3, zx1.l, zx1.m)) {
                        ArrayList a2 = v92Var.cxxNativeAnimatedEnabled() ? xx1Var.a() : arrayList;
                        my1 my1Var2 = yx1.l;
                        eventDispatcher.a(ir0.n0("topPointerDown", i2, xx1Var, motionEvent, a2));
                        break;
                    }
                    break;
                case 1:
                case BinaryTag.LIST /* 6 */:
                    this.h = (this.h + 1) % Integer.MAX_VALUE;
                    List<o43> list4 = (List) hashMap2.get(Integer.valueOf(i6));
                    if (list4 == null) {
                        list4 = zc0Var;
                    }
                    if (ls1.n(list4, zx1.t, zx1.u)) {
                        ArrayList a3 = v92Var.cxxNativeAnimatedEnabled() ? xx1Var.a() : null;
                        my1 my1Var3 = yx1.l;
                        eventDispatcher.a(ir0.n0("topPointerUp", i2, xx1Var, motionEvent, a3));
                    }
                    if (!hashSet3.contains(Integer.valueOf(i6))) {
                        if (ls1.n(list4, zx1.v, zx1.w)) {
                            my1 my1Var4 = yx1.l;
                            eventDispatcher.a(ir0.n0("topPointerOut", i2, xx1Var, motionEvent, null));
                        }
                        ls1.l("topPointerLeave", xx1Var, motionEvent, ls1.m(list4, zx1.p, zx1.q, false), eventDispatcher);
                    }
                    List list5 = (List) hashMap6.remove(Integer.valueOf(i6));
                    if (list5 != null && ls1.n(list4, zx1Var2, zx1Var)) {
                        if (list5.isEmpty()) {
                            arrayList2 = new ArrayList();
                        } else if (list4.isEmpty()) {
                            arrayList2 = new ArrayList();
                        } else {
                            HashSet hashSet4 = new HashSet(list5);
                            arrayList2 = new ArrayList();
                            for (o43 o43Var2 : list4) {
                                if (hashSet4.contains(o43Var2)) {
                                    arrayList2.add(o43Var2);
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            o43 o43Var3 = (o43) arrayList2.get(0);
                            my1 my1Var5 = yx1.l;
                            eventDispatcher.a(ir0.n0("topClick", o43Var3.a, xx1Var, motionEvent, null));
                        }
                    }
                    if (motionEvent.getActionMasked() == 1) {
                        this.g = -1;
                    }
                    hashSet3.remove(Integer.valueOf(i6));
                    break;
                case 2:
                    d(i2, xx1Var, motionEvent, eventDispatcher);
                    break;
                case 3:
                    f73.h(this.f == -1 ? i : 0, "Expected to not have already sent a cancel for this gesture");
                    List list6 = (List) hashMap2.get(Integer.valueOf(i6));
                    if (list6 == null) {
                        list6 = zc0Var;
                    }
                    if (list6.isEmpty() || view == null) {
                        i3 = -1;
                    } else {
                        if (ls1.n(list6, zx1.h, zx1.i)) {
                            int i7 = ((o43) list6.get(0)).a;
                            Rect rect = k;
                            int i8 = i;
                            rect.set(0, 0, i8, i8);
                            if (view.getRootView() == viewGroup.getRootView()) {
                                viewGroup.offsetDescendantRectToMyCoords(view, rect);
                            }
                            float f = rect.left;
                            float f2 = rect.top;
                            HashMap hashMap7 = new HashMap(hashMap);
                            HashMap hashMap8 = new HashMap(hashMap3);
                            HashMap hashMap9 = new HashMap(hashMap4);
                            float[] fArr4 = {f, f2};
                            for (Object obj : hashMap7.entrySet()) {
                                obj.getClass();
                                ((Map.Entry) obj).setValue(fArr4);
                            }
                            float[] fArr5 = {0.0f, 0.0f};
                            for (Object obj2 : hashMap8.entrySet()) {
                                obj2.getClass();
                                ((Map.Entry) obj2).setValue(fArr5);
                            }
                            viewGroup.getLocationOnScreen(iArr);
                            float[] fArr6 = {fArr4[0] + iArr[0], fArr4[1] + iArr[1]};
                            for (Object obj3 : hashMap9.entrySet()) {
                                obj3.getClass();
                                ((Map.Entry) obj3).setValue(fArr6);
                            }
                            xx1 xx1Var2 = new xx1(xx1Var.a, xx1Var.b, xx1Var.c, xx1Var.d, hashMap7, new HashMap(hashMap2), hashMap8, hashMap9, new HashSet(xx1Var.i));
                            my1 my1Var6 = yx1.l;
                            eventDispatcher.a(ir0.n0("topPointerCancel", i7, xx1Var2, motionEvent, null));
                        }
                        this.h = (this.h + 1) % Integer.MAX_VALUE;
                        i3 = -1;
                        this.g = -1;
                    }
                    a(i3, xx1Var, motionEvent, eventDispatcher);
                    break;
                case 4:
                case 8:
                default:
                    wg0.t("ReactNative", "Motion Event was ignored. Action=" + actionMasked + " Target=" + i2);
                    return;
                case BinaryTag.MAP /* 7 */:
                    float[] fArr7 = (float[]) hashMap3.get(Integer.valueOf(i6));
                    HashMap hashMap10 = this.c;
                    if (hashMap10 == null || (fArr = (float[]) hashMap10.get(Integer.valueOf(i6))) == null) {
                        fArr = new float[2];
                        c = 0;
                        fArr[0] = 0.0f;
                        fArr[i] = 0.0f;
                    } else {
                        c = 0;
                    }
                    if (fArr7 != null) {
                        if (Math.abs(fArr[c] - fArr7[c]) > 0.1f || Math.abs(fArr[i] - fArr7[i]) > 0.1f) {
                            d(i2, xx1Var, motionEvent, eventDispatcher);
                            break;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                case 9:
                    return;
                case 10:
                    if (z2) {
                        d(i2, xx1Var, motionEvent, eventDispatcher);
                        break;
                    }
                    break;
            }
            HashMap hashMap11 = new HashMap(xx1Var.g);
            this.c = hashMap11;
            this.i = motionEvent.getButtonState();
            Set keySet = hashMap11.keySet();
            keySet.getClass();
            hashSet3.retainAll(keySet);
        }
    }

    public final void c(View view, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        eventDispatcher.getClass();
        if (this.f != -1 || view == null) {
            return;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        this.a.getLocationOnScreen(new int[2]);
        obtain.setLocation(motionEvent.getRawX() - r1[0], motionEvent.getRawY() - r1[1]);
        obtain.setAction(3);
        b(obtain, eventDispatcher, false);
        this.f = view.getId();
    }

    public final void d(int i, xx1 xx1Var, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        List list = (List) xx1Var.f.get(Integer.valueOf(xx1Var.b));
        if (list == null) {
            list = zc0.h;
        }
        if (ls1.n(list, zx1.r, zx1.s)) {
            my1 my1Var = yx1.l;
            short s = (short) (this.h & WorkletsWebSocket.MAX_16_BIT_LENGTH);
            yx1 yx1Var = (yx1) yx1.l.b();
            if (yx1Var == null) {
                yx1Var = new yx1();
            }
            f73.i(motionEvent);
            int i2 = xx1Var.d;
            long eventTime = motionEvent.getEventTime();
            yx1Var.a = i2;
            yx1Var.b = i;
            yx1Var.c = eventTime;
            yx1Var.f = "topPointerMove";
            yx1Var.e = MotionEvent.obtain(motionEvent);
            yx1Var.g = s;
            yx1Var.i = xx1Var;
            yx1Var.j = null;
            eventDispatcher.a(yx1Var);
        }
    }
}
