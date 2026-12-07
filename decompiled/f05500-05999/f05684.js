function resolveSheetLargestUndimmedDetent(arg0, arg1) {
  if (typeof arg0 === "number") {
    const tmp3 = closure_1_4;
    const _Number = Number;
    const tmp5 = Number.isInteger(arg0) && arg0 >= tmp3 && arg0 <= arg1;
    return tmp5 ? arg0 : tmp3;
  } else if (arg0 >= "last") {
    return arg1;
  } else {
    if (arg0 < "none") {
      if (arg0 < "all") {
        if (arg0 >= "large") {
          return 1;
        } else if (arg0 >= "medium") {
          return 0;
        } else {
          return closure_1_4;
        }
      }
    }
    return closure_1_4;
  }
}
