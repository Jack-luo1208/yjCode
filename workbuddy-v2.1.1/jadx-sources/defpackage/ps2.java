package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ps2 extends o0 {
    public final /* synthetic */ int i = 0;
    public ReactApplicationContext j;
    public Uri k;

    public /* synthetic */ ps2(o0 o0Var) {
        super(o0Var);
    }

    public ps2(ps2 ps2Var, ReactApplicationContext reactApplicationContext, Uri uri) {
        super(ps2Var);
        this.j = reactApplicationContext;
        this.k = uri;
    }

    @Override // defpackage.o0
    public final boolean A0() {
        switch (this.i) {
            case 0:
                String S = m83.S(this.j, this.k, "mime_type");
                if (!"vnd.android.document/directory".equals(S) && !TextUtils.isEmpty(S)) {
                    break;
                }
                break;
            default:
                String S2 = m83.S(this.j, this.k, "mime_type");
                if (!"vnd.android.document/directory".equals(S2) && !TextUtils.isEmpty(S2)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // defpackage.o0
    public final long C0() {
        switch (this.i) {
        }
        return m83.R(this.j, this.k, "last_modified", 0L);
    }

    @Override // defpackage.o0
    public final long D0() {
        switch (this.i) {
        }
        return m83.R(this.j, this.k, "_size", 0L);
    }

    @Override // defpackage.o0
    public final o0[] E0() {
        switch (this.i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                ReactApplicationContext reactApplicationContext = this.j;
                ContentResolver contentResolver = reactApplicationContext.getContentResolver();
                Uri uri = this.k;
                Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
                ArrayList arrayList = new ArrayList();
                Cursor cursor = null;
                try {
                    try {
                        cursor = contentResolver.query(buildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                        while (cursor.moveToNext()) {
                            arrayList.add(DocumentsContract.buildDocumentUriUsingTree(uri, cursor.getString(0)));
                        }
                    } catch (Exception e) {
                        Log.w("DocumentFile", "Failed query: " + e);
                        if (cursor != null) {
                            try {
                                st2.t(cursor);
                            } catch (RuntimeException e2) {
                                throw e2;
                            }
                        }
                    }
                    try {
                        st2.t(cursor);
                        Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[0]);
                        o0[] o0VarArr = new o0[uriArr.length];
                        for (int i = 0; i < uriArr.length; i++) {
                            o0VarArr[i] = new ps2(this, reactApplicationContext, uriArr[i]);
                        }
                        return o0VarArr;
                    } catch (RuntimeException e3) {
                        throw e3;
                    }
                } catch (Throwable th) {
                    if (cursor == null) {
                        throw th;
                    }
                    try {
                        st2.t(cursor);
                        throw th;
                    } catch (RuntimeException e4) {
                        throw e4;
                    } catch (Exception unused) {
                        throw th;
                    }
                }
        }
    }

    @Override // defpackage.o0
    public final boolean m0() {
        switch (this.i) {
            case 0:
                ReactApplicationContext reactApplicationContext = this.j;
                Uri uri = this.k;
                if (reactApplicationContext.checkCallingOrSelfUriPermission(uri, 1) != 0 || TextUtils.isEmpty(m83.S(reactApplicationContext, uri, "mime_type"))) {
                    break;
                }
                break;
            default:
                ReactApplicationContext reactApplicationContext2 = this.j;
                Uri uri2 = this.k;
                if (reactApplicationContext2.checkCallingOrSelfUriPermission(uri2, 1) != 0 || TextUtils.isEmpty(m83.S(reactApplicationContext2, uri2, "mime_type"))) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // defpackage.o0
    public final boolean n0() {
        switch (this.i) {
        }
        return m83.h(this.j, this.k);
    }

    @Override // defpackage.o0
    public final o0 q0(String str) {
        Uri uri;
        switch (this.i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                ReactApplicationContext reactApplicationContext = this.j;
                try {
                    uri = DocumentsContract.createDocument(reactApplicationContext.getContentResolver(), this.k, "vnd.android.document/directory", str);
                } catch (Exception unused) {
                    uri = null;
                }
                if (uri != null) {
                    return new ps2(this, reactApplicationContext, uri);
                }
                return null;
        }
    }

    @Override // defpackage.o0
    public final o0 r0(String str, String str2) {
        Uri uri;
        switch (this.i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                ReactApplicationContext reactApplicationContext = this.j;
                try {
                    uri = DocumentsContract.createDocument(reactApplicationContext.getContentResolver(), this.k, str, str2);
                } catch (Exception unused) {
                    uri = null;
                }
                if (uri != null) {
                    return new ps2(this, reactApplicationContext, uri);
                }
                return null;
        }
    }

    @Override // defpackage.o0
    public final boolean s0() {
        switch (this.i) {
        }
        return DocumentsContract.deleteDocument(this.j.getContentResolver(), this.k);
    }

    @Override // defpackage.o0
    public final boolean t0() {
        switch (this.i) {
        }
        return m83.p(this.j, this.k);
    }

    @Override // defpackage.o0
    public final String v0() {
        switch (this.i) {
        }
        return m83.S(this.j, this.k, "_display_name");
    }

    @Override // defpackage.o0
    public final String x0() {
        switch (this.i) {
            case 0:
                String S = m83.S(this.j, this.k, "mime_type");
                if ("vnd.android.document/directory".equals(S)) {
                    return null;
                }
                return S;
            default:
                String S2 = m83.S(this.j, this.k, "mime_type");
                if ("vnd.android.document/directory".equals(S2)) {
                    return null;
                }
                return S2;
        }
    }

    @Override // defpackage.o0
    public final Uri y0() {
        switch (this.i) {
        }
        return this.k;
    }

    @Override // defpackage.o0
    public final boolean z0() {
        switch (this.i) {
        }
        return "vnd.android.document/directory".equals(m83.S(this.j, this.k, "mime_type"));
    }
}
