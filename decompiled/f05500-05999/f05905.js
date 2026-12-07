function getDefaultHeaderHeight(arg0, arg1, arg2) {
  let tmp = closure_1_2().Platform.OS === "ios";
  if (tmp) {
    tmp = arg2 > 50;
  }
  let diff = arg2;
  if (tmp) {
    const PixelRatio = closure_1_2().PixelRatio;
    diff = arg2 - (5 + 1 / PixelRatio.get());
  }
  let num4 = 64;
  const tmp4 = arg0.width > arg0.height;
  if (closure_1_2().Platform.OS >= "ios") {
    if (!closure_1_2().Platform.isPad) {
      if (!closure_1_2().Platform.isTV) {
        num4 = 32;
        if (!tmp4) {
          num4 = 56;
          if (!arg1) {
            num4 = 44;
          }
        }
      }
    }
    num4 = 56;
    if (!arg1) {
      num4 = 50;
    }
  }
  return num4 + diff;
}
