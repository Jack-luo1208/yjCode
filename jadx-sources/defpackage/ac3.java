package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ac3 {
    public final fc a;
    public final fc b;
    public final fc c;

    public ac3(fc fcVar, fc fcVar2, fc fcVar3) {
        this.a = fcVar;
        this.b = fcVar2;
        this.c = fcVar3;
    }

    public abstract bc3 a();

    public final Class b(Class cls) {
        String name = cls.getName();
        fc fcVar = this.c;
        Class cls2 = (Class) fcVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        fcVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        fc fcVar = this.a;
        Method method = (Method) fcVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, ac3.class.getClassLoader()).getDeclaredMethod("read", ac3.class);
        fcVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        fc fcVar = this.b;
        Method method = (Method) fcVar.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, ac3.class);
        fcVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((bc3) this).e.readParcelable(bc3.class.getClassLoader());
    }

    public final cc3 g() {
        String readString = ((bc3) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (cc3) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            w82.l("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            w82.l("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            w82.l("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            w82.l("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void h(int i);

    public final void i(cc3 cc3Var) {
        if (cc3Var == null) {
            ((bc3) this).e.writeString(null);
            return;
        }
        try {
            ((bc3) this).e.writeString(b(cc3Var.getClass()).getName());
            bc3 a = a();
            try {
                d(cc3Var.getClass()).invoke(null, cc3Var, a);
                Parcel parcel = a.e;
                int i = a.i;
                if (i >= 0) {
                    int i2 = a.d.get(i);
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(dataPosition - i2);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e) {
                w82.l("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                w82.l("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                w82.l("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                w82.l("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            w82.l(cc3Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
