package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class be3 extends a63 {
    public static be3 j;
    public final Application i;

    public be3(Application application) {
        this.i = application;
    }

    public final zd3 a(Class cls, Application application) {
        if (!y4.class.isAssignableFrom(cls)) {
            return super.b(cls);
        }
        try {
            zd3 zd3Var = (zd3) cls.getConstructor(Application.class).newInstance(application);
            zd3Var.getClass();
            return zd3Var;
        } catch (IllegalAccessException e) {
            w82.l(jv1.f("Cannot create an instance of ", cls), e);
            return null;
        } catch (InstantiationException e2) {
            w82.l(jv1.f("Cannot create an instance of ", cls), e2);
            return null;
        } catch (NoSuchMethodException e3) {
            w82.l(jv1.f("Cannot create an instance of ", cls), e3);
            return null;
        } catch (InvocationTargetException e4) {
            w82.l(jv1.f("Cannot create an instance of ", cls), e4);
            return null;
        }
    }

    @Override // defpackage.a63, defpackage.ce3
    public final zd3 b(Class cls) {
        Application application = this.i;
        if (application != null) {
            return a(cls, application);
        }
        w82.t("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    @Override // defpackage.ce3
    public final zd3 o(Class cls, ap1 ap1Var) {
        if (this.i != null) {
            return b(cls);
        }
        Application application = (Application) ((LinkedHashMap) ap1Var.h).get(nb0.t);
        if (application != null) {
            return a(cls, application);
        }
        if (!y4.class.isAssignableFrom(cls)) {
            return super.b(cls);
        }
        ya.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }
}
