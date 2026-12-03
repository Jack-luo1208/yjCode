package expo.modules.kotlin.types;

import com.facebook.react.bridge.Dynamic;
import defpackage.a21;
import defpackage.g63;
import defpackage.i93;
import defpackage.ib0;
import defpackage.ka1;
import defpackage.l30;
import defpackage.lz0;
import defpackage.uw;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001¨\u0006\u0004"}, d2 = {"Lexpo/modules/kotlin/types/Either;", "", "FirstType", "SecondType", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class Either<FirstType, SecondType> {
    public final Object a;
    public final ArrayList b;
    public final List c;

    public Either(Object obj, ArrayList arrayList, List list) {
        this.a = obj;
        this.b = arrayList;
        this.c = list;
    }

    public final Object a(int i) {
        ArrayList arrayList = this.b;
        l30 l30Var = (l30) arrayList.get(i);
        if (l30Var instanceof uw) {
            return ((uw) l30Var).a;
        }
        lz0 lz0Var = lz0.a;
        boolean h = a21.h(l30Var, lz0Var);
        Object obj = this.a;
        List list = this.c;
        if (h) {
            throw new g63("Cannot cast '" + obj + "' to '" + list.get(i) + "'");
        }
        Object obj2 = null;
        if (!(l30Var instanceof i93)) {
            ka1.a();
            return null;
        }
        try {
            Object a = ((i93) l30Var).a();
            arrayList.set(i, new uw(a));
            return a;
        } catch (Throwable th) {
            arrayList.set(i, lz0Var);
            if (!(obj instanceof Dynamic)) {
                throw new g63("Cannot cast '" + obj + "' to '" + list.get(i) + "' - " + th.getMessage());
            }
            Dynamic dynamic = (Dynamic) obj;
            switch (ib0.a[dynamic.getType().ordinal()]) {
                case 1:
                    break;
                case 2:
                    obj2 = Boolean.valueOf(dynamic.asBoolean());
                    break;
                case 3:
                    obj2 = Double.valueOf(dynamic.asDouble());
                    break;
                case 4:
                    obj2 = dynamic.asString();
                    break;
                case BinaryTag.DOUBLE /* 5 */:
                    obj2 = dynamic.asArray();
                    break;
                case BinaryTag.LIST /* 6 */:
                    obj2 = dynamic.asMap();
                    break;
                default:
                    ka1.a();
                    return null;
            }
            throw new g63("Cannot cast '[" + obj + "] " + obj2 + "' to '" + list.get(i) + "' - " + th.getMessage());
        }
    }

    public final boolean b(int i) {
        ArrayList arrayList = this.b;
        l30 l30Var = (l30) arrayList.get(i);
        if (l30Var instanceof uw) {
            return true;
        }
        lz0 lz0Var = lz0.a;
        if (a21.h(l30Var, lz0Var)) {
            return false;
        }
        if (!(l30Var instanceof i93)) {
            ka1.a();
            return false;
        }
        try {
            arrayList.set(i, new uw(((i93) l30Var).a()));
            return true;
        } catch (Throwable unused) {
            arrayList.set(i, lz0Var);
            return false;
        }
    }
}
