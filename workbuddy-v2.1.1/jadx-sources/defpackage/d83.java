package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d83 extends jo0 {
    public static final Class i;
    public static final Constructor j;
    public static final Method k;
    public static final Method l;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        j = constructor;
        i = cls;
        k = method2;
        l = method;
    }

    public static boolean i0(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z) {
        try {
            return ((Boolean) k.invoke(obj, byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface j0(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) i, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) l.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // defpackage.jo0
    public final Typeface k(Context context, an0 an0Var, Resources resources, int i2) {
        Object obj;
        int i3;
        MappedByteBuffer mappedByteBuffer;
        FileInputStream fileInputStream;
        try {
            obj = j.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            for (bn0 bn0Var : an0Var.a) {
                int i4 = bn0Var.f;
                File t = fr0.t(context);
                if (t != null) {
                    try {
                        if (fr0.d(t, resources, i4)) {
                            try {
                                fileInputStream = new FileInputStream(t);
                            } catch (IOException unused2) {
                                mappedByteBuffer = null;
                            }
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                mappedByteBuffer = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                                i3 = (mappedByteBuffer != null && i0(obj, mappedByteBuffer, bn0Var.e, bn0Var.b, bn0Var.c)) ? i3 + 1 : 0;
                            } finally {
                            }
                        }
                    } finally {
                        t.delete();
                    }
                }
                mappedByteBuffer = null;
                if (mappedByteBuffer != null) {
                }
            }
            return j0(obj);
        }
        return null;
    }

    @Override // defpackage.jo0
    public final Typeface l(Context context, in0[] in0VarArr, int i2) {
        Object obj;
        try {
            obj = j.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            int i3 = 0;
            cs2 cs2Var = new cs2(0);
            int length = in0VarArr.length;
            while (true) {
                if (i3 < length) {
                    in0 in0Var = in0VarArr[i3];
                    Uri uri = in0Var.a;
                    ByteBuffer byteBuffer = (ByteBuffer) cs2Var.get(uri);
                    if (byteBuffer == null) {
                        byteBuffer = fr0.y(context, uri);
                        cs2Var.put(uri, byteBuffer);
                    }
                    if (byteBuffer == null || !i0(obj, byteBuffer, in0Var.b, in0Var.c, in0Var.d)) {
                        break;
                    }
                    i3++;
                } else {
                    Typeface j0 = j0(obj);
                    if (j0 != null) {
                        return Typeface.create(j0, i2);
                    }
                }
            }
        }
        return null;
    }
}
