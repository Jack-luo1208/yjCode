function traverse(arg0, arg1) {
  if (arg0 instanceof closure_2_2.default) {
    arg0.__makeNative(closure_1_1);
    const obj = { nativeEventPath: null, animatedValueTag: null };
    obj.nativeEventPath = arg1;
    const push = closure_1_2.push;
    obj.animatedValueTag = arg0.__getNativeTag();
    push(obj);
  } else if (arg0 instanceof closure_2_3.default) {
    closure_1_3(arg0.x, arg1.concat("x"));
    closure_1_3(arg0.y, arg1.concat("y"));
  } else if (typeof arg0 === "object") {
    for (const key10008 in arg0) {
      let tmp10 = key10008;
      let tmp11 = closure_1_3;
      let tmp12 = closure_1_3(arg0[key10008], arg1.concat(key10008));
      continue;
    }
  }
}
