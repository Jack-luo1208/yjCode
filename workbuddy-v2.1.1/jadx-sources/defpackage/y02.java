package defpackage;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.UIManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y02 extends l5 {
    public final yp1 e;
    public final LinkedHashMap g;
    public UIManager i;
    public int f = -1;
    public final JavaOnlyMap h = new JavaOnlyMap();

    public y02(ReadableMap readableMap, yp1 yp1Var) {
        this.e = yp1Var;
        ReadableMap map = readableMap.getMap("props");
        ReadableMapKeySetIterator keySetIterator = map != null ? map.keySetIterator() : null;
        this.g = new LinkedHashMap();
        while (keySetIterator != null && keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            this.g.put(nextKey, Integer.valueOf(map.getInt(nextKey)));
        }
    }

    @Override // defpackage.l5
    public final String c() {
        StringBuilder p = st2.p("PropsAnimatedNode[", this.d, "] connectedViewTag: ", this.f, " propNodeMapping: ");
        p.append(this.g);
        p.append(" propMap: ");
        p.append(this.h);
        return p.toString();
    }

    public final void e() {
        double d;
        if (this.f == -1) {
            return;
        }
        Iterator it = this.g.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            JavaOnlyMap javaOnlyMap = this.h;
            if (!hasNext) {
                UIManager uIManager = this.i;
                if (uIManager != null) {
                    uIManager.synchronouslyUpdateViewOnUIThread(this.f, javaOnlyMap);
                    return;
                }
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            l5 i = this.e.i(((Number) entry.getValue()).intValue());
            if (i != null) {
                if (i instanceof hy2) {
                    hy2 hy2Var = (hy2) i;
                    javaOnlyMap.getClass();
                    Object it2 = ((rj1) hy2Var.f.entrySet()).iterator();
                    while (((pj1) it2).hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((nj1) it2).next();
                        String str2 = (String) entry2.getKey();
                        l5 i2 = hy2Var.e.i(((Number) entry2.getValue()).intValue());
                        if (i2 == null) {
                            ya.i("Mapped style node does not exist");
                            return;
                        }
                        if (i2 instanceof z43) {
                            z43 z43Var = (z43) i2;
                            List list = z43Var.f;
                            int size = list.size();
                            ArrayList arrayList = new ArrayList(size);
                            for (int i3 = 0; i3 < size; i3++) {
                                y43 y43Var = (y43) list.get(i3);
                                if (y43Var instanceof w43) {
                                    l5 i4 = z43Var.e.i(((w43) y43Var).b);
                                    if (i4 == null) {
                                        ya.i("Mapped style node does not exist");
                                        return;
                                    } else {
                                        if (!(i4 instanceof sa3)) {
                                            ya.i(jv1.f("Unsupported type of node used as a transform child node ", i4.getClass()));
                                            return;
                                        }
                                        d = ((sa3) i4).f();
                                    }
                                } else {
                                    y43Var.getClass();
                                    d = ((x43) y43Var).b;
                                }
                                arrayList.add(JavaOnlyMap.INSTANCE.of(y43Var.a, Double.valueOf(d)));
                            }
                            javaOnlyMap.putArray("transform", JavaOnlyArray.INSTANCE.from(arrayList));
                        } else if (i2 instanceof sa3) {
                            sa3 sa3Var = (sa3) i2;
                            Object e = sa3Var.e();
                            if (e instanceof Integer) {
                                javaOnlyMap.putInt(str2, ((Number) e).intValue());
                            } else if (e instanceof String) {
                                javaOnlyMap.putString(str2, (String) e);
                            } else {
                                javaOnlyMap.putDouble(str2, sa3Var.f());
                            }
                        } else if (i2 instanceof ct) {
                            javaOnlyMap.putInt(str2, ((ct) i2).e());
                        } else {
                            if (!(i2 instanceof mt1)) {
                                ya.i(jv1.f("Unsupported type of node used in property node ", i2.getClass()));
                                return;
                            }
                            ((mt1) i2).e(str2, javaOnlyMap);
                        }
                    }
                } else if (i instanceof sa3) {
                    sa3 sa3Var2 = (sa3) i;
                    Object e2 = sa3Var2.e();
                    if (e2 instanceof Integer) {
                        javaOnlyMap.putInt(str, ((Number) e2).intValue());
                    } else if (e2 instanceof String) {
                        javaOnlyMap.putString(str, (String) e2);
                    } else {
                        javaOnlyMap.putDouble(str, sa3Var2.f());
                    }
                } else if (i instanceof ct) {
                    javaOnlyMap.putInt(str, ((ct) i).e());
                } else {
                    if (!(i instanceof mt1)) {
                        ya.i(jv1.f("Unsupported type of node used in property node ", i.getClass()));
                        return;
                    }
                    ((mt1) i).e(str, javaOnlyMap);
                }
            }
        }
    }
}
