package defpackage;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.securestore.SecureStoreOptions;
import java.security.KeyStore;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Llp2;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "expo-secure-store_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class lp2 extends qn1 {
    public final ls1 c = new ls1(12);
    public KeyStore d;
    public oc0 e;
    public ie f;

    public static final Object d(lp2 lp2Var, String str, SecureStoreOptions secureStoreOptions, ez2 ez2Var) {
        SharedPreferences k = lp2Var.k();
        if (k.contains(e(str, secureStoreOptions.getKeychainService())) || k.contains(str)) {
            return lp2Var.l(str, k, secureStoreOptions, ez2Var);
        }
        return null;
    }

    public static String e(String str, String str2) {
        return st2.k(str2, "-", str);
    }

    public static void n(JSONObject jSONObject, SharedPreferences sharedPreferences, String str, boolean z, String str2) {
        jSONObject.put("usesKeystoreSuffix", true);
        jSONObject.put("keystoreAlias", str2);
        jSONObject.put("requireAuthentication", z);
        String jSONObject2 = jSONObject.toString();
        jSONObject2.getClass();
        if (jSONObject2.length() == 0) {
            throw new tl2(jv1.g("Could not JSON-encode the encrypted item for SecureStore - the string ", jSONObject2, " is null or empty"), str, str2, null);
        }
        sharedPreferences.edit().putString(str, jSONObject2).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x04d9 A[Catch: all -> 0x0514, TryCatch #9 {all -> 0x0514, blocks: (B:3:0x002c, B:6:0x008b, B:9:0x00d3, B:205:0x0107, B:208:0x010c, B:211:0x0119, B:212:0x0111, B:11:0x011e, B:14:0x0182, B:178:0x01b6, B:181:0x01bb, B:184:0x01c8, B:185:0x01c0, B:16:0x01cd, B:19:0x0229, B:22:0x0271, B:136:0x02a5, B:139:0x02aa, B:142:0x02b7, B:143:0x02af, B:24:0x02bc, B:27:0x02df, B:30:0x0336, B:104:0x036a, B:107:0x036f, B:110:0x037c, B:111:0x0374, B:32:0x0381, B:35:0x03a4, B:38:0x03fd, B:72:0x0432, B:75:0x0437, B:78:0x0444, B:79:0x043c, B:40:0x0449, B:42:0x045b, B:44:0x04c2, B:47:0x04ed, B:52:0x04d9, B:54:0x04df, B:55:0x04e4, B:56:0x046b, B:58:0x0475, B:59:0x047f, B:61:0x0487, B:62:0x0491, B:64:0x0499, B:65:0x04a3, B:67:0x04a9, B:68:0x04b7, B:82:0x042c, B:86:0x03e5, B:89:0x03ea, B:92:0x03f7, B:93:0x03ef, B:96:0x03df, B:97:0x0390, B:99:0x0396, B:100:0x039b, B:114:0x0365, B:118:0x031e, B:121:0x0323, B:124:0x0330, B:125:0x0328, B:128:0x0319, B:129:0x02cb, B:131:0x02d1, B:132:0x02d6, B:146:0x02a0, B:150:0x0259, B:153:0x025e, B:156:0x026b, B:157:0x0263, B:160:0x0254, B:164:0x0211, B:167:0x0216, B:170:0x0223, B:171:0x021b, B:174:0x020c, B:188:0x01b1, B:192:0x016a, B:195:0x016f, B:198:0x017c, B:199:0x0174, B:202:0x0165, B:215:0x0101, B:218:0x00bb, B:221:0x00c0, B:224:0x00cd, B:225:0x00c5, B:228:0x00b5, B:231:0x0073, B:234:0x0078, B:237:0x0085, B:238:0x007d, B:241:0x006e, B:204:0x00ed, B:190:0x0155, B:102:0x0350, B:162:0x01fc, B:70:0x0417, B:230:0x005f, B:176:0x019c, B:148:0x0244, B:217:0x00a6, B:116:0x0309, B:84:0x03cf, B:134:0x028b), top: B:2:0x002c, inners: #0, #1, #2, #3, #4, #5, #6, #7, #8, #10, #11, #12 }] */
    @Override // defpackage.qn1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.un1 a() {
        /*
            Method dump skipped, instructions count: 1305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp2.a():un1");
    }

    public final void f(String str, SecureStoreOptions secureStoreOptions) {
        SharedPreferences k = k();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(j());
        defaultSharedPreferences.getClass();
        String e = e(str, secureStoreOptions.getKeychainService());
        str.getClass();
        boolean commit = k.edit().remove(e).remove(str).commit();
        boolean commit2 = defaultSharedPreferences.edit().remove(str).commit();
        if (!commit || !commit2) {
            throw new bs("Could not delete the item from SecureStore", str, secureStoreOptions.getKeychainService(), null, 4);
        }
    }

    public final KeyStore.Entry g(Class cls, ra1 ra1Var, SecureStoreOptions secureStoreOptions, boolean z) {
        String z2 = ra1Var.z(secureStoreOptions, z);
        KeyStore keyStore = this.d;
        if (keyStore == null) {
            a21.Z("keyStore");
            throw null;
        }
        if (!keyStore.containsAlias(z2)) {
            return null;
        }
        KeyStore keyStore2 = this.d;
        if (keyStore2 == null) {
            a21.Z("keyStore");
            throw null;
        }
        KeyStore.Entry entry = keyStore2.getEntry(z2, null);
        if (cls.isInstance(entry)) {
            KeyStore.Entry entry2 = (KeyStore.Entry) cls.cast(entry);
            if (entry2 != null) {
                return entry2;
            }
            throw new hi0(jv1.g("The entry for the keystore alias \"", z2, "\" couldn't be cast to the correct class"), 21);
        }
        throw new hi0("The entry for the keystore alias \"" + z2 + "\" is not a " + cls.getSimpleName(), 21);
    }

    public final KeyStore.Entry h(Class cls, ra1 ra1Var, SecureStoreOptions secureStoreOptions, boolean z, boolean z2) {
        if (z2) {
            return g(cls, ra1Var, secureStoreOptions, z);
        }
        String c = ra1Var.c(secureStoreOptions);
        KeyStore keyStore = this.d;
        if (keyStore == null) {
            a21.Z("keyStore");
            throw null;
        }
        if (keyStore.containsAlias(ra1Var.c(secureStoreOptions))) {
            KeyStore keyStore2 = this.d;
            if (keyStore2 == null) {
                a21.Z("keyStore");
                throw null;
            }
            KeyStore.Entry entry = keyStore2.getEntry(c, null);
            if (cls.isInstance(entry)) {
                return (KeyStore.Entry) cls.cast(entry);
            }
        }
        return null;
    }

    public final KeyStore.Entry i(ra1 ra1Var, SecureStoreOptions secureStoreOptions, boolean z) {
        KeyStore.Entry g = g(KeyStore.SecretKeyEntry.class, ra1Var, secureStoreOptions, z);
        if (g != null) {
            return g;
        }
        if (z) {
            ie ieVar = this.f;
            if (ieVar == null) {
                a21.Z("authenticationHelper");
                throw null;
            }
            ieVar.a();
        }
        KeyStore keyStore = this.d;
        if (keyStore != null) {
            return ra1Var.w(keyStore, secureStoreOptions);
        }
        a21.Z("keyStore");
        throw null;
    }

    public final ReactApplicationContext j() {
        ReactApplicationContext f = b().b.f();
        if (f != null) {
            return f;
        }
        throw new bs(16);
    }

    public final SharedPreferences k() {
        SharedPreferences sharedPreferences = j().getSharedPreferences("SecureStore", 0);
        sharedPreferences.getClass();
        return sharedPreferences;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final java.lang.Object l(java.lang.String r17, android.content.SharedPreferences r18, expo.modules.securestore.SecureStoreOptions r19, defpackage.rw r20) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp2.l(java.lang.String, android.content.SharedPreferences, expo.modules.securestore.SecureStoreOptions, rw):java.lang.Object");
    }

    public final void m(String str, String str2) {
        KeyStore keyStore = this.d;
        if (keyStore == null) {
            a21.Z("keyStore");
            throw null;
        }
        keyStore.deleteEntry(str);
        SharedPreferences k = k();
        Map<String, ?> all = k.getAll();
        all.getClass();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            String str3 = value instanceof String ? (String) value : null;
            if (str3 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    String optString = jSONObject.optString("keystoreAlias");
                    if (optString != null && jSONObject.optBoolean("requireAuthentication", false) && a21.h(str2, optString)) {
                        k.edit().remove(key).apply();
                        Log.w("ExpoSecureStore", "Removing entry: " + key + " due to the encryption key being deleted");
                    }
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(10:5|6|7|8|(1:(1:(3:12|13|14)(2:16|17))(4:18|19|20|21))(2:52|(2:54|(2:56|57)(2:58|59))(5:60|(2:76|77)|62|63|(3:65|(1:67)|34)(2:68|69)))|22|23|(1:25)|27|28))|88|6|7|8|(0)(0)|22|23|(0)|27|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0111, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0112, code lost:
    
        r6 = r4;
        r4 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x016e, code lost:
    
        if (o(r4, r5, r6, true, r7) == r11) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x010e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x010f, code lost:
    
        r14 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x010b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x010c, code lost:
    
        r14 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ff A[Catch: Exception -> 0x010b, GeneralSecurityException -> 0x010e, KeyPermanentlyInvalidatedException -> 0x0111, CodedException -> 0x013f, TRY_LEAVE, TryCatch #6 {CodedException -> 0x013f, blocks: (B:20:0x0048, B:23:0x00e5, B:25:0x00ff, B:77:0x0092, B:63:0x00b4, B:65:0x00c6, B:68:0x012b, B:69:0x0130), top: B:8:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.String r15, java.lang.String r16, expo.modules.securestore.SecureStoreOptions r17, boolean r18, defpackage.rw r19) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp2.o(java.lang.String, java.lang.String, expo.modules.securestore.SecureStoreOptions, boolean, rw):java.lang.Object");
    }
}
