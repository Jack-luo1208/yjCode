package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class tw2 implements xm1, fm1, e5, ka, km1, js, bw, dw, js2, dq, rt1, l2 {
    public static final Object j = new Object();
    public static tw2 k;
    public static int l;
    public final /* synthetic */ int h;
    public Object i;

    public tw2(int i) {
        this.h = i;
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
                Choreographer choreographer = Choreographer.getInstance();
                choreographer.getClass();
                this.i = choreographer;
                break;
            case 12:
                this.i = new Float[qi1.values().length];
                break;
            case 17:
                TimeUnit.MINUTES.getClass();
                this.i = new zi0(n13.h);
                break;
            case 21:
                this.i = new HashSet();
                break;
            case 26:
                this.i = new ConcurrentHashMap();
                break;
            default:
                if (Build.VERSION.SDK_INT < 26) {
                    this.i = new c2(this);
                    break;
                } else {
                    this.i = new d2(this);
                    break;
                }
        }
    }

    public /* synthetic */ tw2(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    public /* synthetic */ tw2(int i, boolean z) {
        this.h = i;
    }

    public tw2(ClipData clipData, int i) {
        this.h = 18;
        this.i = eg.n(clipData, i);
    }

    public tw2(ContentInfo contentInfo) {
        this.h = 19;
        contentInfo.getClass();
        this.i = eg.p(contentInfo);
    }

    public tw2(EditText editText) {
        this.h = 29;
        this.i = new m9(editText, 27);
    }

    public tw2(is1 is1Var) {
        this.h = 16;
        this.i = new tw2(15, is1Var);
    }

    public tw2(ls1 ls1Var) {
        this.h = 27;
        this.i = new e10(2, Boolean.FALSE);
    }

    public static tw2 C() {
        synchronized (j) {
            try {
                tw2 tw2Var = k;
                int i = 1;
                if (tw2Var == null) {
                    return new tw2(i, false);
                }
                k = (tw2) tw2Var.i;
                tw2Var.i = null;
                l--;
                return tw2Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int A() {
        return ((d5) this.i).c.i();
    }

    public synchronized void B() {
        wg0.n("Count = %d", Integer.valueOf(((HashMap) this.i).size()), tw2.class);
    }

    public void D(Bitmap bitmap) {
    }

    public boolean E(int i, int i2, Bundle bundle) {
        return false;
    }

    public void F() {
        synchronized (j) {
            try {
                int i = l;
                if (i < 5) {
                    l = i + 1;
                    tw2 tw2Var = k;
                    if (tw2Var != null) {
                        this.i = tw2Var;
                    }
                    k = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void G(gm gmVar) {
        ed0 ed0Var;
        gmVar.getClass();
        synchronized (this) {
            ed0Var = (ed0) ((HashMap) this.i).remove(gmVar);
        }
        if (ed0Var == null) {
            return;
        }
        try {
            ed0Var.J();
        } finally {
            ed0Var.close();
        }
    }

    public synchronized void H(gm gmVar, ed0 ed0Var) {
        gmVar.getClass();
        ed0Var.getClass();
        aq1.l(Boolean.valueOf(ed0.K(ed0Var)));
        ed0 ed0Var2 = (ed0) ((HashMap) this.i).get(gmVar);
        if (ed0Var2 == null) {
            return;
        }
        j10 m = j10.m(ed0Var2.h);
        j10 m2 = j10.m(ed0Var.h);
        if (m != null && m2 != null) {
            try {
                if (m.u() == m2.u()) {
                    ((HashMap) this.i).remove(gmVar);
                    m2.close();
                    m.close();
                    ed0Var2.close();
                    B();
                    return;
                }
            } catch (Throwable th) {
                m2.close();
                m.close();
                ed0Var2.close();
                throw th;
            }
        }
        j10.n(m2);
        j10.n(m);
        ed0Var2.close();
    }

    public RectF I(Context context, int i) {
        float floatValue;
        float floatValue2;
        Float[] fArr = (Float[]) this.i;
        context.getClass();
        float f = 0.0f;
        if (i == 0) {
            Float f2 = fArr[5];
            float floatValue3 = (f2 == null && (f2 = fArr[1]) == null && (f2 = fArr[7]) == null && (f2 = fArr[0]) == null) ? 0.0f : f2.floatValue();
            Float f3 = fArr[9];
            float floatValue4 = (f3 == null && (f3 = fArr[3]) == null && (f3 = fArr[11]) == null && (f3 = fArr[8]) == null && (f3 = fArr[0]) == null) ? 0.0f : f3.floatValue();
            Float f4 = fArr[6];
            float floatValue5 = (f4 == null && (f4 = fArr[2]) == null && (f4 = fArr[7]) == null && (f4 = fArr[0]) == null) ? 0.0f : f4.floatValue();
            Float f5 = fArr[10];
            if (f5 != null) {
                f = f5.floatValue();
            } else {
                Float f6 = fArr[4];
                if (f6 == null && (f6 = fArr[11]) == null && (f6 = fArr[8]) == null) {
                    Float f7 = fArr[0];
                    if (f7 != null) {
                        f = f7.floatValue();
                    }
                } else {
                    f = f6.floatValue();
                }
            }
            return new RectF(floatValue3, floatValue4, floatValue5, f);
        }
        if (i != 1) {
            ya.i("Expected resolved layout direction");
            return null;
        }
        if (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true)) {
            Float f8 = fArr[6];
            float floatValue6 = (f8 == null && (f8 = fArr[2]) == null && (f8 = fArr[7]) == null && (f8 = fArr[0]) == null) ? 0.0f : f8.floatValue();
            Float f9 = fArr[9];
            if (f9 != null) {
                floatValue2 = f9.floatValue();
            } else {
                Float f10 = fArr[3];
                floatValue2 = (f10 == null && (f10 = fArr[11]) == null && (f10 = fArr[8]) == null && (f10 = fArr[0]) == null) ? 0.0f : f10.floatValue();
            }
            Float f11 = fArr[5];
            float floatValue7 = (f11 == null && (f11 = fArr[1]) == null && (f11 = fArr[7]) == null && (f11 = fArr[0]) == null) ? 0.0f : f11.floatValue();
            Float f12 = fArr[10];
            if (f12 != null) {
                f = f12.floatValue();
            } else {
                Float f13 = fArr[4];
                if (f13 == null && (f13 = fArr[11]) == null && (f13 = fArr[8]) == null) {
                    Float f14 = fArr[0];
                    if (f14 != null) {
                        f = f14.floatValue();
                    }
                } else {
                    f = f13.floatValue();
                }
            }
            return new RectF(floatValue6, floatValue2, floatValue7, f);
        }
        Float f15 = fArr[6];
        float floatValue8 = (f15 == null && (f15 = fArr[1]) == null && (f15 = fArr[7]) == null && (f15 = fArr[0]) == null) ? 0.0f : f15.floatValue();
        Float f16 = fArr[9];
        if (f16 != null) {
            floatValue = f16.floatValue();
        } else {
            Float f17 = fArr[3];
            floatValue = (f17 == null && (f17 = fArr[11]) == null && (f17 = fArr[8]) == null && (f17 = fArr[0]) == null) ? 0.0f : f17.floatValue();
        }
        Float f18 = fArr[5];
        float floatValue9 = (f18 == null && (f18 = fArr[2]) == null && (f18 = fArr[7]) == null && (f18 = fArr[0]) == null) ? 0.0f : f18.floatValue();
        Float f19 = fArr[10];
        if (f19 != null) {
            f = f19.floatValue();
        } else {
            Float f20 = fArr[4];
            if (f20 == null && (f20 = fArr[11]) == null && (f20 = fArr[8]) == null) {
                Float f21 = fArr[0];
                if (f21 != null) {
                    f = f21.floatValue();
                }
            } else {
                f = f20.floatValue();
            }
        }
        return new RectF(floatValue8, floatValue, floatValue9, f);
    }

    public Object J(rn1 rn1Var, Object obj) {
        bq o0;
        String str;
        switch (this.h) {
            case 20:
                return null;
            default:
                StringBuilder sb = (StringBuilder) obj;
                sb.getClass();
                m40 m40Var = (m40) this.i;
                p40 p40Var = m40Var.a;
                int i = 1;
                boolean z = rn1Var.m() == nq.k;
                if (!m40Var.r()) {
                    List k2 = rn1Var.k();
                    k2.getClass();
                    m40Var.C(sb, k2);
                    m40Var.y(sb, rn1Var, null);
                    if (!z) {
                        u40 visibility = rn1Var.getVisibility();
                        visibility.getClass();
                        m40Var.f0(visibility, sb);
                    }
                    if ((rn1Var.m() != nq.i || rn1Var.t() != pn1.l) && (!rn1Var.m().a() || rn1Var.t() != pn1.i)) {
                        pn1 t = rn1Var.t();
                        t.getClass();
                        m40Var.L(t, sb, m40.v(rn1Var));
                    }
                    m40Var.K(rn1Var, sb);
                    m40Var.N(sb, m40Var.q().contains(n40.INNER) && rn1Var.P(), "inner");
                    m40Var.N(sb, m40Var.q().contains(n40.DATA) && rn1Var.r0(), "data");
                    m40Var.N(sb, m40Var.q().contains(n40.INLINE) && rn1Var.isInline(), "inline");
                    m40Var.N(sb, m40Var.q().contains(n40.VALUE) && rn1Var.t0(), "value");
                    m40Var.N(sb, m40Var.q().contains(n40.FUN) && rn1Var.s0(), "fun");
                    if (rn1Var.q0()) {
                        str = "companion object";
                    } else {
                        int ordinal = rn1Var.m().ordinal();
                        if (ordinal == 0) {
                            str = "class";
                        } else if (ordinal == 1) {
                            str = "interface";
                        } else if (ordinal == 2) {
                            str = "enum class";
                        } else if (ordinal == 3) {
                            str = "enum entry";
                        } else if (ordinal == 4) {
                            str = "annotation class";
                        } else {
                            if (ordinal != 5) {
                                ka1.a();
                                return null;
                            }
                            str = "object";
                        }
                    }
                    sb.append(m40Var.I(str));
                }
                if (r40.l(rn1Var)) {
                    li liVar = p40Var.G;
                    v91 v91Var = p40.Y[31];
                    liVar.getClass();
                    v91Var.getClass();
                    if (((Boolean) liVar.a).booleanValue()) {
                        if (m40Var.r()) {
                            sb.append("companion object");
                        }
                        m40.V(sb);
                        k00 i2 = rn1Var.i();
                        if (i2 != null) {
                            sb.append("of ");
                            gp1 name = i2.getName();
                            name.getClass();
                            sb.append(m40Var.O(name, false));
                        }
                    }
                    if (m40Var.u() || !a21.h(rn1Var.getName(), lu2.b)) {
                        if (!m40Var.r()) {
                            m40.V(sb);
                        }
                        gp1 name2 = rn1Var.getName();
                        name2.getClass();
                        sb.append(m40Var.O(name2, true));
                    }
                } else {
                    if (!m40Var.r()) {
                        m40.V(sb);
                    }
                    m40Var.P(rn1Var, sb, true);
                }
                if (!z) {
                    List g0 = rn1Var.g0();
                    g0.getClass();
                    m40Var.b0(sb, g0, false);
                    m40Var.A(rn1Var, sb);
                    if (!rn1Var.m().a()) {
                        li liVar2 = p40Var.i;
                        v91 v91Var2 = p40.Y[7];
                        liVar2.getClass();
                        v91Var2.getClass();
                        if (((Boolean) liVar2.a).booleanValue() && (o0 = rn1Var.o0()) != null) {
                            sb.append(" ");
                            m40Var.y(sb, o0, null);
                            u40 visibility2 = o0.getVisibility();
                            visibility2.getClass();
                            m40Var.f0(visibility2, sb);
                            sb.append(m40Var.I("constructor"));
                            List f0 = o0.f0();
                            f0.getClass();
                            m40Var.e0(sb, f0, o0.F());
                        }
                    }
                    li liVar3 = p40Var.x;
                    v91 v91Var3 = p40.Y[22];
                    liVar3.getClass();
                    v91Var3.getClass();
                    if (!((Boolean) liVar3.a).booleanValue() && !vc1.E(rn1Var.J())) {
                        Collection d = rn1Var.s().d();
                        d.getClass();
                        if (!d.isEmpty() && (d.size() != 1 || !vc1.x((ed1) d.iterator().next()))) {
                            m40.V(sb);
                            sb.append(": ");
                            us.n0(d, sb, ", ", null, null, new l40(m40Var, i), 60);
                        }
                    }
                    m40Var.g0(sb, g0);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object K(defpackage.bq r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw2.K(bq, java.lang.Object):java.lang.Object");
    }

    public Object L(ms0 ms0Var, Object obj) {
        switch (this.h) {
            case 20:
                ((Unit) obj).getClass();
                return new m81((i81) this.i, ms0Var);
            default:
                M(ms0Var, (StringBuilder) obj);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b7, code lost:
    
        if (((java.lang.Boolean) r2.a).booleanValue() != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00fa, code lost:
    
        if (((java.lang.Boolean) r1.a).booleanValue() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01cd, code lost:
    
        if (defpackage.vc1.D(r1, defpackage.zw2.d) == false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void M(defpackage.ms0 r10, java.lang.StringBuilder r11) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw2.M(ms0, java.lang.StringBuilder):void");
    }

    public void N(l02 l02Var, StringBuilder sb, String str) {
        m40 m40Var = (m40) this.i;
        li liVar = m40Var.a.H;
        v91 v91Var = p40.Y[32];
        liVar.getClass();
        v91Var.getClass();
        int ordinal = ((m02) liVar.a).ordinal();
        if (ordinal == 0) {
            m40Var.K(l02Var, sb);
            sb.append(str.concat(" for "));
            r02 I0 = l02Var.I0();
            I0.getClass();
            m40.n(m40Var, I0, sb);
            return;
        }
        if (ordinal == 1) {
            M(l02Var, sb);
        } else {
            if (ordinal == 2) {
                return;
            }
            ka1.a();
        }
    }

    public Object O(t02 t02Var, Object obj) {
        switch (this.h) {
            case 20:
                i81 i81Var = (i81) this.i;
                t02Var.getClass();
                ((Unit) obj).getClass();
                int i = (t02Var.A != null ? 1 : 0) + (t02Var.B != null ? 1 : 0);
                if (t02Var.m) {
                    if (i == 0) {
                        return new r81(i81Var, t02Var);
                    }
                    if (i == 1) {
                        return new u81(i81Var, t02Var);
                    }
                    if (i == 2) {
                        return new w81(i81Var, t02Var);
                    }
                } else {
                    if (i == 0) {
                        return new n91(i81Var, t02Var);
                    }
                    if (i == 1) {
                        return new r91(i81Var, t02Var);
                    }
                    if (i == 2) {
                        return new u91(i81Var, t02Var);
                    }
                }
                ka1.e("Unsupported property: ", t02Var);
                return null;
            default:
                StringBuilder sb = (StringBuilder) obj;
                t02Var.getClass();
                sb.getClass();
                m40.n((m40) this.i, t02Var, sb);
                return Unit.INSTANCE;
        }
    }

    @Override // defpackage.e5
    public d5 a(k5 k5Var, Rect rect) {
        AnimatedFactoryV2Impl animatedFactoryV2Impl = (AnimatedFactoryV2Impl) this.i;
        nb0 nb0Var = animatedFactoryV2Impl.l;
        if (nb0Var == null) {
            nb0Var = new nb0(13);
            animatedFactoryV2Impl.l = nb0Var;
        }
        return new d5(nb0Var, k5Var, rect, animatedFactoryV2Impl.d);
    }

    @Override // defpackage.xm1
    public void b(hm1 hm1Var, boolean z) {
        if (hm1Var instanceof jy2) {
            ((jy2) hm1Var).z.k().c(false);
        }
        xm1 xm1Var = ((b3) this.i).l;
        if (xm1Var != null) {
            xm1Var.b(hm1Var, z);
        }
    }

    @Override // defpackage.bw
    public ew build() {
        ContentInfo build;
        build = ((ContentInfo.Builder) this.i).build();
        return new ew(new tw2(build));
    }

    @Override // defpackage.dw
    public ClipData c() {
        ClipData clip;
        clip = ((ContentInfo) this.i).getClip();
        return clip;
    }

    @Override // defpackage.dw
    public int d() {
        int source;
        source = ((ContentInfo) this.i).getSource();
        return source;
    }

    @Override // defpackage.l2
    public boolean e(View view) {
        ga0 ga0Var = (ga0) this.i;
        if (!ga0.j(view) || ga0Var.f(view) == 2) {
            return false;
        }
        ga0Var.b(view);
        return true;
    }

    @Override // defpackage.js
    public void f() {
        ((is1) this.i).getClass();
    }

    public void g(int i) {
    }

    @Override // defpackage.fm1
    public boolean h(hm1 hm1Var, MenuItem menuItem) {
        boolean onMenuItemClick;
        e3 e3Var = ((ActionMenuView) this.i).H;
        if (e3Var != null) {
            Toolbar toolbar = ((t33) e3Var).h;
            Iterator it = ((CopyOnWriteArrayList) toolbar.N.j).iterator();
            while (true) {
                if (!it.hasNext()) {
                    x33 x33Var = toolbar.P;
                    onMenuItemClick = x33Var != null ? x33Var.onMenuItemClick(menuItem) : false;
                } else if (((np0) it.next()).a.p()) {
                    onMenuItemClick = true;
                    break;
                }
            }
            if (onMenuItemClick) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.km1
    public void i(hm1 hm1Var, MenuItem menuItem) {
        ((no) this.i).m.removeCallbacksAndMessages(hm1Var);
    }

    @Override // defpackage.km1
    public void j(hm1 hm1Var, lm1 lm1Var) {
        no noVar = (no) this.i;
        Handler handler = noVar.m;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = noVar.o;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (hm1Var == ((mo) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new lo(this, i2 < arrayList.size() ? (mo) arrayList.get(i2) : null, lm1Var, hm1Var), hm1Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // defpackage.js
    public void k(mr2 mr2Var, Throwable th) {
        ((is1) this.i).getClass();
        mr2Var.getClass();
        Object a = mr2Var.a();
        wg0.v("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(mr2Var)), a != null ? a.getClass().getName() : "<value is null>", th == null ? "" : Log.getStackTraceString(th));
    }

    @Override // defpackage.dw
    public int l() {
        int flags;
        flags = ((ContentInfo) this.i).getFlags();
        return flags;
    }

    @Override // defpackage.js2
    public void lock() {
        ((ReentrantLock) this.i).lock();
    }

    @Override // defpackage.dw
    public ContentInfo m() {
        return (ContentInfo) this.i;
    }

    public void n(int i) {
    }

    @Override // defpackage.bw
    public void o(Uri uri) {
        ((ContentInfo.Builder) this.i).setLinkUri(uri);
    }

    @Override // defpackage.dq
    public cq p(lq lqVar) {
        cq p;
        lqVar.getClass();
        cw1 cw1Var = (cw1) this.i;
        xo0 xo0Var = lqVar.a;
        xo0Var.getClass();
        ArrayList arrayList = new ArrayList();
        cw1Var.b(xo0Var, arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zv1 zv1Var = (zv1) it.next();
            if ((zv1Var instanceof fl) && (p = ((fl) zv1Var).p.p(lqVar)) != null) {
                return p;
            }
        }
        return null;
    }

    public void q(int i, float f) {
    }

    @Override // defpackage.xm1
    public boolean r(hm1 hm1Var) {
        b3 b3Var = (b3) this.i;
        if (hm1Var == b3Var.j) {
            return false;
        }
        b3Var.F = ((jy2) hm1Var).A.a;
        xm1 xm1Var = b3Var.l;
        if (xm1Var != null) {
            return xm1Var.r(hm1Var);
        }
        return false;
    }

    @Override // defpackage.rt1
    public void s(Object obj) {
        nf1 nf1Var = (nf1) obj;
        u60 u60Var = (u60) this.i;
        if (nf1Var == null || !u60Var.l0) {
            return;
        }
        View S = u60Var.S();
        if (S.getParent() != null) {
            w82.r("DialogFragment can not be attached to a container view");
            return;
        }
        if (u60Var.p0 != null) {
            if (up0.L(3)) {
                Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + u60Var.p0);
            }
            u60Var.p0.setContentView(S);
        }
    }

    @Override // defpackage.bw
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.i).setExtras(bundle);
    }

    @Override // defpackage.bw
    public void t(int i) {
        ((ContentInfo.Builder) this.i).setFlags(i);
    }

    public String toString() {
        switch (this.h) {
            case 19:
                return "ContentInfoCompat{" + ((ContentInfo) this.i) + "}";
            default:
                return super.toString();
        }
    }

    public void u() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(((HashMap) this.i).values());
            ((HashMap) this.i).clear();
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ed0 ed0Var = (ed0) arrayList.get(i);
            if (ed0Var != null) {
                ed0Var.close();
            }
        }
    }

    @Override // defpackage.js2
    public void unlock() {
        ((ReentrantLock) this.i).unlock();
    }

    public b2 v(int i) {
        return null;
    }

    public b2 w(int i) {
        return null;
    }

    @Override // defpackage.fm1
    public void x(hm1 hm1Var) {
        fm1 fm1Var = ((ActionMenuView) this.i).C;
        if (fm1Var != null) {
            fm1Var.x(hm1Var);
        }
    }

    public synchronized ed0 y(ds2 ds2Var) {
        ed0 ed0Var = (ed0) ((HashMap) this.i).get(ds2Var);
        if (ed0Var != null) {
            synchronized (ed0Var) {
                if (!ed0.K(ed0Var)) {
                    ((HashMap) this.i).remove(ds2Var);
                    wg0.r(tw2.class, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(ed0Var)), ds2Var.a, Integer.valueOf(System.identityHashCode(ds2Var)));
                    return null;
                }
                ed0Var = ed0.b(ed0Var);
            }
        }
        return ed0Var;
    }

    public int z() {
        return ((d5) this.i).c.e();
    }
}
