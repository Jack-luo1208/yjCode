package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class yy1 {
    public static final k41 a = new k41(ft1.i, false);
    public static final k41 b;
    public static final k41 c;
    public static final LinkedHashMap d;

    static {
        ft1 ft1Var = ft1.j;
        b = new k41(ft1Var, false);
        c = new k41(ft1Var, true);
        String concat = "java/lang/".concat("Object");
        String concat2 = "java/util/function/".concat("Predicate");
        String concat3 = "java/util/function/".concat("Function");
        String concat4 = "java/util/function/".concat("Consumer");
        String concat5 = "java/util/function/".concat("BiFunction");
        String concat6 = "java/util/function/".concat("BiConsumer");
        String concat7 = "java/util/function/".concat("UnaryOperator");
        String concat8 = "java/util/".concat("stream/Stream");
        String concat9 = "java/util/".concat("Optional");
        sq sqVar = new sq(2);
        new jp0(sqVar, "java/util/".concat("Iterator"), 29, false).M0("forEachRemaining", null, new vy1(concat4, 0));
        new jp0(sqVar, "java/lang/".concat("Iterable"), 29, false).M0("spliterator", null, new tj0(28));
        jp0 jp0Var = new jp0(sqVar, "java/util/".concat("Collection"), 29, false);
        jp0Var.M0("removeIf", null, new vy1(concat2, 17));
        jp0Var.M0("stream", null, new vy1(concat8, 26));
        jp0Var.M0("parallelStream", null, new xy1(concat8, 1));
        jp0 jp0Var2 = new jp0(sqVar, "java/util/".concat("List"), 29, false);
        jp0Var2.M0("replaceAll", null, new xy1(concat7, 2));
        jp0Var2.M0("addFirst", "2.1", new xy1(concat, 3));
        jp0Var2.M0("addLast", "2.1", new xy1(concat, 4));
        jp0Var2.M0("removeFirst", "2.1", new xy1(concat, 5));
        jp0Var2.M0("removeLast", "2.1", new xy1(concat, 6));
        jp0 jp0Var3 = new jp0(sqVar, "java/util/".concat("LinkedList"), 29, false);
        jp0Var3.M0("addFirst", "2.1", new vy1(concat, 1));
        jp0Var3.M0("addLast", "2.1", new vy1(concat, 2));
        jp0Var3.M0("removeFirst", "2.1", new vy1(concat, 3));
        jp0Var3.M0("removeLast", "2.1", new vy1(concat, 4));
        jp0 jp0Var4 = new jp0(sqVar, "java/util/".concat("LinkedHashSet"), 29, false);
        jp0Var4.M0("addFirst", "2.2", new vy1(concat, 5));
        jp0Var4.M0("addLast", "2.2", new vy1(concat, 6));
        jp0Var4.M0("removeFirst", "2.2", new vy1(concat, 7));
        jp0Var4.M0("removeLast", "2.2", new vy1(concat, 8));
        jp0Var4.M0("getFirst", "2.2", new vy1(concat, 9));
        jp0Var4.M0("getLast", "2.2", new vy1(concat, 10));
        jp0 jp0Var5 = new jp0(sqVar, "java/util/".concat("Map"), 29, false);
        jp0Var5.M0("forEach", null, new vy1(concat6, 11));
        jp0Var5.M0("putIfAbsent", null, new vy1(concat, 12));
        jp0Var5.M0("replace", null, new vy1(concat, 13));
        jp0Var5.M0("replace", null, new vy1(concat, 14));
        jp0Var5.M0("replaceAll", null, new vy1(concat5, 15));
        jp0Var5.M0("compute", null, new wy1(concat, 0, concat5));
        jp0Var5.M0("computeIfAbsent", null, new wy1(concat, 1, concat3));
        jp0Var5.M0("computeIfPresent", null, new wy1(concat, 2, concat5));
        jp0Var5.M0("merge", null, new wy1(concat, 3, concat5));
        jp0 jp0Var6 = new jp0(sqVar, "java/util/".concat("LinkedHashMap"), 29, false);
        jp0Var6.M0("putFirst", "2.2", new vy1(concat, 16));
        jp0Var6.M0("putLast", "2.2", new vy1(concat, 18));
        jp0 jp0Var7 = new jp0(sqVar, concat9, 29, false);
        jp0Var7.M0("empty", null, new vy1(concat9, 19));
        jp0Var7.M0("of", null, new wy1(concat, 4, concat9));
        jp0Var7.M0("ofNullable", null, new wy1(concat, 5, concat9));
        jp0Var7.M0("get", null, new vy1(concat, 20));
        jp0Var7.M0("ifPresent", null, new vy1(concat4, 21));
        new jp0(sqVar, "java/lang/".concat("ref/Reference"), 29, false).M0("get", null, new vy1(concat, 22));
        new jp0(sqVar, concat2, 29, false).M0("test", null, new vy1(concat, 23));
        new jp0(sqVar, "java/util/function/".concat("BiPredicate"), 29, false).M0("test", null, new vy1(concat, 24));
        new jp0(sqVar, concat4, 29, false).M0("accept", null, new vy1(concat, 25));
        new jp0(sqVar, concat6, 29, false).M0("accept", null, new vy1(concat, 27));
        new jp0(sqVar, concat3, 29, false).M0("apply", null, new vy1(concat, 28));
        new jp0(sqVar, concat5, 29, false).M0("apply", null, new vy1(concat, 29));
        new jp0(sqVar, "java/util/function/".concat("Supplier"), 29, false).M0("get", null, new xy1(concat, 0));
        d = sqVar.a;
    }
}
