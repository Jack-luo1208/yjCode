package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import android.view.MenuItem;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.kotlin.records.Record;
import expo.modules.securestore.SecureStoreOptions;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.net.CookieHandler;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import org.json.JSONObject;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oc0 implements ls0, ai2, ra1, ce3, rm, a31, ww, oz, xt2, xa3, gk1, fm1 {
    public final /* synthetic */ int h;
    public Object i;

    public /* synthetic */ oc0(int i) {
        this.h = i;
    }

    public /* synthetic */ oc0(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    public oc0(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.h = 9;
        if (Build.VERSION.SDK_INT >= 25) {
            this.i = new h01(uri, clipDescription, uri2);
        } else {
            this.i = new rz(uri, clipDescription, uri2, 18);
        }
    }

    public oc0(TextView textView) {
        this.h = 0;
        this.i = new nc0(textView);
    }

    public oc0(ReactApplicationContext reactApplicationContext, ls1 ls1Var) {
        this.h = 7;
        ls1Var.getClass();
        this.i = ls1Var;
        new SecureRandom();
    }

    public oc0(Class cls) {
        this.h = 24;
        cls.getClass();
        this.i = cls;
    }

    public oc0(CookieHandler cookieHandler) {
        this.h = 13;
        cookieHandler.getClass();
        this.i = cookieHandler;
    }

    public oc0(ls1 ls1Var, gy1 gy1Var) {
        this.h = 4;
        gy1Var.getClass();
        aq1.l(Boolean.valueOf(gy1Var.b > 0));
        ms1 u = ms1.u();
        ls1Var.getClass();
        u.getClass();
        this.i = new vl0(ls1Var, gy1Var, u);
        new ej(3, this);
    }

    public oc0(mv1 mv1Var) {
        this.h = 11;
        mv1Var.getClass();
        this.i = mv1Var;
    }

    public oc0(xi1 xi1Var, xa3 xa3Var) {
        this.h = 17;
        this.i = xa3Var;
    }

    public static void I(StringBuilder sb, char[] cArr, char c) {
        for (int i = 0; i < sb.length(); i++) {
            int length = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    if (sb.charAt(i) == cArr[i2]) {
                        sb.setCharAt(i, c);
                        break;
                    }
                    i2++;
                }
            }
        }
    }

    public static int K(cx0 cx0Var) {
        int ordinal = cx0Var.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        int i = 1;
        if (ordinal != 1) {
            i = 2;
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return 3;
                }
                throw new n70("Invalid DateStyle: ".concat(cx0Var.toString()), 4);
            }
        }
        return i;
    }

    public static int L(lx0 lx0Var) {
        int ordinal = lx0Var.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        int i = 1;
        if (ordinal != 1) {
            i = 2;
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return 3;
                }
                throw new n70("Invalid DateStyle: ".concat(lx0Var.toString()), 4);
            }
        }
        return i;
    }

    @Override // defpackage.ls0
    public ls0 A() {
        return this;
    }

    @Override // defpackage.ls0
    public ls0 B() {
        return this;
    }

    @Override // defpackage.ls0
    public ls0 C(w6 w6Var) {
        w6Var.getClass();
        return this;
    }

    @Override // defpackage.ls0
    public ls0 D() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void E(FrameLayout frameLayout) {
        zv zvVar;
        zv zvVar2;
        yv yvVar = (yv) frameLayout;
        ViewParent parent = frameLayout.getParent();
        while (true) {
            zvVar = null;
            if (parent == null) {
                zvVar2 = null;
                break;
            } else {
                if (parent instanceof zv) {
                    zvVar2 = (zv) parent;
                    break;
                }
                parent = parent.getParent();
            }
        }
        if (zvVar2 != null) {
            zvVar2.c(yvVar);
            zvVar = zvVar2;
        }
        this.i = zvVar;
    }

    public Object F(String str, JSONObject jSONObject, KeyStore.PrivateKeyEntry privateKeyEntry, SecureStoreOptions secureStoreOptions, ie ieVar, jp2 jp2Var) {
        byte[] decode = Base64.decode(jSONObject.getString("esk"), 0);
        Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
        cipher.getClass();
        cipher.init(2, privateKeyEntry.getPrivateKey());
        return ((ls1) this.i).x(str, jSONObject, new KeyStore.SecretKeyEntry(new SecretKeySpec(cipher.doFinal(decode), "AES")), secureStoreOptions, ieVar, jp2Var);
    }

    public void G() {
        ((fp0) this.i).x.S();
    }

    public ci0 H(Serializable serializable, int i, Intent intent) {
        FileSystemPath fileSystemFile;
        Object fileSystemFile2;
        qn1 qn1Var = (qn1) this.i;
        hx1 hx1Var = ((zh0) serializable).k;
        if (i == 0 || intent == null) {
            return ai0.a;
        }
        int flags = intent.getFlags() & 3;
        if (intent.getClipData() == null) {
            Uri data = intent.getData();
            if (data != null) {
                ReactApplicationContext f = qn1Var.b().b.f();
                if (f == null) {
                    ya.i("React Application Context is null");
                    return null;
                }
                ContentResolver contentResolver = f.getContentResolver();
                contentResolver.getClass();
                contentResolver.takePersistableUriPermission(data, flags);
            } else {
                data = null;
            }
            int ordinal = hx1Var.ordinal();
            if (ordinal == 0) {
                if (data == null) {
                    data = Uri.EMPTY;
                }
                data.getClass();
                fileSystemFile2 = new FileSystemFile(data);
            } else {
                if (ordinal != 1) {
                    ka1.a();
                    return null;
                }
                if (data == null) {
                    data = Uri.EMPTY;
                }
                data.getClass();
                fileSystemFile2 = new FileSystemDirectory(data);
            }
            return new bi0(zk2.w(fileSystemFile2));
        }
        ArrayList arrayList = new ArrayList();
        ClipData clipData = intent.getClipData();
        clipData.getClass();
        int itemCount = clipData.getItemCount();
        for (int i2 = 0; i2 < itemCount; i2++) {
            ClipData clipData2 = intent.getClipData();
            clipData2.getClass();
            Uri uri = clipData2.getItemAt(i2).getUri();
            if (uri != null) {
                ReactApplicationContext f2 = qn1Var.b().b.f();
                if (f2 == null) {
                    ya.i("React Application Context is null");
                    return null;
                }
                ContentResolver contentResolver2 = f2.getContentResolver();
                contentResolver2.getClass();
                contentResolver2.takePersistableUriPermission(uri, flags);
                int ordinal2 = hx1Var.ordinal();
                if (ordinal2 == 0) {
                    fileSystemFile = new FileSystemFile(uri);
                } else {
                    if (ordinal2 != 1) {
                        ka1.a();
                        return null;
                    }
                    fileSystemFile = new FileSystemDirectory(uri);
                }
                arrayList.add(fileSystemFile);
            }
        }
        return new bi0(arrayList);
    }

    public rn1 J(eg2 eg2Var) {
        ae1 ae1Var;
        eg2Var.getClass();
        xo0 c = eg2Var.c();
        Class<?> declaringClass = eg2Var.a.getDeclaringClass();
        eg2 eg2Var2 = declaringClass != null ? new eg2(declaringClass) : null;
        if (eg2Var2 != null) {
            rn1 J = J(eg2Var2);
            sl1 l0 = J != null ? J.l0() : null;
            cr a = l0 != null ? l0.a(eg2Var.e(), hs1.o) : null;
            if (a instanceof rn1) {
                return (rn1) a;
            }
        } else if (c != null && (ae1Var = (ae1) us.k0(zk2.w(((be1) this.i).c(c.b())))) != null) {
            ge1 ge1Var = ae1Var.q.d;
            ge1Var.getClass();
            return ge1Var.v(eg2Var.e(), eg2Var);
        }
        return null;
    }

    @Override // defpackage.ls0
    public ls0 a(u40 u40Var) {
        u40Var.getClass();
        return this;
    }

    @Override // defpackage.ls0
    public ms0 build() {
        return (xd0) this.i;
    }

    @Override // defpackage.ra1
    public String c(SecureStoreOptions secureStoreOptions) {
        secureStoreOptions.getClass();
        return st2.j("RSA/None/PKCS1Padding:", secureStoreOptions.getKeychainService());
    }

    @Override // defpackage.ls0
    public ls0 d() {
        return this;
    }

    @Override // defpackage.ai2
    public zh2 e(my myVar) {
        return new my(myVar, 0, (yi0) this.i);
    }

    @Override // defpackage.ls0
    public ls0 f(List list) {
        return this;
    }

    @Override // defpackage.ls0
    public ls0 g(pn1 pn1Var) {
        return this;
    }

    @Override // defpackage.a31
    public gj2 getReturnType() {
        return gj2.MAP;
    }

    @Override // defpackage.fm1
    public boolean h(hm1 hm1Var, MenuItem menuItem) {
        ir1 ir1Var = ((vi) this.i).l;
        return (ir1Var == null || g03.d((g03) ((ej) ir1Var).i, menuItem)) ? false : true;
    }

    @Override // defpackage.ls0
    public ls0 i() {
        return this;
    }

    @Override // defpackage.xa3
    public int j(Object obj) {
        return ((xa3) this.i).j(((jy) obj).b.u());
    }

    @Override // defpackage.ls0
    public ls0 k(ed1 ed1Var) {
        ed1Var.getClass();
        return this;
    }

    @Override // defpackage.ls0
    public ls0 m() {
        return this;
    }

    @Override // defpackage.ls0
    public ls0 n(k00 k00Var) {
        k00Var.getClass();
        return this;
    }

    @Override // defpackage.ce3
    public zd3 o(Class cls, ap1 ap1Var) {
        wl2 wl2Var = null;
        for (ae3 ae3Var : (ae3[]) this.i) {
            if (ae3Var.a.equals(cls)) {
                wl2Var = new wl2();
            }
        }
        if (wl2Var != null) {
            return wl2Var;
        }
        ya.i("No initializer set for given class ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.rm
    public void onFailure(km kmVar, IOException iOException) {
        if (((vd2) kmVar).s) {
            return;
        }
        ((InspectorNetworkRequestListener) this.i).onError(iOException.getMessage());
    }

    @Override // defpackage.rm
    public void onResponse(km kmVar, xi2 xi2Var) {
        InspectorNetworkRequestListener inspectorNetworkRequestListener = (InspectorNetworkRequestListener) this.i;
        xu0 xu0Var = xi2Var.n;
        HashMap hashMap = new HashMap();
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeSet treeSet = new TreeSet(comparator);
        int size = xu0Var.size();
        for (int i = 0; i < size; i++) {
            treeSet.add(xu0Var.h(i));
        }
        Set<String> unmodifiableSet = Collections.unmodifiableSet(treeSet);
        unmodifiableSet.getClass();
        for (String str : unmodifiableSet) {
            hashMap.put(str, xu0Var.c(str));
        }
        inspectorNetworkRequestListener.onHeaders(xi2Var.l, hashMap);
        try {
            yi2 yi2Var = xi2Var.o;
            if (yi2Var != null) {
                try {
                    InputStream b = yi2Var.b();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        try {
                            int read = b.read(bArr);
                            if (read == -1) {
                                break;
                            } else {
                                inspectorNetworkRequestListener.onData(new String(bArr, 0, read, zo.a));
                            }
                        } finally {
                        }
                    }
                    b.close();
                } finally {
                }
            }
            inspectorNetworkRequestListener.onCompletion();
            wu1.h(yi2Var, null);
        } catch (IOException e) {
            inspectorNetworkRequestListener.onError(e.getMessage());
        }
    }

    @Override // defpackage.oz
    public Iterable p(Object obj) {
        q51 q51Var = (q51) this.i;
        Collection d = ((rn1) obj).s().d();
        d.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = d.iterator();
        while (it.hasNext()) {
            cr c = ((ed1) it.next()).h0().c();
            ud1 ud1Var = null;
            cr a = c != null ? c.a() : null;
            rn1 rn1Var = a instanceof rn1 ? (rn1) a : null;
            if (rn1Var != null && (ud1Var = q51Var.e(rn1Var)) == null) {
                ud1Var = rn1Var;
            }
            if (ud1Var != null) {
                arrayList.add(ud1Var);
            }
        }
        return arrayList;
    }

    @Override // defpackage.ls0
    public ls0 q(int i) {
        if (i != 0) {
            return this;
        }
        throw null;
    }

    @Override // defpackage.ls0
    public ls0 r(pd1 pd1Var) {
        return this;
    }

    @Override // defpackage.a31
    public Object s(Object obj) {
        Record record = (Record) obj;
        if (record != null) {
            return aq1.x0(record, (mv1) this.i);
        }
        return null;
    }

    @Override // defpackage.ls0
    public ls0 t(gp1 gp1Var) {
        gp1Var.getClass();
        return this;
    }

    public String toString() {
        switch (this.h) {
            case 16:
                StringBuilder sb = new StringBuilder();
                ae1 ae1Var = (ae1) this.i;
                sb.append(ae1Var);
                sb.append(": ");
                sb.append(((Map) pa3.N(ae1Var.p, ae1.t[0])).keySet());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ls0
    public ls0 u() {
        return this;
    }

    @Override // defpackage.ww
    public List v(sw0 sw0Var) {
        rw0 rw0Var;
        String str;
        zc0 zc0Var = zc0.h;
        sw0Var.getClass();
        try {
            Map<String, List<String>> map = ((CookieHandler) this.i).get(sw0Var.g(), ad0.h);
            map.getClass();
            ArrayList arrayList = null;
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if ("Cookie".equalsIgnoreCase(key) || "Cookie2".equalsIgnoreCase(key)) {
                    value.getClass();
                    if (value.isEmpty()) {
                        continue;
                    } else {
                        for (String str2 : value) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            str2.getClass();
                            ArrayList arrayList2 = new ArrayList();
                            int length = str2.length();
                            int i = 0;
                            while (i < length) {
                                int e = ka3.e(i, length, str2, ";,");
                                int f = ka3.f(str2, '=', i, e);
                                int m = ka3.m(i, f, str2);
                                String substring = str2.substring(m, ka3.n(m, f, str2));
                                if (!gy2.D0(substring, "$", false)) {
                                    if (f < e) {
                                        int m2 = ka3.m(f + 1, e, str2);
                                        str = str2.substring(m2, ka3.n(m2, e, str2));
                                    } else {
                                        str = "";
                                    }
                                    if (gy2.D0(str, "\"", false) && str.endsWith("\"")) {
                                        str = str.substring(1, str.length() - 1);
                                    }
                                    if (!a21.h(yx2.f1(substring).toString(), substring)) {
                                        ya.i("name is not trimmed");
                                        return null;
                                    }
                                    if (!a21.h(yx2.f1(str).toString(), str)) {
                                        ya.i("value is not trimmed");
                                        return null;
                                    }
                                    String str3 = sw0Var.e;
                                    str3.getClass();
                                    String B0 = ir0.B0(str3);
                                    if (B0 == null) {
                                        ya.i("unexpected domain: ".concat(str3));
                                        return null;
                                    }
                                    arrayList2.add(new vw(substring, str, 253402300799999L, B0, "/", false, false, false, false));
                                }
                                i = e + 1;
                            }
                            arrayList.addAll(arrayList2);
                        }
                    }
                }
            }
            if (arrayList == null) {
                return zc0Var;
            }
            List unmodifiableList = Collections.unmodifiableList(arrayList);
            unmodifiableList.getClass();
            return unmodifiableList;
        } catch (IOException e2) {
            ox1 ox1Var = ox1.a;
            ox1 ox1Var2 = ox1.a;
            StringBuilder sb = new StringBuilder("Loading cookies failed for ");
            try {
                rw0Var = new rw0(0);
                rw0Var.e(sw0Var, "/...");
            } catch (IllegalArgumentException unused) {
                rw0Var = null;
            }
            sw0 b = rw0Var != null ? rw0Var.b() : null;
            b.getClass();
            sb.append(b);
            String sb2 = sb.toString();
            ox1Var2.getClass();
            ox1.i(sb2, 5, e2);
            return zc0Var;
        }
    }

    @Override // defpackage.ra1
    public KeyStore.Entry w(KeyStore keyStore, SecureStoreOptions secureStoreOptions) {
        keyStore.getClass();
        secureStoreOptions.getClass();
        throw new hi0("Tried to initialize HybridAESEncryptor key store entry on Android SDK >= 23. This shouldn't happen. If you see this message report an issue at https://github.com/expo/expo.", 21);
    }

    @Override // defpackage.fm1
    public void x(hm1 hm1Var) {
    }

    @Override // defpackage.ww
    public void y(sw0 sw0Var, List list) {
        rw0 rw0Var;
        sw0Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vw vwVar = (vw) it.next();
            vwVar.getClass();
            arrayList.add(vwVar.a(true));
        }
        try {
            ((CookieHandler) this.i).put(sw0Var.g(), uj1.k0(new Pair("Set-Cookie", arrayList)));
        } catch (IOException e) {
            ox1 ox1Var = ox1.a;
            ox1 ox1Var2 = ox1.a;
            StringBuilder sb = new StringBuilder("Saving cookies failed for ");
            try {
                rw0Var = new rw0(0);
                rw0Var.e(sw0Var, "/...");
            } catch (IllegalArgumentException unused) {
                rw0Var = null;
            }
            sw0 b = rw0Var != null ? rw0Var.b() : null;
            b.getClass();
            sb.append(b);
            String sb2 = sb.toString();
            ox1Var2.getClass();
            ox1.i(sb2, 5, e);
        }
    }

    @Override // defpackage.ra1
    public String z(SecureStoreOptions secureStoreOptions, boolean z) {
        secureStoreOptions.getClass();
        return st2.k(c(secureStoreOptions), ":", z ? "keystoreAuthenticated" : "keystoreUnauthenticated");
    }
}
