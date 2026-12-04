package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.os.Build;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.behavior.SwipeDismissBehavior;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.WeakHashMap;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class uz1 implements vz1, z41, bp2, av2, l2 {
    public final /* synthetic */ int h;
    public Object i;

    public uz1(int i) {
        this.h = i;
        switch (i) {
            case 8:
                this.i = new LinkedHashSet();
                break;
            case 11:
                this.i = new nb0(29);
                break;
            case 20:
                this.i = new g13();
                break;
            case 21:
                this.i = new j13();
                break;
            case 23:
                this.i = new SparseIntArray();
                break;
            default:
                this.i = new Stack();
                break;
        }
    }

    public /* synthetic */ uz1(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    public /* synthetic */ uz1(int i, boolean z) {
        this.h = i;
    }

    public uz1(View view) {
        this.h = 14;
        if (Build.VERSION.SDK_INT < 30) {
            this.i = new uz1(13, view);
            return;
        }
        rt2 rt2Var = new rt2(13, view);
        rt2Var.j = view;
        this.i = rt2Var;
    }

    public uz1(Window window, View view) {
        this.h = 26;
        uz1 uz1Var = new uz1(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.i = new ai3(window, uz1Var);
            return;
        }
        if (i >= 30) {
            this.i = new zh3(window, uz1Var);
        } else if (i >= 26) {
            this.i = new yh3(window, uz1Var);
        } else {
            this.i = new xh3(window, uz1Var);
        }
    }

    public uz1(JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader) {
        this.h = 3;
        f73.i(javaScriptExecutorFactory);
        this.i = javaScriptExecutorFactory;
        f73.i(jSBundleLoader);
    }

    public uz1(ja3 ja3Var) {
        this.h = 22;
        this.i = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), ja3Var);
    }

    public static void b(MaterialToolbar materialToolbar, Menu menu, nv2 nv2Var, Map map, Map map2) {
        Integer num;
        int i = 0;
        for (Object obj : nv2Var.b) {
            int i2 = i + 1;
            if (i < 0) {
                vs.S();
                throw null;
            }
            qv2 qv2Var = (qv2) obj;
            Object obj2 = map.get(qv2Var.getItem().a);
            if (obj2 == null) {
                ka1.g(qv2Var.getItem(), ".", "[RNScreens] Invalid forwardIdMap received. Missing item: ");
                return;
            }
            int intValue = ((Number) obj2).intValue();
            String str = qv2Var.getItem().n;
            int intValue2 = (str == null || (num = (Integer) map2.get(str)) == null) ? 0 : num.intValue();
            if (qv2Var instanceof ov2) {
                MenuItem add = menu.add(intValue2, intValue, i, (CharSequence) null);
                add.getClass();
                xv2 xv2Var = ((ov2) qv2Var).a;
                c(materialToolbar, add, r(xv2Var));
                aw2 aw2Var = xv2Var.o;
                String str2 = xv2Var.a;
                String str3 = xv2Var.n;
                int ordinal = aw2Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            ka1.a();
                            return;
                        } else if (str3 == null) {
                        }
                    } else if (str3 == null) {
                        ya.f(jv1.g("[RNScreens] Menu item '", str2, "' has itemType=TOGGLE but no groupId. Toggle items must belong to a group."));
                        return;
                    }
                    add.setCheckable(true);
                    add.setChecked(xv2Var.p);
                } else if (str3 != null) {
                    ya.f(jv1.g("[RNScreens] Menu item '", str2, "' has itemType=ACTION and belongs to a group. Action items cannot belong to groups."));
                    return;
                }
            } else {
                if (!(qv2Var instanceof pv2)) {
                    ka1.a();
                    return;
                }
                SubMenu addSubMenu = menu.addSubMenu(intValue2, intValue, i, (CharSequence) null);
                MenuItem item = addSubMenu.getItem();
                item.getClass();
                pv2 pv2Var = (pv2) qv2Var;
                c(materialToolbar, item, r(pv2Var.a));
                String str4 = pv2Var.c;
                if (str4 != null) {
                    addSubMenu.setHeaderTitle(str4);
                }
                b(materialToolbar, addSubMenu, pv2Var.b, map, map2);
            }
            i = i2;
        }
        for (uv2 uv2Var : nv2Var.a) {
            Integer num2 = (Integer) map2.get(uv2Var.a);
            if (num2 != null) {
                menu.setGroupCheckable(num2.intValue(), true, uv2Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x01a6, code lost:
    
        if (r5 != r13.intValue()) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0175, code lost:
    
        if (r5 != r13.intValue()) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x013c, code lost:
    
        if (r14 != r13.intValue()) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(com.google.android.material.appbar.MaterialToolbar r16, android.view.MenuItem r17, defpackage.rv2 r18) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz1.c(com.google.android.material.appbar.MaterialToolbar, android.view.MenuItem, rv2):void");
    }

    public static void d(List list, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, uu2 uu2Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qv2 qv2Var = (qv2) it.next();
            if (linkedHashMap.containsKey(qv2Var.getItem().a)) {
                ya.f(jv1.g("[RNScreens] Duplicate toolbar menu item id: '", qv2Var.getItem().a, "'. Item IDs must be unique across the entire menu."));
                return;
            }
            int intValue = ((Number) uu2Var.invoke()).intValue();
            linkedHashMap.put(qv2Var.getItem().a, Integer.valueOf(intValue));
            linkedHashMap2.put(Integer.valueOf(intValue), qv2Var.getItem().a);
            if (qv2Var instanceof pv2) {
                d(((pv2) qv2Var).b.b, linkedHashMap, linkedHashMap2, uu2Var);
            }
        }
    }

    public static void f(nv2 nv2Var, LinkedHashMap linkedHashMap, uu2 uu2Var) {
        for (uv2 uv2Var : nv2Var.a) {
            boolean containsKey = linkedHashMap.containsKey(uv2Var.a);
            String str = uv2Var.a;
            if (containsKey) {
                ya.f(jv1.g("[RNScreens] Duplicate toolbar menu group id: '", str, "'. Group IDs must be unique across the entire menu."));
                return;
            }
            linkedHashMap.put(str, uu2Var.invoke());
        }
        for (qv2 qv2Var : nv2Var.b) {
            if (qv2Var instanceof pv2) {
                f(((pv2) qv2Var).b, linkedHashMap, uu2Var);
            }
        }
    }

    public static void g(nv2 nv2Var, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3) {
        List<uv2> list = nv2Var.a;
        ArrayList arrayList = new ArrayList(ws.T(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((uv2) it.next()).a);
        }
        Set K0 = us.K0(arrayList);
        for (uv2 uv2Var : list) {
            linkedHashMap2.put(uv2Var.a, Boolean.valueOf(uv2Var.b));
            String str = uv2Var.a;
            if (linkedHashMap3.get(str) == null) {
                linkedHashMap3.put(str, new ArrayList());
            }
        }
        for (qv2 qv2Var : nv2Var.b) {
            String str2 = qv2Var.getItem().n;
            if (str2 != null) {
                if (!K0.contains(str2)) {
                    ya.f(st2.l("[RNScreens] Menu item '", qv2Var.getItem().a, "' references group '", str2, "' which is not defined at the same menu level. Groups cannot span submenus."));
                    return;
                }
                linkedHashMap.put(qv2Var.getItem().a, str2);
                Object obj = linkedHashMap3.get(str2);
                obj.getClass();
                ((List) obj).add(qv2Var.getItem().a);
            }
            if (qv2Var instanceof pv2) {
                g(((pv2) qv2Var).b, linkedHashMap, linkedHashMap2, linkedHashMap3);
            }
        }
    }

    public static Integer m(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList.getColorForState(iArr, 1);
        if (colorForState == colorStateList.getColorForState(iArr, 2)) {
            return Integer.valueOf(colorForState);
        }
        return null;
    }

    public static rv2 r(xv2 xv2Var) {
        return new rv2(jj1.q(xv2Var.b), jj1.q(xv2Var.c), jj1.q(xv2Var.d), jj1.q(xv2Var.e), Boolean.valueOf(xv2Var.f), Boolean.valueOf(xv2Var.g), xv2Var.h, jj1.q(xv2Var.i), jj1.q(xv2Var.j), jj1.q(xv2Var.k), jj1.q(xv2Var.l), jj1.q(xv2Var.m), null, null);
    }

    public static void s(nv2 nv2Var) {
        nv2Var.getClass();
        List<qv2> list = nv2Var.b;
        for (uv2 uv2Var : nv2Var.a) {
            boolean z = uv2Var.b;
            String str = uv2Var.a;
            if (z) {
                int i = 0;
                for (qv2 qv2Var : list) {
                    if (a21.h(qv2Var.getItem().n, str) && qv2Var.getItem().p) {
                        i++;
                    }
                }
                if (i > 1) {
                    ka1.b(i, str, "' has ", " items with initialToggleState=true. At most 1 is allowed for single-selection groups.", "[RNScreens] Radio group '");
                    return;
                }
            }
        }
        for (qv2 qv2Var2 : list) {
            if (qv2Var2 instanceof pv2) {
                s(((pv2) qv2Var2).b);
            }
        }
    }

    @Override // defpackage.z41
    public void a(ed0 ed0Var, int i) {
        ii2 ii2Var = (ii2) this.i;
        lf lfVar = ii2Var.b;
        if (ed0Var == null) {
            lfVar.e(i, null);
            return;
        }
        ez0 ez0Var = ii2Var.d;
        ed0Var.L();
        dz0 createImageTranscoder = ez0Var.createImageTranscoder(ed0Var.i, ii2Var.c);
        createImageTranscoder.getClass();
        tf tfVar = ii2Var.e;
        qz1 qz1Var = tfVar.c;
        qz1Var.f(tfVar, "ResizeAndRotateProducer");
        xy0 xy0Var = tfVar.a;
        jp0 jp0Var = ii2Var.h.b;
        jp0Var.getClass();
        yl1 yl1Var = (yl1) jp0Var.i;
        am1 am1Var = new am1(yl1Var, yl1Var.q[0]);
        try {
            try {
                ak2 ak2Var = xy0Var.i;
                ki2 ki2Var = xy0Var.h;
                ed0Var.L();
                f4 c = createImageTranscoder.c(ed0Var, am1Var, ak2Var, ki2Var, ed0Var.q);
                int i2 = c.i;
                if (i2 == 2) {
                    throw new RuntimeException("Error while transcoding the image");
                }
                gz0 j = ii2Var.j(ed0Var, xy0Var.h, c, createImageTranscoder.b());
                j10 J = j10.J(am1Var.j());
                try {
                    ed0 ed0Var2 = new ed0(J);
                    ed0Var2.i = (gy0) c.j;
                    try {
                        ed0Var2.y();
                        qz1Var.b(tfVar, "ResizeAndRotateProducer", j);
                        if (i2 != 1) {
                            i |= 16;
                        }
                        lfVar.e(i, ed0Var2);
                        ed0Var2.close();
                        J.close();
                        am1Var.close();
                    } catch (Throwable th) {
                        ed0Var2.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    j10.n(J);
                    throw th2;
                }
            } catch (Throwable th3) {
                am1Var.close();
                throw th3;
            }
        } catch (Exception e) {
            qz1Var.i(tfVar, "ResizeAndRotateProducer", e, null);
            if ((i & 1) == 1) {
                lfVar.c(e);
            }
            am1Var.close();
        }
    }

    @Override // defpackage.l2
    public boolean e(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.i;
        if (!swipeDismissBehavior.w(view)) {
            return false;
        }
        boolean z = view.getLayoutDirection() == 1;
        int i = swipeDismissBehavior.d;
        int width = (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth();
        WeakHashMap weakHashMap = tc3.a;
        view.offsetLeftAndRight(width);
        view.setAlpha(0.0f);
        return true;
    }

    @Override // defpackage.vz1
    public void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.vz1
    public void i(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case BinaryTag.LIST /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case BinaryTag.MAP /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.i).setResultCode(i);
    }

    public void j(float f, boolean z, boolean z2) {
        pm2 pm2Var = (pm2) this.i;
        float k = a21.k(f);
        short s = (short) (k == 0.0f ? 1 : k == 1.0f ? 2 : 3);
        EventDispatcher reactEventDispatcher = pm2Var.getReactEventDispatcher();
        if (reactEventDispatcher != null) {
            reactEventDispatcher.a(new vn2(a21.D(pm2Var), pm2Var.getId(), k, z, z2, s));
        }
    }

    public void k(ol olVar) {
        if (!olVar.n()) {
            if (!(olVar instanceof xj2)) {
                String valueOf = String.valueOf(olVar.getClass());
                ya.i(st2.o(new StringBuilder(valueOf.length() + 49), "Has a new type of ByteString been created? Found ", valueOf));
                return;
            } else {
                xj2 xj2Var = (xj2) olVar;
                k(xj2Var.j);
                k(xj2Var.k);
                return;
            }
        }
        int size = olVar.size();
        int[] iArr = xj2.o;
        int binarySearch = Arrays.binarySearch(iArr, size);
        if (binarySearch < 0) {
            binarySearch = (-(binarySearch + 1)) - 1;
        }
        int i = iArr[binarySearch + 1];
        Stack stack = (Stack) this.i;
        if (stack.isEmpty() || ((ol) stack.peek()).size() >= i) {
            stack.push(olVar);
            return;
        }
        int i2 = iArr[binarySearch];
        ol olVar2 = (ol) stack.pop();
        while (!stack.isEmpty() && ((ol) stack.peek()).size() < i2) {
            olVar2 = new xj2((ol) stack.pop(), olVar2);
        }
        xj2 xj2Var2 = new xj2(olVar2, olVar);
        while (!stack.isEmpty()) {
            int[] iArr2 = xj2.o;
            int binarySearch2 = Arrays.binarySearch(iArr2, xj2Var2.i);
            if (binarySearch2 < 0) {
                binarySearch2 = (-(binarySearch2 + 1)) - 1;
            }
            if (((ol) stack.peek()).size() >= iArr2[binarySearch2 + 1]) {
                break;
            } else {
                xj2Var2 = new xj2((ol) stack.pop(), xj2Var2);
            }
        }
        stack.push(xj2Var2);
    }

    public void l() {
        View view = (View) this.i;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void n() {
        if (((g13) this.i).i()) {
            return;
        }
        w82.r("Cannot cancel a completed task.");
    }

    public void o(Exception exc) {
        switch (this.h) {
            case 20:
                g13 g13Var = (g13) this.i;
                synchronized (g13Var.a) {
                    if (g13Var.b) {
                        w82.r("Cannot set the error on a completed task.");
                        return;
                    }
                    g13Var.b = true;
                    g13Var.e = exc;
                    g13Var.a.notifyAll();
                    g13Var.h();
                    return;
                }
            default:
                j13 j13Var = (j13) this.i;
                synchronized (j13Var.a) {
                    try {
                        if (j13Var.b) {
                            w82.r("Cannot set the error on a completed task.");
                            return;
                        }
                        j13Var.b = true;
                        j13Var.e = exc;
                        j13Var.a.notifyAll();
                        j13Var.e();
                        return;
                    } finally {
                    }
                }
        }
    }

    public void p(Object obj) {
        if (((g13) this.i).j(obj)) {
            return;
        }
        w82.r("Cannot set the result of a completed task.");
    }

    public void q() {
        View view;
        View view2 = (View) this.i;
        if (view2 == null) {
            return;
        }
        if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
            view2.requestFocus();
            view = view2;
        } else {
            view = view2.getRootView().findFocus();
        }
        if (view == null) {
            view = view2.getRootView().findViewById(R.id.content);
        }
        if (view == null || !view.hasWindowFocus()) {
            return;
        }
        view.post(new pt2(view, 0));
    }
}
