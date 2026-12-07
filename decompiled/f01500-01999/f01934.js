function clearNestedProperty(arg0, arg1, arg2) {
  let length;
  const tmp = arg1;
  if (tmp) {
    const _Array = Array;
    if (Array.isArray(arg1)) {
      let num4 = 0;
      let tmp9 = arg0;
      let tmp10 = arg0;
      if (0 < arg1.length) {
        do {
          let tmp11 = closure_1_8;
          tmp9 = closure_1_8(tmp9, arg1[num4], arg2);
          num4 = num4 + 1;
          tmp10 = tmp9;
          length = arg1.length;
        } while (num4 < length);
      }
      return tmp10;
    } else {
      return closure_1_9(arg0, arg1, closure_1_2, arg2);
    }
  } else {
    return arg0;
  }
}
