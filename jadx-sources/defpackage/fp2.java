package defpackage;

import ai.workbuddy.mobile.R;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class fp2 extends wf1 implements ns {
    public static final fs q0;
    public final ImageView A;
    public final ImageView B;
    public final ImageView C;
    public final ImageView D;
    public final View E;
    public ep2 F;
    public final Rect G;
    public final Rect H;
    public final int[] I;
    public final int[] J;
    public final ImageView K;
    public final Drawable L;
    public final int M;
    public final int N;
    public final Intent O;
    public final Intent P;
    public final CharSequence Q;
    public bp2 R;
    public ap2 S;
    public View.OnFocusChangeListener T;
    public View.OnClickListener U;
    public boolean V;
    public boolean W;
    public xy a0;
    public boolean b0;
    public CharSequence c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public boolean g0;
    public String h0;
    public CharSequence i0;
    public boolean j0;
    public int k0;
    public SearchableInfo l0;
    public Bundle m0;
    public final vo2 n0;
    public final vo2 o0;
    public final WeakHashMap p0;
    public final SearchView$SearchAutoComplete w;
    public final View x;
    public final View y;
    public final View z;

    static {
        fs fsVar = null;
        if (Build.VERSION.SDK_INT < 29) {
            fs fsVar2 = new fs();
            fsVar2.a = null;
            fsVar2.b = null;
            fsVar2.c = null;
            fs.a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                fsVar2.a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                fsVar2.b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                fsVar2.c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            fsVar = fsVar2;
        }
        q0 = fsVar;
    }

    public fp2(Context context) {
        super(context, null, R.attr.searchViewStyle);
        this.G = new Rect();
        this.H = new Rect();
        this.I = new int[2];
        this.J = new int[2];
        fz fzVar = (fz) this;
        this.n0 = new vo2(fzVar, 0);
        int i = 1;
        this.o0 = new vo2(fzVar, i);
        this.p0 = new WeakHashMap();
        n2 n2Var = new n2(5, fzVar);
        xo2 xo2Var = new xo2(fzVar);
        yo2 yo2Var = new yo2(fzVar);
        x9 x9Var = new x9(2, fzVar);
        lg1 lg1Var = new lg1(i, fzVar);
        uo2 uo2Var = new uo2(fzVar);
        int[] iArr = b42.u;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, iArr, R.attr.searchViewStyle, 0);
        rz rzVar = new rz(context, obtainStyledAttributes);
        tc3.o(this, context, iArr, null, obtainStyledAttributes, R.attr.searchViewStyle, 0);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(19, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) findViewById(R.id.search_src_text);
        this.w = searchView$SearchAutoComplete;
        searchView$SearchAutoComplete.setSearchView(this);
        this.x = findViewById(R.id.search_edit_frame);
        View findViewById = findViewById(R.id.search_plate);
        this.y = findViewById;
        View findViewById2 = findViewById(R.id.submit_area);
        this.z = findViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.A = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.B = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.C = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.D = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.K = imageView5;
        findViewById.setBackground(rzVar.D(20));
        findViewById2.setBackground(rzVar.D(25));
        imageView.setImageDrawable(rzVar.D(23));
        imageView2.setImageDrawable(rzVar.D(15));
        imageView3.setImageDrawable(rzVar.D(12));
        imageView4.setImageDrawable(rzVar.D(28));
        imageView5.setImageDrawable(rzVar.D(23));
        this.L = rzVar.D(22);
        m83.Z(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.M = obtainStyledAttributes.getResourceId(26, R.layout.abc_search_dropdown_item_icons_2line);
        this.N = obtainStyledAttributes.getResourceId(13, 0);
        imageView.setOnClickListener(n2Var);
        imageView3.setOnClickListener(n2Var);
        imageView2.setOnClickListener(n2Var);
        imageView4.setOnClickListener(n2Var);
        searchView$SearchAutoComplete.setOnClickListener(n2Var);
        searchView$SearchAutoComplete.addTextChangedListener(uo2Var);
        searchView$SearchAutoComplete.setOnEditorActionListener(yo2Var);
        searchView$SearchAutoComplete.setOnItemClickListener(x9Var);
        searchView$SearchAutoComplete.setOnItemSelectedListener(lg1Var);
        searchView$SearchAutoComplete.setOnKeyListener(xo2Var);
        searchView$SearchAutoComplete.setOnFocusChangeListener(new wo2(fzVar));
        setIconifiedByDefault(obtainStyledAttributes.getBoolean(18, true));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.Q = obtainStyledAttributes.getText(14);
        this.c0 = obtainStyledAttributes.getText(21);
        int i2 = obtainStyledAttributes.getInt(6, -1);
        if (i2 != -1) {
            setImeOptions(i2);
        }
        int i3 = obtainStyledAttributes.getInt(5, -1);
        if (i3 != -1) {
            setInputType(i3);
        }
        setFocusable(obtainStyledAttributes.getBoolean(1, true));
        rzVar.R();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.O = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.P = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchView$SearchAutoComplete.getDropDownAnchor());
        this.E = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new qi(2, fzVar));
        }
        x(this.V);
        u();
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.w;
        searchView$SearchAutoComplete.setText(charSequence);
        searchView$SearchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.e0 = true;
        super.clearFocus();
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.w;
        searchView$SearchAutoComplete.clearFocus();
        searchView$SearchAutoComplete.setImeVisibility(false);
        this.e0 = false;
    }

    public int getImeOptions() {
        return this.w.getImeOptions();
    }

    public int getInputType() {
        return this.w.getInputType();
    }

    public int getMaxWidth() {
        return this.f0;
    }

    public CharSequence getQuery() {
        return this.w.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.c0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.l0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.Q : getContext().getText(this.l0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.N;
    }

    public int getSuggestionRowLayout() {
        return this.M;
    }

    public xy getSuggestionsAdapter() {
        return this.a0;
    }

    public final Intent j(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.i0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.m0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.l0.getSearchActivity());
        return intent;
    }

    public final Intent k(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.m0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void l() {
        int i = Build.VERSION.SDK_INT;
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.w;
        if (i >= 29) {
            zo2.a(searchView$SearchAutoComplete);
            return;
        }
        fs fsVar = q0;
        fsVar.getClass();
        fs.a();
        Method method = fsVar.a;
        if (method != null) {
            try {
                method.invoke(searchView$SearchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        fsVar.getClass();
        fs.a();
        Method method2 = fsVar.b;
        if (method2 != null) {
            try {
                method2.invoke(searchView$SearchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    public final void m() {
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.w;
        if (!TextUtils.isEmpty(searchView$SearchAutoComplete.getText())) {
            searchView$SearchAutoComplete.setText("");
            searchView$SearchAutoComplete.requestFocus();
            searchView$SearchAutoComplete.setImeVisibility(true);
        } else if (this.V) {
            ap2 ap2Var = this.S;
            if (ap2Var == null || !ap2Var.c()) {
                clearFocus();
                x(true);
            }
        }
    }

    public final void n(int i) {
        int i2;
        String h;
        Cursor cursor = this.a0.j;
        if (cursor != null && cursor.moveToPosition(i)) {
            Intent intent = null;
            try {
                int i3 = py2.E;
                String h2 = py2.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (h2 == null) {
                    h2 = this.l0.getSuggestIntentAction();
                }
                if (h2 == null) {
                    h2 = "android.intent.action.SEARCH";
                }
                String h3 = py2.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (h3 == null) {
                    h3 = this.l0.getSuggestIntentData();
                }
                if (h3 != null && (h = py2.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    h3 = h3 + "/" + Uri.encode(h);
                }
                intent = j(h2, h3 == null ? null : Uri.parse(h3), py2.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), py2.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e) {
                try {
                    i2 = cursor.getPosition();
                } catch (RuntimeException unused) {
                    i2 = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + i2 + " returned exception.", e);
            }
            if (intent != null) {
                try {
                    getContext().startActivity(intent);
                } catch (RuntimeException e2) {
                    Log.e("SearchView", "Failed launch activity: " + intent, e2);
                }
            }
        }
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.w;
        searchView$SearchAutoComplete.setImeVisibility(false);
        searchView$SearchAutoComplete.dismissDropDown();
    }

    public final void o(int i) {
        Editable text = this.w.getText();
        Cursor cursor = this.a0.j;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i)) {
            setQuery(text);
            return;
        }
        String c = this.a0.c(cursor);
        if (c != null) {
            setQuery(c);
        } else {
            setQuery(text);
        }
    }

    @Override // defpackage.ns
    public final void onActionViewCollapsed() {
        r("");
        clearFocus();
        x(true);
        this.w.setImeOptions(this.k0);
        this.j0 = false;
    }

    @Override // defpackage.ns
    public final void onActionViewExpanded() {
        if (this.j0) {
            return;
        }
        this.j0 = true;
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.w;
        int imeOptions = searchView$SearchAutoComplete.getImeOptions();
        this.k0 = imeOptions;
        searchView$SearchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchView$SearchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.n0);
        post(this.o0);
        super.onDetachedFromWindow();
    }

    @Override // defpackage.wf1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.w;
            int[] iArr = this.I;
            searchView$SearchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.J;
            getLocationInWindow(iArr2);
            int i5 = iArr[1] - iArr2[1];
            int i6 = iArr[0] - iArr2[0];
            int width = searchView$SearchAutoComplete.getWidth() + i6;
            int height = searchView$SearchAutoComplete.getHeight() + i5;
            Rect rect = this.G;
            rect.set(i6, i5, width, height);
            int i7 = rect.left;
            int i8 = rect.right;
            int i9 = i4 - i2;
            Rect rect2 = this.H;
            rect2.set(i7, 0, i8, i9);
            ep2 ep2Var = this.F;
            if (ep2Var == null) {
                ep2 ep2Var2 = new ep2(searchView$SearchAutoComplete, rect2, rect);
                this.F = ep2Var2;
                setTouchDelegate(ep2Var2);
            } else {
                ep2Var.b.set(rect2);
                Rect rect3 = ep2Var.d;
                rect3.set(rect2);
                int i10 = -ep2Var.e;
                rect3.inset(i10, i10);
                ep2Var.c.set(rect);
            }
        }
    }

    @Override // defpackage.wf1, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.W) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.f0;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.f0) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof dp2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        dp2 dp2Var = (dp2) parcelable;
        super.onRestoreInstanceState(dp2Var.h);
        x(dp2Var.j);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        dp2 dp2Var = new dp2(super.onSaveInstanceState());
        dp2Var.j = this.W;
        return dp2Var;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        post(this.n0);
    }

    public final void p(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void q() {
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.w;
        Editable text = searchView$SearchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        bp2 bp2Var = this.R;
        if (bp2Var != null) {
            String charSequence = text.toString();
            to2 to2Var = (to2) ((uz1) bp2Var).i;
            to2Var.y(new gc2(to2Var.P, to2Var.getId(), charSequence, 4, false));
        } else {
            if (this.l0 != null) {
                getContext().startActivity(j("android.intent.action.SEARCH", null, null, text.toString()));
            }
            searchView$SearchAutoComplete.setImeVisibility(false);
            searchView$SearchAutoComplete.dismissDropDown();
        }
    }

    public final void r(String str) {
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.w;
        searchView$SearchAutoComplete.setText(str);
        if (str != null) {
            searchView$SearchAutoComplete.setSelection(searchView$SearchAutoComplete.length());
            this.i0 = str;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (this.e0 || !isFocusable()) {
            return false;
        }
        if (this.W) {
            return super.requestFocus(i, rect);
        }
        boolean requestFocus = this.w.requestFocus(i, rect);
        if (requestFocus) {
            x(false);
        }
        return requestFocus;
    }

    public final void s() {
        boolean isEmpty = TextUtils.isEmpty(this.w.getText());
        int i = (!isEmpty || (this.V && !this.j0)) ? 0 : 8;
        ImageView imageView = this.C;
        imageView.setVisibility(i);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!isEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public void setAppSearchData(Bundle bundle) {
        this.m0 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            m();
            return;
        }
        x(false);
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.w;
        searchView$SearchAutoComplete.requestFocus();
        searchView$SearchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.U;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        x(z);
        u();
    }

    public void setImeOptions(int i) {
        this.w.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.w.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.f0 = i;
        requestLayout();
    }

    public void setOnCloseListener(ap2 ap2Var) {
        this.S = ap2Var;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.T = onFocusChangeListener;
    }

    public void setOnQueryTextListener(bp2 bp2Var) {
        this.R = bp2Var;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.U = onClickListener;
    }

    public void setOnSuggestionListener(cp2 cp2Var) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.c0 = charSequence;
        u();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.d0 = z;
        xy xyVar = this.a0;
        if (xyVar instanceof py2) {
            ((py2) xyVar).w = z ? 2 : 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        if (getContext().getPackageManager().resolveActivity(r0, com.swmansion.worklets.networking.WorkletsWebSocket.MAX_HANDSHAKE_BYTES) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setSearchableInfo(android.app.SearchableInfo r7) {
        /*
            r6 = this;
            r6.l0 = r7
            r0 = 0
            r1 = 1
            androidx.appcompat.widget.SearchView$SearchAutoComplete r2 = r6.w
            if (r7 == 0) goto L65
            int r7 = r7.getSuggestThreshold()
            r2.setThreshold(r7)
            android.app.SearchableInfo r7 = r6.l0
            int r7 = r7.getImeOptions()
            r2.setImeOptions(r7)
            android.app.SearchableInfo r7 = r6.l0
            int r7 = r7.getInputType()
            r3 = r7 & 15
            if (r3 != r1) goto L31
            r3 = -65537(0xfffffffffffeffff, float:NaN)
            r7 = r7 & r3
            android.app.SearchableInfo r3 = r6.l0
            java.lang.String r3 = r3.getSuggestAuthority()
            if (r3 == 0) goto L31
            r3 = 589824(0x90000, float:8.2652E-40)
            r7 = r7 | r3
        L31:
            r2.setInputType(r7)
            xy r7 = r6.a0
            if (r7 == 0) goto L3b
            r7.b(r0)
        L3b:
            android.app.SearchableInfo r7 = r6.l0
            java.lang.String r7 = r7.getSuggestAuthority()
            if (r7 == 0) goto L62
            py2 r7 = new py2
            android.content.Context r3 = r6.getContext()
            android.app.SearchableInfo r4 = r6.l0
            java.util.WeakHashMap r5 = r6.p0
            r7.<init>(r3, r6, r4, r5)
            r6.a0 = r7
            r2.setAdapter(r7)
            xy r7 = r6.a0
            py2 r7 = (defpackage.py2) r7
            boolean r3 = r6.d0
            if (r3 == 0) goto L5f
            r3 = 2
            goto L60
        L5f:
            r3 = r1
        L60:
            r7.w = r3
        L62:
            r6.u()
        L65:
            android.app.SearchableInfo r7 = r6.l0
            r3 = 0
            if (r7 == 0) goto L98
            boolean r7 = r7.getVoiceSearchEnabled()
            if (r7 == 0) goto L98
            android.app.SearchableInfo r7 = r6.l0
            boolean r7 = r7.getVoiceSearchLaunchWebSearch()
            if (r7 == 0) goto L7b
            android.content.Intent r0 = r6.O
            goto L85
        L7b:
            android.app.SearchableInfo r7 = r6.l0
            boolean r7 = r7.getVoiceSearchLaunchRecognizer()
            if (r7 == 0) goto L85
            android.content.Intent r0 = r6.P
        L85:
            if (r0 == 0) goto L98
            android.content.Context r7 = r6.getContext()
            android.content.pm.PackageManager r7 = r7.getPackageManager()
            r4 = 65536(0x10000, float:9.18355E-41)
            android.content.pm.ResolveInfo r7 = r7.resolveActivity(r0, r4)
            if (r7 == 0) goto L98
            goto L99
        L98:
            r1 = r3
        L99:
            r6.g0 = r1
            if (r1 == 0) goto La2
            java.lang.String r7 = "nm"
            r2.setPrivateImeOptions(r7)
        La2:
            boolean r7 = r6.W
            r6.x(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp2.setSearchableInfo(android.app.SearchableInfo):void");
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.b0 = z;
        x(this.W);
    }

    public void setSuggestionsAdapter(xy xyVar) {
        this.a0 = xyVar;
        this.w.setAdapter(xyVar);
    }

    public final void t() {
        int[] iArr = this.w.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.y.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.z.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void u() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = "";
        }
        boolean z = this.V;
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.w;
        if (z && (drawable = this.L) != null) {
            int textSize = (int) (searchView$SearchAutoComplete.getTextSize() * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchView$SearchAutoComplete.setHint(queryHint);
    }

    public final void v() {
        this.z.setVisibility(((this.b0 || this.g0) && !this.W && (this.B.getVisibility() == 0 || this.D.getVisibility() == 0)) ? 0 : 8);
    }

    public final void w(boolean z) {
        boolean z2 = this.b0;
        this.B.setVisibility((!z2 || !(z2 || this.g0) || this.W || !hasFocus() || (!z && this.g0)) ? 8 : 0);
    }

    public final void x(boolean z) {
        this.W = z;
        int i = 8;
        int i2 = z ? 0 : 8;
        boolean isEmpty = TextUtils.isEmpty(this.w.getText());
        this.A.setVisibility(i2);
        w(!isEmpty);
        this.x.setVisibility(z ? 8 : 0);
        ImageView imageView = this.K;
        imageView.setVisibility((imageView.getDrawable() == null || this.V) ? 8 : 0);
        s();
        if (this.g0 && !this.W && isEmpty) {
            this.B.setVisibility(8);
            i = 0;
        }
        this.D.setVisibility(i);
        v();
    }
}
