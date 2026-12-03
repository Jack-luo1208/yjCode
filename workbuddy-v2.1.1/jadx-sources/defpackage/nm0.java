package defpackage;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.Build;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.font.FontFaceRecord;
import expo.modules.kotlin.exception.CodedException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nm0 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ om0 i;
    public final /* synthetic */ qf2 j;

    public /* synthetic */ nm0(om0 om0Var, qf2 qf2Var, int i) {
        this.h = i;
        this.i = om0Var;
        this.j = qf2Var;
    }

    public nm0(qf2 qf2Var, om0 om0Var) {
        this.h = 2;
        this.j = qf2Var;
        this.i = om0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        FontFamily build;
        Typeface.CustomFallbackBuilder systemFallback;
        Typeface build2;
        FontStyle style;
        int weight;
        FontStyle style2;
        int slant;
        FontStyle style3;
        int weight2;
        FontStyle style4;
        int slant2;
        FontStyle style5;
        int weight3;
        FontStyle style6;
        int slant3;
        int i2 = this.h;
        boolean z = true;
        int i3 = 0;
        om0 om0Var = this.i;
        qf2 qf2Var = this.j;
        switch (i2) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                String str = (String) objArr[0];
                om0.d(qf2Var, om0Var, str, om0Var.f(str, (String) objArr[1]));
                return Unit.INSTANCE;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj2 = objArr2[0];
                List list = (List) objArr2[1];
                String str2 = (String) obj2;
                if (list.isEmpty()) {
                    throw new CodedException(jv1.g("Could not load font family '", str2, "' because 'faces' is empty. Pass at least one face with a 'localUri' pointing to a font file."), null);
                }
                str2.getClass();
                Iterator it = list.iterator();
                do {
                    if (it.hasNext()) {
                        FontFaceRecord fontFaceRecord = (FontFaceRecord) it.next();
                        Integer weight4 = fontFaceRecord.getWeight();
                        i = weight4 != null ? weight4.intValue() : 400;
                        if (1 <= i) {
                        }
                        throw new CodedException(st2.m(jv1.h("Font face '", fontFaceRecord.getLocalUri(), "' for family '", str2, "' declares weight "), i, ", but weight must be between 1 and 1000. Set the 'weight' of this face to a value in that range."), null);
                    }
                    FontFaceRecord fontFaceRecord2 = (FontFaceRecord) us.i0(list);
                    if (list.size() == 1 && fontFaceRecord2.getWeight() == null && fontFaceRecord2.getStyle() == null) {
                        build2 = om0Var.f(str2, fontFaceRecord2.getLocalUri());
                    } else if (Build.VERSION.SDK_INT < 29) {
                        int i4 = Integer.MAX_VALUE;
                        int i5 = 0;
                        for (Object obj3 : list) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                vs.S();
                                throw null;
                            }
                            FontFaceRecord fontFaceRecord3 = (FontFaceRecord) obj3;
                            Integer weight5 = fontFaceRecord3.getWeight();
                            int abs = Math.abs((weight5 != null ? weight5.intValue() : 400) - 400);
                            boolean h = a21.h(fontFaceRecord3.getStyle(), "italic");
                            if (abs < i4 || (abs == i4 && z && !h)) {
                                i3 = i5;
                                z = h;
                                i4 = abs;
                            }
                            i5 = i6;
                        }
                        build2 = om0Var.f(str2, ((FontFaceRecord) list.get(i3)).getLocalUri());
                    } else {
                        ArrayList arrayList = new ArrayList(ws.T(list));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            String localUri = ((FontFaceRecord) it2.next()).getLocalUri();
                            ReactApplicationContext f = om0Var.b().b.f();
                            if (f == null) {
                                throw new bs(16);
                            }
                            arrayList.add(h10.P0(localUri, str2, f));
                        }
                        ArrayList M0 = us.M0(list, arrayList);
                        ArrayList arrayList2 = new ArrayList(ws.T(M0));
                        Iterator it3 = M0.iterator();
                        while (it3.hasNext()) {
                            Pair pair = (Pair) it3.next();
                            FontFaceRecord fontFaceRecord4 = (FontFaceRecord) pair.h;
                            try {
                                arrayList2.add(f00.k(fontFaceRecord4, (fn0) pair.i));
                            } catch (IOException e) {
                                throw new CodedException(st2.l("Could not read font face '", fontFaceRecord4.getLocalUri(), "' for family '", str2, "'. The file may be corrupted or in a format Android can't parse. Open it in a font editor to check it, or replace it with a valid .ttf or .otf file."), e);
                            }
                        }
                        ArrayList M02 = us.M0(list, arrayList2);
                        ArrayList arrayList3 = new ArrayList(ws.T(M02));
                        Iterator it4 = M02.iterator();
                        while (true) {
                            String str3 = "normal";
                            if (it4.hasNext()) {
                                Pair pair2 = (Pair) it4.next();
                                FontFaceRecord fontFaceRecord5 = (FontFaceRecord) pair2.h;
                                po1 po1Var = (po1) pair2.i;
                                String localUri2 = fontFaceRecord5.getLocalUri();
                                style5 = po1Var.a.getStyle();
                                weight3 = style5.getWeight();
                                Integer valueOf = Integer.valueOf(weight3);
                                style6 = po1Var.a.getStyle();
                                slant3 = style6.getSlant();
                                if (slant3 == 1) {
                                    str3 = "italic";
                                }
                                arrayList3.add(new FontFaceRecord(localUri2, valueOf, str3));
                            } else {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                Iterator it5 = arrayList3.iterator();
                                while (it5.hasNext()) {
                                    FontFaceRecord fontFaceRecord6 = (FontFaceRecord) it5.next();
                                    Integer weight6 = fontFaceRecord6.getWeight();
                                    int intValue = weight6 != null ? weight6.intValue() : i;
                                    boolean h2 = a21.h(fontFaceRecord6.getStyle(), "italic");
                                    Pair pair3 = new Pair(Integer.valueOf(intValue), Boolean.valueOf(h2));
                                    String str4 = (String) linkedHashMap.get(pair3);
                                    if (str4 != null) {
                                        String str5 = h2 ? "italic" : "normal";
                                        String localUri3 = fontFaceRecord6.getLocalUri();
                                        StringBuilder sb = new StringBuilder("Font family '");
                                        sb.append(str2);
                                        sb.append("' declares two faces with weight ");
                                        sb.append(intValue);
                                        sb.append(" and style '");
                                        sb.append(str5);
                                        sb.append("': '");
                                        sb.append(str4);
                                        sb.append("' and '");
                                        throw new CodedException(st2.o(sb, localUri3, "'. Give each face of a family a distinct weight or style so the correct file is selected at render time."), null);
                                    }
                                    linkedHashMap.put(pair3, fontFaceRecord6.getLocalUri());
                                    i = 400;
                                }
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it6 = arrayList2.iterator();
                                while (it6.hasNext()) {
                                    po1 po1Var2 = (po1) it6.next();
                                    Font font = po1Var2.a;
                                    style3 = font.getStyle();
                                    weight2 = style3.getWeight();
                                    Integer valueOf2 = Integer.valueOf(weight2);
                                    style4 = font.getStyle();
                                    slant2 = style4.getSlant();
                                    linkedHashSet.add(new Pair(valueOf2, Integer.valueOf(slant2)));
                                    arrayList4.add(po1Var2.a);
                                }
                                Iterator it7 = arrayList2.iterator();
                                while (it7.hasNext()) {
                                    Iterator it8 = ((po1) it7.next()).b.iterator();
                                    while (it8.hasNext()) {
                                        Font m = n90.m(it8.next());
                                        style = m.getStyle();
                                        weight = style.getWeight();
                                        Integer valueOf3 = Integer.valueOf(weight);
                                        style2 = m.getStyle();
                                        slant = style2.getSlant();
                                        if (linkedHashSet.add(new Pair(valueOf3, Integer.valueOf(slant)))) {
                                            arrayList4.add(m);
                                        }
                                    }
                                }
                                sa2.n();
                                FontFamily.Builder l = sa2.l(n90.m(arrayList4.get(0)));
                                Iterator it9 = us.e0(1, arrayList4).iterator();
                                while (it9.hasNext()) {
                                    try {
                                        l.addFont(n90.m(it9.next()));
                                    } catch (IllegalArgumentException e2) {
                                        throw new CodedException(jv1.g("expo-font couldn't build the font family '", str2, "' because of an internal error. Please report this at https://github.com/expo/expo/issues."), e2);
                                    }
                                }
                                build = l.build();
                                build.getClass();
                                systemFallback = sa2.y(build).setSystemFallback("sans-serif");
                                build2 = systemFallback.build();
                                build2.getClass();
                            }
                        }
                    }
                    om0.d(qf2Var, om0Var, str2, build2);
                    return Unit.INSTANCE;
                } while (i < 1001);
                throw new CodedException(st2.m(jv1.h("Font face '", fontFaceRecord.getLocalUri(), "' for family '", str2, "' declares weight "), i, ", but weight must be between 1 and 1000. Set the 'weight' of this face to a value in that range."), null);
            default:
                ((Object[]) obj).getClass();
                return om0.e(qf2Var, om0Var);
        }
    }
}
