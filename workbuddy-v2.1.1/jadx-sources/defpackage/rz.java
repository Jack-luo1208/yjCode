package defpackage;

import android.R;
import android.app.Activity;
import android.content.ClipDescription;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.filesystem.FileSystemUploadTask;
import expo.modules.filesystem.UploadTaskResult;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Provider;
import kotlin.enums.EnumEntries;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rz implements Provider, k90, rm, ReadableMapKeySetIterator, i01, yy2 {
    public static volatile rz l;
    public static final Object m = new Object();
    public final /* synthetic */ int h;
    public Object i;
    public Object j;
    public Object k;

    public rz() {
        this.h = 7;
        this.i = new SparseArray();
    }

    public /* synthetic */ rz(int i) {
        this.h = i;
    }

    public rz(Context context, int i) {
        this.h = i;
        switch (i) {
            case 12:
                this.j = new js1(16);
                this.k = context;
                break;
            default:
                this.k = context.getApplicationContext();
                this.j = new HashSet();
                this.i = new HashMap();
                break;
        }
    }

    public rz(Context context, TypedArray typedArray) {
        this.h = 29;
        this.i = context;
        this.j = typedArray;
    }

    public rz(ReadableMapKeySetIterator readableMapKeySetIterator, zk0 zk0Var) {
        this.h = 16;
        readableMapKeySetIterator.getClass();
        this.i = readableMapKeySetIterator;
        this.j = zk0Var;
        z();
    }

    public rz(cp1 cp1Var, tl0 tl0Var, EnumEntries enumEntries, ArrayList arrayList) {
        this.h = 14;
        tl0Var.getClass();
        enumEntries.getClass();
        this.i = cp1Var;
        this.j = tl0Var;
        this.k = enumEntries;
    }

    public rz(dr drVar, List list, rz rzVar) {
        this.h = 27;
        drVar.getClass();
        list.getClass();
        this.i = drVar;
        this.j = list;
        this.k = rzVar;
    }

    public rz(hh hhVar) {
        this.h = 6;
        this.i = hhVar;
        int i = Build.VERSION.SDK_INT;
        this.j = i >= 29 ? fh.b(hhVar.h) : null;
        this.k = i <= 29 ? new h10(19) : null;
    }

    public /* synthetic */ rz(Object obj, Object obj2, Object obj3, int i) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    public /* synthetic */ rz(Object obj, String str, Object obj2, int i) {
        this.h = i;
        this.k = obj;
        this.i = str;
        this.j = obj2;
    }

    public rz(Runnable runnable) {
        this.h = 22;
        this.j = new CopyOnWriteArrayList();
        this.k = new HashMap();
        this.i = runnable;
    }

    public rz(String str) {
        this.h = 24;
        rz rzVar = new rz(23);
        this.j = rzVar;
        this.k = rzVar;
        this.i = str;
    }

    public rz(k50 k50Var, fg2 fg2Var) {
        this.h = 26;
        this.i = k50Var;
        this.j = fg2Var;
        this.k = new ConcurrentHashMap();
    }

    public rz(k60 k60Var) {
        this.h = 20;
        this.i = k60Var;
    }

    public rz(l lVar, h10 h10Var, u10 u10Var, Set set) {
        this.h = 13;
        this.i = h10Var;
        this.j = lVar;
        this.k = u10Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            P(str, 0, str.length(), 1, true, new kc0(str, 0));
        }
    }

    public rz(l lVar, j73 j73Var) {
        this.h = 19;
        j73Var.getClass();
        this.i = lVar;
        this.j = j73Var;
        this.k = new qs2(new jj1(26));
    }

    public rz(me2 me2Var) {
        this.h = 9;
        this.i = me2Var;
        this.j = new ip();
        this.k = new ArrayList();
    }

    public rz(uv uvVar) {
        this.h = 5;
        this.i = new ArrayList();
        this.j = new ig();
        this.k = uvVar;
    }

    public rz(x7 x7Var) {
        this.h = 0;
        SharedPreferences sharedPreferences = x7Var.getSharedPreferences("expo.modules.kotlin.PersistentDataManager", 0);
        sharedPreferences.getClass();
        this.i = sharedPreferences;
        this.j = new Bundle();
        this.k = new qz2(new c7(9, this));
    }

    public rz(x7 x7Var, ReactApplicationContext reactApplicationContext, String str, boolean z) {
        this.h = 3;
        str.getClass();
        this.i = x7Var;
        int i = Build.VERSION.SDK_INT;
        Executor d = i >= 28 ? kw.d(reactApplicationContext) : new ch(new Handler(reactApplicationContext.getMainLooper()), 2);
        d.getClass();
        this.j = d;
        String string = reactApplicationContext.getString(R.string.cancel);
        if (TextUtils.isEmpty(str)) {
            ya.i("Title must be set and non-empty.");
            throw null;
        }
        if (m83.K(0)) {
            if (TextUtils.isEmpty(string)) {
                ya.i("Negative text must be set and non-empty.");
                throw null;
            }
            TextUtils.isEmpty(string);
            this.k = new ie(str, string, z);
            return;
        }
        throw new IllegalArgumentException("Authenticator combination is unsupported on API " + i + ": " + String.valueOf(0));
    }

    public rz(xf xfVar, String str, ReactApplicationContext reactApplicationContext) {
        this.h = 4;
        str.getClass();
        this.k = xfVar;
        this.i = str;
        this.j = reactApplicationContext;
    }

    public rz(zj1 zj1Var, View view) {
        this.h = 21;
        int i = Build.VERSION.SDK_INT;
        this.i = i >= 34 ? new ck1() : i >= 33 ? new ak1() : null;
        this.j = zj1Var;
        this.k = view;
    }

    public static rz G(Context context) {
        if (l == null) {
            synchronized (m) {
                try {
                    if (l == null) {
                        l = new rz(context, 1);
                    }
                } finally {
                }
            }
        }
        return l;
    }

    public static rz O(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new rz(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static boolean v(Editable editable, KeyEvent keyEvent, boolean z) {
        j83[] j83VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (j83VarArr = (j83[]) editable.getSpans(selectionStart, selectionEnd, j83.class)) != null && j83VarArr.length > 0) {
                for (j83 j83Var : j83VarArr) {
                    int spanStart = editable.getSpanStart(j83Var);
                    int spanEnd = editable.getSpanEnd(j83Var);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public View A(int i) {
        return ((me2) this.i).a.getChildAt(H(i));
    }

    public int B() {
        return ((me2) this.i).a.getChildCount() - ((ArrayList) this.k).size();
    }

    public ColorStateList C(int i) {
        int resourceId;
        ColorStateList r;
        TypedArray typedArray = (TypedArray) this.j;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (r = ij.r((Context) this.i, resourceId)) == null) ? typedArray.getColorStateList(i) : r;
    }

    public Drawable D(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.j;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : bq1.v((Context) this.i, resourceId);
    }

    public Drawable E(int i) {
        int resourceId;
        Drawable d;
        if (!((TypedArray) this.j).hasValue(i) || (resourceId = ((TypedArray) this.j).getResourceId(i, 0)) == 0) {
            return null;
        }
        d9 a = d9.a();
        Context context = (Context) this.i;
        synchronized (a) {
            d = a.a.d(context, resourceId, true);
        }
        return d;
    }

    public Typeface F(int i, int i2, ea eaVar) {
        int resourceId = ((TypedArray) this.j).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.k) == null) {
            this.k = new TypedValue();
        }
        Context context = (Context) this.i;
        TypedValue typedValue = (TypedValue) this.k;
        ThreadLocal threadLocal = ui2.a;
        if (context.isRestricted()) {
            return null;
        }
        return ui2.a(context, resourceId, typedValue, i2, eaVar, true, false);
    }

    public int H(int i) {
        ip ipVar = (ip) this.j;
        if (i < 0) {
            return -1;
        }
        int childCount = ((me2) this.i).a.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int b = i - (i2 - ipVar.b(i2));
            if (b == 0) {
                while (ipVar.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += b;
        }
        return -1;
    }

    public EditText I() {
        View findViewById = ((fz) this.i).findViewById(ai.workbuddy.mobile.R.id.search_src_text);
        if (findViewById instanceof EditText) {
            return (EditText) findViewById;
        }
        return null;
    }

    public View J(int i) {
        return ((me2) this.i).a.getChildAt(i);
    }

    public int K() {
        return ((me2) this.i).a.getChildCount();
    }

    public boolean L(CharSequence charSequence, int i, int i2, i83 i83Var) {
        if ((i83Var.c & 3) == 0) {
            u10 u10Var = (u10) this.k;
            hn1 b = i83Var.b();
            int c = b.c(8);
            if (c != 0) {
                ((ByteBuffer) b.k).getShort(c + b.h);
            }
            u10Var.getClass();
            ThreadLocal threadLocal = u10.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean hasGlyph = u10Var.a.hasGlyph(sb.toString());
            int i3 = i83Var.c & 4;
            i83Var.c = hasGlyph ? i3 | 2 : i3 | 1;
        }
        return (i83Var.c & 3) == 2;
    }

    public void M(View view) {
        ((ArrayList) this.k).add(view);
        me2 me2Var = (me2) this.i;
        jf2 I = RecyclerView.I(view);
        if (I != null) {
            View view2 = I.a;
            RecyclerView recyclerView = me2Var.a;
            int i = I.q;
            if (i != -1) {
                I.p = i;
            } else {
                WeakHashMap weakHashMap = tc3.a;
                I.p = view2.getImportantForAccessibility();
            }
            if (recyclerView.L()) {
                I.q = 4;
                recyclerView.x0.add(I);
            } else {
                WeakHashMap weakHashMap2 = tc3.a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    public boolean N(int i, jv jvVar, tv tvVar) {
        ig igVar = (ig) this.j;
        int[] iArr = tvVar.o0;
        int[] iArr2 = tvVar.s;
        igVar.a = iArr[0];
        igVar.b = iArr[1];
        igVar.c = tvVar.n();
        igVar.d = tvVar.k();
        igVar.i = false;
        igVar.j = i;
        boolean z = igVar.a == 3;
        boolean z2 = igVar.b == 3;
        boolean z3 = z && tvVar.V > 0.0f;
        boolean z4 = z2 && tvVar.V > 0.0f;
        if (z3 && iArr2[0] == 4) {
            igVar.a = 1;
        }
        if (z4 && iArr2[1] == 4) {
            igVar.b = 1;
        }
        jvVar.b(tvVar, igVar);
        tvVar.J(igVar.e);
        tvVar.G(igVar.f);
        tvVar.D = igVar.h;
        tvVar.D(igVar.g);
        igVar.j = 0;
        return igVar.i;
    }

    public Object P(CharSequence charSequence, int i, int i2, int i3, boolean z, jc0 jc0Var) {
        int i4;
        char c;
        lc0 lc0Var = new lc0((jn1) ((l) this.j).k);
        int codePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean z2 = true;
        int i6 = i;
        loop0: while (true) {
            i4 = i6;
            while (i6 < i2 && i5 < i3 && z2) {
                SparseArray sparseArray = lc0Var.c.a;
                jn1 jn1Var = sparseArray == null ? null : (jn1) sparseArray.get(codePointAt);
                if (lc0Var.a == 2) {
                    if (jn1Var != null) {
                        lc0Var.c = jn1Var;
                        lc0Var.f++;
                    } else {
                        if (codePointAt == 65038) {
                            lc0Var.a();
                        } else if (codePointAt != 65039) {
                            jn1 jn1Var2 = lc0Var.c;
                            if (jn1Var2.b != null) {
                                if (lc0Var.f != 1) {
                                    lc0Var.d = jn1Var2;
                                    lc0Var.a();
                                } else if (lc0Var.b()) {
                                    lc0Var.d = lc0Var.c;
                                    lc0Var.a();
                                } else {
                                    lc0Var.a();
                                }
                                c = 3;
                            } else {
                                lc0Var.a();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (jn1Var == null) {
                    lc0Var.a();
                    c = 1;
                } else {
                    lc0Var.a = 2;
                    lc0Var.c = jn1Var;
                    lc0Var.f = 1;
                    c = 2;
                }
                lc0Var.e = codePointAt;
                if (c == 1) {
                    i6 = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (i6 < i2) {
                        codePointAt = Character.codePointAt(charSequence, i6);
                    }
                } else if (c == 2) {
                    int charCount = Character.charCount(codePointAt) + i6;
                    if (charCount < i2) {
                        codePointAt = Character.codePointAt(charSequence, charCount);
                    }
                    i6 = charCount;
                } else if (c == 3) {
                    if (z || !L(charSequence, i4, i6, lc0Var.d.b)) {
                        z2 = jc0Var.m(charSequence, i4, i6, lc0Var.d.b);
                        i5++;
                    }
                }
            }
        }
        if (lc0Var.a == 2 && lc0Var.c.b != null && ((lc0Var.f > 1 || lc0Var.b()) && i5 < i3 && z2 && (z || !L(charSequence, i4, i6, lc0Var.c.b)))) {
            jc0Var.m(charSequence, i4, i6, lc0Var.c.b);
        }
        return jc0Var.a();
    }

    public synchronized void Q(dk dkVar) {
        try {
            dk dkVar2 = dkVar.a;
            dk dkVar3 = dkVar.d;
            if (dkVar2 != null) {
                dkVar2.d = dkVar3;
            }
            if (dkVar3 != null) {
                dkVar3.a = dkVar2;
            }
            dkVar.a = null;
            dkVar.d = null;
            if (dkVar == ((dk) this.j)) {
                this.j = dkVar3;
            }
            if (dkVar == ((dk) this.k)) {
                this.k = dkVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void R() {
        ((TypedArray) this.j).recycle();
    }

    public void S(uv uvVar, int i, int i2, int i3) {
        int i4 = uvVar.a0;
        int i5 = uvVar.b0;
        uvVar.a0 = 0;
        uvVar.b0 = 0;
        uvVar.J(i2);
        uvVar.G(i3);
        if (i4 < 0) {
            uvVar.a0 = 0;
        } else {
            uvVar.a0 = i4;
        }
        if (i5 < 0) {
            uvVar.b0 = 0;
        } else {
            uvVar.b0 = i5;
        }
        uv uvVar2 = (uv) this.k;
        uvVar2.s0 = i;
        uvVar2.P();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.ea3 T(defpackage.yf2 r8, defpackage.h41 r9, boolean r10) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.i
            l r0 = (defpackage.l) r0
            java.lang.Object r1 = r0.i
            v31 r1 = (defpackage.v31) r1
            r8.getClass()
            boolean r9 = r9.d
            sg2 r2 = r8.b
            boolean r3 = r2 instanceof defpackage.qg2
            r4 = 0
            if (r3 == 0) goto L18
            r3 = r2
            qg2 r3 = (defpackage.qg2) r3
            goto L19
        L18:
            r3 = r4
        L19:
            if (r3 == 0) goto L33
            java.lang.Class r3 = r3.a
            java.lang.Class r5 = java.lang.Void.TYPE
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L26
            goto L33
        L26:
            java.lang.String r3 = r3.getName()
            k61 r3 = defpackage.k61.b(r3)
            gz1 r3 = r3.c()
            goto L34
        L33:
            r3 = r4
        L34:
            sd1 r5 = new sd1
            r6 = 1
            r5.<init>(r0, r8, r6)
            if (r3 == 0) goto L6c
            vn1 r7 = r1.o
            vc1 r7 = r7.h()
            ks2 r7 = r7.q(r3)
            y6 r8 = new y6
            w6 r10 = r7.getAnnotations()
            r0 = 2
            w6[] r0 = new defpackage.w6[r0]
            r1 = 0
            r0[r1] = r10
            r0[r6] = r5
            r8.<init>(r0)
            ed1 r7 = defpackage.ij.O(r7, r8)
            r7.getClass()
            ks2 r7 = (defpackage.ks2) r7
            if (r9 == 0) goto L63
            return r7
        L63:
            ks2 r8 = r7.n0(r6)
            ea3 r7 = defpackage.m83.r(r7, r8)
            return r7
        L6c:
            s73 r8 = defpackage.s73.i
            r0 = 6
            h41 r8 = defpackage.tx2.X(r8, r9, r4, r0)
            ed1 r7 = r7.U(r2, r8)
            ib3 r8 = defpackage.ib3.j
            ib3 r0 = defpackage.ib3.l
            if (r9 == 0) goto L8b
            if (r10 == 0) goto L80
            r8 = r0
        L80:
            vn1 r9 = r1.o
            vc1 r9 = r9.h()
            ks2 r7 = r9.i(r8, r7, r5)
            return r7
        L8b:
            vn1 r9 = r1.o
            vc1 r9 = r9.h()
            ks2 r8 = r9.i(r8, r7, r5)
            vn1 r9 = r1.o
            vc1 r9 = r9.h()
            ks2 r7 = r9.i(r0, r7, r5)
            ks2 r7 = r7.n0(r6)
            ea3 r7 = defpackage.m83.r(r8, r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz.T(yf2, h41, boolean):ea3");
    }

    public ed1 U(sg2 sg2Var, h41 h41Var) {
        ks2 u;
        v31 v31Var = (v31) ((l) this.i).i;
        if (sg2Var instanceof qg2) {
            Class cls = ((qg2) sg2Var).a;
            gz1 c = cls.equals(Void.TYPE) ? null : k61.b(cls.getName()).c();
            return c != null ? v31Var.o.h().s(c) : v31Var.o.h().w();
        }
        boolean z = false;
        if (!(sg2Var instanceof hg2)) {
            if (sg2Var instanceof yf2) {
                return T((yf2) sg2Var, h41Var, false);
            }
            if (sg2Var instanceof vg2) {
                sg2 c2 = ((vg2) sg2Var).c();
                return c2 != null ? U(c2, h41Var) : v31Var.o.h().o();
            }
            if (sg2Var == null) {
                return v31Var.o.h().o();
            }
            w82.s("Unsupported type: ", sg2Var);
            return null;
        }
        hg2 hg2Var = (hg2) sg2Var;
        Type type = hg2Var.a;
        if (!h41Var.d && h41Var.a != s73.h) {
            z = true;
        }
        boolean d = hg2Var.d();
        ge0 ge0Var = ge0.j;
        if (!d && !z) {
            ks2 u2 = u(hg2Var, h41Var, null);
            return u2 != null ? u2 : he0.c(ge0Var, type.toString());
        }
        ks2 u3 = u(hg2Var, h41.a(h41Var, i41.j, false, null, null, 61), null);
        if (u3 != null && (u = u(hg2Var, h41.a(h41Var, i41.i, false, null, null, 61), u3)) != null) {
            if (!d) {
                return m83.r(u3, u);
            }
            u52 u52Var = new u52(u3, u);
            gd1.a.b(u3, u);
            return u52Var;
        }
        return he0.c(ge0Var, type.toString());
    }

    public void V(View view) {
        if (((ArrayList) this.k).remove(view)) {
            me2 me2Var = (me2) this.i;
            jf2 I = RecyclerView.I(view);
            if (I != null) {
                RecyclerView recyclerView = me2Var.a;
                int i = I.p;
                if (recyclerView.L()) {
                    I.q = i;
                    recyclerView.x0.add(I);
                } else {
                    View view2 = I.a;
                    WeakHashMap weakHashMap = tc3.a;
                    view2.setImportantForAccessibility(i);
                }
                I.p = 0;
            }
        }
    }

    public void W(uv uvVar) {
        ArrayList arrayList = (ArrayList) this.i;
        arrayList.clear();
        int size = uvVar.p0.size();
        for (int i = 0; i < size; i++) {
            tv tvVar = (tv) uvVar.p0.get(i);
            int[] iArr = tvVar.o0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(tvVar);
            }
        }
        uvVar.r0.b = true;
    }

    public void X(rk rkVar, gm gmVar) {
        File file = (File) this.j;
        gmVar.getClass();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                ly lyVar = new ly(fileOutputStream);
                lyVar.h = 0L;
                ed0 ed0Var = (ed0) rkVar.h;
                sk skVar = (sk) rkVar.i;
                ed0Var.getClass();
                InputStream r = ed0Var.r();
                if (r == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                skVar.c.a(r, lyVar);
                lyVar.flush();
                long j = lyVar.h;
                fileOutputStream.close();
                if (file.length() == j) {
                    return;
                }
                throw new p10("File was not written completely. Expected: " + j + ", found: " + file.length());
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (FileNotFoundException e) {
            ((is1) ((c5) this.k).d).getClass();
            throw e;
        }
    }

    @Override // defpackage.yy2
    public void a() {
        yh1 yh1Var = (yh1) this.k;
        if (yh1Var != null ? yh1Var.isShowing() : false) {
            return;
        }
        Activity t = ((k60) this.i).t();
        if (t == null || t.isFinishing()) {
            wg0.g("ReactNative", "Unable to launch logbox because react activity is not available, here is the error that logbox would've displayed: ");
            return;
        }
        if (!d()) {
            i("LogBox");
        }
        if (d()) {
            yh1 yh1Var2 = new yh1(t, (View) this.j);
            this.k = yh1Var2;
            yh1Var2.setCancelable(true);
            yh1Var2.setCanceledOnTouchOutside(false);
            yh1Var2.setOnCancelListener(new do0(1, this));
            yh1Var2.show();
        }
    }

    @Override // defpackage.i01
    public ClipDescription b() {
        return (ClipDescription) this.j;
    }

    @Override // defpackage.yy2
    public void c() {
        View view = (View) this.j;
        if (view != null) {
            ((k60) this.i).c(view);
            this.j = null;
        }
    }

    @Override // defpackage.yy2
    public boolean d() {
        return ((View) this.j) != null;
    }

    @Override // defpackage.k90
    public boolean e(hs hsVar) {
        return true;
    }

    @Override // defpackage.k90
    public Drawable f(hs hsVar) {
        try {
            ir0.d0();
            if (!(hsVar instanceof k10)) {
                k90 k90Var = (k90) this.j;
                if (k90Var != null && k90Var.e(hsVar)) {
                    return ((k90) this.j).f(hsVar);
                }
                k90 k90Var2 = (k90) this.k;
                if (k90Var2 == null || !k90Var2.e(hsVar)) {
                    return null;
                }
                return ((k90) this.k).f(hsVar);
            }
            k10 k10Var = (k10) hsVar;
            Bitmap bitmap = k10Var.l;
            if (bitmap == null || bitmap.isRecycled()) {
                return null;
            }
            try {
                BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) this.i, bitmap);
                if ((k10Var.n == 0 || k10Var.n == -1) && (k10Var.o == 1 || k10Var.o == 0)) {
                    return bitmapDrawable;
                }
                return new dv1(bitmapDrawable, k10Var.n, k10Var.o);
            } catch (IllegalStateException unused) {
                return null;
            }
        } finally {
            ir0.d0();
        }
    }

    @Override // defpackage.i01
    public Object g() {
        return null;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return ((xf) this.k).getModule((String) this.i, (ReactApplicationContext) this.j);
    }

    @Override // defpackage.i01
    public Uri h() {
        return (Uri) this.i;
    }

    @Override // com.facebook.react.bridge.ReadableMapKeySetIterator
    public boolean hasNextKey() {
        return ((String) this.k) != null;
    }

    @Override // defpackage.yy2
    public void i(String str) {
        View m2 = ((k60) this.i).m();
        this.j = m2;
        if (m2 == null) {
            wg0.g("ReactNative", "Unable to launch logbox because react was unable to create the root view");
        }
    }

    @Override // defpackage.i01
    public void j() {
    }

    @Override // defpackage.i01
    public Uri k() {
        return (Uri) this.k;
    }

    @Override // defpackage.yy2
    public void l() {
        yh1 yh1Var;
        yh1 yh1Var2 = (yh1) this.k;
        if ((yh1Var2 != null ? yh1Var2.isShowing() : false) && (yh1Var = (yh1) this.k) != null) {
            yh1Var.dismiss();
        }
        View view = (View) this.j;
        ViewGroup viewGroup = (ViewGroup) (view != null ? view.getParent() : null);
        if (viewGroup != null) {
            viewGroup.removeView((View) this.j);
        }
        this.k = null;
        c();
    }

    public void m(int i, String str) {
        o(str, String.valueOf(i));
    }

    public void n(String str, boolean z) {
        o(str, String.valueOf(z));
    }

    @Override // com.facebook.react.bridge.ReadableMapKeySetIterator
    public String nextKey() {
        String str = (String) this.k;
        str.getClass();
        z();
        return str;
    }

    public void o(String str, Object obj) {
        rz rzVar = new rz(23);
        ((rz) this.k).k = rzVar;
        this.k = rzVar;
        rzVar.j = obj;
        rzVar.i = str;
    }

    @Override // defpackage.rm
    public void onFailure(km kmVar, IOException iOException) {
        switch (this.h) {
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                boolean z = ((FileSystemUploadTask) this.i).k;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.j;
                sn snVar = (sn) this.k;
                if (!z) {
                    String message = iOException.getMessage();
                    if (message == null) {
                        message = "Upload failed";
                    }
                    tl2 tl2Var = new tl2(message, 8);
                    if (atomicBoolean.compareAndSet(false, true)) {
                        snVar.resumeWith(new cj2(tl2Var));
                        break;
                    }
                } else {
                    tl2 tl2Var2 = new tl2(13);
                    if (atomicBoolean.compareAndSet(false, true)) {
                        snVar.resumeWith(new cj2(tl2Var2));
                        break;
                    }
                }
                break;
            default:
                xt1.p0((xt1) this.j, kmVar, iOException, (jp0) this.k);
                break;
        }
    }

    @Override // defpackage.rm
    public void onResponse(km kmVar, xi2 xi2Var) {
        int i = 0;
        switch (this.h) {
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                sn snVar = (sn) this.k;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.j;
                try {
                    yi2 yi2Var = xi2Var.o;
                    String u = yi2Var != null ? yi2Var.u() : "";
                    TreeMap l2 = xi2Var.n.l();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(uj1.j0(l2.size()));
                    for (Object obj : l2.entrySet()) {
                        Object key = ((Map.Entry) obj).getKey();
                        String str = (String) us.k0((List) ((Map.Entry) obj).getValue());
                        if (str == null) {
                            str = "";
                        }
                        linkedHashMap.put(key, str);
                    }
                    UploadTaskResult uploadTaskResult = new UploadTaskResult();
                    uploadTaskResult.setBody(u);
                    uploadTaskResult.setStatus(xi2Var.l);
                    uploadTaskResult.setHeaders(linkedHashMap);
                    vt1 vt1Var = FileSystemUploadTask.n;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        snVar.resumeWith(uploadTaskResult);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "Failed to read response";
                    }
                    tl2 tl2Var = new tl2(message, 8);
                    vt1 vt1Var2 = FileSystemUploadTask.n;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        snVar.resumeWith(new cj2(tl2Var));
                        return;
                    }
                    return;
                }
            default:
                jp0 jp0Var = (jp0) this.k;
                wt1 wt1Var = (wt1) this.i;
                wt1Var.g = SystemClock.elapsedRealtime();
                yi2 yi2Var2 = xi2Var.o;
                xt1 xt1Var = (xt1) this.j;
                try {
                    if (yi2Var2 == null) {
                        xt1.p0(xt1Var, kmVar, new IOException("Response body null: " + xi2Var, new n70()), jp0Var);
                        return;
                    }
                    try {
                        if (xi2Var.j()) {
                            qz2 qz2Var = ql.c;
                            String c = xi2Var.n.c("Content-Range");
                            if (c == null) {
                                c = null;
                            }
                            ql r = jj1.r(c);
                            if (r != null && (r.a != 0 || r.b != Integer.MAX_VALUE)) {
                                wt1Var.e = r;
                                wt1Var.d = 8;
                            }
                            if (yi2Var2.m() >= 0) {
                                i = (int) yi2Var2.m();
                            }
                            jp0Var.V0(yi2Var2.b(), i);
                        } else {
                            xt1.p0(xt1Var, kmVar, new IOException("Unexpected HTTP code " + xi2Var, new n70()), jp0Var);
                        }
                    } catch (Exception e2) {
                        xt1.p0(xt1Var, kmVar, e2, jp0Var);
                    }
                    yi2Var2.close();
                    return;
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th) {
                        wu1.h(yi2Var2, th);
                    }
                }
        }
    }

    public void p(int i, View view, boolean z) {
        RecyclerView recyclerView = ((me2) this.i).a;
        int childCount = i < 0 ? recyclerView.getChildCount() : H(i);
        ((ip) this.j).f(childCount, z);
        if (z) {
            M(view);
        }
        recyclerView.addView(view, childCount);
        RecyclerView.I(view);
    }

    public void q(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = ((me2) this.i).a;
        int childCount = i < 0 ? recyclerView.getChildCount() : H(i);
        ((ip) this.j).f(childCount, z);
        if (z) {
            M(view);
        }
        jf2 I = RecyclerView.I(view);
        if (I != null) {
            if (!I.j() && !I.o()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + I + recyclerView.y());
            }
            I.j &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0105 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int r(int r15) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz.r(int):int");
    }

    public int s() {
        h10 h10Var = (h10) this.k;
        if (h10Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        h10Var.getClass();
        return 12;
    }

    public th0 t(gm gmVar) {
        gmVar.getClass();
        c5 c5Var = (c5) this.k;
        ((js1) c5Var.e).getClass();
        long currentTimeMillis = System.currentTimeMillis();
        File l2 = c5Var.l((String) this.i);
        try {
            wa2.X((File) this.j, l2);
            if (l2.exists()) {
                l2.setLastModified(currentTimeMillis);
            }
            return new th0(l2);
        } catch (tk0 e) {
            e.getCause();
            ((is1) c5Var.d).getClass();
            throw e;
        }
    }

    public String toString() {
        switch (this.h) {
            case 9:
                return ((ip) this.j).toString() + ", hidden list:" + ((ArrayList) this.k).size();
            case 24:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.i);
                sb.append('{');
                rz rzVar = (rz) ((rz) this.j).k;
                String str = "";
                while (rzVar != null) {
                    Object obj = rzVar.j;
                    sb.append(str);
                    String str2 = (String) rzVar.i;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    rzVar = (rz) rzVar.k;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x0136, code lost:
    
        if (r7 != r9) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01e6, code lost:
    
        if (r2.isEmpty() == false) goto L97;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [m73] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.ks2 u(defpackage.hg2 r23, defpackage.h41 r24, defpackage.ks2 r25) {
        /*
            Method dump skipped, instructions count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz.u(hg2, h41, ks2):ks2");
    }

    public void w(int i) {
        jf2 I;
        int H = H(i);
        ((ip) this.j).g(H);
        RecyclerView recyclerView = ((me2) this.i).a;
        View childAt = recyclerView.getChildAt(H);
        if (childAt != null && (I = RecyclerView.I(childAt)) != null) {
            if (I.j() && !I.o()) {
                throw new IllegalArgumentException("called detach on an already detached child " + I + recyclerView.y());
            }
            I.a(256);
        }
        recyclerView.detachViewFromParent(H);
    }

    public void x(Bundle bundle) {
        HashSet hashSet = (HashSet) this.j;
        String string = ((Context) this.k).getString(ai.workbuddy.mobile.R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (b01.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    y((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new qf((Throwable) e);
            }
        }
    }

    public Object y(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.i;
        if (f00.R()) {
            try {
                Trace.beginSection(f00.p0(cls.getSimpleName()));
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                b01 b01Var = (b01) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = b01Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            y(cls2, hashSet);
                        }
                    }
                }
                obj = b01Var.b((Context) this.k);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new qf(th);
            }
        }
        return obj;
    }

    public void z() {
        ReadableMapKeySetIterator readableMapKeySetIterator = (ReadableMapKeySetIterator) this.i;
        while (readableMapKeySetIterator.hasNextKey()) {
            String nextKey = readableMapKeySetIterator.nextKey();
            this.k = nextKey;
            if (((zk0) this.j).a(nextKey)) {
                return;
            }
        }
        this.k = null;
    }
}
