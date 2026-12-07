function traverse(arg0, arg1) {
  if (arg0 instanceof closure_2_2.default) {
    if (typeof arg1 === "number") {
      arg0.setValue(arg1);
    }
  } else if (arg0 instanceof closure_2_3.default) {
    if (typeof arg1 === "object") {
      closure_1_1(arg0.x, arg1.x);
      closure_1_1(arg0.y, arg1.y);
    }
  } else if (typeof arg0 === "object") {
    for (const key10008 in arg0) {
      let tmp3 = key10008;
      let tmp4 = closure_1_1;
      let tmp5 = closure_1_1(arg0[key10008], arg1[key10008]);
      continue;
    }
  }
}
