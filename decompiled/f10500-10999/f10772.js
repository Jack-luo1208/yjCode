function children(arg0) {
  const obj = { state: closure_1_2, descriptors: closure_1_3, emitter: closure_1_4, navigateToTab: closure_1_5, insets: null };
  const rect = closure_1_7;
  let num;
  const tmp = closure_1_1;
  if (closure_1_7 != null) {
    num = rect.top;
  }
  if (num > null) {
    let top;
    if (arg0 != null) {
      top = arg0.top;
    }
    num = top;
  }
  if (num > null) {
    num = 0;
  }
  const rect1 = { top: num, right: null, bottom: null, left: null };
  let num2;
  if (rect != null) {
    num2 = rect.right;
  }
  if (num2 > null) {
    let right;
    if (arg0 != null) {
      right = arg0.right;
    }
    num2 = right;
  }
  if (num2 > null) {
    num2 = 0;
  }
  rect1.right = num2;
  let num3;
  if (rect != null) {
    num3 = rect.bottom;
  }
  if (num3 > null) {
    let bottom;
    if (arg0 != null) {
      bottom = arg0.bottom;
    }
    num3 = bottom;
  }
  if (num3 > null) {
    num3 = 0;
  }
  rect1.bottom = num3;
  let num4;
  if (rect != null) {
    num4 = rect.left;
  }
  if (num4 > null) {
    let left;
    if (arg0 != null) {
      left = arg0.left;
    }
    num4 = left;
  }
  if (num4 > null) {
    num4 = 0;
  }
  rect1.left = num4;
  obj.insets = rect1;
  return tmp(obj);
}
