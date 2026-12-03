package defpackage;

import android.text.Layout;
import android.text.SpannableString;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dp1 extends Layout {
    public static final /* synthetic */ int b = 0;
    public final Layout a;

    public dp1(Layout layout, SpannableString spannableString) {
        super(spannableString, layout.getPaint(), layout.getWidth(), layout.getAlignment(), layout.getSpacingMultiplier(), layout.getSpacingAdd());
        this.a = layout;
    }

    @Override // android.text.Layout
    public final int getBottomPadding() {
        return this.a.getBottomPadding();
    }

    @Override // android.text.Layout
    public final int getEllipsisCount(int i) {
        return this.a.getEllipsisCount(i);
    }

    @Override // android.text.Layout
    public final int getEllipsisStart(int i) {
        return this.a.getEllipsisStart(i);
    }

    @Override // android.text.Layout
    public final int getEllipsizedWidth() {
        return this.a.getEllipsizedWidth();
    }

    @Override // android.text.Layout
    public final boolean getLineContainsTab(int i) {
        return this.a.getLineContainsTab(i);
    }

    @Override // android.text.Layout
    public final int getLineCount() {
        return this.a.getLineCount();
    }

    @Override // android.text.Layout
    public final int getLineDescent(int i) {
        return this.a.getLineDescent(i);
    }

    @Override // android.text.Layout
    public final Layout.Directions getLineDirections(int i) {
        Layout.Directions lineDirections = this.a.getLineDirections(i);
        lineDirections.getClass();
        return lineDirections;
    }

    @Override // android.text.Layout
    public final float getLineLeft(int i) {
        return this.a.getLineLeft(i);
    }

    @Override // android.text.Layout
    public final float getLineMax(int i) {
        return this.a.getLineMax(i);
    }

    @Override // android.text.Layout
    public final float getLineRight(int i) {
        return this.a.getLineRight(i);
    }

    @Override // android.text.Layout
    public final int getLineStart(int i) {
        return this.a.getLineStart(i);
    }

    @Override // android.text.Layout
    public final int getLineTop(int i) {
        return this.a.getLineTop(i);
    }

    @Override // android.text.Layout
    public final float getLineWidth(int i) {
        return this.a.getLineWidth(i);
    }

    @Override // android.text.Layout
    public final int getParagraphDirection(int i) {
        return this.a.getParagraphDirection(i);
    }

    @Override // android.text.Layout
    public final int getTopPadding() {
        return this.a.getTopPadding();
    }

    @Override // android.text.Layout
    public final boolean isFallbackLineSpacingEnabled() {
        boolean isFallbackLineSpacingEnabled;
        isFallbackLineSpacingEnabled = this.a.isFallbackLineSpacingEnabled();
        return isFallbackLineSpacingEnabled;
    }
}
