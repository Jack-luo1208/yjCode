package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class nt1 {
    public final p63 a;
    public tm c;
    public final s5 b = new s5(14);
    public final LinkedHashMap d = new LinkedHashMap();
    public final LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final LinkedHashMap g = new LinkedHashMap();
    public final LinkedHashMap h = new LinkedHashMap();
    public final LinkedHashMap i = new LinkedHashMap();
    public final ArrayList j = new ArrayList();

    public nt1(p63 p63Var) {
        this.a = p63Var;
    }

    public final cd a(String str) {
        cd cdVar = new cd(str, this.a);
        this.g.put(str, cdVar);
        return cdVar;
    }

    public final void b(String... strArr) {
        List asList = Arrays.asList(strArr);
        asList.getClass();
        this.c = new tm(1, (String[]) asList.toArray(new String[0]));
    }

    public final ot1 c() {
        LinkedHashMap linkedHashMap;
        Object cj2Var;
        gd gdVar;
        ji jiVar;
        nd0 nd0Var = bf0.l;
        nd0Var.getClass();
        int i = 0;
        e0 e0Var = new e0(0, nd0Var);
        while (true) {
            boolean hasNext = e0Var.hasNext();
            linkedHashMap = this.f;
            if (!hasNext) {
                break;
            }
            bf0 bf0Var = (bf0) e0Var.next();
            if (!linkedHashMap.containsKey(bf0Var.h)) {
                String str = bf0Var.h;
                if (String.class.equals(h02.class)) {
                    gdVar = new gd(str, new d7[0], new sl(this, 2, bf0Var), i);
                } else {
                    Map map = h7.a;
                    d7 d7Var = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
                    if (d7Var == null) {
                        try {
                            cj2Var = new r63(wu1.P(wv1.i), vj0.K);
                        } catch (Throwable th) {
                            cj2Var = new cj2(th);
                        }
                        r63 r63Var = (r63) (cj2Var instanceof cj2 ? null : cj2Var);
                        if (r63Var == null) {
                            r63Var = bq1.Q(ah2.d(String.class));
                        }
                        d7Var = new d7(this.a, r63Var);
                    }
                    d7[] d7VarArr = {d7Var};
                    w0 w0Var = new w0(this, 9, bf0Var);
                    if (Unit.class.equals(Integer.TYPE)) {
                        jiVar = new ji(str, d7VarArr, w0Var, false, 3);
                    } else if (Unit.class.equals(Boolean.TYPE)) {
                        jiVar = new ji(str, d7VarArr, w0Var, false, 0);
                    } else if (Unit.class.equals(Double.TYPE)) {
                        jiVar = new ji(str, d7VarArr, w0Var, false, 1);
                    } else if (Unit.class.equals(Float.TYPE)) {
                        jiVar = new ji(str, d7VarArr, w0Var, false, 2);
                    } else if (Unit.class.equals(String.class)) {
                        jiVar = new ji(str, d7VarArr, w0Var, false, 4);
                    } else {
                        gdVar = new gd(str, d7VarArr, w0Var, 1);
                    }
                    gdVar = jiVar;
                }
                linkedHashMap.put(str, gdVar);
            }
        }
        LinkedHashMap linkedHashMap2 = this.g;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(uj1.j0(linkedHashMap2.size()));
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            Object key = entry.getKey();
            bz2 bz2Var = ((cd) entry.getValue()).c;
            if (bz2Var == null) {
                ya.i("Required value was null.");
                return null;
            }
            linkedHashMap3.put(key, bz2Var);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(tj1.p0(linkedHashMap, linkedHashMap3));
        LinkedHashMap linkedHashMap5 = this.e;
        LinkedHashMap linkedHashMap6 = new LinkedHashMap(uj1.j0(linkedHashMap5.size()));
        Iterator it = linkedHashMap5.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            entry2.getKey();
            entry2.getValue().getClass();
            ya.a();
            return null;
        }
        LinkedHashMap p0 = tj1.p0(this.d, linkedHashMap6);
        tm tmVar = this.c;
        LinkedHashMap linkedHashMap7 = this.h;
        LinkedHashMap linkedHashMap8 = new LinkedHashMap(uj1.j0(linkedHashMap7.size()));
        for (Map.Entry entry3 : linkedHashMap7.entrySet()) {
            Object key2 = entry3.getKey();
            p02 p02Var = (p02) entry3.getValue();
            linkedHashMap8.put(key2, new o02(p02Var.a, p02Var.b, p02Var.c));
        }
        LinkedHashMap linkedHashMap9 = this.i;
        LinkedHashMap linkedHashMap10 = new LinkedHashMap(uj1.j0(linkedHashMap9.size()));
        for (Map.Entry entry4 : linkedHashMap9.entrySet()) {
            Object key3 = entry4.getKey();
            av avVar = (av) entry4.getValue();
            String str2 = avVar.a;
            jr0 jr0Var = avVar.b;
            if (jr0Var == null) {
                ya.f(jv1.g("The constant '", str2, "' doesn't have getter."));
                return null;
            }
            linkedHashMap10.put(key3, new zu(str2, jr0Var));
        }
        return new ot1(this.b, p0, linkedHashMap4, tmVar, linkedHashMap8, linkedHashMap10);
    }

    public final LinkedHashMap d() {
        return this.f;
    }

    public final LinkedHashMap e() {
        return this.i;
    }

    public final p63 f() {
        return this.a;
    }

    public final LinkedHashMap g() {
        return this.h;
    }

    public final LinkedHashMap h() {
        return this.d;
    }
}
