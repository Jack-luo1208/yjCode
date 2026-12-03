package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c9 implements e6, o6 {
    public final /* synthetic */ int h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;

    public c9() {
        this.h = 0;
        this.i = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        this.j = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.k = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
        this.l = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        this.m = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.n = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }

    public c9(n13 n13Var) {
        this.h = 2;
        n13Var.getClass();
        this.n = n13Var;
        this.m = aw0.a;
    }

    public c9(sw0 sw0Var, String str, xu0 xu0Var, zh2 zh2Var, Map map) {
        this.h = 3;
        sw0Var.getClass();
        str.getClass();
        this.j = sw0Var;
        this.k = str;
        this.l = xu0Var;
        this.m = zh2Var;
        this.n = map;
    }

    public c9(wn1 wn1Var, l lVar, sh1 sh1Var, fg2 fg2Var) {
        this.h = 1;
        this.h = 1;
        this.i = fg2Var;
        this.j = sh1Var.b(new j(0, this));
        this.k = wn1Var;
        this.l = lVar;
        this.m = new m9(wn1Var, lVar);
        this.n = kn1.g;
    }

    public static boolean a(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList h(Context context, int i) {
        int c = u23.c(context, R.attr.colorControlHighlight);
        int b = u23.b(context, R.attr.colorButtonNormal);
        int[] iArr = u23.b;
        int[] iArr2 = u23.d;
        int c2 = ot.c(c, i);
        return new ColorStateList(new int[][]{iArr, iArr2, u23.c, u23.f}, new int[]{b, c2, ot.c(c, i), i});
    }

    public static /* synthetic */ List k(c9 c9Var, h32 h32Var, ul1 ul1Var, Boolean bool, boolean z, int i) {
        boolean z2 = (i & 4) == 0;
        if ((i & 16) != 0) {
            bool = null;
        }
        return c9Var.i(h32Var, ul1Var, z2, false, bool, (i & 32) != 0 ? false : z);
    }

    public static ul1 l(j0 j0Var, hp1 hp1Var, vn0 vn0Var, int i, boolean z) {
        j0Var.getClass();
        hp1Var.getClass();
        if (i == 0) {
            throw null;
        }
        if (j0Var instanceof l12) {
            pg0 pg0Var = c71.a;
            f61 a = c71.a((l12) j0Var, hp1Var, vn0Var);
            if (a != null) {
                return wu1.u(a);
            }
        } else if (j0Var instanceof y12) {
            pg0 pg0Var2 = c71.a;
            f61 c = c71.c((y12) j0Var, hp1Var, vn0Var);
            if (c != null) {
                return wu1.u(c);
            }
        } else if (j0Var instanceof g22) {
            it0 it0Var = b71.d;
            it0Var.getClass();
            v61 v61Var = (v61) zk2.m((gt0) j0Var, it0Var);
            if (v61Var != null) {
                int x = st2.x(i);
                if (x == 1) {
                    return wu1.z((g22) j0Var, hp1Var, vn0Var, true, true, z);
                }
                if (x != 2) {
                    if (x != 3 || (v61Var.i & 8) != 8) {
                        return null;
                    }
                    t61 t61Var = v61Var.m;
                    t61Var.getClass();
                    return new ul1(hp1Var.getString(t61Var.j).concat(hp1Var.getString(t61Var.k)));
                }
                if (v61Var.i()) {
                    t61 t61Var2 = v61Var.l;
                    t61Var2.getClass();
                    return new ul1(hp1Var.getString(t61Var2.j).concat(hp1Var.getString(t61Var2.k)));
                }
            }
        }
        return null;
    }

    public static LayerDrawable m(qi2 qi2Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable c = qi2Var.c(context, R.drawable.abc_star_black_48dp);
        Drawable c2 = qi2Var.c(context, R.drawable.abc_star_half_black_48dp);
        if ((c instanceof BitmapDrawable) && c.getIntrinsicWidth() == dimensionPixelSize && c.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) c;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            c.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((c2 instanceof BitmapDrawable) && c2.getIntrinsicWidth() == dimensionPixelSize && c2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) c2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            c2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void y(Drawable drawable, int i, PorterDuff.Mode mode) {
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = d9.b;
        }
        mutate.setColorFilter(d9.c(i, mode));
    }

    @Override // defpackage.o6
    public List b(h32 h32Var, j0 j0Var, int i) {
        j0Var.getClass();
        if (i == 0) {
            throw null;
        }
        if (i == 2) {
            return w(h32Var, (g22) j0Var, m.h);
        }
        ul1 l = l(j0Var, h32Var.a, h32Var.b, i, false);
        return l == null ? zc0.h : k(this, h32Var, l, null, false, 60);
    }

    @Override // defpackage.e6
    public Object c(h32 h32Var, g22 g22Var, ed1 ed1Var) {
        g22Var.getClass();
        return v(h32Var, g22Var, 3, ed1Var, k.i);
    }

    @Override // defpackage.o6
    public List d(h32 h32Var, g22 g22Var) {
        g22Var.getClass();
        return w(h32Var, g22Var, m.i);
    }

    @Override // defpackage.o6
    public List e(h32 h32Var, g22 g22Var) {
        g22Var.getClass();
        return w(h32Var, g22Var, m.j);
    }

    @Override // defpackage.o6
    public List f(h32 h32Var, j0 j0Var, int i) {
        j0Var.getClass();
        if (i == 0) {
            throw null;
        }
        ul1 l = l(j0Var, h32Var.a, h32Var.b, i, false);
        return l != null ? k(this, h32Var, new ul1(l.a.concat("@0")), null, false, 60) : zc0.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if ((r11 & 64) == 64) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0035, code lost:
    
        if ((r11 & 64) == 64) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0049, code lost:
    
        if (r11.h != false) goto L13;
     */
    @Override // defpackage.o6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List g(defpackage.h32 r10, defpackage.j0 r11, int r12, int r13, defpackage.y22 r14) {
        /*
            r9 = this;
            r11.getClass()
            if (r12 == 0) goto L8c
            hp1 r14 = r10.a
            vn0 r0 = r10.b
            r1 = 0
            ul1 r12 = l(r11, r14, r0, r12, r1)
            if (r12 == 0) goto L89
            boolean r14 = r11 instanceof defpackage.y12
            r0 = 32
            r2 = 64
            r3 = 1
            if (r14 == 0) goto L27
            y12 r11 = (defpackage.y12) r11
            int r11 = r11.j
            r14 = r11 & 32
            if (r14 != r0) goto L22
            goto L25
        L22:
            r11 = r11 & r2
            if (r11 != r2) goto L4c
        L25:
            r1 = r3
            goto L4c
        L27:
            boolean r14 = r11 instanceof defpackage.g22
            if (r14 == 0) goto L38
            g22 r11 = (defpackage.g22) r11
            int r11 = r11.j
            r14 = r11 & 32
            if (r14 != r0) goto L34
            goto L37
        L34:
            r11 = r11 & r2
            if (r11 != r2) goto L4c
        L37:
            goto L25
        L38:
            boolean r14 = r11 instanceof defpackage.l12
            if (r14 == 0) goto L71
            r11 = r10
            f32 r11 = (defpackage.f32) r11
            h12 r14 = r11.g
            h12 r0 = defpackage.h12.ENUM_CLASS
            if (r14 != r0) goto L47
            r1 = 2
            goto L4c
        L47:
            boolean r11 = r11.h
            if (r11 == 0) goto L4c
            goto L25
        L4c:
            int r13 = r13 + r1
            ul1 r5 = new ul1
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = r12.a
            r11.append(r12)
            r11.append(r2)
            r11.append(r13)
            java.lang.String r11 = r11.toString()
            r5.<init>(r11)
            r7 = 0
            r8 = 60
            r6 = 0
            r3 = r9
            r4 = r10
            java.util.List r9 = k(r3, r4, r5, r6, r7, r8)
            return r9
        L71:
            java.lang.UnsupportedOperationException r9 = new java.lang.UnsupportedOperationException
            java.lang.Class r10 = r11.getClass()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Unsupported message: "
            r11.<init>(r12)
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r9.<init>(r10)
            throw r9
        L89:
            zc0 r9 = defpackage.zc0.h
            return r9
        L8c:
            r9 = 0
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c9.g(h32, j0, int, int, y22):java.util.List");
    }

    public List i(h32 h32Var, ul1 ul1Var, boolean z, boolean z2, Boolean bool, boolean z3) {
        List list;
        wg2 A = bq1.A(h32Var, z, z2, bool, z3, (fg2) this.i, (kn1) this.n);
        if (A == null) {
            if (h32Var instanceof f32) {
                xt2 xt2Var = ((f32) h32Var).c;
                bd1 bd1Var = xt2Var instanceof bd1 ? (bd1) xt2Var : null;
                if (bd1Var != null) {
                    A = bd1Var.h;
                }
            }
            A = null;
        }
        return (A == null || (list = (List) ((x6) ((nh1) this.j).invoke(A)).a.get(ul1Var)) == null) ? zc0.h : list;
    }

    @Override // defpackage.o6
    public ArrayList j(q22 q22Var, hp1 hp1Var) {
        q22Var.getClass();
        hp1Var.getClass();
        Object k = q22Var.k(b71.f);
        k.getClass();
        Iterable<f12> iterable = (Iterable) k;
        ArrayList arrayList = new ArrayList(ws.T(iterable));
        for (f12 f12Var : iterable) {
            f12Var.getClass();
            arrayList.add(((m9) this.m).t(f12Var, hp1Var));
        }
        return arrayList;
    }

    public ColorStateList n(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return ij.r(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return ij.r(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return h(context, u23.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return h(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return h(context, u23.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return ij.r(context, R.color.abc_tint_spinner);
            }
            if (a((int[]) this.j, i)) {
                return u23.d(context, R.attr.colorControlNormal);
            }
            if (a((int[]) this.m, i)) {
                return ij.r(context, R.color.abc_tint_default);
            }
            if (a((int[]) this.n, i)) {
                return ij.r(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return ij.r(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList d = u23.d(context, R.attr.colorSwitchThumbNormal);
        if (d == null || !d.isStateful()) {
            iArr[0] = u23.b;
            iArr2[0] = u23.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = u23.e;
            iArr2[1] = u23.c(context, R.attr.colorControlActivated);
            iArr[2] = u23.f;
            iArr2[2] = u23.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = u23.b;
            iArr[0] = iArr3;
            iArr2[0] = d.getColorForState(iArr3, 0);
            iArr[1] = u23.e;
            iArr2[1] = u23.c(context, R.attr.colorControlActivated);
            iArr[2] = u23.f;
            iArr2[2] = d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    @Override // defpackage.o6
    public ArrayList o(f32 f32Var) {
        f32Var.getClass();
        xt2 xt2Var = f32Var.c;
        bd1 bd1Var = xt2Var instanceof bd1 ? (bd1) xt2Var : null;
        wg2 wg2Var = bd1Var != null ? bd1Var.h : null;
        if (wg2Var == null) {
            wc3.b("Class for loading annotations is not found: ", f32Var.f.a());
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        Class cls = wg2Var.a;
        cls.getClass();
        e0 F = wa2.F(cls.getDeclaredAnnotations());
        while (F.hasNext()) {
            Annotation annotation = (Annotation) F.next();
            annotation.getClass();
            Class F2 = pa3.F(pa3.A(annotation));
            g43 u = u(tf2.a(F2), new sf2(annotation), arrayList);
            if (u != null) {
                n20.b0(u, annotation, F2);
            }
        }
        return arrayList;
    }

    @Override // defpackage.e6
    public Object p(h32 h32Var, g22 g22Var, ed1 ed1Var) {
        g22Var.getClass();
        return v(h32Var, g22Var, 2, ed1Var, k.j);
    }

    @Override // defpackage.o6
    public ArrayList q(v22 v22Var, hp1 hp1Var) {
        v22Var.getClass();
        hp1Var.getClass();
        Object k = v22Var.k(b71.h);
        k.getClass();
        Iterable<f12> iterable = (Iterable) k;
        ArrayList arrayList = new ArrayList(ws.T(iterable));
        for (f12 f12Var : iterable) {
            f12Var.getClass();
            arrayList.add(((m9) this.m).t(f12Var, hp1Var));
        }
        return arrayList;
    }

    @Override // defpackage.o6
    public List r(h32 h32Var, t12 t12Var) {
        h32Var.getClass();
        return k(this, h32Var, new ul1(h32Var.a.getString(t12Var.k) + '#' + pq.b(((f32) h32Var).f.b())), null, false, 60);
    }

    public boolean s(lq lqVar) {
        wg2 y;
        if (lqVar.e() != null && a21.h(lqVar.f().b(), "Container") && (y = f73.y((fg2) this.i, lqVar, (kn1) this.n)) != null) {
            LinkedHashSet linkedHashSet = ku2.a;
            Class cls = y.a;
            cls.getClass();
            e0 F = wa2.F(cls.getDeclaredAnnotations());
            boolean z = false;
            while (F.hasNext()) {
                Annotation annotation = (Annotation) F.next();
                annotation.getClass();
                if (tf2.a(pa3.F(pa3.A(annotation))).equals(h51.b)) {
                    z = true;
                }
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public g43 t(lq lqVar, xt2 xt2Var, List list) {
        list.getClass();
        return new g43(this, tx2.C((wn1) this.k, lqVar, (l) this.l), lqVar, list, xt2Var);
    }

    public String toString() {
        switch (this.h) {
            case 3:
                Map map = (Map) this.n;
                StringBuilder sb = new StringBuilder("Request{method=");
                sb.append((String) this.k);
                sb.append(", url=");
                sb.append((sw0) this.j);
                xu0 xu0Var = (xu0) this.l;
                if (xu0Var.size() != 0) {
                    sb.append(", headers=[");
                    Iterator it = xu0Var.iterator();
                    int i = 0;
                    while (true) {
                        e0 e0Var = (e0) it;
                        if (e0Var.hasNext()) {
                            Object next = e0Var.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                vs.S();
                                throw null;
                            }
                            Pair pair = (Pair) next;
                            String str = (String) pair.h;
                            String str2 = (String) pair.i;
                            if (i > 0) {
                                sb.append(", ");
                            }
                            sb.append(str);
                            sb.append(':');
                            sb.append(str2);
                            i = i2;
                        } else {
                            sb.append(']');
                        }
                    }
                }
                if (!map.isEmpty()) {
                    sb.append(", tags=");
                    sb.append(map);
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public g43 u(lq lqVar, sf2 sf2Var, List list) {
        list.getClass();
        if (ku2.a.contains(lqVar)) {
            return null;
        }
        return t(lqVar, sf2Var, list);
    }

    public Object v(h32 h32Var, g22 g22Var, int i, ed1 ed1Var, Function2 function2) {
        Object invoke;
        wg2 A = bq1.A(h32Var, true, true, ul0.B.c(g22Var.k), c71.d(g22Var), (fg2) this.i, (kn1) this.n);
        if (A == null) {
            if (h32Var instanceof f32) {
                xt2 xt2Var = ((f32) h32Var).c;
                bd1 bd1Var = xt2Var instanceof bd1 ? (bd1) xt2Var : null;
                if (bd1Var != null) {
                    A = bd1Var.h;
                }
            }
            A = null;
        }
        if (A != null) {
            kn1 kn1Var = (kn1) A.b.d;
            kn1 kn1Var2 = k50.e;
            kn1Var2.getClass();
            ul1 l = l(g22Var, h32Var.a, h32Var.b, i, kn1Var.a(kn1Var2.b, kn1Var2.c, kn1Var2.d));
            if (l != null && (invoke = function2.invoke(((nh1) this.j).invoke(A), l)) != null) {
                if (ca3.a(ed1Var)) {
                    invoke = (bv) invoke;
                    if (invoke instanceof pl) {
                        return new o83(((Number) ((pl) invoke).a).byteValue());
                    }
                    if (invoke instanceof wr2) {
                        return new o83(((Number) ((wr2) invoke).a).shortValue());
                    }
                    if (invoke instanceof b11) {
                        return new o83(((Number) ((b11) invoke).a).intValue());
                    }
                    if (invoke instanceof ui1) {
                        return new o83(((Number) ((ui1) invoke).a).longValue());
                    }
                }
                return invoke;
            }
        }
        return null;
    }

    public List w(h32 h32Var, g22 g22Var, m mVar) {
        ul1 z;
        ul1 z2;
        vn0 vn0Var = h32Var.b;
        Boolean c = ul0.B.c(g22Var.k);
        boolean d = c71.d(g22Var);
        hp1 hp1Var = h32Var.a;
        if (mVar == m.h) {
            z2 = wu1.z(g22Var, hp1Var, vn0Var, (r12 & 8) == 0, (r12 & 16) == 0, true);
            if (z2 != null) {
                return k(this, h32Var, z2, c, d, 8);
            }
        } else {
            z = wu1.z(g22Var, hp1Var, vn0Var, (r12 & 8) == 0, (r12 & 16) == 0, true);
            if (z != null) {
                if (yx2.F0(z.a, "$delegate") == (mVar == m.j)) {
                    return i(h32Var, z, true, true, c, d);
                }
            }
        }
        return zc0.h;
    }

    public i30 x() {
        i30 i30Var = new i30(false);
        i30Var.f = new LinkedHashMap();
        i30Var.d = (sw0) this.j;
        i30Var.e = (String) this.k;
        i30Var.c = (zh2) this.m;
        Map map = (Map) this.n;
        i30Var.f = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        i30Var.b = ((xu0) this.l).k();
        return i30Var;
    }
}
