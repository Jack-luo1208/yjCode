package defpackage;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Choreographer;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class m9 implements e6, o6, y7, je2, jk0, jc0 {
    public static final int[] k = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public final /* synthetic */ int h;
    public Object i;
    public Object j;

    public m9(int i) {
        this.h = i;
        switch (i) {
            case BinaryTag.LIST /* 6 */:
                this.i = new Rect();
                this.j = new Rect();
                break;
            case BinaryTag.MAP /* 7 */:
                this.i = new CopyOnWriteArrayList();
                this.j = new WeakReference(null);
                break;
            case 13:
                this.i = new HashSet();
                this.j = new rz();
                break;
            case 22:
                this.i = new WeakReference(null);
                this.j = new WeakReference(null);
                break;
            default:
                this.i = Choreographer.getInstance();
                this.j = Looper.myLooper();
                break;
        }
    }

    public /* synthetic */ m9(int i, Object obj) {
        this.h = i;
        this.j = obj;
    }

    public /* synthetic */ m9(int i, boolean z) {
        this.h = i;
    }

    public m9(Animator animator) {
        this.h = 29;
        this.i = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.j = animatorSet;
        animatorSet.play(animator);
    }

    public m9(Context context) {
        this.h = 16;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(pa3.n0(context, ai.workbuddy.mobile.R.attr.materialCalendarStyle, ok1.class.getCanonicalName()).data, a42.s);
        js1.h(context, obtainStyledAttributes.getResourceId(4, 0));
        js1.h(context, obtainStyledAttributes.getResourceId(2, 0));
        js1.h(context, obtainStyledAttributes.getResourceId(3, 0));
        js1.h(context, obtainStyledAttributes.getResourceId(5, 0));
        ColorStateList D = f00.D(context, obtainStyledAttributes, 7);
        this.i = js1.h(context, obtainStyledAttributes.getResourceId(9, 0));
        js1.h(context, obtainStyledAttributes.getResourceId(8, 0));
        this.j = js1.h(context, obtainStyledAttributes.getResourceId(10, 0));
        new Paint().setColor(D.getDefaultColor());
        obtainStyledAttributes.recycle();
    }

    public m9(Animation animation) {
        this.h = 29;
        this.i = animation;
        this.j = null;
    }

    public m9(AbsSeekBar absSeekBar) {
        this.h = 0;
        this.i = absSeekBar;
    }

    public m9(EditText editText, int i) {
        this.h = i;
        switch (i) {
            case 27:
                this.i = editText;
                qc0 qc0Var = new qc0(editText);
                this.j = qc0Var;
                editText.addTextChangedListener(qc0Var);
                if (dc0.b == null) {
                    synchronized (dc0.a) {
                        try {
                            if (dc0.b == null) {
                                dc0 dc0Var = new dc0();
                                try {
                                    dc0.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, dc0.class.getClassLoader());
                                } catch (Throwable unused) {
                                }
                                dc0.b = dc0Var;
                            }
                        } finally {
                        }
                    }
                }
                editText.setEditableFactory(dc0.b);
                return;
            default:
                this.i = editText;
                this.j = new tw2(editText);
                return;
        }
    }

    public m9(c5 c5Var) {
        this.h = 23;
        this.j = c5Var;
        this.i = new ArrayList();
    }

    public m9(c9 c9Var, HashMap hashMap, HashMap hashMap2) {
        this.h = 1;
        this.i = c9Var;
        this.j = hashMap;
    }

    public m9(cp1 cp1Var, ql0 ql0Var) {
        this.h = 14;
        this.i = cp1Var;
        this.j = ql0Var;
        if (ql0Var.b == 1 && ql0Var.c == 1) {
            return;
        }
        ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var, " was passed"));
        throw null;
    }

    public /* synthetic */ m9(Object obj, int i, Object obj2) {
        this.h = i;
        this.j = obj;
        this.i = obj2;
    }

    public /* synthetic */ m9(Object obj, Object obj2, int i, boolean z) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    public m9(Function1 function1) {
        this.h = 20;
        this.i = function1;
        this.j = new ConcurrentHashMap();
    }

    public m9(vn1 vn1Var, l lVar) {
        this.h = 5;
        vn1Var.getClass();
        lVar.getClass();
        this.i = vn1Var;
        this.j = lVar;
    }

    public m9(vn1 vn1Var, l lVar, zk zkVar) {
        this.h = 4;
        vn1Var.getClass();
        zkVar.getClass();
        this.i = zkVar;
        this.j = new m9(vn1Var, lVar);
    }

    public static boolean z(Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        if (bitmap.isRecycled()) {
            wg0.w("BitmapPoolBackend", "Cannot reuse a recycled bitmap: %s", bitmap);
            return false;
        }
        if (bitmap.isMutable()) {
            return true;
        }
        wg0.w("BitmapPoolBackend", "Cannot reuse an immutable bitmap: %s", bitmap);
        return false;
    }

    public m6 A(f12 f12Var, hp1 hp1Var) {
        f12Var.getClass();
        hp1Var.getClass();
        return ((m9) this.j).t(f12Var, hp1Var);
    }

    public void B(AttributeSet attributeSet, int i) {
        switch (this.h) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.i;
                rz O = rz.O(absSeekBar.getContext(), attributeSet, k, i);
                Drawable E = O.E(0);
                if (E != null) {
                    if (E instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) E;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable K = K(animationDrawable.getFrame(i2), true);
                            K.setLevel(10000);
                            animationDrawable2.addFrame(K, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        E = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(E);
                }
                Drawable E2 = O.E(1);
                if (E2 != null) {
                    absSeekBar.setProgressDrawable(K(E2, false));
                }
                O.R();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.i).getContext().obtainStyledAttributes(attributeSet, b42.i, i, 0);
                try {
                    boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
                    obtainStyledAttributes.recycle();
                    J(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public fc0 C(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        tw2 tw2Var = (tw2) this.j;
        if (inputConnection == null) {
            tw2Var.getClass();
            inputConnection2 = null;
        } else {
            m9 m9Var = (m9) tw2Var.i;
            m9Var.getClass();
            if (!(inputConnection instanceof fc0)) {
                inputConnection = new fc0(editorInfo, inputConnection, (EditText) m9Var.i);
            }
            inputConnection2 = inputConnection;
        }
        return (fc0) inputConnection2;
    }

    public void D(ra3 ra3Var) {
        l lVar = (l) this.i;
        ((ActionMode.Callback) lVar.i).onDestroyActionMode(lVar.f(ra3Var));
        z8 z8Var = (z8) this.j;
        if (z8Var.C != null) {
            z8Var.s.getDecorView().removeCallbacks(z8Var.D);
        }
        if (z8Var.B != null) {
            he3 he3Var = z8Var.E;
            if (he3Var != null) {
                he3Var.b();
            }
            he3 b = tc3.b(z8Var.B);
            b.a(0.0f);
            z8Var.E = b;
            b.d(new o8(2, this));
        }
        z8Var.A = null;
        ViewGroup viewGroup = z8Var.H;
        WeakHashMap weakHashMap = tc3.a;
        viewGroup.requestApplyInsets();
        z8Var.J();
    }

    public boolean E(ra3 ra3Var, Menu menu) {
        ViewGroup viewGroup = ((z8) this.j).H;
        WeakHashMap weakHashMap = tc3.a;
        viewGroup.requestApplyInsets();
        l lVar = (l) this.i;
        ActionMode.Callback callback = (ActionMode.Callback) lVar.i;
        ty2 f = lVar.f(ra3Var);
        cs2 cs2Var = (cs2) lVar.l;
        Menu menu2 = (Menu) cs2Var.get(menu);
        if (menu2 == null) {
            menu2 = new bn1((Context) lVar.k, (hm1) menu);
            cs2Var.put(menu, menu2);
        }
        return callback.onPrepareActionMode(f, menu2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void F(xm0 xm0Var) {
        ch chVar = (ch) this.j;
        uz1 uz1Var = (uz1) this.i;
        int i = xm0Var.b;
        boolean z = false;
        Object[] objArr = 0;
        if (i == 0) {
            chVar.execute(new u(uz1Var, xm0Var.a, 6, z));
        } else {
            chVar.execute(new sm(i, (int) (objArr == true ? 1 : 0), (Object) uz1Var));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0205, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0105 A[Catch: IOException -> 0x008d, XmlPullParserException -> 0x0090, TryCatch #2 {IOException -> 0x008d, XmlPullParserException -> 0x0090, blocks: (B:18:0x005e, B:27:0x0205, B:28:0x0070, B:29:0x007e, B:32:0x0083, B:40:0x0093, B:43:0x00ad, B:46:0x009c, B:50:0x00a5, B:53:0x00bb, B:56:0x00ca, B:58:0x00d2, B:61:0x00dc, B:65:0x0105, B:68:0x010c, B:69:0x0124, B:71:0x00e5, B:73:0x00ed, B:76:0x00fb, B:79:0x0125, B:81:0x012d, B:84:0x013b, B:87:0x0145, B:90:0x0150, B:91:0x0168, B:93:0x0169, B:96:0x0173, B:99:0x017e, B:100:0x0196, B:102:0x0197, B:104:0x019f, B:107:0x01a8, B:110:0x01b2, B:113:0x01bc, B:114:0x01d4, B:116:0x01d5, B:119:0x01df, B:122:0x01e9, B:123:0x0201, B:126:0x0202), top: B:17:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void G(android.content.Context r10, android.content.res.XmlResourceParser r11) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m9.G(android.content.Context, android.content.res.XmlResourceParser):void");
    }

    public Object H() {
        Object obj;
        rz rzVar = (rz) this.j;
        synchronized (rzVar) {
            dk dkVar = (dk) rzVar.k;
            if (dkVar == null) {
                obj = null;
            } else {
                Object pollLast = dkVar.c.pollLast();
                if (dkVar.c.isEmpty()) {
                    rzVar.Q(dkVar);
                    ((SparseArray) rzVar.i).remove(dkVar.b);
                }
                obj = pollLast;
            }
        }
        if (obj == null) {
            return obj;
        }
        synchronized (this) {
            ((HashSet) this.i).remove(obj);
        }
        return obj;
    }

    public bv I(ed1 ed1Var, c12 c12Var, hp1 hp1Var) {
        c12Var.getClass();
        hp1Var.getClass();
        boolean booleanValue = ul0.P.c(c12Var.t).booleanValue();
        b12 b12Var = c12Var.j;
        switch (b12Var == null ? -1 : n6.a[b12Var.ordinal()]) {
            case 1:
                byte b = (byte) c12Var.k;
                return booleanValue ? new o83(b) : new pl(b);
            case 2:
                return new xo(Character.valueOf((char) c12Var.k));
            case 3:
                short s = (short) c12Var.k;
                return booleanValue ? new o83(s) : new wr2(s);
            case 4:
                int i = (int) c12Var.k;
                return booleanValue ? new o83(i) : new b11(i);
            case BinaryTag.DOUBLE /* 5 */:
                long j = c12Var.k;
                return booleanValue ? new o83(j) : new ui1(j);
            case BinaryTag.LIST /* 6 */:
                return new ki(c12Var.l);
            case BinaryTag.MAP /* 7 */:
                return new ki(c12Var.m);
            case 8:
                return new ki(Boolean.valueOf(c12Var.k != 0));
            case 9:
                return new xx2(hp1Var.getString(c12Var.n));
            case 10:
                return new a81(fr0.l(hp1Var, c12Var.o), c12Var.s);
            case 11:
                return new sd0(fr0.l(hp1Var, c12Var.o), gp1.d(hp1Var.getString(c12Var.p)));
            case 12:
                f12 f12Var = c12Var.q;
                f12Var.getClass();
                return new u6((Object) t(f12Var, hp1Var));
            case 13:
                List<c12> list = c12Var.r;
                list.getClass();
                ArrayList arrayList = new ArrayList(ws.T(list));
                for (c12 c12Var2 : list) {
                    ks2 e = ((vn1) this.i).h().e();
                    c12Var2.getClass();
                    arrayList.add(I(e, c12Var2, hp1Var));
                }
                return new a83(arrayList, ed1Var);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + c12Var.j + " (expected " + ed1Var + ')').toString());
        }
    }

    public void J(boolean z) {
        qc0 qc0Var = (qc0) ((m9) ((tw2) this.j).i).j;
        if (qc0Var.j != z) {
            if (qc0Var.i != null) {
                ac0 a = ac0.a();
                pc0 pc0Var = qc0Var.i;
                a.getClass();
                bq1.g("initCallback cannot be null", pc0Var);
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(pc0Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            qc0Var.j = z;
            if (z) {
                qc0.a(qc0Var.h, ac0.a().b());
            }
        }
    }

    public Drawable K(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.j) == null) {
                this.j = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = K(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void L(yv yvVar) {
        boolean z;
        WeakReference weakReference = (WeakReference) this.i;
        weakReference.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            z = weakReference.refersTo((FrameLayout) yvVar);
        } else {
            Object obj = weakReference.get();
            z = obj != null && obj == yvVar;
        }
        if (z) {
            ((WeakReference) this.i).clear();
        }
    }

    @Override // defpackage.jc0
    public Object a() {
        return (x93) this.i;
    }

    @Override // defpackage.o6
    public List b(h32 h32Var, j0 j0Var, int i) {
        List list;
        zk zkVar = (zk) this.i;
        j0Var.getClass();
        if (i == 0) {
            throw null;
        }
        if (j0Var instanceof l12) {
            list = (List) ((l12) j0Var).k(zkVar.b);
        } else if (j0Var instanceof y12) {
            list = (List) ((y12) j0Var).k(zkVar.d);
        } else {
            if (!(j0Var instanceof g22)) {
                ya.w("Unknown message: ", j0Var);
                return null;
            }
            int x = st2.x(i);
            if (x == 1) {
                list = (List) ((g22) j0Var).k(zkVar.e);
            } else if (x == 2) {
                list = (List) ((g22) j0Var).k(zkVar.f);
            } else {
                if (x != 3) {
                    w82.r("Unsupported callable kind with property proto");
                    return null;
                }
                list = (List) ((g22) j0Var).k(zkVar.g);
            }
        }
        if (list == null) {
            list = zc0.h;
        }
        ArrayList arrayList = new ArrayList(ws.T(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(A((f12) it.next(), h32Var.a));
        }
        return arrayList;
    }

    @Override // defpackage.e6
    public Object c(h32 h32Var, g22 g22Var, ed1 ed1Var) {
        g22Var.getClass();
        return null;
    }

    @Override // defpackage.o6
    public List d(h32 h32Var, g22 g22Var) {
        g22Var.getClass();
        ((zk) this.i).getClass();
        return new ArrayList(ws.T(zc0.h));
    }

    @Override // defpackage.o6
    public List e(h32 h32Var, g22 g22Var) {
        g22Var.getClass();
        ((zk) this.i).getClass();
        return new ArrayList(ws.T(zc0.h));
    }

    @Override // defpackage.o6
    public List f(h32 h32Var, j0 j0Var, int i) {
        zk zkVar = (zk) this.i;
        j0Var.getClass();
        if (i == 0) {
            throw null;
        }
        if (j0Var instanceof y12) {
            zkVar.getClass();
        } else {
            if (!(j0Var instanceof g22)) {
                ya.w("Unknown message: ", j0Var);
                return null;
            }
            int x = st2.x(i);
            if (x != 1 && x != 2 && x != 3) {
                throw new IllegalStateException("Unsupported callable kind with property proto for receiver annotations: ".concat(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "PROPERTY_SETTER" : "PROPERTY_GETTER" : "PROPERTY" : "FUNCTION").toString());
            }
            zkVar.getClass();
        }
        return new ArrayList(ws.T(zc0.h));
    }

    @Override // defpackage.o6
    public List g(h32 h32Var, j0 j0Var, int i, int i2, y22 y22Var) {
        j0Var.getClass();
        if (i == 0) {
            throw null;
        }
        Iterable iterable = (List) y22Var.k(((zk) this.i).j);
        if (iterable == null) {
            iterable = zc0.h;
        }
        ArrayList arrayList = new ArrayList(ws.T(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(A((f12) it.next(), h32Var.a));
        }
        return arrayList;
    }

    @Override // defpackage.y7
    public void h(yt1 yt1Var) {
        ((CopyOnWriteArrayList) this.i).remove(yt1Var);
    }

    @Override // defpackage.je2
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, mt2[] mt2VarArr) {
        String str = ((Context) this.i).getApplicationInfo().sourceDir;
        if (!new File(str).exists()) {
            StringBuilder q = st2.q("Base apk does not exist: ", str, ". ");
            ((f4) this.j).p(q);
            throw new gs1(q.toString(), unsatisfiedLinkError);
        }
        Log.w("soloader.recovery.CheckBaseApkExists", "Base apk exists: " + str);
        return false;
    }

    @Override // defpackage.o6
    public ArrayList j(q22 q22Var, hp1 hp1Var) {
        q22Var.getClass();
        hp1Var.getClass();
        Iterable iterable = (List) q22Var.k(((zk) this.i).k);
        if (iterable == null) {
            iterable = zc0.h;
        }
        ArrayList arrayList = new ArrayList(ws.T(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(A((f12) it.next(), hp1Var));
        }
        return arrayList;
    }

    @Override // defpackage.jk0
    public void k(File file) {
    }

    @Override // defpackage.jk0
    public void l(File file) {
    }

    @Override // defpackage.jc0
    public boolean m(CharSequence charSequence, int i, int i2, i83 i83Var) {
        if ((i83Var.c & 4) > 0) {
            return true;
        }
        if (((x93) this.i) == null) {
            this.i = new x93(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((h10) this.j).getClass();
        ((x93) this.i).setSpan(new j83(i83Var), i, i2, 33);
        return true;
    }

    @Override // defpackage.jk0
    public void n(File file) {
        m9 i = c5.i((c5) this.j, file);
        if (i == null || ((String) i.i) != ".cnt") {
            return;
        }
        ((ArrayList) this.i).add(new o10((String) i.j, file));
    }

    @Override // defpackage.o6
    public ArrayList o(f32 f32Var) {
        f32Var.getClass();
        Iterable iterable = (List) f32Var.d.k(((zk) this.i).c);
        if (iterable == null) {
            iterable = zc0.h;
        }
        ArrayList arrayList = new ArrayList(ws.T(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(A((f12) it.next(), f32Var.a));
        }
        return arrayList;
    }

    @Override // defpackage.e6
    public Object p(h32 h32Var, g22 g22Var, ed1 ed1Var) {
        g22Var.getClass();
        c12 c12Var = (c12) zk2.m(g22Var, ((zk) this.i).i);
        if (c12Var == null) {
            return null;
        }
        return ((m9) this.j).I(ed1Var, c12Var, h32Var.a);
    }

    @Override // defpackage.o6
    public ArrayList q(v22 v22Var, hp1 hp1Var) {
        v22Var.getClass();
        hp1Var.getClass();
        Iterable iterable = (List) v22Var.k(((zk) this.i).l);
        if (iterable == null) {
            iterable = zc0.h;
        }
        ArrayList arrayList = new ArrayList(ws.T(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(A((f12) it.next(), hp1Var));
        }
        return arrayList;
    }

    @Override // defpackage.o6
    public List r(h32 h32Var, t12 t12Var) {
        h32Var.getClass();
        Iterable iterable = (List) t12Var.k(((zk) this.i).h);
        if (iterable == null) {
            iterable = zc0.h;
        }
        ArrayList arrayList = new ArrayList(ws.T(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(A((f12) it.next(), h32Var.a));
        }
        return arrayList;
    }

    public void s(yt1 yt1Var) {
        ((CopyOnWriteArrayList) this.i).add(yt1Var);
        x7 x7Var = (x7) ((WeakReference) this.j).get();
        if (x7Var != null) {
            x7Var.runOnUiThread(new z7(yt1Var, 0, x7Var));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.Pair] */
    public m6 t(f12 f12Var, hp1 hp1Var) {
        Map map;
        f12Var.getClass();
        hp1Var.getClass();
        rn1 C = tx2.C((vn1) this.i, fr0.l(hp1Var, f12Var.j), (l) this.j);
        if (f12Var.k.size() != 0 && !he0.f(C)) {
            int i = r40.a;
            if (r40.m(C, nq.l)) {
                Collection g = C.g();
                g.getClass();
                bq bqVar = (bq) us.y0(g);
                if (bqVar != null) {
                    List f0 = bqVar.f0();
                    f0.getClass();
                    int j0 = uj1.j0(ws.T(f0));
                    if (j0 < 16) {
                        j0 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(j0);
                    for (Object obj : f0) {
                        linkedHashMap.put(((eb3) obj).getName(), obj);
                    }
                    List<d12> list = f12Var.k;
                    list.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (d12 d12Var : list) {
                        d12Var.getClass();
                        eb3 eb3Var = (eb3) linkedHashMap.get(gp1.d(hp1Var.getString(d12Var.j)));
                        if (eb3Var != null) {
                            gp1 d = gp1.d(hp1Var.getString(d12Var.j));
                            ed1 type = eb3Var.getType();
                            type.getClass();
                            c12 c12Var = d12Var.k;
                            c12Var.getClass();
                            bv I = I(type, c12Var, hp1Var);
                            r5 = u(I, type, c12Var) ? I : null;
                            if (r5 == null) {
                                r5 = new ie0("Unexpected argument value: actual type " + c12Var.j + " != expected type " + type);
                            }
                            r5 = new Pair(d, r5);
                        }
                        if (r5 != null) {
                            arrayList.add(r5);
                        }
                    }
                    map = tj1.s0(arrayList);
                    return new m6(C.J(), map, xt2.f);
                }
            }
        }
        map = ad0.h;
        return new m6(C.J(), map, xt2.f);
    }

    public String toString() {
        switch (this.h) {
            case 24:
                return ((String) this.i) + "(" + ((String) this.j) + ")";
            default:
                return super.toString();
        }
    }

    public boolean u(bv bvVar, ed1 ed1Var, c12 c12Var) {
        bv bvVar2;
        c12 c12Var2;
        vn1 vn1Var = (vn1) this.i;
        b12 b12Var = c12Var.j;
        int i = b12Var == null ? -1 : n6.a[b12Var.ordinal()];
        if (i == 10) {
            cr c = ed1Var.h0().c();
            rn1 rn1Var = c instanceof rn1 ? (rn1) c : null;
            if (rn1Var != null) {
                gp1 gp1Var = vc1.e;
                if (!vc1.b(rn1Var, zw2.Q)) {
                    return false;
                }
            }
            return true;
        }
        if (i != 13) {
            return a21.h(bvVar.a(vn1Var), ed1Var);
        }
        if (bvVar instanceof lc) {
            Object obj = ((lc) bvVar).a;
            if (((List) obj).size() == c12Var.r.size()) {
                ed1 g = vn1Var.h().g(ed1Var);
                if (g != null) {
                    Collection collection = (Collection) obj;
                    collection.getClass();
                    Iterable z01Var = new z01(0, collection.size() - 1, 1);
                    if (!(z01Var instanceof Collection) || !((Collection) z01Var).isEmpty()) {
                        Iterator it = z01Var.iterator();
                        do {
                            y01 y01Var = (y01) it;
                            if (y01Var.j) {
                                int nextInt = y01Var.nextInt();
                                bvVar2 = (bv) ((List) obj).get(nextInt);
                                c12Var2 = (c12) c12Var.r.get(nextInt);
                                c12Var2.getClass();
                            }
                        } while (u(bvVar2, g, c12Var2));
                    }
                    return true;
                }
                return false;
            }
        }
        ka1.i("Deserialized ArrayValue should have the same number of elements as the original array value: ", bvVar);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.ViewGroup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    public ViewGroup v(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        ViewGroup b;
        viewGroup.getClass();
        ViewGroup viewGroup3 = (ViewGroup) ((WeakReference) this.j).get();
        if (viewGroup3 != null) {
            return viewGroup3;
        }
        yv yvVar = (yv) ((WeakReference) this.i).get();
        if (yvVar != null && (b = yvVar.b()) != null) {
            return b;
        }
        while (viewGroup != 0) {
            if (!(viewGroup instanceof ScrollView) && !(viewGroup instanceof NestedScrollView)) {
                if (!(viewGroup instanceof ViewGroup)) {
                    break;
                }
                ViewGroup viewGroup4 = (ViewGroup) viewGroup;
                if (viewGroup4.getChildCount() == 0) {
                    break;
                }
                viewGroup = viewGroup4.getChildAt(0);
            } else {
                viewGroup2 = (ViewGroup) viewGroup;
                break;
            }
        }
        viewGroup2 = null;
        if (viewGroup2 != null) {
            return viewGroup2;
        }
        return null;
    }

    public Bitmap w(int i) {
        Object pollFirst;
        rz rzVar = (rz) this.j;
        synchronized (rzVar) {
            dk dkVar = (dk) ((SparseArray) rzVar.i).get(i);
            if (dkVar == null) {
                pollFirst = null;
            } else {
                pollFirst = dkVar.c.pollFirst();
                if (((dk) rzVar.j) != dkVar) {
                    rzVar.Q(dkVar);
                    dk dkVar2 = (dk) rzVar.j;
                    if (dkVar2 == null) {
                        rzVar.j = dkVar;
                        rzVar.k = dkVar;
                    } else {
                        dkVar.d = dkVar2;
                        dkVar2.a = dkVar;
                        rzVar.j = dkVar;
                    }
                }
            }
        }
        if (pollFirst != null) {
            synchronized (this) {
                ((HashSet) this.i).remove(pollFirst);
            }
        }
        Bitmap bitmap = (Bitmap) pollFirst;
        if (bitmap == null || !z(bitmap)) {
            return null;
        }
        bitmap.eraseColor(0);
        return bitmap;
    }

    public Object x(Class cls) {
        cls.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.j;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return obj;
        }
        Object invoke = ((Function1) this.i).invoke(cls);
        Object putIfAbsent = concurrentHashMap.putIfAbsent(cls, invoke);
        return putIfAbsent == null ? invoke : putIfAbsent;
    }

    public KeyListener y(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((m9) ((tw2) this.j).i).getClass();
        if (keyListener instanceof ic0) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new ic0(keyListener);
    }
}
