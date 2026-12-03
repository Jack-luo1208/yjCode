package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Log;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class js1 implements ux, a31, oz, be0, fi3, ww, ce3 {
    public static js1 i;
    public static b31 q;
    public final /* synthetic */ int h;
    public static final v6 j = new v6();
    public static final /* synthetic */ js1 k = new js1(2);
    public static final js1 l = new js1(3);
    public static final js1 m = new js1(4);
    public static final js1 n = new js1(5);
    public static final js1 o = new js1(6);
    public static final js1 p = new js1(7);
    public static final js1 r = new js1(8);
    public static final js1 s = new js1(9);
    public static final js1 t = new js1(10);
    public static final js1 u = new js1(11);
    public static final js1 v = new js1(12);

    public /* synthetic */ js1(int i2) {
        this.h = i2;
    }

    public js1(jj1 jj1Var) {
        this.h = 20;
    }

    public static final fu2 e(String str, String str2, String str3, String str4) {
        ArrayList arrayList = ju2.a;
        return new fu2(str, gp1.e(str2), str3, str4);
    }

    public static ArrayList f(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((k32) obj) != k32.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((k32) it.next()).h);
        }
        return arrayList2;
    }

    public static byte[] g(List list) {
        list.getClass();
        ik ikVar = new ik();
        Iterator it = f(list).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ikVar.O(str.length());
            ikVar.U(str);
        }
        return ikVar.y(ikVar.i);
    }

    public static js1 h(Context context, int i2) {
        bq1.e("Cannot create a CalendarItemStyle with a styleResId of 0", i2 != 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i2, a42.t);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        f00.D(context, obtainStyledAttributes, 4);
        f00.D(context, obtainStyledAttributes, 9);
        f00.D(context, obtainStyledAttributes, 7);
        obtainStyledAttributes.getDimensionPixelSize(8, 0);
        vq2.a(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0)).a();
        obtainStyledAttributes.recycle();
        js1 js1Var = new js1(14);
        bq1.f(rect.left);
        bq1.f(rect.top);
        bq1.f(rect.right);
        bq1.f(rect.bottom);
        return js1Var;
    }

    public static String i(co2 co2Var) {
        co2Var.getClass();
        int ordinal = co2Var.ordinal();
        if (ordinal == 0) {
            return "topScrollBeginDrag";
        }
        if (ordinal == 1) {
            return "topScrollEndDrag";
        }
        if (ordinal == 2) {
            return "topScroll";
        }
        if (ordinal == 3) {
            return "topMomentumScrollBegin";
        }
        if (ordinal == 4) {
            return "topMomentumScrollEnd";
        }
        ka1.a();
        return null;
    }

    public static boolean j() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean k(int i2) {
        return 5 <= i2;
    }

    public static void m(int i2, String str, String str2, Throwable th) {
        String j2 = st2.j("unknown:", str);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append('\n');
        sb.append(th == null ? "" : Log.getStackTraceString(th));
        Log.println(i2, j2, sb.toString());
    }

    public static void n(String str, int i2, String str2) {
        Log.println(i2, "unknown:" + str, str2);
    }

    private final void q(rn1 rn1Var, ArrayList arrayList) {
    }

    @Override // defpackage.be0
    public void a(om omVar) {
        switch (this.h) {
            case 10:
                omVar.getClass();
                throw new IllegalStateException("Cannot infer visibility for " + omVar);
            default:
                if (omVar == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1", "reportCannotInferVisibility"));
                }
                return;
        }
    }

    @Override // defpackage.ce3
    public zd3 b(Class cls) {
        return new xg1();
    }

    @Override // defpackage.fi3
    public bi3 c(Activity activity, v30 v30Var) {
        v30Var.getClass();
        pj.a.getClass();
        return new bi3(new nj(oj.a().z(activity)), v30Var.a(activity));
    }

    @Override // defpackage.be0
    public void d(rn1 rn1Var, ArrayList arrayList) {
        switch (this.h) {
            case 10:
                throw new IllegalStateException("Incomplete hierarchy for class " + rn1Var.getName() + ", unresolved classes " + arrayList);
            default:
                return;
        }
    }

    @Override // defpackage.a31
    public gj2 getReturnType() {
        switch (this.h) {
            case 4:
                return gj2.WRITEABLE_ARRAY;
            case BinaryTag.DOUBLE /* 5 */:
                return gj2.STRING;
            default:
                return gj2.WRITEABLE_ARRAY;
        }
    }

    public void l(int i2, String str) {
        AtomicReference atomicReference = st1.a;
        qt1[] qt1VarArr = (qt1[]) atomicReference.get();
        if (qt1VarArr != null && qt1VarArr.length > 0) {
            qt1 qt1Var = qt1VarArr[0];
            throw null;
        }
        try {
            System.load(str);
            qt1[] qt1VarArr2 = (qt1[]) atomicReference.get();
            if (qt1VarArr2 == null || qt1VarArr2.length <= 0) {
                return;
            }
            qt1 qt1Var2 = qt1VarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qt1[] qt1VarArr3 = (qt1[]) st1.a.get();
                if (qt1VarArr3 == null || qt1VarArr3.length <= 0) {
                    throw th2;
                }
                qt1 qt1Var3 = qt1VarArr3[0];
                throw null;
            }
        }
    }

    @Override // defpackage.oz
    public Iterable p(Object obj) {
        v91[] v91VarArr = q51.o;
        return ((om) obj).a().j();
    }

    @Override // defpackage.a31
    public Object s(Object obj) {
        switch (this.h) {
            case 4:
                Object[] objArr = (Object[]) obj;
                if (objArr != null) {
                    return aq1.r0(objArr, jj1.n);
                }
                return null;
            case BinaryTag.DOUBLE /* 5 */:
                File file = (File) obj;
                if (file == null) {
                    return null;
                }
                String absolutePath = file.getAbsolutePath();
                absolutePath.getClass();
                return absolutePath;
            default:
                Pair pair = (Pair) obj;
                if (pair != null) {
                    return aq1.q0(pair, jj1.n);
                }
                return null;
        }
    }

    @Override // defpackage.ww
    public List v(sw0 sw0Var) {
        sw0Var.getClass();
        return zc0.h;
    }

    @Override // defpackage.ww
    public void y(sw0 sw0Var, List list) {
        sw0Var.getClass();
    }
}
