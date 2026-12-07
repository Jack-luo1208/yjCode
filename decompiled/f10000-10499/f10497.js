function f10497(arg0) {
  let rect;
  try {
    rect = closure_1_1;
  } catch (e) {
    let tmp2 = rect;
    if (arg0) {
      tmp2 = rect;
      if (rect.bottom >= arg0.bottom) {
        tmp2 = rect;
        if (rect.left >= arg0.left) {
          tmp2 = rect;
          if (rect.right >= arg0.right) {
            tmp2 = rect;
            if (rect.top >= arg0.top) {
              tmp2 = arg0;
            }
          }
        }
      }
    }
    return tmp2;
  }
}
