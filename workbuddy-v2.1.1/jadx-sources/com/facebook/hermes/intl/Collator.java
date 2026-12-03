package com.facebook.hermes.intl;

import android.icu.text.RuleBasedCollator;
import defpackage.aq1;
import defpackage.ax0;
import defpackage.bq1;
import defpackage.bx0;
import defpackage.jh1;
import defpackage.l93;
import defpackage.m93;
import defpackage.oc0;
import defpackage.tx2;
import defpackage.u21;
import defpackage.v21;
import defpackage.wu1;
import defpackage.zw0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class Collator {
    public final bx0 a;
    public final ax0 b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final zw0 f;
    public final jh1 g;
    public final jh1 h;
    public final oc0 i;

    public Collator(List<String> list, Map<String, Object> map) {
        this.d = "default";
        oc0 oc0Var = new oc0(27);
        oc0Var.i = null;
        this.i = oc0Var;
        this.a = (bx0) tx2.V(bx0.class, (String) tx2.b(map, "usage", 2, bq1.e, "sort"));
        HashMap hashMap = new HashMap();
        hashMap.put("localeMatcher", tx2.b(map, "localeMatcher", 2, bq1.b, "best fit"));
        v21 v21Var = aq1.j;
        Object b = tx2.b(map, "numeric", 1, v21Var, v21Var);
        hashMap.put("kn", b instanceof v21 ? b : String.valueOf(((Boolean) b).booleanValue()));
        hashMap.put("kf", tx2.b(map, "caseFirst", 2, bq1.d, v21Var));
        HashMap M = wu1.M(list, hashMap, Arrays.asList("co", "kf", "kn"));
        jh1 jh1Var = (jh1) M.get("locale");
        this.g = jh1Var;
        jh1Var.a();
        this.h = new jh1(jh1Var.a);
        Object e = aq1.e("co", M);
        this.d = (String) (e instanceof u21 ? "default" : e);
        Object e2 = aq1.e("kn", M);
        if (e2 instanceof u21) {
            this.e = false;
        } else {
            this.e = Boolean.parseBoolean((String) e2);
        }
        String e3 = aq1.e("kf", M);
        this.f = (zw0) tx2.V(zw0.class, (String) (e3 instanceof u21 ? "false" : e3));
        if (this.a == bx0.i) {
            jh1 jh1Var2 = this.g;
            jh1Var2.a();
            l93 l93Var = m93.a;
            String str = l93Var.containsKey("collation") ? (String) l93Var.get("collation") : "collation";
            ArrayList arrayList = new ArrayList();
            String keywordValue = jh1Var2.a.getKeywordValue(str);
            if (keywordValue != null && !keywordValue.isEmpty()) {
                Collections.addAll(arrayList, keywordValue.split("-|_"));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(m93.b((String) it.next()));
            }
            arrayList2.add(m93.b("search"));
            this.g.c("co", arrayList2);
        }
        Object b2 = tx2.b(map, "sensitivity", 2, bq1.c, v21Var);
        if (!(b2 instanceof v21)) {
            this.b = (ax0) tx2.V(ax0.class, (String) b2);
        } else if (this.a == bx0.h) {
            this.b = ax0.k;
        } else {
            this.b = ax0.l;
        }
        this.c = ((Boolean) tx2.b(map, "ignorePunctuation", 1, v21Var, Boolean.FALSE)).booleanValue();
        oc0 oc0Var2 = this.i;
        jh1 jh1Var3 = this.g;
        jh1Var3.a();
        RuleBasedCollator ruleBasedCollator = (RuleBasedCollator) android.icu.text.Collator.getInstance(jh1Var3.a);
        oc0Var2.i = ruleBasedCollator;
        ruleBasedCollator.setDecomposition(17);
        if (this.e) {
            ((RuleBasedCollator) oc0Var2.i).setNumericCollation(true);
        }
        int ordinal = this.f.ordinal();
        RuleBasedCollator ruleBasedCollator2 = (RuleBasedCollator) oc0Var2.i;
        if (ordinal == 0) {
            ruleBasedCollator2.setUpperCaseFirst(true);
        } else if (ordinal != 1) {
            ruleBasedCollator2.setCaseFirstDefault();
        } else {
            ruleBasedCollator2.setLowerCaseFirst(true);
        }
        int ordinal2 = this.b.ordinal();
        if (ordinal2 == 0) {
            ((RuleBasedCollator) oc0Var2.i).setStrength(0);
        } else if (ordinal2 == 1) {
            ((RuleBasedCollator) oc0Var2.i).setStrength(1);
        } else if (ordinal2 == 2) {
            ((RuleBasedCollator) oc0Var2.i).setStrength(0);
            ((RuleBasedCollator) oc0Var2.i).setCaseLevel(true);
        } else if (ordinal2 == 3) {
            ((RuleBasedCollator) oc0Var2.i).setStrength(2);
        }
        if (this.c) {
            ((RuleBasedCollator) oc0Var2.i).setAlternateHandlingShifted(true);
        }
    }

    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        return ((String) tx2.b(map, "localeMatcher", 2, bq1.b, "best fit")).equals("best fit") ? Arrays.asList(aq1.k((String[]) list.toArray(new String[list.size()]))) : Arrays.asList(aq1.N((String[]) list.toArray(new String[list.size()])));
    }

    public double compare(String str, String str2) {
        return ((RuleBasedCollator) this.i.i).compare(str, str2);
    }

    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        jh1 jh1Var = this.h;
        jh1Var.a();
        linkedHashMap.put("locale", jh1Var.a.toLanguageTag().replace("-kn-true", "-kn"));
        linkedHashMap.put("usage", this.a.toString());
        ax0 ax0Var = this.b;
        ax0 ax0Var2 = ax0.l;
        if (ax0Var == ax0Var2) {
            oc0 oc0Var = this.i;
            RuleBasedCollator ruleBasedCollator = (RuleBasedCollator) oc0Var.i;
            if (ruleBasedCollator != null) {
                int strength = ruleBasedCollator.getStrength();
                ax0Var2 = strength == 0 ? ((RuleBasedCollator) oc0Var.i).isCaseLevel() ? ax0.j : ax0.h : strength == 1 ? ax0.i : ax0.k;
            }
            linkedHashMap.put("sensitivity", ax0Var2.toString());
        } else {
            linkedHashMap.put("sensitivity", ax0Var.toString());
        }
        linkedHashMap.put("ignorePunctuation", Boolean.valueOf(this.c));
        linkedHashMap.put("collation", this.d);
        linkedHashMap.put("numeric", Boolean.valueOf(this.e));
        linkedHashMap.put("caseFirst", this.f.toString());
        return linkedHashMap;
    }
}
