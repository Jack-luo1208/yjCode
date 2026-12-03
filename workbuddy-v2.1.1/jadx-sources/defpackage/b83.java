package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class b83 {
    public static final jo0 a;
    public static final wi1 b;
    public static Paint c;

    static {
        Trace.beginSection(f00.p0("TypefaceCompat static init"));
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            a = new h83();
        } else if (i >= 29) {
            a = new g83();
        } else if (i >= 28) {
            a = new f83();
        } else if (i >= 26) {
            a = new e83();
        } else {
            Method method = d83.k;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                a = new d83();
            } else {
                a = new c83();
            }
        }
        b = new wi1(16);
        c = null;
        Trace.endSection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface a(Context context, zm0 zm0Var, Resources resources, int i, String str, int i2, int i3, zk2 zk2Var, boolean z) {
        Typeface k;
        Typeface build;
        Font.Builder fontVariationSettings;
        Font build2;
        FontFamily build3;
        int i4 = 16;
        int i5 = -3;
        if (zm0Var instanceof cn0) {
            cn0 cn0Var = (cn0) zm0Var;
            String str2 = cn0Var.d;
            k = null;
            int i6 = 1;
            boolean z2 = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            if (TextUtils.isEmpty(str2) || (build = c(str2)) == null) {
                ArrayList arrayList = cn0Var.a;
                if (arrayList.size() == 1) {
                    build = c(((sm0) arrayList.get(0)).e);
                } else {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i7 = 0;
                        while (true) {
                            if (i7 >= arrayList.size()) {
                                Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= arrayList.size()) {
                                        break;
                                    }
                                    sm0 sm0Var = (sm0) arrayList.get(i8);
                                    if (i8 == arrayList.size() - 1 && TextUtils.isEmpty(sm0Var.f)) {
                                        customFallbackBuilder.setSystemFallback(sm0Var.e);
                                        break;
                                    }
                                    String str3 = sm0Var.e;
                                    String str4 = sm0Var.f;
                                    Font d = d(c(str3));
                                    if (d == null) {
                                        Log.w("TypefaceCompat", "Unable identify the primary font for " + sm0Var.e + ". Falling back to provider font.");
                                        break;
                                    }
                                    if (TextUtils.isEmpty(str4)) {
                                        build3 = sa2.z(d).build();
                                    } else {
                                        try {
                                            sa2.n();
                                            sa2.A();
                                            fontVariationSettings = ek2.d(d).setFontVariationSettings(str4);
                                            build2 = fontVariationSettings.build();
                                            build3 = sa2.l(build2).build();
                                        } catch (IOException unused) {
                                            Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                        }
                                    }
                                    if (customFallbackBuilder == null) {
                                        customFallbackBuilder = sa2.f(build3);
                                    } else {
                                        customFallbackBuilder.addCustomFallback(build3);
                                    }
                                    i8++;
                                }
                                build = customFallbackBuilder.build();
                            } else {
                                if (c(((sm0) arrayList.get(i7)).e) == null) {
                                    break;
                                }
                                i7++;
                            }
                        }
                    }
                    build = null;
                }
            }
            if (build != null) {
                if (zk2Var != null) {
                    new Handler(Looper.getMainLooper()).post(new z7(zk2Var, i4, build));
                }
                b.j(b(resources, i, str, i2, i3), build);
                return build;
            }
            Object[] objArr6 = !z ? zk2Var != null : cn0Var.c != 0;
            int i9 = z ? cn0Var.b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            uz1 uz1Var = new uz1(24, z2);
            uz1Var.i = zk2Var;
            ArrayList arrayList2 = cn0Var.a;
            ch chVar = new ch(handler, 3);
            m9 m9Var = new m9(uz1Var, chVar, 17, objArr5 == true ? 1 : 0);
            int i10 = 6;
            if (objArr6 != true) {
                String a2 = ym0.a(i3, arrayList2);
                Typeface typeface = (Typeface) ym0.a.f(a2);
                if (typeface != null) {
                    chVar.execute(new u(uz1Var, typeface, i10, objArr2 == true ? 1 : 0));
                    k = typeface;
                } else {
                    wm0 wm0Var = new wm0(objArr == true ? 1 : 0, m9Var);
                    synchronized (ym0.c) {
                        try {
                            cs2 cs2Var = ym0.d;
                            ArrayList arrayList3 = (ArrayList) cs2Var.get(a2);
                            if (arrayList3 != null) {
                                arrayList3.add(wm0Var);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(wm0Var);
                                cs2Var.put(a2, arrayList4);
                                vm0 vm0Var = new vm0(a2, context, arrayList2, i3, 1);
                                ThreadPoolExecutor threadPoolExecutor = ym0.b;
                                wm0 wm0Var2 = new wm0(i6, a2);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                uu0 uu0Var = new uu0();
                                uu0Var.i = vm0Var;
                                uu0Var.j = wm0Var2;
                                uu0Var.k = handler2;
                                threadPoolExecutor.execute(uu0Var);
                            }
                        } finally {
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    ya.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                sm0 sm0Var2 = (sm0) arrayList2.get(0);
                wi1 wi1Var = ym0.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj = new Object[]{sm0Var2}[0];
                Objects.requireNonNull(obj);
                arrayList5.add(obj);
                String a3 = ym0.a(i3, Collections.unmodifiableList(arrayList5));
                Typeface typeface2 = (Typeface) ym0.a.f(a3);
                if (typeface2 != null) {
                    chVar.execute(new u(uz1Var, typeface2, i10, objArr4 == true ? 1 : 0));
                    k = typeface2;
                } else if (i9 == -1) {
                    Object[] objArr7 = {sm0Var2};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj2 = objArr7[0];
                    Objects.requireNonNull(obj2);
                    arrayList6.add(obj2);
                    xm0 b2 = ym0.b(a3, context, Collections.unmodifiableList(arrayList6), i3);
                    m9Var.F(b2);
                    k = b2.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    xm0 xm0Var = (xm0) ym0.b.submit(new vm0(a3, context, sm0Var2, i3, 0)).get(i9, TimeUnit.MILLISECONDS);
                                    m9Var.F(xm0Var);
                                    k = xm0Var.a;
                                } catch (TimeoutException unused2) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (InterruptedException unused3) {
                        ((ch) m9Var.j).execute(new sm(i5, (int) (objArr3 == true ? 1 : 0), m9Var.i));
                    }
                }
            }
        } else {
            k = a.k(context, (an0) zm0Var, resources, i3);
            if (zk2Var != null) {
                if (k != null) {
                    new Handler(Looper.getMainLooper()).post(new z7(zk2Var, i4, k));
                } else {
                    zk2Var.c(-3);
                }
            }
        }
        if (k != null) {
            b.j(b(resources, i, str, i2, i3), k);
        }
        return k;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface create = Typeface.create(str, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create != null && !create.equals(create2)) {
                return create;
            }
        }
        return null;
    }

    public static Font d(Typeface typeface) {
        PositionedGlyphs shapeTextRun;
        int glyphCount;
        Font font;
        if (c == null) {
            c = new Paint();
        }
        c.setTextSize(10.0f);
        c.setTypeface(typeface);
        shapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, c);
        glyphCount = shapeTextRun.glyphCount();
        if (glyphCount == 0) {
            return null;
        }
        font = shapeTextRun.getFont(0);
        return font;
    }
}
