package defpackage;

import android.R;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.security.identity.IdentityCredential;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.core.util.Pools$SimplePool;
import androidx.fragment.app.a;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.ViewManager;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.Lazy;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l implements ad1, yc1, zc1, lf0, rm, dq, fu0, nd3 {
    public final /* synthetic */ int h;
    public final Object i;
    public final Object j;
    public final Object k;
    public Object l;

    public l(int i) {
        this.h = 5;
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(2, new jz1("FrescoIoBoundExecutor"));
        newFixedThreadPool.getClass();
        this.i = newFixedThreadPool;
        ExecutorService newFixedThreadPool2 = Executors.newFixedThreadPool(i, new jz1("FrescoDecodeExecutor"));
        newFixedThreadPool2.getClass();
        this.j = newFixedThreadPool2;
        ExecutorService newFixedThreadPool3 = Executors.newFixedThreadPool(i, new jz1("FrescoBackgroundExecutor"));
        newFixedThreadPool3.getClass();
        this.k = newFixedThreadPool3;
        ExecutorService newFixedThreadPool4 = Executors.newFixedThreadPool(1, new jz1("FrescoLightWeightBackgroundExecutor"));
        newFixedThreadPool4.getClass();
        this.l = newFixedThreadPool4;
        Executors.newScheduledThreadPool(i, new jz1("FrescoBackgroundExecutor")).getClass();
    }

    public l(int i, byte b) {
        this.h = i;
        switch (i) {
            case 10:
                this.j = new ArrayList();
                this.i = new HashMap();
                this.k = new HashMap();
                break;
            case 21:
                this.i = new fc(0);
                this.j = new SparseArray();
                this.k = new ti1();
                this.l = new fc(0);
                break;
            default:
                this.i = new Pools$SimplePool(10);
                this.k = new cs2(0);
                this.j = new ArrayList();
                this.l = new HashSet();
                break;
        }
    }

    public l(Context context, ActionMode.Callback callback) {
        this.h = 19;
        this.k = context;
        this.i = callback;
        this.j = new ArrayList();
        this.l = new cs2(0);
    }

    public l(Typeface typeface, in1 in1Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.h = 13;
        this.l = typeface;
        this.i = in1Var;
        this.k = new jn1(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        int c = in1Var.c(6);
        if (c != 0) {
            int i5 = c + in1Var.h;
            i = ((ByteBuffer) in1Var.k).getInt(((ByteBuffer) in1Var.k).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.j = new char[i * 2];
        int c2 = in1Var.c(6);
        if (c2 != 0) {
            int i6 = c2 + in1Var.h;
            i2 = ((ByteBuffer) in1Var.k).getInt(((ByteBuffer) in1Var.k).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            i83 i83Var = new i83(this, i7);
            hn1 b = i83Var.b();
            int c3 = b.c(4);
            Character.toChars(c3 != 0 ? ((ByteBuffer) b.k).getInt(c3 + b.h) : 0, (char[]) this.j, i7 * 2);
            hn1 b2 = i83Var.b();
            int c4 = b2.c(16);
            if (c4 != 0) {
                int i8 = c4 + b2.h;
                i3 = ((ByteBuffer) b2.k).getInt(((ByteBuffer) b2.k).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            bq1.e("invalid metadata codepoint length", i3 > 0);
            jn1 jn1Var = (jn1) this.k;
            hn1 b3 = i83Var.b();
            int c5 = b3.c(16);
            if (c5 != 0) {
                int i9 = c5 + b3.h;
                i4 = ((ByteBuffer) b3.k).getInt(((ByteBuffer) b3.k).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            jn1Var.a(i83Var, 0, i4 - 1);
        }
    }

    public l(IdentityCredential identityCredential) {
        this.h = 4;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = identityCredential;
    }

    public l(b60 b60Var, Context context, hw1 hw1Var) {
        this.h = 7;
        context.getClass();
        hw1Var.getClass();
        this.i = context;
        this.j = hw1Var;
        vt1 vt1Var = j60.a;
        new h10(vt1Var);
        new nb0(vt1Var);
        String packageName = context.getPackageName();
        packageName.getClass();
        this.k = packageName;
    }

    public l(c9 c9Var, gp1 gp1Var, g43 g43Var) {
        this.h = 3;
        this.i = c9Var;
        this.k = gp1Var;
        this.l = g43Var;
        this.j = new ArrayList();
    }

    public l(e22 e22Var, jp0 jp0Var, al alVar, y63 y63Var) {
        this.h = 15;
        this.i = jp0Var;
        this.j = alVar;
        this.k = y63Var;
        List list = e22Var.n;
        list.getClass();
        int j0 = uj1.j0(ws.T(list));
        LinkedHashMap linkedHashMap = new LinkedHashMap(j0 < 16 ? 16 : j0);
        for (Object obj : list) {
            linkedHashMap.put(fr0.l((jp0) this.i, ((i12) obj).l), obj);
        }
        this.l = linkedHashMap;
    }

    public l(g43 g43Var, l lVar, ArrayList arrayList) {
        this.h = 2;
        this.k = g43Var;
        this.l = lVar;
        this.j = arrayList;
        this.i = g43Var;
    }

    public l(g50 g50Var) {
        this.h = 6;
        this.l = g50Var;
        List list = g50Var.l.A;
        list.getClass();
        int j0 = uj1.j0(ws.T(list));
        LinkedHashMap linkedHashMap = new LinkedHashMap(j0 < 16 ? 16 : j0);
        for (Object obj : list) {
            linkedHashMap.put(fr0.r((hp1) g50Var.s.b, ((t12) obj).k), obj);
        }
        this.i = linkedHashMap;
        g50 g50Var2 = (g50) this.l;
        this.j = ((w40) g50Var2.s.a).a.c(new w0(this, 4, g50Var2));
        sh1 sh1Var = ((w40) ((g50) this.l).s.a).a;
        y0 y0Var = new y0(8, this);
        sh1Var.getClass();
        this.k = new qh1(sh1Var, y0Var);
    }

    public /* synthetic */ l(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
        this.l = obj4;
    }

    public l(Signature signature) {
        this.h = 4;
        this.i = signature;
        this.j = null;
        this.k = null;
        this.l = null;
    }

    public l(ArrayList arrayList, zj zjVar) {
        this.h = 18;
        this.j = arrayList;
        this.i = zjVar;
        this.k = new HashMap();
    }

    public l(Cipher cipher) {
        this.h = 4;
        this.i = null;
        this.j = cipher;
        this.k = null;
        this.l = null;
    }

    public l(Mac mac) {
        this.h = 4;
        this.i = null;
        this.j = null;
        this.k = mac;
        this.l = null;
    }

    public l(l52 l52Var, ir0 ir0Var, l lVar, ArrayList arrayList) {
        this.h = 17;
        this.i = l52Var;
        this.k = ir0Var;
        this.l = lVar;
        this.j = arrayList;
    }

    public l(m9 m9Var, ul1 ul1Var) {
        this.h = 0;
        this.l = m9Var;
        this.h = 0;
        this.k = m9Var;
        this.i = ul1Var;
        this.j = new ArrayList();
    }

    public l(sh1 sh1Var, vn1 vn1Var) {
        this.h = 14;
        vn1Var.getClass();
        this.i = sh1Var;
        this.j = vn1Var;
        this.k = sh1Var.b(new us1(this, 0));
        this.l = sh1Var.b(new us1(this, 1));
    }

    public l(v31 v31Var, j73 j73Var, Lazy lazy) {
        this.h = 12;
        j73Var.getClass();
        this.i = v31Var;
        this.j = j73Var;
        this.k = lazy;
        this.l = new rz(this, j73Var);
    }

    public l(w5 w5Var, ky kyVar) {
        this.h = 1;
        this.i = w5Var;
        this.j = kyVar;
        this.l = new LinkedHashSet();
        this.k = new tw2(9, this);
    }

    public l(zy zyVar, ArrayList arrayList) {
        this.h = 20;
        this.i = zyVar;
        this.j = arrayList;
        qs2 qs2Var = new qs2();
        qs2Var.h = zyVar;
        qs2Var.i = new int[][]{new int[]{-16842910}, new int[]{R.attr.state_selected}, new int[]{R.attr.state_focused}, new int[0]};
        this.k = qs2Var;
    }

    public void A(a aVar) {
        HashMap hashMap = (HashMap) this.i;
        dp0 dp0Var = aVar.c;
        if (dp0Var.J) {
            ((xp0) this.l).f(dp0Var);
        }
        if (hashMap.get(dp0Var.l) == aVar && ((a) hashMap.put(dp0Var.l, null)) != null && up0.L(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + dp0Var);
        }
    }

    public boolean B(ra3 ra3Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.i).onActionItemClicked(f(ra3Var), new pm1((Context) this.k, (xy2) menuItem));
    }

    public boolean C(ra3 ra3Var, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.i;
        ty2 f = f(ra3Var);
        cs2 cs2Var = (cs2) this.l;
        Menu menu2 = (Menu) cs2Var.get(menu);
        if (menu2 == null) {
            menu2 = new bn1((Context) this.k, (hm1) menu);
            cs2Var.put(menu, menu2);
        }
        return callback.onCreateActionMode(f, menu2);
    }

    public Pair D(float f, float f2, float f3, float f4, k52 k52Var) {
        int i;
        Float valueOf = Float.valueOf(0.0f);
        Pair[] pairArr = {new Pair(valueOf, valueOf), new Pair(Float.valueOf(f3), valueOf), new Pair(Float.valueOf(f3), Float.valueOf(f4)), new Pair(valueOf, Float.valueOf(f4))};
        int i2 = 0;
        float sqrt = (float) Math.sqrt(((float) Math.pow(f - ((Number) pairArr[0].h).floatValue(), 2.0d)) + ((float) Math.pow(f2 - ((Number) pairArr[0].i).floatValue(), 2.0d)));
        boolean z = k52Var == k52.CLOSEST_CORNER;
        while (i < 4) {
            float sqrt2 = (float) Math.sqrt(((float) Math.pow(f - ((Number) pairArr[i].h).floatValue(), 2.0d)) + ((float) Math.pow(f2 - ((Number) pairArr[i].i).floatValue(), 2.0d)));
            if (z) {
                i = sqrt2 >= sqrt ? i + 1 : 1;
                i2 = i;
                sqrt = sqrt2;
            } else {
                if (sqrt2 <= sqrt) {
                }
                i2 = i;
                sqrt = sqrt2;
            }
        }
        if (((l52) this.i) == l52.i) {
            return new Pair(Float.valueOf(sqrt), Float.valueOf(sqrt));
        }
        Pair E = E(f, f2, f3, f4, z ? k52.CLOSEST_SIDE : k52.FARTHEST_SIDE);
        float floatValue = ((Number) pairArr[i2].h).floatValue() - f;
        float floatValue2 = ((Number) pairArr[i2].i).floatValue() - f2;
        float floatValue3 = ((Number) E.h).floatValue() / ((Number) E.i).floatValue();
        if (floatValue3 == 0.0f || Math.abs(floatValue3) > Float.MAX_VALUE) {
            return new Pair(valueOf, valueOf);
        }
        float sqrt3 = (float) Math.sqrt((floatValue2 * floatValue2 * floatValue3 * floatValue3) + (floatValue * floatValue));
        return new Pair(Float.valueOf(sqrt3), Float.valueOf(sqrt3 / floatValue3));
    }

    public Pair E(float f, float f2, float f3, float f4, k52 k52Var) {
        float max;
        float max2;
        float f5 = f3 - f;
        float f6 = f4 - f2;
        k52 k52Var2 = k52.CLOSEST_SIDE;
        if (k52Var == k52Var2) {
            max = Math.min(f, f5);
            max2 = Math.min(f2, f6);
        } else {
            max = Math.max(f, f5);
            max2 = Math.max(f2, f6);
        }
        if (((l52) this.i) != l52.i) {
            return new Pair(Float.valueOf(max), Float.valueOf(max2));
        }
        float min = k52Var == k52Var2 ? Math.min(max, max2) : Math.max(max, max2);
        return new Pair(Float.valueOf(min), Float.valueOf(min));
    }

    public float F() {
        qs2 qs2Var = (qs2) this.k;
        ArrayList arrayList = (ArrayList) this.j;
        if (arrayList.isEmpty()) {
            return qs2Var.h();
        }
        Iterator it = arrayList.iterator();
        float f = 0.0f;
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        while (it.hasNext()) {
            TabsScreenFragment tabsScreenFragment = (TabsScreenFragment) it.next();
            f3 = Math.max(f3, qs2Var.d(tabsScreenFragment.e0));
            float e = qs2Var.e(tabsScreenFragment.e0);
            f = Math.max(f, e);
            f2 = Math.min(f2, e);
        }
        return (f <= f3 || f == f2) ? f3 : f;
    }

    public Bundle G(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.k;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e4, code lost:
    
        if (r9 == r3.intValue()) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0130, code lost:
    
        r12.setMenuItemActiveIndicatorInvalidated$react_native_screens_release(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0113, code lost:
    
        if ((r4 instanceof defpackage.zq1) == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0115, code lost:
    
        r4 = (defpackage.zq1) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0119, code lost:
    
        if (r4 != null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x011c, code lost:
    
        r4.setActiveIndicatorWidth(r14);
        r4.setActiveIndicatorHeight(r9);
        r12.setAppliedActiveIndicatorWidthPx$react_native_screens_release(java.lang.Integer.valueOf(r14));
        r12.setAppliedActiveIndicatorHeightPx$react_native_screens_release(java.lang.Integer.valueOf(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0118, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void H(android.content.Context r10, android.view.MenuItem r11, defpackage.s03 r12, defpackage.c03 r13, float r14) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l.H(android.content.Context, android.view.MenuItem, s03, c03, float):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void I(android.content.Context r13, defpackage.g03 r14) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l.I(android.content.Context, g03):void");
    }

    public g43 J(int i, lq lqVar, sf2 sf2Var) {
        ul1 ul1Var = new ul1(((ul1) this.i).a + '@' + i);
        m9 m9Var = (m9) this.l;
        HashMap hashMap = (HashMap) m9Var.j;
        List list = (List) hashMap.get(ul1Var);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(ul1Var, list);
        }
        return ((c9) m9Var.i).u(lqVar, sf2Var, list);
    }

    @Override // defpackage.ad1
    public yc1 a(lq lqVar, sf2 sf2Var) {
        return ((c9) ((m9) this.k).i).u(lqVar, sf2Var, (ArrayList) this.j);
    }

    public void b(dp0 dp0Var) {
        if (((ArrayList) this.j).contains(dp0Var)) {
            ya.l("Fragment already added: ", dp0Var);
            return;
        }
        synchronized (((ArrayList) this.j)) {
            ((ArrayList) this.j).add(dp0Var);
        }
        dp0Var.r = true;
    }

    public void c(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            ka1.d("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((cs2) this.k).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                c(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public dp0 d(String str) {
        a aVar = (a) ((HashMap) this.i).get(str);
        if (aVar != null) {
            return aVar.c;
        }
        return null;
    }

    @Override // defpackage.zc1
    public void d0(Object obj) {
        ArrayList arrayList = (ArrayList) this.j;
        c9 c9Var = (c9) this.i;
        gp1 gp1Var = (gp1) this.k;
        Object p = jj1.p(obj, (wn1) c9Var.k);
        if (p == null) {
            p = new ie0("Unsupported annotation argument: " + gp1Var);
        }
        arrayList.add(p);
    }

    public dp0 e(String str) {
        for (a aVar : ((HashMap) this.i).values()) {
            if (aVar != null) {
                dp0 dp0Var = aVar.c;
                if (!str.equals(dp0Var.l)) {
                    dp0Var = dp0Var.C.c.e(str);
                }
                if (dp0Var != null) {
                    return dp0Var;
                }
            }
        }
        return null;
    }

    public ty2 f(ra3 ra3Var) {
        ArrayList arrayList = (ArrayList) this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ty2 ty2Var = (ty2) arrayList.get(i);
            if (ty2Var != null && ty2Var.b == ra3Var) {
                return ty2Var;
            }
        }
        ty2 ty2Var2 = new ty2((Context) this.k, ra3Var);
        arrayList.add(ty2Var2);
        return ty2Var2;
    }

    @Override // defpackage.yc1
    public void g() {
        int i = this.h;
        Object obj = this.j;
        Object obj2 = this.k;
        switch (i) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                if (!arrayList.isEmpty()) {
                    ((HashMap) ((m9) obj2).j).put((ul1) this.i, arrayList);
                    break;
                }
                break;
            case 1:
            default:
                g43 g43Var = (g43) this.l;
                gp1 gp1Var = (gp1) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.getClass();
                eb3 u = jo0.u(gp1Var, (rn1) g43Var.l);
                if (u == null) {
                    if (((c9) g43Var.k).s((lq) g43Var.m) && a21.h(gp1Var.b(), "value")) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (next instanceof u6) {
                                arrayList3.add(next);
                            }
                        }
                        List list = (List) g43Var.n;
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            list.add((l6) ((u6) it2.next()).a);
                        }
                        break;
                    }
                } else {
                    HashMap hashMap = (HashMap) g43Var.j;
                    List h = wa2.h(arrayList2);
                    ed1 type = u.getType();
                    type.getClass();
                    hashMap.put(gp1Var, new a83(h, type));
                    break;
                }
                break;
            case 2:
                ((g43) obj2).g();
                ((ArrayList) ((l) this.l).j).add(new u6((l6) us.x0((ArrayList) obj)));
                break;
        }
    }

    @Override // defpackage.yc1
    public void h(gp1 gp1Var, oq oqVar) {
        ((g43) this.i).h(gp1Var, oqVar);
    }

    @Override // defpackage.zc1
    public void h0(oq oqVar) {
        ((ArrayList) this.j).add(new a81(new y71(oqVar)));
    }

    @Override // defpackage.yc1
    public zc1 i(gp1 gp1Var) {
        return ((g43) this.i).i(gp1Var);
    }

    @Override // defpackage.yc1
    public void j(gp1 gp1Var, lq lqVar, gp1 gp1Var2) {
        ((g43) this.i).j(gp1Var, lqVar, gp1Var2);
    }

    @Override // defpackage.zc1
    public void k(lq lqVar, gp1 gp1Var) {
        ((ArrayList) this.j).add(new sd0(lqVar, gp1Var));
    }

    @Override // defpackage.yc1
    public void l(gp1 gp1Var, Object obj) {
        ((g43) this.i).l(gp1Var, obj);
    }

    @Override // defpackage.zc1
    public yc1 m(lq lqVar) {
        ArrayList arrayList = new ArrayList();
        return new l(((c9) this.i).t(lqVar, xt2.f, arrayList), this, arrayList);
    }

    @Override // defpackage.yc1
    public yc1 n(lq lqVar, gp1 gp1Var) {
        return ((g43) this.i).n(lqVar, gp1Var);
    }

    public ArrayList o() {
        ArrayList arrayList = new ArrayList();
        for (a aVar : ((HashMap) this.i).values()) {
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    @Override // defpackage.rm
    public void onFailure(km kmVar, IOException iOException) {
        String str = gj0.a;
        Log.e(str, String.valueOf(iOException.getMessage()));
        ((h02) this.i).reject(str, iOException.getMessage(), iOException);
    }

    @Override // defpackage.rm
    public void onResponse(km kmVar, xi2 xi2Var) {
        fj0 fj0Var = (fj0) this.j;
        File t = fj0.t((Uri) this.k);
        t.delete();
        qd2 qd2Var = new qd2(zk2.H(t));
        yi2 yi2Var = xi2Var.o;
        yi2Var.getClass();
        qd2Var.s(yi2Var.r());
        qd2Var.close();
        Bundle bundle = new Bundle();
        DownloadOptionsLegacy downloadOptionsLegacy = (DownloadOptionsLegacy) this.l;
        bundle.putString("uri", Uri.fromFile(t).toString());
        bundle.putInt("status", xi2Var.l);
        bundle.putBundle("headers", fj0.j(fj0Var, xi2Var.n));
        if (downloadOptionsLegacy.getMd5()) {
            bundle.putString("md5", fj0.i(fj0Var, t));
        }
        xi2Var.close();
        ((h02) this.i).resolve(bundle);
    }

    @Override // defpackage.dq
    public cq p(lq lqVar) {
        lqVar.getClass();
        i12 i12Var = (i12) ((LinkedHashMap) this.l).get(lqVar);
        if (i12Var == null) {
            return null;
        }
        return new cq((jp0) this.i, i12Var, (al) this.j, (xt2) ((y63) this.k).invoke(lqVar));
    }

    public ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (a aVar : ((HashMap) this.i).values()) {
            if (aVar != null) {
                arrayList.add(aVar.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public rn1 r(lq lqVar, List list) {
        lqVar.getClass();
        return (rn1) ((nh1) this.l).invoke(new vs1(lqVar, list));
    }

    public synchronized Map s() {
        try {
            HashMap hashMap = (HashMap) this.l;
            if (hashMap != null) {
                return hashMap;
            }
            HashMap hashMap2 = new HashMap();
            Iterator it = ((ArrayList) this.j).iterator();
            while (it.hasNext()) {
                ha2 ha2Var = (ha2) it.next();
                if (!(ha2Var instanceof gd3)) {
                    for (ViewManager viewManager : ha2Var.createViewManagers((zj) this.i)) {
                        hashMap2.put(viewManager.getName(), viewManager);
                    }
                }
            }
            this.l = hashMap2;
            return hashMap2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public j10 t() {
        j10 j10Var;
        gm gmVar;
        jy jyVar;
        boolean z;
        do {
            synchronized (this) {
                Iterator it = ((LinkedHashSet) this.l).iterator();
                j10Var = null;
                if (it.hasNext()) {
                    gmVar = (gm) it.next();
                    it.remove();
                } else {
                    gmVar = null;
                }
            }
            if (gmVar == null) {
                return null;
            }
            xi1 xi1Var = (xi1) ((ky) this.j);
            synchronized (xi1Var) {
                try {
                    jyVar = (jy) xi1Var.h.j(gmVar);
                    if (jyVar != null) {
                        jy jyVar2 = (jy) xi1Var.i.j(gmVar);
                        jyVar2.getClass();
                        aq1.p(jyVar2.c == 0);
                        j10Var = jyVar2.b;
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                xi1.d(jyVar);
            }
        } while (j10Var == null);
        return j10Var;
    }

    public List u() {
        ArrayList arrayList;
        if (((ArrayList) this.j).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.j)) {
            arrayList = new ArrayList((ArrayList) this.j);
        }
        return arrayList;
    }

    public synchronized HashSet v() {
        HashSet hashSet;
        try {
            hashSet = new HashSet();
            Iterator it = ((ArrayList) this.j).iterator();
            while (it.hasNext()) {
                ha2 ha2Var = (ha2) it.next();
                if (ha2Var instanceof gd3) {
                    Collection b = ((gd3) ha2Var).b((zj) this.i);
                    if (b == null) {
                        fr0.P((zj) this.i, "The ReactPackage called: `" + ha2Var.getClass().getSimpleName() + "` is returning null for getViewManagerNames(). This is violating the signature of the method. That method should be updated to return an empty collection.");
                    } else {
                        hashSet.addAll(b);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac  */
    @Override // defpackage.fu0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Shader v0(float r14, float r15) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l.v0(float, float):android.graphics.Shader");
    }

    public ViewManager w(String str) {
        ViewManager viewManager;
        ViewManager a;
        str.getClass();
        synchronized (this) {
            if (!((HashMap) this.k).containsKey(str)) {
                Iterator it = ((ArrayList) this.j).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        viewManager = null;
                        break;
                    }
                    ha2 ha2Var = (ha2) it.next();
                    if ((ha2Var instanceof gd3) && (a = ((gd3) ha2Var).a((zj) this.i, str)) != null) {
                        ((HashMap) this.k).put(str, a);
                        viewManager = a;
                        break;
                    }
                }
            } else {
                viewManager = (ViewManager) ((HashMap) this.k).get(str);
            }
        }
        return viewManager != null ? viewManager : (ViewManager) ((HashMap) s()).get(str);
    }

    public HashSet x() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(v());
        hashSet.addAll(((HashMap) s()).keySet());
        return hashSet;
    }

    public boolean y(u50 u50Var) {
        if (((u50) this.j).equals(u50Var)) {
            return true;
        }
        l lVar = (l) this.i;
        return lVar != null ? lVar.y(u50Var) : false;
    }

    public void z(a aVar) {
        dp0 dp0Var = aVar.c;
        String str = dp0Var.l;
        HashMap hashMap = (HashMap) this.i;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(dp0Var.l, aVar);
        if (up0.L(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + dp0Var);
        }
    }
}
