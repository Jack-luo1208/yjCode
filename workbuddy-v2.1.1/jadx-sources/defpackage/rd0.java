package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.Enumerable;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rd0 extends gb0 {
    public final Class a;
    public final Enum[] b;
    public final ArrayList c;

    public rd0(Class cls) {
        this.a = cls;
        Object[] enumConstants = cls.getEnumConstants();
        if (enumConstants == null) {
            ya.i("Passed type is not an enum type");
            throw null;
        }
        Enum[] enumArr = (Enum[]) enumConstants;
        if (enumArr.length == 0) {
            ya.i("Passed enum type is empty");
            throw null;
        }
        this.b = enumArr;
        Field[] declaredFields = cls.getDeclaredFields();
        declaredFields.getClass();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (!Modifier.isStatic(field.getModifiers()) && !field.isSynthetic()) {
                arrayList.add(field);
            }
        }
        this.c = arrayList;
        if (Enumerable.class.isAssignableFrom(this.a)) {
            return;
        }
        ix.a.a(bi1.Error, "Enum '" + this.a.getSimpleName() + "' should inherit from " + ah2.a.b(Enumerable.class) + ".", null);
    }

    @Override // defpackage.n63
    public final ExpectedType b() {
        return new ExpectedType(qy.p, qy.l);
    }

    @Override // defpackage.ss1, defpackage.n63
    public final boolean c() {
        return false;
    }

    @Override // defpackage.gb0
    public final Object e(Object obj, xa xaVar, boolean z) {
        ArrayList arrayList = this.c;
        boolean isEmpty = arrayList.isEmpty();
        Enum[] enumArr = this.b;
        if (isEmpty) {
            return h((String) obj, enumArr);
        }
        if (arrayList.size() == 1) {
            return g(obj, enumArr, (Field) us.i0(arrayList));
        }
        throw new hi0(obj.getClass(), this.a);
    }

    @Override // defpackage.gb0
    public final Object f(Dynamic dynamic, xa xaVar, boolean z) {
        ArrayList arrayList = this.c;
        boolean isEmpty = arrayList.isEmpty();
        Enum[] enumArr = this.b;
        Class cls = String.class;
        if (isEmpty) {
            String asString = dynamic.asString();
            if (asString != null) {
                return h(asString, enumArr);
            }
            throw new DynamicCastException(jv1.g("Could not cast dynamic value to '", cls.getCanonicalName(), "'."), null);
        }
        if (arrayList.size() == 1) {
            return g(dynamic, enumArr, (Field) us.i0(arrayList));
        }
        ReadableType type = dynamic.getType();
        type.getClass();
        switch (nd2.a[type.ordinal()]) {
            case 1:
                cls = Object.class;
                break;
            case 2:
                cls = Boolean.TYPE;
                break;
            case 3:
                cls = Number.class;
                break;
            case 4:
                break;
            case BinaryTag.DOUBLE /* 5 */:
                cls = ReadableMap.class;
                break;
            case BinaryTag.LIST /* 6 */:
                cls = ReadableArray.class;
                break;
            default:
                ka1.a();
                return null;
        }
        throw new hi0(cls, this.a);
    }

    public final Enum g(Object obj, Enum[] enumArr, Field field) {
        Enum r4;
        field.setAccessible(true);
        Class<?> type = field.getType();
        type.getClass();
        Object asString = obj instanceof Dynamic ? type.equals(String.class) ? ((Dynamic) obj).asString() : Integer.valueOf(((Dynamic) obj).asInt()) : type.equals(String.class) ? (String) obj : obj instanceof Double ? Integer.valueOf((int) ((Number) obj).doubleValue()) : (Integer) obj;
        int length = enumArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                r4 = null;
                break;
            }
            r4 = enumArr[i];
            if (a21.h(field.get(r4), asString)) {
                break;
            }
            i++;
        }
        if (r4 != null) {
            return r4;
        }
        String simpleName = this.a.getSimpleName();
        String name = field.getName();
        StringBuilder sb = new StringBuilder("Couldn't convert '");
        sb.append(obj);
        sb.append("' to ");
        sb.append(simpleName);
        sb.append(" where ");
        ya.f(st2.o(sb, name, " is the enum parameter"));
        return null;
    }

    public final Enum h(String str, Enum[] enumArr) {
        Enum r3;
        int length = enumArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                r3 = null;
                break;
            }
            r3 = enumArr[i];
            if (a21.h(r3.name(), str)) {
                break;
            }
            i++;
        }
        if (r3 != null) {
            return r3;
        }
        throw new bs("'" + ((Object) str) + "' is not present in " + this.a.getSimpleName() + " enum, it must be one of: " + mc.u0(enumArr, ", ", null, null, new xp(3), 30), (Throwable) null);
    }
}
