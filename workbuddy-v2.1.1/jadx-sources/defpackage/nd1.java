package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.yoga.YogaNative;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class nd1 extends rb2 {
    public final cm c;

    public nd1() {
        cm cmVar = new cm();
        cmVar.b = oj3.UNDEFINED;
        this.c = cmVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @qa2(name = "alignContent")
    public void setAlignContent(String str) {
        ej3 ej3Var = ej3.FLEX_START;
        if (str == null) {
            a(ej3Var);
            return;
        }
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    a(ej3.STRETCH);
                    return;
                }
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    a(ej3.BASELINE);
                    return;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    a(ej3.CENTER);
                    return;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    a(ej3Var);
                    return;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    a(ej3.AUTO);
                    return;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    a(ej3.SPACE_BETWEEN);
                    return;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    a(ej3.FLEX_END);
                    return;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    a(ej3.SPACE_AROUND);
                    return;
                }
                break;
            case 2055030478:
                if (str.equals("space-evenly")) {
                    a(ej3.SPACE_EVENLY);
                    return;
                }
                break;
        }
        wg0.t("ReactNative", "invalid value for alignContent: ".concat(str));
        a(ej3Var);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @qa2(name = "alignItems")
    public void setAlignItems(String str) {
        ej3 ej3Var = ej3.STRETCH;
        if (str == null) {
            b(ej3Var);
            return;
        }
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    b(ej3Var);
                    return;
                }
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    b(ej3.BASELINE);
                    return;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    b(ej3.CENTER);
                    return;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    b(ej3.FLEX_START);
                    return;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    b(ej3.AUTO);
                    return;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    b(ej3.SPACE_BETWEEN);
                    return;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    b(ej3.FLEX_END);
                    return;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    b(ej3.SPACE_AROUND);
                    return;
                }
                break;
        }
        wg0.t("ReactNative", "invalid value for alignItems: ".concat(str));
        b(ej3Var);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @qa2(name = "alignSelf")
    public void setAlignSelf(String str) {
        ej3 ej3Var = ej3.AUTO;
        if (str == null) {
            c(ej3Var);
            return;
        }
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    c(ej3.STRETCH);
                    return;
                }
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    c(ej3.BASELINE);
                    return;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c(ej3.CENTER);
                    return;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    c(ej3.FLEX_START);
                    return;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    c(ej3Var);
                    return;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    c(ej3.SPACE_BETWEEN);
                    return;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    c(ej3.FLEX_END);
                    return;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    c(ej3.SPACE_AROUND);
                    return;
                }
                break;
        }
        wg0.t("ReactNative", "invalid value for alignSelf: ".concat(str));
        c(ej3Var);
    }

    @qa2(defaultFloat = Float.NaN, name = "aspectRatio")
    public void setAspectRatio(float f) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.a.i, f);
    }

    @ra2(defaultFloat = Float.NaN, names = {"borderWidth", "borderStartWidth", "borderEndWidth", "borderTopWidth", "borderBottomWidth", "borderLeftWidth", "borderRightWidth"})
    public void setBorderWidths(int i, float f) {
        int i2 = je3.a[i];
        f73.i(null);
        throw null;
    }

    @qa2(name = "collapsable")
    public void setCollapsable(boolean z) {
    }

    @qa2(name = "collapsableChildren")
    public void setCollapsableChildren(boolean z) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r1 != 3) goto L13;
     */
    @defpackage.qa2(name = "columnGap")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setColumnGap(com.facebook.react.bridge.Dynamic r6) {
        /*
            r5 = this;
            r6.getClass()
            cm r0 = r5.c
            r0.a(r6)
            java.lang.Object r1 = r0.b
            oj3 r1 = (defpackage.oj3) r1
            int r1 = r1.ordinal()
            r2 = 0
            lj3 r5 = r5.a
            if (r1 == 0) goto L27
            r3 = 1
            if (r1 == r3) goto L27
            r3 = 2
            if (r1 == r3) goto L1f
            r3 = 3
            if (r1 == r3) goto L27
            goto L2e
        L1f:
            float r0 = r0.a
            long r3 = r5.i
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetGapPercentJNI(r3, r2, r0)
            goto L2e
        L27:
            float r0 = r0.a
            long r3 = r5.i
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetGapJNI(r3, r2, r0)
        L2e:
            r6.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd1.setColumnGap(com.facebook.react.bridge.Dynamic):void");
    }

    @qa2(name = "display")
    public void setDisplay(String str) {
        gj3 gj3Var = gj3.FLEX;
        if (str == null) {
            d(gj3Var);
            return;
        }
        if (str.equals("flex")) {
            d(gj3Var);
        } else if (str.equals("none")) {
            d(gj3.NONE);
        } else {
            wg0.t("ReactNative", "invalid value for display: ".concat(str));
            d(gj3Var);
        }
    }

    @qa2(defaultFloat = 0.0f, name = "flex")
    public void setFlex(float f) {
        YogaNative.jni_YGNodeStyleSetFlexJNI(this.a.i, f);
    }

    @qa2(name = "flexBasis")
    public void setFlexBasis(Dynamic dynamic) {
        dynamic.getClass();
        cm cmVar = this.c;
        cmVar.a(dynamic);
        int ordinal = ((oj3) cmVar.b).ordinal();
        lj3 lj3Var = this.a;
        if (ordinal == 0 || ordinal == 1) {
            YogaNative.jni_YGNodeStyleSetFlexBasisJNI(lj3Var.i, cmVar.a);
        } else if (ordinal == 2) {
            YogaNative.jni_YGNodeStyleSetFlexBasisPercentJNI(lj3Var.i, cmVar.a);
        } else if (ordinal == 3) {
            YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(lj3Var.i);
        }
        dynamic.recycle();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @qa2(name = "flexDirection")
    public void setFlexDirection(String str) {
        hj3 hj3Var = hj3.COLUMN;
        if (str == null) {
            e(hj3Var);
            return;
        }
        switch (str.hashCode()) {
            case -1448970769:
                if (str.equals("row-reverse")) {
                    e(hj3.ROW_REVERSE);
                    return;
                }
                break;
            case -1354837162:
                if (str.equals("column")) {
                    e(hj3Var);
                    return;
                }
                break;
            case 113114:
                if (str.equals("row")) {
                    e(hj3.ROW);
                    return;
                }
                break;
            case 1272730475:
                if (str.equals("column-reverse")) {
                    e(hj3.COLUMN_REVERSE);
                    return;
                }
                break;
        }
        wg0.t("ReactNative", "invalid value for flexDirection: ".concat(str));
        e(hj3Var);
    }

    @qa2(defaultFloat = 0.0f, name = "flexGrow")
    public void setFlexGrow(float f) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.a.i, f);
    }

    @qa2(defaultFloat = 0.0f, name = "flexShrink")
    public void setFlexShrink(float f) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.a.i, f);
    }

    @qa2(name = "flexWrap")
    public void setFlexWrap(String str) {
        pj3 pj3Var = pj3.NO_WRAP;
        if (str == null) {
            f(pj3Var);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != -1039592053) {
            if (hashCode != -749527969) {
                if (hashCode == 3657802 && str.equals("wrap")) {
                    f(pj3.WRAP);
                    return;
                }
            } else if (str.equals("wrap-reverse")) {
                f(pj3.WRAP_REVERSE);
                return;
            }
        } else if (str.equals("nowrap")) {
            f(pj3Var);
            return;
        }
        wg0.t("ReactNative", "invalid value for flexWrap: ".concat(str));
        f(pj3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r1 != 3) goto L12;
     */
    @defpackage.qa2(name = "gap")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setGap(com.facebook.react.bridge.Dynamic r6) {
        /*
            r5 = this;
            r6.getClass()
            cm r0 = r5.c
            r0.a(r6)
            java.lang.Object r1 = r0.b
            oj3 r1 = (defpackage.oj3) r1
            int r1 = r1.ordinal()
            r2 = 2
            lj3 r5 = r5.a
            if (r1 == 0) goto L26
            r3 = 1
            if (r1 == r3) goto L26
            if (r1 == r2) goto L1e
            r3 = 3
            if (r1 == r3) goto L26
            goto L2d
        L1e:
            float r0 = r0.a
            long r3 = r5.i
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetGapJNI(r3, r2, r0)
            goto L2d
        L26:
            float r0 = r0.a
            long r3 = r5.i
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetGapJNI(r3, r2, r0)
        L2d:
            r6.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd1.setGap(com.facebook.react.bridge.Dynamic):void");
    }

    @qa2(name = "height")
    public void setHeight(Dynamic dynamic) {
        dynamic.getClass();
        cm cmVar = this.c;
        cmVar.a(dynamic);
        int ordinal = ((oj3) cmVar.b).ordinal();
        lj3 lj3Var = this.a;
        if (ordinal == 0 || ordinal == 1) {
            YogaNative.jni_YGNodeStyleSetHeightJNI(lj3Var.i, cmVar.a);
        } else if (ordinal == 2) {
            YogaNative.jni_YGNodeStyleSetHeightPercentJNI(lj3Var.i, cmVar.a);
        } else if (ordinal == 3) {
            YogaNative.jni_YGNodeStyleSetHeightAutoJNI(lj3Var.i);
        }
        dynamic.recycle();
    }

    @qa2(name = "inset")
    public void setInset(Dynamic dynamic) {
        dynamic.getClass();
    }

    @ra2(names = {"insetBlock", "insetBlockEnd", "insetBlockStart"})
    public void setInsetBlock(int i, Dynamic dynamic) {
        dynamic.getClass();
    }

    @ra2(names = {"insetInline", "insetInlineEnd", "insetInlineStart"})
    public void setInsetInline(int i, Dynamic dynamic) {
        dynamic.getClass();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @qa2(name = "justifyContent")
    public void setJustifyContent(String str) {
        ij3 ij3Var = ij3.FLEX_START;
        if (str == null) {
            g(ij3Var);
            return;
        }
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    g(ij3.CENTER);
                    return;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    g(ij3Var);
                    return;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    g(ij3.SPACE_BETWEEN);
                    return;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    g(ij3.FLEX_END);
                    return;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    g(ij3.SPACE_AROUND);
                    return;
                }
                break;
            case 2055030478:
                if (str.equals("space-evenly")) {
                    g(ij3.SPACE_EVENLY);
                    return;
                }
                break;
        }
        wg0.t("ReactNative", "invalid value for justifyContent: ".concat(str));
        g(ij3Var);
    }

    @ra2(names = {"marginBlock", "marginBlockEnd", "marginBlockStart"})
    public void setMarginBlock(int i, Dynamic dynamic) {
        dynamic.getClass();
    }

    @ra2(names = {"marginInline", "marginInlineEnd", "marginInlineStart"})
    public void setMarginInline(int i, Dynamic dynamic) {
        dynamic.getClass();
    }

    @ra2(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i, Dynamic dynamic) {
        dynamic.getClass();
        int i2 = je3.b[i];
        f73.i(null);
        throw null;
    }

    @qa2(name = "maxHeight")
    public void setMaxHeight(Dynamic dynamic) {
        dynamic.getClass();
        cm cmVar = this.c;
        cmVar.a(dynamic);
        int ordinal = ((oj3) cmVar.b).ordinal();
        lj3 lj3Var = this.a;
        if (ordinal == 0 || ordinal == 1) {
            YogaNative.jni_YGNodeStyleSetMaxHeightJNI(lj3Var.i, cmVar.a);
        } else if (ordinal == 2) {
            YogaNative.jni_YGNodeStyleSetMaxHeightPercentJNI(lj3Var.i, cmVar.a);
        }
        dynamic.recycle();
    }

    @qa2(name = "maxWidth")
    public void setMaxWidth(Dynamic dynamic) {
        dynamic.getClass();
        cm cmVar = this.c;
        cmVar.a(dynamic);
        int ordinal = ((oj3) cmVar.b).ordinal();
        lj3 lj3Var = this.a;
        if (ordinal == 0 || ordinal == 1) {
            YogaNative.jni_YGNodeStyleSetMaxWidthJNI(lj3Var.i, cmVar.a);
        } else if (ordinal == 2) {
            YogaNative.jni_YGNodeStyleSetMaxWidthPercentJNI(lj3Var.i, cmVar.a);
        }
        dynamic.recycle();
    }

    @qa2(name = "minHeight")
    public void setMinHeight(Dynamic dynamic) {
        dynamic.getClass();
        cm cmVar = this.c;
        cmVar.a(dynamic);
        int ordinal = ((oj3) cmVar.b).ordinal();
        lj3 lj3Var = this.a;
        if (ordinal == 0 || ordinal == 1) {
            YogaNative.jni_YGNodeStyleSetMinHeightJNI(lj3Var.i, cmVar.a);
        } else if (ordinal == 2) {
            YogaNative.jni_YGNodeStyleSetMinHeightPercentJNI(lj3Var.i, cmVar.a);
        }
        dynamic.recycle();
    }

    @qa2(name = "minWidth")
    public void setMinWidth(Dynamic dynamic) {
        dynamic.getClass();
        cm cmVar = this.c;
        cmVar.a(dynamic);
        int ordinal = ((oj3) cmVar.b).ordinal();
        lj3 lj3Var = this.a;
        if (ordinal == 0 || ordinal == 1) {
            YogaNative.jni_YGNodeStyleSetMinWidthJNI(lj3Var.i, cmVar.a);
        } else if (ordinal == 2) {
            YogaNative.jni_YGNodeStyleSetMinWidthPercentJNI(lj3Var.i, cmVar.a);
        }
        dynamic.recycle();
    }

    @qa2(name = "overflow")
    public void setOverflow(String str) {
        mj3 mj3Var = mj3.VISIBLE;
        if (str == null) {
            h(mj3Var);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != -1217487446) {
            if (hashCode != -907680051) {
                if (hashCode == 466743410 && str.equals("visible")) {
                    h(mj3Var);
                    return;
                }
            } else if (str.equals("scroll")) {
                h(mj3.SCROLL);
                return;
            }
        } else if (str.equals("hidden")) {
            h(mj3.HIDDEN);
            return;
        }
        wg0.t("ReactNative", "invalid value for overflow: ".concat(str));
        h(mj3Var);
    }

    @ra2(names = {"paddingBlock", "paddingBlockEnd", "paddingBlockStart"})
    public void setPaddingBlock(int i, Dynamic dynamic) {
        dynamic.getClass();
    }

    @ra2(names = {"paddingInline", "paddingInlineEnd", "paddingInlineStart"})
    public void setPaddingInline(int i, Dynamic dynamic) {
        dynamic.getClass();
    }

    @ra2(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i, Dynamic dynamic) {
        dynamic.getClass();
        int i2 = je3.b[i];
        f73.i(null);
        throw null;
    }

    @qa2(name = "position")
    public void setPosition(String str) {
        nj3 nj3Var = nj3.RELATIVE;
        if (str == null) {
            i(nj3Var);
            return;
        }
        if (str.equals("relative")) {
            i(nj3Var);
        } else if (str.equals("absolute")) {
            i(nj3.ABSOLUTE);
        } else {
            wg0.t("ReactNative", "invalid value for position: ".concat(str));
            i(nj3Var);
        }
    }

    @ra2(names = {"start", "end", "left", "right", "top", "bottom"})
    public void setPositionValues(int i, Dynamic dynamic) {
        dynamic.getClass();
        int i2 = new int[]{4, 5, 0, 2, 1, 3}[i];
        f73.i(null);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r1 != 3) goto L12;
     */
    @defpackage.qa2(name = "rowGap")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setRowGap(com.facebook.react.bridge.Dynamic r6) {
        /*
            r5 = this;
            r6.getClass()
            cm r0 = r5.c
            r0.a(r6)
            java.lang.Object r1 = r0.b
            oj3 r1 = (defpackage.oj3) r1
            int r1 = r1.ordinal()
            r2 = 1
            lj3 r5 = r5.a
            if (r1 == 0) goto L26
            if (r1 == r2) goto L26
            r3 = 2
            if (r1 == r3) goto L1e
            r3 = 3
            if (r1 == r3) goto L26
            goto L2d
        L1e:
            float r0 = r0.a
            long r3 = r5.i
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetGapPercentJNI(r3, r2, r0)
            goto L2d
        L26:
            float r0 = r0.a
            long r3 = r5.i
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetGapJNI(r3, r2, r0)
        L2d:
            r6.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd1.setRowGap(com.facebook.react.bridge.Dynamic):void");
    }

    @qa2(name = "onLayout")
    public void setShouldNotifyOnLayout(boolean z) {
    }

    @qa2(name = "onPointerEnter")
    public void setShouldNotifyPointerEnter(boolean z) {
    }

    @qa2(name = "onPointerLeave")
    public void setShouldNotifyPointerLeave(boolean z) {
    }

    @qa2(name = "onPointerMove")
    public void setShouldNotifyPointerMove(boolean z) {
    }

    @qa2(name = "width")
    public void setWidth(Dynamic dynamic) {
        dynamic.getClass();
        cm cmVar = this.c;
        cmVar.a(dynamic);
        int ordinal = ((oj3) cmVar.b).ordinal();
        lj3 lj3Var = this.a;
        if (ordinal == 0 || ordinal == 1) {
            YogaNative.jni_YGNodeStyleSetWidthJNI(lj3Var.i, cmVar.a);
        } else if (ordinal == 2) {
            YogaNative.jni_YGNodeStyleSetWidthPercentJNI(lj3Var.i, cmVar.a);
        } else if (ordinal == 3) {
            YogaNative.jni_YGNodeStyleSetWidthAutoJNI(lj3Var.i);
        }
        dynamic.recycle();
    }
}
