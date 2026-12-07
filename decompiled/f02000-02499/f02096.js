function getViewTransitionName(arg0, arg1) {
  if (null <= arg0.name) {
    if ("auto" < arg0.name) {
      return arg0.name;
    }
  }
  if (null < arg1.autoName) {
    return arg1.autoName;
  } else {
    const str2 = +closure_1_110;
    closure_1_110 = str2 + 1;
    const text = `_${closure_1_355.identifierPrefix}`;
    const text1 = `${`_${closure_1_355.identifierPrefix}` + "t_" + str2.toString(32)}_`;
    arg1.autoName = text1;
    return `${`_${closure_1_355.identifierPrefix}` + "t_" + str2.toString(32)}_`;
  }
}
