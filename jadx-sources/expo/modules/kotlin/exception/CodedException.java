package expo.modules.kotlin.exception;

import io.github.expo.modules.v2.JavaScriptThrowable;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001R\u0011\u0010\u0005\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lexpo/modules/kotlin/exception/CodedException;", "Lio/github/expo/modules/v2/JavaScriptThrowable;", "", "getCode", "()Ljava/lang/String;", "code", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class CodedException extends JavaScriptThrowable {
    public String h;

    @Override // io.github.expo.modules.v2.JavaScriptThrowable
    public final String getCode() {
        String str = this.h;
        if (str != null) {
            return str;
        }
        String simpleName = getClass().getSimpleName();
        Pattern compile = Pattern.compile("(Exception)$");
        compile.getClass();
        String replaceAll = compile.matcher(simpleName).replaceAll("");
        replaceAll.getClass();
        Pattern compile2 = Pattern.compile("(.)([A-Z])");
        compile2.getClass();
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll("$1_$2");
        replaceAll2.getClass();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String upperCase = replaceAll2.toUpperCase(locale);
        upperCase.getClass();
        return "ERR_".concat(upperCase);
    }
}
