function f11130(arg0, arg1, arg2) {
  const obj = closure_4_3;
  if (closure_4_3.isDynamicPart(arg1)) {
    let num = 0;
    if (closure_1_2) {
      num = tmp - 1;
    }
    const tmp3 = closure_2_2[arg1];
    let tmp5;
    const getParamValue = obj.getParamValue;
    if (tmp3 != null) {
      tmp5 = tmp3[arg2 + num];
    }
    const paramValue = getParamValue(arg1, tmp5);
    if (paramValue) {
      const replacePartResult = obj.replacePart(arg1);
      const tmp9 = closure_1_1;
      let tmp10;
      if (closure_1_1 != null) {
        const parse = tmp9.parse;
        if (parse != null) {
          tmp10 = parse[replacePartResult];
        }
      }
      let tmp11 = paramValue;
      if (tmp10) {
        const parse2 = tmp9.parse;
        tmp11 = parse2[replacePartResult](paramValue);
      }
      arg0[replacePartResult] = tmp11;
    }
    return arg0;
  } else {
    return arg0;
  }
}
