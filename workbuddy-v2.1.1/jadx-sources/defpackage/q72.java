package defpackage;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.QwertyKeyListener;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q72 extends f9 {
    public static final QwertyKeyListener a0;
    public gw A;
    public ko2 B;
    public m72 C;
    public boolean D;
    public boolean E;
    public final sq2 F;
    public boolean G;
    public String H;
    public int I;
    public int J;
    public String K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public String P;
    public hv1 Q;
    public boolean R;
    public mx2 S;
    public boolean T;
    public EventDispatcher U;
    public n72 V;
    public String W;
    public final InputMethodManager n;
    public final String o;
    public boolean p;
    public final int q;
    public final int r;
    public int s;
    public CopyOnWriteArrayList t;
    public int u;
    public int v;
    public String w;
    public List x;
    public boolean y;
    public sp2 z;

    static {
        QwertyKeyListener instanceForFullKeyboard = QwertyKeyListener.getInstanceForFullKeyboard();
        instanceForFullKeyboard.getClass();
        a0 = instanceForFullKeyboard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q72(v23 v23Var) {
        super(v23Var, null, 0);
        v23Var.getClass();
        this.o = q72.class.getSimpleName();
        this.I = -1;
        this.J = -1;
        this.Q = hv1.i;
        Object systemService = v23Var.getSystemService("input_method");
        systemService.getClass();
        this.n = (InputMethodManager) systemService;
        this.q = getGravity() & 8388615;
        this.r = getGravity() & WorkletsWebSocket.RSV_BITS;
        this.s = 0;
        this.p = false;
        this.y = false;
        this.t = null;
        this.u = getInputType();
        if (this.C == null) {
            this.C = new m72();
        }
        this.B = null;
        sq2 sq2Var = new sq2();
        sq2Var.b = true;
        sq2Var.c = Float.NaN;
        sq2Var.d = Float.NaN;
        sq2Var.e = Float.NaN;
        sq2Var.g = p23.m;
        sq2Var.f = Float.NaN;
        this.F = sq2Var;
        b();
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && i <= 27) {
            setLayerType(1, null);
        }
        tc3.p(this, new p72(this, isFocusable(), getImportantForAccessibility()));
        o72 o72Var = new o72(this);
        setCustomSelectionActionModeCallback(o72Var);
        setCustomInsertionActionModeCallback(o72Var);
    }

    private final n72 getTextWatcherDelegator() {
        if (this.V == null) {
            this.V = new n72(this);
        }
        return this.V;
    }

    @Override // android.widget.TextView
    public final void addTextChangedListener(TextWatcher textWatcher) {
        textWatcher.getClass();
        if (this.t == null) {
            this.t = new CopyOnWriteArrayList();
            super.addTextChangedListener(getTextWatcherDelegator());
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.t;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(textWatcher);
        }
    }

    public final void b() {
        sq2 sq2Var = this.F;
        setTextSize(0, sq2Var.a());
        float b = sq2Var.b();
        if (Float.isNaN(b)) {
            return;
        }
        setLetterSpacing(b);
    }

    public final int c(int i) {
        int i2 = 0;
        if (getText() != null) {
            Editable text = getText();
            if (text == null) {
                w82.r("Required value was null.");
                return 0;
            }
            i2 = text.length();
        }
        return (int) Math.max(0.0d, Math.min(i, i2));
    }

    public final void d() {
        if (Build.VERSION.SDK_INT > 28 || !isInTouchMode()) {
            clearFocus();
        } else {
            View rootView = getRootView();
            ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
            if (viewGroup != null) {
                int descendantFocusability = viewGroup.getDescendantFocusability();
                viewGroup.setDescendantFocusability(393216);
                clearFocus();
                viewGroup.setDescendantFocusability(descendantFocusability);
            } else {
                clearFocus();
            }
        }
        this.n.hideSoftInputFromWindow(getWindowToken(), 0);
    }

    public final boolean e() {
        return (getInputType() & 131072) != 0;
    }

    public final void f(int i, int i2) {
        if (i == -1 || i2 == -1) {
            return;
        }
        super.setSelection(c(i), c(i2));
    }

    public final void finalize() {
        yz yzVar = m23.a;
        m23.b.remove(Integer.valueOf(getId()));
    }

    public final void g(nc2 nc2Var) {
        sq2 sq2Var;
        boolean z;
        if ((getInputType() & 144) == 0 || !TextUtils.equals(getText(), nc2Var.a)) {
            int i = nc2Var.b;
            Spannable spannable = nc2Var.a;
            if (i >= this.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannable);
                Editable text = getText();
                if (text == null) {
                    w82.r("Required value was null.");
                    return;
                }
                boolean z2 = false;
                Object[] spans = text.getSpans(0, length(), Object.class);
                int length = spans.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    Object obj = spans[i2];
                    int spanFlags = text.getSpanFlags(obj);
                    boolean z3 = (spanFlags & 33) != 33 ? z2 : true;
                    if (obj instanceof sb2) {
                        text.removeSpan(obj);
                    }
                    if (z3) {
                        int spanStart = text.getSpanStart(obj);
                        int spanEnd = text.getSpanEnd(obj);
                        text.removeSpan(obj);
                        if (spanStart <= spannableStringBuilder.length() && spanEnd <= spannableStringBuilder.length()) {
                            int i3 = spanStart;
                            while (true) {
                                if (i3 >= spanEnd) {
                                    spannableStringBuilder.setSpan(obj, spanStart, spanEnd, spanFlags);
                                    break;
                                } else if (text.charAt(i3) != spannableStringBuilder.charAt(i3)) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                    i2++;
                    z2 = false;
                }
                e0 F = wa2.F(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), w52.class));
                while (true) {
                    boolean hasNext = F.hasNext();
                    sq2Var = this.F;
                    if (!hasNext) {
                        break;
                    }
                    Object next = F.next();
                    w52 w52Var = (w52) next;
                    w52Var.getClass();
                    if (w52Var.getSize() == sq2Var.a()) {
                        spannableStringBuilder.removeSpan(next);
                    }
                }
                e0 F2 = wa2.F(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), r62.class));
                while (F2.hasNext()) {
                    Object next2 = F2.next();
                    r62 r62Var = (r62) next2;
                    r62Var.getClass();
                    int backgroundColor = r62Var.getBackgroundColor();
                    Integer B = f00.B(this);
                    if (B != null && backgroundColor == B.intValue()) {
                        spannableStringBuilder.removeSpan(next2);
                    }
                }
                e0 F3 = wa2.F(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), w72.class));
                while (F3.hasNext()) {
                    Object next3 = F3.next();
                    w72 w72Var = (w72) next3;
                    w72Var.getClass();
                    if (w72Var.getForegroundColor() == getCurrentTextColor()) {
                        spannableStringBuilder.removeSpan(next3);
                    }
                }
                e0 F4 = wa2.F(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), tb2.class));
                while (F4.hasNext()) {
                    Object next4 = F4.next();
                    if ((getPaintFlags() & 16) != 0) {
                        spannableStringBuilder.removeSpan(next4);
                    }
                }
                e0 F5 = wa2.F(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), wc2.class));
                while (F5.hasNext()) {
                    Object next5 = F5.next();
                    if ((getPaintFlags() & 8) != 0) {
                        spannableStringBuilder.removeSpan(next5);
                    }
                }
                e0 F6 = wa2.F(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cz.class));
                while (F6.hasNext()) {
                    Object next6 = F6.next();
                    cz czVar = (cz) next6;
                    czVar.getClass();
                    if (czVar.h == sq2Var.b()) {
                        spannableStringBuilder.removeSpan(next6);
                    }
                }
                int i4 = this.J;
                int i5 = i4 == -1 ? 0 : i4;
                int i6 = this.I;
                if (i6 == -1) {
                    i6 = 400;
                }
                e0 F7 = wa2.F(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gz.class));
                while (F7.hasNext()) {
                    Object next7 = F7.next();
                    gz gzVar = (gz) next7;
                    gzVar.getClass();
                    int i7 = gzVar.h;
                    if (i7 == -1) {
                        i7 = 0;
                    }
                    if (i7 == i5 && a21.h(gzVar.l, this.H)) {
                        int i8 = gzVar.i;
                        if (i8 == -1) {
                            i8 = 400;
                        }
                        if (i8 == i6 && a21.h(gzVar.j, getFontFeatureSettings()) && a21.h(gzVar.k, this.K)) {
                            spannableStringBuilder.removeSpan(next7);
                        }
                    }
                }
                this.T = true;
                if (spannable.length() == 0) {
                    setText((CharSequence) null);
                    z = false;
                } else {
                    Editable text2 = getText();
                    if (text2 == null) {
                        w82.r("Required value was null.");
                        return;
                    } else {
                        z = false;
                        text2.replace(0, length(), spannableStringBuilder);
                    }
                }
                this.T = z;
                int breakStrategy = getBreakStrategy();
                int i9 = nc2Var.d;
                if (breakStrategy != i9) {
                    setBreakStrategy(i9);
                }
                l();
            }
        }
    }

    public final boolean getDisableFullscreenUI() {
        return this.y;
    }

    public final boolean getDisableTextDiffing$ReactAndroid() {
        return this.T;
    }

    public final List<String> getDragAndDropFilter() {
        return this.x;
    }

    public final int getGravityHorizontal$ReactAndroid() {
        return getGravity() & 8388615;
    }

    public final int getGravityVertical$ReactAndroid() {
        return getGravity() & WorkletsWebSocket.RSV_BITS;
    }

    public final int getNativeEventCount() {
        return this.s;
    }

    public final hv1 getOverflow$ReactAndroid() {
        return this.Q;
    }

    public final String getParsedFontVariationSettings$ReactAndroid() {
        return this.K;
    }

    public final String getReturnKeyType() {
        return this.W;
    }

    public final int getStagedAutoCapitalize$ReactAndroid() {
        return this.v;
    }

    public final int getStagedInputType() {
        return this.u;
    }

    public final mx2 getStateWrapper() {
        return this.S;
    }

    public final String getSubmitBehavior() {
        return this.w;
    }

    public final void h() {
        if (this.G) {
            this.G = false;
            Typeface typeface = getTypeface();
            int i = this.J;
            int i2 = this.I;
            String str = this.H;
            AssetManager assets = getContext().getAssets();
            assets.getClass();
            setTypeface(m83.c(typeface, i, i2, str, assets));
            if (Build.VERSION.SDK_INT >= 26) {
                if (getFontVariationSettings() != null && this.K != null) {
                    setFontVariationSettings(null);
                }
                setFontVariationSettings(this.K);
            }
            boolean z = (this.J == -1 && this.I == -1 && this.H == null && getFontFeatureSettings() == null && this.K == null) ? false : true;
            setPaintFlags(z ? getPaintFlags() | 128 : getPaintFlags() & (-129));
            setPaintFlags(z ? getPaintFlags() | 64 : getPaintFlags() & (-65));
        }
    }

    public final void i() {
        gw gwVar = this.A;
        if (gwVar != null) {
            fc2 fc2Var = (fc2) gwVar;
            q72 q72Var = fc2Var.a;
            int width = q72Var.getWidth();
            int height = q72Var.getHeight();
            if (q72Var.getLayout() != null) {
                width = q72Var.getCompoundPaddingRight() + q72Var.getLayout().getWidth() + q72Var.getCompoundPaddingLeft();
                height = q72Var.getCompoundPaddingBottom() + q72Var.getLayout().getHeight() + q72Var.getCompoundPaddingTop();
            }
            if (width != fc2Var.d || height != fc2Var.e) {
                fc2Var.e = height;
                fc2Var.d = width;
                EventDispatcher eventDispatcher = fc2Var.b;
                if (eventDispatcher != null) {
                    eventDispatcher.a(new b72(jo0.b0(width), fc2Var.c, jo0.b0(height), q72Var.getId()));
                }
            }
        }
        ReactContext B = a21.B(this);
        if (this.S != null || B.isBridgeless()) {
            return;
        }
        ms1 ms1Var = new ms1(26);
        new SpannableStringBuilder(getText());
        getTextSize();
        getMinLines();
        getMaxLines();
        getInputType();
        getBreakStrategy();
        getHint();
        UIManagerModule uIManagerModule = (UIManagerModule) B.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.setViewLocalData(getId(), ms1Var);
        }
    }

    @Override // android.view.View
    public final boolean isLayoutRequested() {
        return false;
    }

    public final boolean j() {
        boolean requestFocus = requestFocus(130, null);
        if (isInTouchMode() && getShowSoftInputOnFocus()) {
            this.n.showSoftInput(this, 0);
        }
        return requestFocus;
    }

    public final boolean k() {
        String str = this.w;
        return str == null ? !e() : str.equals("submit") || str.equals("blurAndSubmit");
    }

    public final void l() {
        if (this.S == null || getId() == -1) {
            return;
        }
        Editable text = getText();
        boolean z = text == null || text.length() == 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (text != null && !z) {
            try {
                spannableStringBuilder.append(text.subSequence(0, text.length()));
            } catch (IndexOutOfBoundsException e) {
                ReactSoftExceptionLogger.logSoftException(this.o, e);
            }
        }
        if (z && getHint() != null) {
            CharSequence hint = getHint();
            hint.getClass();
            if (hint.length() > 0) {
                spannableStringBuilder.append(getHint());
            }
        }
        sq2 sq2Var = this.F;
        spannableStringBuilder.setSpan(new w52(sq2Var.a()), 0, spannableStringBuilder.length(), 16711698);
        spannableStringBuilder.setSpan(new w72(getCurrentTextColor()), 0, spannableStringBuilder.length(), 16711698);
        Integer B = f00.B(this);
        if (B != null && B.intValue() != 0) {
            spannableStringBuilder.setSpan(new r62(B.intValue()), 0, spannableStringBuilder.length(), 16711698);
        }
        int paintFlags = getPaintFlags() & 16;
        x13 x13Var = x13.i;
        if (paintFlags != 0) {
            spannableStringBuilder.setSpan(new tb2(0, x13Var), 0, spannableStringBuilder.length(), 16711698);
        }
        if ((getPaintFlags() & 8) != 0) {
            spannableStringBuilder.setSpan(new wc2(0, x13Var), 0, spannableStringBuilder.length(), 16711698);
        }
        float b = sq2Var.b();
        if (!Float.isNaN(b)) {
            spannableStringBuilder.setSpan(new cz(b), 0, spannableStringBuilder.length(), 16711698);
        }
        if (this.J != -1 || this.I != -1 || this.H != null || getFontFeatureSettings() != null || this.K != null) {
            int i = this.J;
            int i2 = this.I;
            String fontFeatureSettings = getFontFeatureSettings();
            String str = this.K;
            String str2 = this.H;
            AssetManager assets = getContext().getAssets();
            assets.getClass();
            Context context = getContext();
            context.getClass();
            spannableStringBuilder.setSpan(new gz(i, i2, fontFeatureSettings, str, str2, assets, m83.x(context)), 0, spannableStringBuilder.length(), 16711698);
        }
        float c = sq2Var.c();
        if (!Float.isNaN(c)) {
            spannableStringBuilder.setSpan(new dz(c), 0, spannableStringBuilder.length(), 16711698);
        }
        spannableStringBuilder.setSpan(new mc2(new TextPaint(getPaint())), 0, spannableStringBuilder.length(), 18);
        yz yzVar = m23.a;
        m23.b.put(Integer.valueOf(getId()), spannableStringBuilder);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void m() {
        String str = this.W;
        int i = 6;
        if (str != null) {
            switch (str.hashCode()) {
                case -1273775369:
                    if (str.equals("previous")) {
                        i = 7;
                        break;
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        i = 3;
                        break;
                    }
                    break;
                case 3304:
                    if (str.equals("go")) {
                        i = 2;
                        break;
                    }
                    break;
                case 3089282:
                    str.equals("done");
                    break;
                case 3377907:
                    if (str.equals("next")) {
                        i = 5;
                        break;
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        i = 1;
                        break;
                    }
                    break;
                case 3526536:
                    if (str.equals("send")) {
                        i = 4;
                        break;
                    }
                    break;
            }
        }
        if (this.y) {
            i |= 33554432;
        }
        setImeOptions(i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        setTextIsSelectable(true);
        f(selectionStart, selectionEnd);
        if (this.L && !this.N) {
            j();
        }
        this.N = true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        v92 v92Var = ir0.d;
        if (v92Var.enableBridgelessArchitecture() && v92Var.enableFontScaleChangesUpdatingLayout()) {
            b();
        }
    }

    @Override // defpackage.f9, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        editorInfo.getClass();
        ReactContext B = a21.B(this);
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection != null && this.E) {
            EventDispatcher eventDispatcher = this.U;
            if (eventDispatcher == null) {
                w82.r("Required value was null.");
                return null;
            }
            onCreateInputConnection = new r72((fc0) onCreateInputConnection, B, this, eventDispatcher);
        }
        if (e()) {
            String str = this.w;
            if ((str == null ? !e() : str.equals("blurAndSubmit")) || k()) {
                editorInfo.imeOptions &= -1073741825;
            }
        }
        return onCreateInputConnection;
    }

    @Override // defpackage.f9, android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        dragEvent.getClass();
        List list = this.x;
        if (list != null && dragEvent.getAction() == 1) {
            if (list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (dragEvent.getClipDescription().hasMimeType((String) it.next())) {
                }
            }
            return false;
        }
        return super.onDragEvent(dragEvent);
    }

    /* JADX WARN: Finally extract failed */
    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Layout layout;
        canvas.getClass();
        if (this.Q != hv1.i) {
            f00.o(this, canvas, null);
        }
        Editable text = getText();
        Spanned spanned = text != null ? text : null;
        if (spanned != null && (layout = getLayout()) != null) {
            int i = 0;
            wn[] wnVarArr = (wn[]) spanned.getSpans(0, spanned.length(), wn.class);
            wnVarArr.getClass();
            if (wnVarArr.length != 0) {
                float compoundPaddingLeft = getCompoundPaddingLeft();
                float extendedPaddingTop = getExtendedPaddingTop();
                int save = canvas.save();
                canvas.translate(compoundPaddingLeft, extendedPaddingTop);
                int i2 = 0;
                while (i2 < wnVarArr.length) {
                    try {
                        int i3 = i2 + 1;
                        try {
                            wn wnVar = wnVarArr[i2];
                            spanned.getSpanStart(wnVar);
                            spanned.getSpanEnd(wnVar);
                            wnVar.getClass();
                            i2 = i3;
                        } catch (ArrayIndexOutOfBoundsException e) {
                            throw new NoSuchElementException(e.getMessage());
                        }
                    } catch (Throwable th) {
                        canvas.restoreToCount(save);
                        throw th;
                    }
                }
                canvas.restoreToCount(save);
                super.onDraw(canvas);
                float compoundPaddingLeft2 = getCompoundPaddingLeft();
                float extendedPaddingTop2 = getExtendedPaddingTop();
                int save2 = canvas.save();
                canvas.translate(compoundPaddingLeft2, extendedPaddingTop2);
                while (i < wnVarArr.length) {
                    try {
                        int i4 = i + 1;
                        try {
                            wn wnVar2 = wnVarArr[i];
                            wnVar2.a(spanned.getSpanStart(wnVar2), spanned.getSpanEnd(wnVar2), canvas, layout);
                            i = i4;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            throw new NoSuchElementException(e2.getMessage());
                        }
                    } catch (Throwable th2) {
                        canvas.restoreToCount(save2);
                        throw th2;
                    }
                }
                canvas.restoreToCount(save2);
                return;
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        sp2 sp2Var;
        super.onFocusChanged(z, i, rect);
        if (z && (sp2Var = this.z) != null) {
            ((fc2) sp2Var).a(getSelectionStart(), getSelectionEnd());
        }
        if (z && hasSelection() && isEnabled() && isInTouchMode() && getShowSoftInputOnFocus()) {
            this.n.showSoftInput(this, 0);
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        keyEvent.getClass();
        if (i != 66 || e()) {
            return super.onKeyUp(i, keyEvent);
        }
        this.n.hideSoftInputFromWindow(getWindowToken(), 0);
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        i();
        if (this.O && isFocused()) {
            selectAll();
            this.O = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        ko2 ko2Var = this.B;
        if (ko2Var != null) {
            fc2 fc2Var = (fc2) ko2Var;
            q72 q72Var = fc2Var.a;
            if (fc2Var.d == i && fc2Var.e == i2) {
                return;
            }
            my1 my1Var = bo2.o;
            bo2 J = bq1.J(fc2Var.c, q72Var.getId(), co2.k, i, i2, 0.0f, 0.0f, 0, 0, q72Var.getWidth(), q72Var.getHeight());
            EventDispatcher eventDispatcher = fc2Var.b;
            if (eventDispatcher != null) {
                eventDispatcher.a(J);
            }
            fc2Var.d = i;
            fc2Var.e = i2;
        }
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        sp2 sp2Var;
        super.onSelectionChanged(i, i2);
        if (this.z == null || !hasFocus() || (sp2Var = this.z) == null) {
            return;
        }
        ((fc2) sp2Var).a(i, i2);
    }

    @Override // defpackage.f9, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            i = R.id.pasteAsPlainText;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.D = true;
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 2 && this.D) {
            if (!canScrollVertically(-1) && !canScrollVertically(1) && !canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.D = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void removeTextChangedListener(TextWatcher textWatcher) {
        textWatcher.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = this.t;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(textWatcher);
            if (copyOnWriteArrayList.isEmpty()) {
                this.t = null;
                super.removeTextChangedListener(getTextWatcherDelegator());
            }
        }
    }

    public final void setAllowFontScaling(boolean z) {
        sq2 sq2Var = this.F;
        if (sq2Var.b != z) {
            sq2Var.b = z;
            b();
        }
    }

    public final void setAutoFocus(boolean z) {
        this.L = z;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        f00.a0(this, Integer.valueOf(i));
    }

    public final void setBorderRadius(float f) {
        f00.c0(this, (ni) ni.v.get(0), Float.isNaN(f) ? null : new df1(jo0.b0(f), ef1.h));
    }

    public final void setBorderStyle(String str) {
        pi k;
        if (str == null) {
            k = null;
        } else {
            pi.h.getClass();
            k = ks1.k(str);
        }
        f00.d0(this, k);
    }

    public final void setContentSizeWatcher(gw gwVar) {
        this.A = gwVar;
    }

    public final void setContextMenuHidden(boolean z) {
        this.M = z;
    }

    public final void setDisableFullscreenUI(boolean z) {
        this.y = z;
        m();
    }

    public final void setDisableTextDiffing$ReactAndroid(boolean z) {
        this.T = z;
    }

    public final void setDragAndDropFilter(List<String> list) {
        this.x = list;
    }

    public final void setEventDispatcher(EventDispatcher eventDispatcher) {
        this.U = eventDispatcher;
    }

    public final void setFontFamily(String str) {
        this.H = str;
        this.G = true;
    }

    @Override // android.widget.TextView
    public void setFontFeatureSettings(String str) {
        if (a21.h(str, getFontFeatureSettings())) {
            return;
        }
        super.setFontFeatureSettings(str);
        this.G = true;
    }

    public final void setFontSize(float f) {
        this.F.c = f;
        b();
    }

    public final void setFontStyle(String str) {
        int i = a21.h(str, "italic") ? 2 : a21.h(str, "normal") ? 0 : -1;
        if (i != this.J) {
            this.J = i;
            this.G = true;
        }
    }

    public final void setFontWeight(String str) {
        int Q = m83.Q(str);
        if (Q != this.I) {
            this.I = Q;
            this.G = true;
        }
    }

    public final void setGravityHorizontal$ReactAndroid(int i) {
        if (i == 0) {
            i = this.q;
        }
        setGravity(i | (getGravity() & (-8388616)));
    }

    public final void setGravityVertical$ReactAndroid(int i) {
        if (i == 0) {
            i = this.r;
        }
        setGravity(i | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setInputType(int i) {
        Typeface typeface = getTypeface();
        super.setInputType(i);
        this.u = i;
        setTypeface(typeface);
        if (e()) {
            setSingleLine(false);
        } else if ((getInputType() & 144) == 0) {
            setSingleLine(true);
        }
        if (this.R && !e() && isLaidOut() && getWidth() > 0 && getHeight() > 0) {
            forceLayout();
            measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            layout(getLeft(), getTop(), getRight(), getBottom());
        }
        this.R = e();
        setEllipsize(!e() ? TextUtils.TruncateAt.END : null);
        if (this.C == null) {
            this.C = new m72();
        }
        m72 m72Var = this.C;
        if (m72Var != null) {
            m72Var.a = i;
        }
        super.setKeyListener(m72Var);
    }

    public final void setLetterSpacingPt(float f) {
        this.F.e = f;
        b();
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        this.F.d = i;
    }

    public final void setMaxFontSizeMultiplier(float f) {
        sq2 sq2Var = this.F;
        if (f == sq2Var.f) {
            return;
        }
        if (f == 0.0f || f >= 1.0f || Float.isNaN(f)) {
            sq2Var.f = f;
        } else {
            wg0.t("ReactNative", "maxFontSizeMultiplier must be NaN, 0, or >= 1");
            sq2Var.f = Float.NaN;
        }
        b();
    }

    public final void setNativeEventCount(int i) {
        this.s = i;
    }

    public final void setOnKeyPress(boolean z) {
        this.E = z;
    }

    public final void setOverflow(String str) {
        this.Q = ls1.D(hv1.h, str);
        invalidate();
    }

    public final void setPlaceholder(String str) {
        if (!a21.h(str, this.P)) {
            this.P = str;
            setHint(str);
        }
        setEllipsize(!e() ? TextUtils.TruncateAt.END : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setReactFontVariationSettings$ReactAndroid(java.lang.String r4) {
        /*
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            r2 = 0
            if (r0 >= r1) goto L9
        L7:
            r4 = r2
            goto L35
        L9:
            if (r4 == 0) goto L35
            int r0 = r4.length()
            if (r0 != 0) goto L12
            goto L35
        L12:
            java.lang.CharSequence r0 = defpackage.yx2.f1(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "normal"
            boolean r0 = defpackage.gy2.x0(r0, r1)
            if (r0 == 0) goto L25
            java.lang.String r4 = ""
            goto L35
        L25:
            defpackage.oc2.r(r4)     // Catch: java.lang.IllegalArgumentException -> L29
            goto L35
        L29:
            java.lang.String r0 = "Invalid fontVariationSettings: "
            java.lang.String r4 = r0.concat(r4)
            java.lang.String r0 = "ReactNative"
            defpackage.wg0.t(r0, r4)
            goto L7
        L35:
            java.lang.String r0 = r3.K
            boolean r0 = defpackage.a21.h(r4, r0)
            if (r0 != 0) goto L42
            r3.K = r4
            r4 = 1
            r3.G = r4
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q72.setReactFontVariationSettings$ReactAndroid(java.lang.String):void");
    }

    public final void setReturnKeyType(String str) {
        this.W = str;
        m();
    }

    public final void setScrollWatcher(ko2 ko2Var) {
        this.B = ko2Var;
    }

    public final void setSelectTextOnFocus(boolean z) {
        setSelectAllOnFocus(z);
        this.O = z;
    }

    public final void setSelectionWatcher$ReactAndroid(sp2 sp2Var) {
        this.z = sp2Var;
    }

    public final void setSettingTextFromJS(boolean z) {
        this.p = z;
    }

    public final void setSettingTextFromState(boolean z) {
    }

    public final void setStagedAutoCapitalize$ReactAndroid(int i) {
        this.v = i;
    }

    public final void setStagedInputType(int i) {
        this.u = i;
    }

    public final void setStateWrapper(mx2 mx2Var) {
        this.S = mx2Var;
    }

    public final void setSubmitBehavior(String str) {
        this.w = str;
    }
}
