package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.android.material.appbar.MaterialToolbar;
import expo.modules.font.FontFaceRecord;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class f00 implements vs2 {
    public static final fk b = new fk();
    public static final String[] c = {"standard", "accelerate", "decelerate", "linear"};
    public static final int[] d = {1, 5, 9, 13, 17, 25, 33, 41, 49, 65, 81, 97, 113, 145, 177, 209, 241, 305, 369, 497, 753, 1265, 2289, 4337, 8433, 16625};
    public static final int[] e = {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 7, 8, 9, 10, 11, 12, 13, 24};
    public static final int[] f = {0, 1, 2, 3, 4, 5, 6, 8, 10, 14, 18, 26, 34, 50, 66, 98, 130, 194, 322, 578, 1090, 2114, 6210, 22594};
    public static final int[] g = {0, 0, 0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 7, 8, 9, 10, 12, 14, 24};
    public static final int[] h = {2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 14, 18, 22, 30, 38, 54, 70, 102, 134, 198, 326, 582, 1094, 2118};
    public static final int[] i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 7, 8, 9, 10, 24};
    public static final int[] j = {0, 0, 8, 8, 0, 16, 8, 16, 16};
    public static final int[] k = {0, 8, 0, 8, 16, 0, 16, 8, 16};
    public static final hl1 l = new hl1(14);
    public static ReactHostImpl m;
    public static long n;
    public static Method o;
    public final /* synthetic */ int a;

    public /* synthetic */ f00(int i2) {
        this.a = i2;
    }

    public static lq A(String str, boolean z) {
        String B0;
        str.getClass();
        int J0 = yx2.J0(str, '`', 0, 6);
        if (J0 == -1) {
            J0 = str.length();
        }
        int N0 = yx2.N0(J0, 4, str, "/");
        String str2 = "";
        if (N0 == -1) {
            B0 = gy2.B0(str, "`", "");
        } else {
            String replace = str.substring(0, N0).replace('/', '.');
            replace.getClass();
            B0 = gy2.B0(str.substring(N0 + 1), "`", "");
            str2 = replace;
        }
        return new lq(new xo0(str2), new xo0(B0), z);
    }

    public static final Integer B(View view) {
        Drawable background = view.getBackground();
        fu fuVar = background instanceof fu ? (fu) background : null;
        se seVar = fuVar != null ? fuVar.k : null;
        if (seVar != null) {
            return Integer.valueOf(seVar.h);
        }
        return null;
    }

    public static ColorStateList C(Context context, rz rzVar, int i2) {
        int resourceId;
        ColorStateList r;
        TypedArray typedArray = (TypedArray) rzVar.j;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (r = ij.r(context, resourceId)) == null) ? rzVar.C(i2) : r;
    }

    public static ColorStateList D(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        ColorStateList r;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (r = ij.r(context, resourceId)) == null) ? typedArray.getColorStateList(i2) : r;
    }

    public static ColorStateList E(Drawable drawable) {
        ColorStateList colorStateList;
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !k1.i(drawable)) {
            return null;
        }
        colorStateList = n90.f(drawable).getColorStateList();
        return colorStateList;
    }

    public static final int F(int i2) {
        return ul0.b(ul0.c.c(i2).booleanValue(), (e32) ul0.d.c(i2), (a22) ul0.e.c(i2));
    }

    public static Drawable G(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        Drawable v;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (v = bq1.v(context, resourceId)) == null) ? typedArray.getDrawable(i2) : v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ed1 H(ed1 ed1Var) {
        ed1Var.getClass();
        if (ed1Var instanceof x73) {
            return ((x73) ed1Var).g();
        }
        return null;
    }

    public static final String I(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static float J(Float f2, Float f3) {
        float floatValue = (f2 != null ? f2.floatValue() : 0.0f) - (f3 != null ? f3.floatValue() : 0.0f);
        if (floatValue < 0.0f) {
            return 0.0f;
        }
        return floatValue;
    }

    public static void K(ad2 ad2Var, Rect rect) {
        tw2 tw2Var;
        Drawable background = ad2Var.getBackground();
        RectF rectF = null;
        fu fuVar = background instanceof fu ? (fu) background : null;
        if (fuVar != null && (tw2Var = fuVar.q) != null) {
            int layoutDirection = fuVar.getLayoutDirection();
            Context context = ad2Var.getContext();
            context.getClass();
            rectF = tw2Var.I(context, layoutDirection);
        }
        if (rectF == null) {
            rect.set(0, 0, ad2Var.getWidth(), ad2Var.getHeight());
        } else {
            rect.set((int) jo0.c0(rectF.left), (int) jo0.c0(rectF.top), (int) (ad2Var.getWidth() - jo0.c0(rectF.right)), (int) (ad2Var.getHeight() - jo0.c0(rectF.bottom)));
        }
    }

    public static ArrayList M(MaterialToolbar materialToolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < materialToolbar.getChildCount(); i2++) {
            View childAt = materialToolbar.getChildAt(i2);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    public static int N(Context context, int i2) {
        if (i2 == 0) {
            return 0;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i2, a42.z);
        TypedValue typedValue = new TypedValue();
        boolean value = obtainStyledAttributes.getValue(4, typedValue);
        if (!value) {
            value = obtainStyledAttributes.getValue(2, typedValue);
        }
        obtainStyledAttributes.recycle();
        if (!value) {
            return 0;
        }
        int complexUnit = typedValue.getComplexUnit();
        int i3 = typedValue.data;
        return complexUnit == 2 ? Math.round(TypedValue.complexToFloat(i3) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(i3, context.getResources().getDisplayMetrics());
    }

    public static final ea3 O(ea3 ea3Var, ed1 ed1Var) {
        ea3Var.getClass();
        ed1Var.getClass();
        return r0(ea3Var, H(ed1Var));
    }

    public static Font P(ByteBuffer byteBuffer, int i2, int i3, String str) {
        Font.Builder fontVariationSettings;
        Font.Builder weight;
        Font build;
        fontVariationSettings = n90.k(byteBuffer).setFontVariationSettings("'wght' " + i2);
        weight = fontVariationSettings.setWeight(i3);
        weight.getClass();
        if (str != null) {
            weight.setSlant(str.equals("italic") ? 1 : 0);
        }
        build = weight.build();
        build.getClass();
        return build;
    }

    public static boolean Q(int i2, Rect rect, Rect rect2) {
        if (i2 == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            if ((i3 > i4 || rect.left >= i4) && rect.left > rect2.left) {
                return true;
            }
        } else if (i2 == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            if ((i5 > i6 || rect.top >= i6) && rect.top > rect2.top) {
                return true;
            }
        } else if (i2 == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            if ((i7 < i8 || rect.right <= i8) && rect.right < rect2.right) {
                return true;
            }
        } else {
            if (i2 != 130) {
                ya.i("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            int i9 = rect.top;
            int i10 = rect2.top;
            if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
                return true;
            }
        }
        return false;
    }

    public static boolean R() {
        if (Build.VERSION.SDK_INT >= 29) {
            return r43.a();
        }
        try {
            if (o == null) {
                n = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                o = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) o.invoke(null, Long.valueOf(n))).booleanValue();
        } catch (Exception e2) {
            if (e2 instanceof InvocationTargetException) {
                Throwable cause = e2.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new RuntimeException(cause);
            }
            Log.v("Trace", "Unable to call isTagEnabled via reflection", e2);
            return false;
        }
    }

    public static boolean S(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static int T(int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i2 == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else {
            if (i2 != 130) {
                ya.i("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return 0;
            }
            i3 = rect2.top;
            i4 = rect.bottom;
        }
        return Math.max(0, i3 - i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x025a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object U(defpackage.ed1 r18, defpackage.g73 r19, defpackage.xr0 r20) {
        /*
            Method dump skipped, instructions count: 990
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f00.U(ed1, g73, xr0):java.lang.Object");
    }

    public static int V(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        ya.i("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return 0;
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static xu0 W(String... strArr) {
        if (strArr.length % 2 != 0) {
            ya.i("Expected alternating header names and values");
            return null;
        }
        Object clone = strArr.clone();
        if (clone == null) {
            ya.v("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            return null;
        }
        String[] strArr2 = (String[]) clone;
        int length = strArr2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr2[i2];
            if (str == null) {
                ya.i("Headers cannot be null");
                return null;
            }
            if (str == null) {
                ya.v("null cannot be cast to non-null type kotlin.CharSequence");
                return null;
            }
            strArr2[i2] = yx2.f1(str).toString();
        }
        x01 Y = a21.Y(new z01(0, strArr2.length - 1, 1), 2);
        int i3 = Y.h;
        int i4 = Y.i;
        int i5 = Y.j;
        if (i5 < 0 ? i3 >= i4 : i3 <= i4) {
            while (true) {
                String str2 = strArr2[i3];
                String str3 = strArr2[i3 + 1];
                l(str2);
                n(str3, str2);
                if (i3 == i4) {
                    break;
                }
                i3 += i5;
            }
        }
        return new xu0(strArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.i30 Y(int r20, defpackage.g43 r21) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f00.Y(int, g43):i30");
    }

    public static final Object Z(Object obj) {
        return obj instanceof vt ? f73.q(((vt) obj).a) : obj;
    }

    public static final void a0(View view, Integer num) {
        view.getClass();
        if ((num == null || num.intValue() == 0) && !(view.getBackground() instanceof fu)) {
            return;
        }
        se u = u(view);
        int intValue = num != null ? num.intValue() : 0;
        if (u.h != intValue) {
            u.h = intValue;
            u.k.setColor(intValue);
            u.invalidateSelf();
        }
    }

    public static final void b0(View view, qi1 qi1Var, Integer num) {
        view.getClass();
        qi1Var.getClass();
        mi w = w(view);
        Integer[] numArr = w.f;
        if (numArr == null) {
            numArr = new Integer[qi1.values().length];
        }
        w.f = numArr;
        numArr[qi1Var.ordinal()] = num;
        w.m = true;
        w.invalidateSelf();
    }

    public static xu0 c(Map map) {
        String[] strArr = new String[map.size() * 2];
        int i2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str == null) {
                ya.v("null cannot be cast to non-null type kotlin.CharSequence");
                return null;
            }
            String obj = yx2.f1(str).toString();
            if (str2 == null) {
                ya.v("null cannot be cast to non-null type kotlin.CharSequence");
                return null;
            }
            String obj2 = yx2.f1(str2).toString();
            l(obj);
            n(obj2, obj);
            strArr[i2] = obj;
            strArr[i2 + 1] = obj2;
            i2 += 2;
        }
        return new xu0(strArr);
    }

    public static final void c0(View view, ni niVar, df1 df1Var) {
        view.getClass();
        niVar.getClass();
        fu x = x(view);
        mi miVar = x.m;
        te teVar = x.l;
        oi oiVar = x.r;
        if (oiVar == null) {
            oiVar = new oi();
            oiVar.a = null;
            oiVar.b = null;
            oiVar.c = null;
            oiVar.d = null;
            oiVar.e = null;
            oiVar.f = null;
            oiVar.g = null;
            oiVar.h = null;
            oiVar.i = null;
            oiVar.j = null;
            oiVar.k = null;
            oiVar.l = null;
            oiVar.m = null;
        }
        x.r = oiVar;
        switch (niVar.ordinal()) {
            case 0:
                oiVar.a = df1Var;
                break;
            case 1:
                oiVar.b = df1Var;
                break;
            case 2:
                oiVar.c = df1Var;
                break;
            case 3:
                oiVar.e = df1Var;
                break;
            case 4:
                oiVar.d = df1Var;
                break;
            case BinaryTag.DOUBLE /* 5 */:
                oiVar.f = df1Var;
                break;
            case BinaryTag.LIST /* 6 */:
                oiVar.g = df1Var;
                break;
            case BinaryTag.MAP /* 7 */:
                oiVar.h = df1Var;
                break;
            case 8:
                oiVar.i = df1Var;
                break;
            case 9:
                oiVar.m = df1Var;
                break;
            case 10:
                oiVar.l = df1Var;
                break;
            case 11:
                oiVar.k = df1Var;
                break;
            case 12:
                oiVar.j = df1Var;
                break;
            default:
                ka1.a();
                return;
        }
        if (view instanceof ImageView) {
            u(view);
        }
        se seVar = x.k;
        if (seVar != null) {
            seVar.b = x.r;
        }
        if (teVar != null) {
            teVar.b = x.r;
        }
        if (miVar != null) {
            miVar.c = x.r;
        }
        if (seVar != null) {
            seVar.invalidateSelf();
        }
        if (teVar != null) {
            teVar.invalidateSelf();
        }
        if (miVar != null) {
            miVar.invalidateSelf();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            List list = x.j;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof gv1) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((gv1) it.next()).f = x.r;
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            List list2 = x.o;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof j01) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((j01) it2.next()).h = x.r;
            }
        }
        ev1 ev1Var = x.p;
        if (ev1Var != null) {
            ev1Var.b = x.r;
        }
        x.invalidateSelf();
    }

    public static final void d(vc3 vc3Var) {
        Object cj2Var;
        Object cj2Var2;
        Object cj2Var3;
        Object cj2Var4;
        Object cj2Var5;
        Object cj2Var6;
        LinkedHashMap linkedHashMap = vc3Var.e;
        int i2 = 0;
        int i3 = 1;
        int i4 = 3;
        Pair[] pairArr = {new Pair("borderColor", 8), new Pair("borderLeftColor", 0), new Pair("borderRightColor", 2), new Pair("borderTopColor", 1), new Pair("borderBottomColor", 3), new Pair("borderStartColor", 4), new Pair("borderEndColor", 5), new Pair("borderBlockColor", 9), new Pair("borderBlockEndColor", 10), new Pair("borderBlockStartColor", 11)};
        zs0 zs0Var = new zs0(i3);
        for (int i5 = 0; i5 < 10; i5++) {
            Pair pair = pairArr[i5];
            String str = (String) pair.h;
            sl slVar = new sl(zs0Var, i2, pair.i);
            Map map = h7.a;
            d7 d7Var = (d7) h7.a.get(new Pair(ah2.a.b(Integer.class), Boolean.TRUE));
            if (d7Var == null) {
                try {
                    cj2Var6 = new r63(wu1.P(wv1.b), g7.x);
                } catch (Throwable th) {
                    cj2Var6 = new cj2(th);
                }
                if (cj2Var6 instanceof cj2) {
                    cj2Var6 = null;
                }
                r63 r63Var = (r63) cj2Var6;
                if (r63Var == null) {
                    r63Var = bq1.Q(ah2.b(Integer.class));
                }
                d7Var = new d7(null, r63Var);
            }
            linkedHashMap.put(str, new ju(str, d7Var, slVar));
        }
        String[] strArr = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"};
        zs0 zs0Var2 = new zs0(i4);
        int i6 = 0;
        int i7 = 0;
        while (i7 < 7) {
            String str2 = strArr[i7];
            int i8 = i6 + 1;
            tl tlVar = new tl(zs0Var2, i6, i3);
            Map map2 = h7.a;
            d7 d7Var2 = (d7) h7.a.get(new Pair(ah2.a.b(Float.class), Boolean.TRUE));
            if (d7Var2 == null) {
                try {
                    cj2Var5 = new r63(wu1.P(wv1.f), g7.A);
                } catch (Throwable th2) {
                    cj2Var5 = new cj2(th2);
                }
                if (cj2Var5 instanceof cj2) {
                    cj2Var5 = null;
                }
                r63 r63Var2 = (r63) cj2Var5;
                if (r63Var2 == null) {
                    r63Var2 = bq1.Q(ah2.b(Float.class));
                }
                d7Var2 = new d7(null, r63Var2);
            }
            linkedHashMap.put(str2, new ju(str2, d7Var2, tlVar));
            i7++;
            i6 = i8;
        }
        String[] strArr2 = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius", "borderTopStartRadius", "borderTopEndRadius", "borderBottomStartRadius", "borderBottomEndRadius", "borderEndEndRadius", "borderEndStartRadius", "borderStartEndRadius", "borderStartStartRadius"};
        zs0 zs0Var3 = new zs0(2);
        int i9 = 0;
        int i10 = 0;
        while (i10 < 13) {
            String str3 = strArr2[i10];
            int i11 = i9 + 1;
            tl tlVar2 = new tl(zs0Var3, i9, i2);
            Map map3 = h7.a;
            d7 d7Var3 = (d7) h7.a.get(new Pair(ah2.a.b(Float.class), Boolean.TRUE));
            if (d7Var3 == null) {
                try {
                    cj2Var4 = new r63(wu1.P(wv1.f), g7.y);
                } catch (Throwable th3) {
                    cj2Var4 = new cj2(th3);
                }
                if (cj2Var4 instanceof cj2) {
                    cj2Var4 = null;
                }
                r63 r63Var3 = (r63) cj2Var4;
                if (r63Var3 == null) {
                    r63Var3 = bq1.Q(ah2.b(Float.class));
                }
                d7Var3 = new d7(null, r63Var3);
            }
            linkedHashMap.put(str3, new ju(str3, d7Var3, tlVar2));
            i10++;
            i9 = i11;
        }
        k kVar = new k(17);
        Map map4 = h7.a;
        d7 d7Var4 = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.TRUE));
        if (d7Var4 == null) {
            try {
                cj2Var = new r63(wu1.P(wv1.j), g7.z);
            } catch (Throwable th4) {
                cj2Var = new cj2(th4);
            }
            if (cj2Var instanceof cj2) {
                cj2Var = null;
            }
            r63 r63Var4 = (r63) cj2Var;
            if (r63Var4 == null) {
                r63Var4 = bq1.Q(ah2.b(String.class));
            }
            d7Var4 = new d7(null, r63Var4);
        }
        linkedHashMap.put("borderStyle", new ju("borderStyle", d7Var4, kVar));
        k kVar2 = new k(16);
        Map map5 = h7.a;
        d7 d7Var5 = (d7) h7.a.get(new Pair(ah2.a.b(Integer.class), Boolean.TRUE));
        if (d7Var5 == null) {
            try {
                cj2Var2 = new r63(wu1.P(wv1.b), g7.w);
            } catch (Throwable th5) {
                cj2Var2 = new cj2(th5);
            }
            if (cj2Var2 instanceof cj2) {
                cj2Var2 = null;
            }
            r63 r63Var5 = (r63) cj2Var2;
            if (r63Var5 == null) {
                r63Var5 = bq1.Q(ah2.b(Integer.class));
            }
            d7Var5 = new d7(null, r63Var5);
        }
        linkedHashMap.put("backgroundColor", new ju("backgroundColor", d7Var5, kVar2));
        k kVar3 = new k(18);
        Map map6 = h7.a;
        d7 d7Var6 = (d7) h7.a.get(new Pair(ah2.a.b(ReadableArray.class), Boolean.TRUE));
        if (d7Var6 == null) {
            try {
                cj2Var3 = new r63(wu1.P(wv1.a(ReadableArray.class, true, null)), g7.B);
            } catch (Throwable th6) {
                cj2Var3 = new cj2(th6);
            }
            if (cj2Var3 instanceof cj2) {
                cj2Var3 = null;
            }
            r63 r63Var6 = (r63) cj2Var3;
            if (r63Var6 == null) {
                r63Var6 = bq1.Q(ah2.b(ReadableArray.class));
            }
            d7Var6 = new d7(null, r63Var6);
        }
        linkedHashMap.put("boxShadow", new ju("boxShadow", d7Var6, kVar3));
    }

    public static final void d0(View view, pi piVar) {
        view.getClass();
        w(view).e.c(mi.z[0], piVar);
    }

    public static final String e(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        parameterTypes.getClass();
        sb.append(mc.u0(parameterTypes, "", "(", ")", cb1.D, 24));
        Class<?> returnType = method.getReturnType();
        returnType.getClass();
        sb.append(tf2.b(returnType));
        return sb.toString();
    }

    public static final void e0(View view, qi1 qi1Var, Float f2) {
        view.getClass();
        qi1Var.getClass();
        fu x = x(view);
        mi miVar = x.m;
        te teVar = x.l;
        tw2 tw2Var = x.q;
        if (tw2Var == null) {
            tw2Var = new tw2(12);
        }
        x.q = tw2Var;
        ((Float[]) tw2Var.i)[qi1Var.ordinal()] = (f2 == null || Float.isNaN(f2.floatValue())) ? null : f2;
        mi w = w(view);
        int a = qi1Var.a();
        float c0 = f2 != null ? jo0.c0(f2.floatValue()) : Float.NaN;
        yt2 yt2Var = w.b;
        Float valueOf = yt2Var != null ? Float.valueOf(((float[]) yt2Var.c)[a]) : null;
        if (!(valueOf == null ? false : ij.n(valueOf.floatValue(), c0))) {
            if (yt2Var != null) {
                float[] fArr = (float[]) yt2Var.c;
                if (!ij.n(fArr[a], c0)) {
                    fArr[a] = c0;
                    boolean M = m83.M(c0);
                    int i2 = yt2Var.b;
                    int[] iArr = yt2.d;
                    int i3 = M ? (~iArr[a]) & i2 : iArr[a] | i2;
                    yt2Var.b = i3;
                    yt2Var.a = ((iArr[8] & i3) == 0 && (iArr[7] & i3) == 0 && (iArr[6] & i3) == 0 && (i3 & iArr[9]) == 0) ? false : true;
                }
            }
            if (a == 0 || a == 1 || a == 2 || a == 3 || a == 4 || a == 5 || a == 8) {
                w.m = true;
            }
            w.invalidateSelf();
        }
        se seVar = x.k;
        if (seVar != null) {
            seVar.c = x.q;
        }
        if (teVar != null) {
            teVar.c = x.q;
        }
        if (miVar != null) {
            miVar.d = x.q;
        }
        if (seVar != null) {
            seVar.invalidateSelf();
        }
        if (teVar != null) {
            teVar.invalidateSelf();
        }
        if (miVar != null) {
            miVar.invalidateSelf();
        }
        tw2 tw2Var2 = x.q;
        if (tw2Var2 == null) {
            tw2Var2 = new tw2(12);
        }
        x.q = tw2Var2;
        Float[] fArr2 = (Float[]) tw2Var2.i;
        int ordinal = qi1Var.ordinal();
        if (f2 == null || Float.isNaN(f2.floatValue())) {
            f2 = null;
        }
        fArr2[ordinal] = f2;
        if (Build.VERSION.SDK_INT >= 29) {
            List list = x.o;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof j01) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((j01) it.next()).g = x.q;
            }
        }
    }

    public static void f(Appendable appendable, Object obj, Function1 function1) {
        appendable.getClass();
        if (function1 != null) {
            appendable.append((CharSequence) function1.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(obj.toString());
        }
    }

    public static final void f0(View view, List list) {
        oi oiVar;
        tw2 tw2Var;
        view.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        fu x = x(view);
        tw2 tw2Var2 = x.q;
        oi oiVar2 = x.r;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sj sjVar = (sj) it.next();
            float f2 = sjVar.a;
            float f3 = sjVar.b;
            Integer num = sjVar.c;
            int intValue = num != null ? num.intValue() : -16777216;
            Float f4 = sjVar.d;
            float floatValue = f4 != null ? f4.floatValue() : 0.0f;
            Float f5 = sjVar.e;
            float floatValue2 = f5 != null ? f5.floatValue() : 0.0f;
            Boolean bool = sjVar.f;
            boolean booleanValue = bool != null ? bool.booleanValue() : false;
            if (!booleanValue || Build.VERSION.SDK_INT < 29) {
                oiVar = oiVar2;
                tw2Var = tw2Var2;
                if (!booleanValue && Build.VERSION.SDK_INT >= 28) {
                    Context context = view.getContext();
                    context.getClass();
                    arrayList2.add(new gv1(context, intValue, f2, f3, floatValue, floatValue2, oiVar));
                }
            } else {
                Context context2 = view.getContext();
                context2.getClass();
                oi oiVar3 = oiVar2;
                tw2 tw2Var3 = tw2Var2;
                j01 j01Var = new j01(context2, intValue, f2, f3, floatValue, floatValue2, tw2Var3, oiVar3);
                tw2Var = tw2Var3;
                oiVar = oiVar3;
                arrayList.add(j01Var);
            }
            tw2Var2 = tw2Var;
            oiVar2 = oiVar;
        }
        fu x2 = x(view);
        view.setBackground(new fu(x2.h, x2.i, arrayList2, x2.k, x2.l, x2.m, x2.n, arrayList, x2.p, x2.q, x2.r));
    }

    public static final void g0(ad2 ad2Var, Drawable drawable) {
        fu x = x(ad2Var);
        ad2Var.setBackground(new fu(x.h, x.i, x.j, x.k, x.l, x.m, drawable, x.o, x.p, x.q, x.r));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r10.bottom <= r12.top) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0071, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        if (r9 == 17) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        if (r9 != 66) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        r11 = T(r9, r10, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        if (r9 == 17) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        if (r9 == 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if (r9 == 66) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r9 != 130) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        r9 = r12.bottom;
        r10 = r10.bottom;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (r11 >= java.lang.Math.max(1, r9 - r10)) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        defpackage.ya.i("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        r9 = r12.right;
        r10 = r10.right;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r9 = r10.top;
        r10 = r12.top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        r9 = r10.left;
        r10 = r12.left;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0031, code lost:
    
        if (r10.right <= r12.left) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0038, code lost:
    
        if (r10.top >= r12.bottom) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003f, code lost:
    
        if (r10.left >= r12.right) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean h(int r9, android.graphics.Rect r10, android.graphics.Rect r11, android.graphics.Rect r12) {
        /*
            boolean r0 = i(r9, r10, r11)
            boolean r1 = i(r9, r10, r12)
            r2 = 0
            if (r1 != 0) goto L72
            if (r0 != 0) goto Lf
            goto L72
        Lf:
            java.lang.String r0 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1 = 130(0x82, float:1.82E-43)
            r3 = 33
            r4 = 66
            r5 = 17
            r6 = 1
            if (r9 == r5) goto L3b
            if (r9 == r3) goto L34
            if (r9 == r4) goto L2d
            if (r9 != r1) goto L29
            int r7 = r10.bottom
            int r8 = r12.top
            if (r7 > r8) goto L71
            goto L41
        L29:
            defpackage.ya.i(r0)
            return r2
        L2d:
            int r7 = r10.right
            int r8 = r12.left
            if (r7 > r8) goto L71
            goto L41
        L34:
            int r7 = r10.top
            int r8 = r12.bottom
            if (r7 < r8) goto L71
            goto L41
        L3b:
            int r7 = r10.left
            int r8 = r12.right
            if (r7 < r8) goto L71
        L41:
            if (r9 == r5) goto L71
            if (r9 != r4) goto L46
            goto L71
        L46:
            int r11 = T(r9, r10, r11)
            if (r9 == r5) goto L66
            if (r9 == r3) goto L61
            if (r9 == r4) goto L5c
            if (r9 != r1) goto L58
            int r9 = r12.bottom
            int r10 = r10.bottom
        L56:
            int r9 = r9 - r10
            goto L6b
        L58:
            defpackage.ya.i(r0)
            return r2
        L5c:
            int r9 = r12.right
            int r10 = r10.right
            goto L56
        L61:
            int r9 = r10.top
            int r10 = r12.top
            goto L56
        L66:
            int r9 = r10.left
            int r10 = r12.left
            goto L56
        L6b:
            int r9 = java.lang.Math.max(r6, r9)
            if (r11 >= r9) goto L72
        L71:
            return r6
        L72:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f00.h(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    public static final String h0(pw pwVar) {
        Object cj2Var;
        if (pwVar instanceof g80) {
            return ((g80) pwVar).toString();
        }
        try {
            cj2Var = pwVar + '@' + I(pwVar);
        } catch (Throwable th) {
            cj2Var = new cj2(th);
        }
        if (dj2.a(cj2Var) != null) {
            cj2Var = pwVar.getClass().getName() + '@' + I(pwVar);
        }
        return (String) cj2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean i(int r2, android.graphics.Rect r3, android.graphics.Rect r4) {
        /*
            r0 = 17
            r1 = 0
            if (r2 == r0) goto L25
            r0 = 33
            if (r2 == r0) goto L18
            r0 = 66
            if (r2 == r0) goto L25
            r0 = 130(0x82, float:1.82E-43)
            if (r2 != r0) goto L12
            goto L18
        L12:
            java.lang.String r2 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            defpackage.ya.i(r2)
            return r1
        L18:
            int r2 = r4.right
            int r0 = r3.left
            if (r2 < r0) goto L33
            int r2 = r4.left
            int r3 = r3.right
            if (r2 > r3) goto L33
            goto L31
        L25:
            int r2 = r4.bottom
            int r0 = r3.top
            if (r2 < r0) goto L33
            int r2 = r4.top
            int r3 = r3.bottom
            if (r2 > r3) goto L33
        L31:
            r2 = 1
            return r2
        L33:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f00.i(int, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    public static final String i0(int i2) {
        if (i2 == 0) {
            return "0";
        }
        char[] cArr = ij.a;
        int i3 = 0;
        char[] cArr2 = {cArr[(i2 >> 28) & 15], cArr[(i2 >> 24) & 15], cArr[(i2 >> 20) & 15], cArr[(i2 >> 16) & 15], cArr[(i2 >> 12) & 15], cArr[(i2 >> 8) & 15], cArr[(i2 >> 4) & 15], cArr[i2 & 15]};
        while (i3 < 8 && cArr2[i3] == '0') {
            i3++;
        }
        wa2.e(i3, 8, 8);
        return new String(cArr2, i3, 8 - i3);
    }

    public static void j(String str) {
        Trace.beginSection(p0(str));
    }

    public static final dc1 j0(w12 w12Var, g43 g43Var) {
        dc1 dc1Var = new dc1(0);
        int i2 = w12Var.j;
        q22 q22Var = null;
        if ((w12Var.i & 4) == 4) {
            v12 v12Var = w12Var.l;
            if (v12Var == null) {
                ya.i("Required value was null.");
                return null;
            }
            int ordinal = v12Var.ordinal();
            if (ordinal != 0 && ordinal != 1 && ordinal != 2) {
                ka1.a();
                return null;
            }
        }
        vn0 vn0Var = (vn0) g43Var.j;
        int i3 = w12Var.i;
        if ((i3 & 8) == 8) {
            q22Var = w12Var.m;
        } else if ((i3 & 16) == 16) {
            q22Var = vn0Var.a(w12Var.n);
        }
        if (q22Var != null) {
            l0(q22Var, g43Var);
        }
        List<w12> list = w12Var.o;
        list.getClass();
        for (w12 w12Var2 : list) {
            w12Var2.getClass();
            dc1Var.a.add(j0(w12Var2, g43Var));
        }
        List<w12> list2 = w12Var.p;
        list2.getClass();
        for (w12 w12Var3 : list2) {
            w12Var3.getClass();
            dc1Var.b.add(j0(w12Var3, g43Var));
        }
        return dc1Var;
    }

    public static po1 k(FontFaceRecord fontFaceRecord, fn0 fn0Var) {
        FontStyle style;
        int weight;
        FontStyle style2;
        int weight2;
        Font build;
        ByteBuffer c2 = fn0Var.c();
        Object obj = null;
        z01 b2 = c2 != null ? hn0.b(c2) : null;
        zc0 zc0Var = zc0.h;
        if (b2 == null) {
            Font.Builder b3 = fn0Var.b();
            Integer weight3 = fontFaceRecord.getWeight();
            if (weight3 != null) {
                b3.setWeight(weight3.intValue());
            }
            String style3 = fontFaceRecord.getStyle();
            if (style3 != null) {
                b3.setSlant(style3.equals("italic") ? 1 : 0);
            }
            build = b3.build();
            build.getClass();
            return new po1(build, zc0Var);
        }
        if (fontFaceRecord.getWeight() != null) {
            return new po1(P(c2, a21.m(fontFaceRecord.getWeight().intValue(), b2), fontFaceRecord.getWeight().intValue(), fontFaceRecord.getStyle()), zc0Var);
        }
        List c3 = hn0.c(b2);
        ArrayList arrayList = new ArrayList(ws.T(c3));
        Iterator it = c3.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            arrayList.add(P(c2, intValue, intValue, fontFaceRecord.getStyle()));
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            obj = it2.next();
            if (it2.hasNext()) {
                style = n90.m(obj).getStyle();
                weight = style.getWeight();
                int abs = Math.abs(weight - 400);
                do {
                    Object next = it2.next();
                    style2 = n90.m(next).getStyle();
                    weight2 = style2.getWeight();
                    int abs2 = Math.abs(weight2 - 400);
                    if (abs > abs2) {
                        obj = next;
                        abs = abs2;
                    }
                } while (it2.hasNext());
            }
        }
        obj.getClass();
        return new po1(n90.w(obj), arrayList);
    }

    public static final jc1 k0(g22 g22Var, g43 g43Var) {
        g22Var.getClass();
        jc1 jc1Var = new jc1(g22Var.k, (g22Var.j & 256) == 256 ? g22Var.x : F(g22Var.k), (g22Var.j & 512) == 512 ? g22Var.y : F(g22Var.k), ((hp1) g43Var.i).getString(g22Var.m));
        List list = g22Var.p;
        list.getClass();
        g43 o2 = g43Var.o(list);
        vn0 vn0Var = (vn0) o2.j;
        List<v22> list2 = g22Var.p;
        list2.getClass();
        for (v22 v22Var : list2) {
            v22Var.getClass();
            jc1Var.d.add(m0(v22Var, o2));
        }
        q22 Q = f73.Q(g22Var, vn0Var);
        if (Q != null) {
            l0(Q, o2);
        }
        Iterator it = f73.p(g22Var, vn0Var).iterator();
        while (it.hasNext()) {
            jc1Var.f.add(l0((q22) it.next(), o2));
        }
        if ((g22Var.j & 128) == 128) {
            y22 y22Var = g22Var.w;
            y22Var.getClass();
            n0(y22Var, o2);
        }
        l0(f73.S(g22Var, vn0Var), o2);
        List<Integer> list3 = g22Var.z;
        list3.getClass();
        for (Integer num : list3) {
            num.getClass();
            jc1Var.g.add(Y(num.intValue(), o2));
        }
        Iterator it2 = ((List) o2.o).iterator();
        while (it2.hasNext()) {
            ((g61) ((gn1) it2.next())).getClass();
            hp1 hp1Var = (hp1) o2.i;
            gc1 gc1Var = l61.a;
            gc1Var.getClass();
            List<f12> list4 = g22Var.B;
            list4.getClass();
            for (f12 f12Var : list4) {
                f12Var.getClass();
                jc1Var.h.add(pa3.h0(f12Var, hp1Var));
            }
            List<f12> list5 = g22Var.C;
            list5.getClass();
            ArrayList arrayList = jc1Var.b.b;
            for (f12 f12Var2 : list5) {
                f12Var2.getClass();
                arrayList.add(pa3.h0(f12Var2, hp1Var));
            }
            kc1 kc1Var = jc1Var.c;
            if (kc1Var != null) {
                List<f12> list6 = g22Var.D;
                list6.getClass();
                ArrayList arrayList2 = kc1Var.b;
                for (f12 f12Var3 : list6) {
                    f12Var3.getClass();
                    arrayList2.add(pa3.h0(f12Var3, hp1Var));
                }
            }
            List<f12> list7 = g22Var.E;
            list7.getClass();
            for (f12 f12Var4 : list7) {
                f12Var4.getClass();
                jc1Var.e.add(pa3.h0(f12Var4, hp1Var));
            }
            List<f12> list8 = g22Var.F;
            list8.getClass();
            for (f12 f12Var5 : list8) {
                f12Var5.getClass();
                jc1Var.i.add(pa3.h0(f12Var5, hp1Var));
            }
            List<f12> list9 = g22Var.G;
            list9.getClass();
            for (f12 f12Var6 : list9) {
                f12Var6.getClass();
                jc1Var.j.add(pa3.h0(f12Var6, hp1Var));
            }
            pg0 pg0Var = c71.a;
            e61 b2 = c71.b(g22Var, hp1Var, vn0Var, true);
            it0 it0Var = b71.d;
            it0Var.getClass();
            v61 v61Var = (v61) zk2.m(g22Var, it0Var);
            t61 t61Var = null;
            t61 t61Var2 = (v61Var == null || !v61Var.i()) ? null : v61Var.l;
            t61 t61Var3 = (v61Var == null || (v61Var.i & 8) != 8) ? null : v61Var.m;
            Object k2 = g22Var.k(b71.e);
            k2.getClass();
            ((Number) k2).intValue();
            if (b2 != null) {
                String str = b2.p;
                String str2 = b2.q;
                str.getClass();
                str2.getClass();
            }
            if (t61Var2 != null) {
                hp1Var.getString(t61Var2.j);
                hp1Var.getString(t61Var2.k);
            }
            if (t61Var3 != null) {
                hp1Var.getString(t61Var3.j);
                hp1Var.getString(t61Var3.k);
            }
            t61 t61Var4 = (v61Var == null || (v61Var.i & 2) != 2) ? null : v61Var.k;
            if (t61Var4 != null) {
                hp1Var.getString(t61Var4.j);
                hp1Var.getString(t61Var4.k);
            }
            if (v61Var != null && (v61Var.i & 16) == 16) {
                t61Var = v61Var.n;
            }
            if (t61Var != null) {
                hp1Var.getString(t61Var.j);
                hp1Var.getString(t61Var.k);
            }
        }
        return jc1Var;
    }

    public static void l(String str) {
        if (str.length() <= 0) {
            ya.i("name is empty");
            return;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if ('!' > charAt || '~' < charAt) {
                ya.f(ka3.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i2), str));
                return;
            }
        }
    }

    public static final lc1 l0(q22 q22Var, g43 g43Var) {
        tx2 bc1Var;
        pc1 pc1Var;
        vn0 vn0Var = (vn0) g43Var.j;
        hp1 hp1Var = (hp1) g43Var.i;
        lc1 lc1Var = new lc1((q22Var.l ? 1 : 0) + (q22Var.x << 1));
        hc1 hc1Var = null;
        if (q22Var.p()) {
            bc1Var = new zb1(pa3.B(hp1Var, q22Var.p));
        } else {
            int i2 = q22Var.j;
            if ((i2 & 128) == 128) {
                bc1Var = new ac1(pa3.B(hp1Var, q22Var.s));
            } else if ((i2 & 32) == 32) {
                bc1Var = new bc1(q22Var.q);
            } else {
                if ((i2 & 64) != 64) {
                    throw new pz0("No classifier (class, type alias or type parameter) recorded for Type", null);
                }
                Integer b2 = g43Var.b(q22Var.r);
                if (b2 == null) {
                    throw new pz0("No type parameter id for ".concat(hp1Var.getString(q22Var.r)), null);
                }
                bc1Var = new bc1(b2.intValue());
            }
        }
        lc1Var.b = bc1Var;
        for (o22 o22Var : q22Var.k) {
            n22 n22Var = o22Var.j;
            if (n22Var == null) {
                ya.i("Required value was null.");
                return null;
            }
            int ordinal = n22Var.ordinal();
            if (ordinal == 0) {
                pc1Var = pc1.i;
            } else if (ordinal == 1) {
                pc1Var = pc1.j;
            } else if (ordinal == 2) {
                pc1Var = pc1.h;
            } else {
                if (ordinal != 3) {
                    ka1.a();
                    return null;
                }
                pc1Var = null;
            }
            ArrayList arrayList = lc1Var.c;
            if (pc1Var != null) {
                int i3 = o22Var.i;
                q22 a = (i3 & 2) == 2 ? o22Var.k : (i3 & 4) == 4 ? vn0Var.a(o22Var.l) : null;
                if (a == null) {
                    throw new pz0("No type argument for non-STAR projection in Type", null);
                }
                arrayList.add(new nc1(pc1Var, l0(a, g43Var)));
            } else {
                arrayList.add(nc1.c);
            }
        }
        int i4 = q22Var.j;
        q22 a2 = (i4 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024 ? q22Var.v : (i4 & 2048) == 2048 ? vn0Var.a(q22Var.w) : null;
        lc1Var.d = a2 != null ? l0(a2, g43Var) : null;
        q22 O = f73.O(q22Var, vn0Var);
        lc1Var.e = O != null ? l0(O, g43Var) : null;
        int i5 = q22Var.j;
        q22 a3 = (i5 & 4) == 4 ? q22Var.n : (i5 & 8) == 8 ? vn0Var.a(q22Var.o) : null;
        if (a3 != null) {
            lc1 l0 = l0(a3, g43Var);
            String string = (q22Var.j & 2) == 2 ? hp1Var.getString(q22Var.m) : null;
            hc1 hc1Var2 = new hc1();
            hc1Var2.a = l0;
            hc1Var2.b = string;
            hc1Var = hc1Var2;
        }
        lc1Var.f = hc1Var;
        Iterator it = ((List) g43Var.o).iterator();
        while (it.hasNext()) {
            ((g61) ((gn1) it.next())).getClass();
            gc1 gc1Var = h71.c;
            gc1Var.getClass();
            h71 h71Var = (h71) n20.i0(lc1Var.g, gc1Var);
            Object k2 = q22Var.k(b71.g);
            k2.getClass();
            h71Var.a = ((Boolean) k2).booleanValue();
            for (f12 f12Var : (List) q22Var.k(b71.f)) {
                ArrayList arrayList2 = h71Var.b;
                f12Var.getClass();
                arrayList2.add(pa3.h0(f12Var, hp1Var));
            }
        }
        return lc1Var;
    }

    public static final void m(long j2, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j2 || j2 - j3 < j4) {
            throw new ArrayIndexOutOfBoundsException("size=" + j2 + " offset=" + j3 + " byteCount=" + j4);
        }
    }

    public static final dc1 m0(v22 v22Var, g43 g43Var) {
        pc1 pc1Var;
        hp1 hp1Var = (hp1) g43Var.i;
        u22 u22Var = v22Var.n;
        if (u22Var == null) {
            ya.i("Required value was null.");
            return null;
        }
        int ordinal = u22Var.ordinal();
        if (ordinal == 0) {
            pc1Var = pc1.i;
        } else if (ordinal == 1) {
            pc1Var = pc1.j;
        } else {
            if (ordinal != 2) {
                ka1.a();
                return null;
            }
            pc1Var = pc1.h;
        }
        boolean z = v22Var.m;
        dc1 dc1Var = new dc1(z ? 1 : 0, hp1Var.getString(v22Var.l), pc1Var);
        Iterator it = f73.j0(v22Var, (vn0) g43Var.j).iterator();
        while (it.hasNext()) {
            dc1Var.a.add(l0((q22) it.next(), g43Var));
        }
        Iterator it2 = ((List) g43Var.o).iterator();
        while (it2.hasNext()) {
            ((g61) ((gn1) it2.next())).getClass();
            gc1 gc1Var = i71.b;
            gc1Var.getClass();
            i71 i71Var = (i71) n20.i0(dc1Var.b, gc1Var);
            for (f12 f12Var : (List) v22Var.k(b71.h)) {
                ArrayList arrayList = i71Var.a;
                f12Var.getClass();
                arrayList.add(pa3.h0(f12Var, hp1Var));
            }
        }
        return dc1Var;
    }

    public static void n(String str, String str2) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt != '\t' && (' ' > charAt || '~' < charAt)) {
                ya.f(ka3.h("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i2), str2).concat(ka3.p(str2) ? "" : ": ".concat(str)));
                return;
            }
        }
    }

    public static final oc1 n0(y22 y22Var, g43 g43Var) {
        int i2 = y22Var.k;
        int i3 = y22Var.l;
        hp1 hp1Var = (hp1) g43Var.i;
        oc1 oc1Var = new oc1(i2, hp1Var.getString(i3));
        vn0 vn0Var = (vn0) g43Var.j;
        l0(f73.h0(y22Var, vn0Var), g43Var);
        int i4 = y22Var.j;
        q22 a = (i4 & 16) == 16 ? y22Var.o : (i4 & 32) == 32 ? vn0Var.a(y22Var.p) : null;
        if (a != null) {
            l0(a, g43Var);
        }
        if ((y22Var.j & 64) == 64) {
            c12 c12Var = y22Var.r;
            c12Var.getClass();
            pa3.i0(c12Var, hp1Var);
        }
        Iterator it = ((List) g43Var.o).iterator();
        while (it.hasNext()) {
            ((g61) ((gn1) it.next())).getClass();
            List<f12> list = y22Var.q;
            list.getClass();
            for (f12 f12Var : list) {
                f12Var.getClass();
                oc1Var.b.add(pa3.h0(f12Var, hp1Var));
            }
        }
        return oc1Var;
    }

    public static final void o(View view, Canvas canvas, wa waVar) {
        RectF rectF;
        hu huVar;
        canvas.getClass();
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        Drawable background = view.getBackground();
        fu fuVar = background instanceof fu ? (fu) background : null;
        if (fuVar == null) {
            canvas.clipRect(rect);
            if (waVar != null) {
                waVar.invoke();
                return;
            }
            return;
        }
        RectF rectF2 = new RectF();
        tw2 tw2Var = fuVar.q;
        if (tw2Var != null) {
            int layoutDirection = fuVar.getLayoutDirection();
            Context context = view.getContext();
            context.getClass();
            rectF = tw2Var.I(context, layoutDirection);
        } else {
            rectF = null;
        }
        rectF2.left = fuVar.getBounds().left + (rectF != null ? jo0.c0(rectF.left) : 0.0f);
        rectF2.top = fuVar.getBounds().top + (rectF != null ? jo0.c0(rectF.top) : 0.0f);
        rectF2.right = fuVar.getBounds().right - (rectF != null ? jo0.c0(rectF.right) : 0.0f);
        rectF2.bottom = fuVar.getBounds().bottom - (rectF != null ? jo0.c0(rectF.bottom) : 0.0f);
        oi oiVar = fuVar.r;
        if (oiVar == null || !oiVar.b()) {
            rectF2.offset(rect.left, rect.top);
            canvas.clipRect(rectF2);
            if (waVar != null) {
                waVar.invoke();
                return;
            }
            return;
        }
        oi oiVar2 = fuVar.r;
        if (oiVar2 != null) {
            int layoutDirection2 = fuVar.getLayoutDirection();
            Context context2 = view.getContext();
            context2.getClass();
            huVar = oiVar2.c(layoutDirection2, context2, jo0.b0(fuVar.getBounds().width()), jo0.b0(fuVar.getBounds().height()));
        } else {
            huVar = null;
        }
        Path path = new Path();
        path.addRoundRect(rectF2, new float[]{J(huVar != null ? Float.valueOf(jo0.c0(huVar.a.a)) : null, rectF != null ? Float.valueOf(jo0.c0(rectF.left)) : null), J(huVar != null ? Float.valueOf(jo0.c0(huVar.a.b)) : null, rectF != null ? Float.valueOf(jo0.c0(rectF.top)) : null), J(huVar != null ? Float.valueOf(jo0.c0(huVar.b.a)) : null, rectF != null ? Float.valueOf(jo0.c0(rectF.right)) : null), J(huVar != null ? Float.valueOf(jo0.c0(huVar.b.b)) : null, rectF != null ? Float.valueOf(jo0.c0(rectF.top)) : null), J(huVar != null ? Float.valueOf(jo0.c0(huVar.d.a)) : null, rectF != null ? Float.valueOf(jo0.c0(rectF.right)) : null), J(huVar != null ? Float.valueOf(jo0.c0(huVar.d.b)) : null, rectF != null ? Float.valueOf(jo0.c0(rectF.bottom)) : null), J(huVar != null ? Float.valueOf(jo0.c0(huVar.c.a)) : null, rectF != null ? Float.valueOf(jo0.c0(rectF.left)) : null), J(huVar != null ? Float.valueOf(jo0.c0(huVar.c.b)) : null, rectF != null ? Float.valueOf(jo0.c0(rectF.bottom)) : null)}, Path.Direction.CW);
        path.offset(rect.left, rect.top);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 28 || view.getWidth() <= 0 || view.getHeight() <= 0 || waVar == null) {
            canvas.clipPath(path);
            if (waVar != null) {
                waVar.invoke();
                return;
            }
            return;
        }
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, view.getWidth(), view.getHeight(), null);
        canvas.clipRect(0, 0, view.getWidth(), view.getHeight());
        waVar.invoke();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        if (i2 >= 28) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            paint.setColor(0);
            path.setFillType(Path.FillType.INVERSE_WINDING);
            canvas.drawPath(path, paint);
        } else {
            Paint paint2 = new Paint();
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            int saveLayer2 = canvas.saveLayer(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint2);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            paint.setXfermode(null);
            paint.setColor(-16777216);
            canvas.drawPath(path, paint);
            canvas.restoreToCount(saveLayer2);
        }
        canvas.restoreToCount(saveLayer);
    }

    public static lq o0(xo0 xo0Var) {
        xo0Var.getClass();
        return new lq(xo0Var.b(), xo0Var.a.f());
    }

    public static final String p(rn1 rn1Var, ls1 ls1Var) {
        rn1Var.getClass();
        ls1Var.getClass();
        k00 i2 = rn1Var.i();
        i2.getClass();
        gp1 name = rn1Var.getName();
        gp1 gp1Var = lu2.a;
        if (name == null || name.i) {
            name = lu2.c;
        }
        String c2 = name.c();
        if (i2 instanceof zv1) {
            xo0 xo0Var = ((aw1) ((zv1) i2)).l;
            if (xo0Var.a.c()) {
                return c2;
            }
            return gy2.A0(xo0Var.a.a, '.', '/') + '/' + c2;
        }
        rn1 rn1Var2 = i2 instanceof rn1 ? (rn1) i2 : null;
        if (rn1Var2 == null) {
            ya.m("Unexpected container: ", i2, " for ", rn1Var);
            return null;
        }
        return p(rn1Var2, ls1Var) + '$' + c2;
    }

    public static String p0(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static Uri q(Context context, String str) {
        oi2 oi2Var = oi2.a;
        context.getClass();
        str.getClass();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        gy2.B0(lowerCase, "-", "_");
        int a = oi2Var.a(context, str, "drawable");
        if (a != 0) {
            return Uri.parse("res:/" + a);
        }
        int a2 = oi2Var.a(context, str, "raw");
        if (a2 == 0) {
            return gy2.D0(str, "asset:/", false) ? Uri.parse("file:///android_asset/".concat(yx2.S0(str, "asset:/"))) : Uri.parse("file:///android_asset/".concat(str));
        }
        return Uri.parse("res:/" + a2);
    }

    public static zb3 r(d32 d32Var) {
        d32Var.getClass();
        if (d32Var.i.size() == 0) {
            return zb3.b;
        }
        List list = d32Var.i;
        list.getClass();
        return new zb3(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ea3 r0(ea3 ea3Var, ed1 ed1Var) {
        ea3Var.getClass();
        if (ea3Var instanceof x73) {
            return r0(((x73) ea3Var).L(), ed1Var);
        }
        if (ed1Var == null || ed1Var.equals(ea3Var)) {
            return ea3Var;
        }
        if (ea3Var instanceof ks2) {
            return new os2((ks2) ea3Var, ed1Var);
        }
        if (ea3Var instanceof wl0) {
            return new zl0((wl0) ea3Var, ed1Var);
        }
        ka1.a();
        return null;
    }

    public static void t() {
        Trace.endSection();
    }

    public static se u(View view) {
        fu x = x(view);
        se seVar = x.k;
        if (seVar != null) {
            return seVar;
        }
        Context context = view.getContext();
        context.getClass();
        se seVar2 = new se(context, x.r, x.q);
        view.setBackground(new fu(x.h, x.i, x.j, seVar2, x.l, x.m, x.n, x.o, x.p, x.q, x.r));
        return seVar2;
    }

    public static te v(View view) {
        fu x = x(view);
        te teVar = x.l;
        if (teVar != null) {
            return teVar;
        }
        Context context = view.getContext();
        context.getClass();
        te teVar2 = new te(context, x.r, x.q);
        view.setBackground(new fu(x.h, x.i, x.j, x.k, teVar2, x.m, x.n, x.o, x.p, x.q, x.r));
        return teVar2;
    }

    public static mi w(View view) {
        fu x = x(view);
        mi miVar = x.m;
        if (miVar != null) {
            return miVar;
        }
        Context context = view.getContext();
        context.getClass();
        mi miVar2 = new mi(context, new yt2(), x.r, x.q);
        view.setBackground(new fu(x.h, x.i, x.j, x.k, x.l, miVar2, x.n, x.o, x.p, x.q, x.r));
        return miVar2;
    }

    public static fu x(View view) {
        if (view.getBackground() instanceof fu) {
            Drawable background = view.getBackground();
            background.getClass();
            return (fu) background;
        }
        Context context = view.getContext();
        context.getClass();
        Drawable background2 = view.getBackground();
        zc0 zc0Var = zc0.h;
        fu fuVar = new fu(context, background2, zc0Var, null, null, null, null, zc0Var, null, null, null);
        view.setBackground(fuVar);
        return fuVar;
    }

    public static ev1 y(View view) {
        fu x = x(view);
        ev1 ev1Var = x.p;
        if (ev1Var != null) {
            return ev1Var;
        }
        oi oiVar = x.r;
        Context context = view.getContext();
        context.getClass();
        ev1 ev1Var2 = new ev1(context, oiVar);
        view.setBackground(new fu(x.h, x.i, x.j, x.k, x.l, x.m, x.n, x.o, ev1Var2, x.q, x.r));
        return ev1Var2;
    }

    public static c52 z(n42 n42Var) {
        c52 c52Var = null;
        for (ViewParent parent = n42Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof c52) {
                c52Var = (c52) parent;
                if (c52Var.E) {
                    return c52Var;
                }
            }
        }
        return c52Var;
    }

    public a2 L(x7 x7Var, Intent intent) {
        return null;
    }

    public abstract Object X(int i2, Intent intent);

    @Override // defpackage.vs2
    public float a(ViewGroup viewGroup, View view) {
        return view.getTranslationY();
    }

    public abstract String g();

    public abstract void q0(int i2);

    public abstract Intent s(x7 x7Var, Intent intent);

    public String toString() {
        switch (this.a) {
            case 16:
                return g();
            default:
                return super.toString();
        }
    }
}
