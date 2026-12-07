function f10498(arg0) {
  let vertical;
  if (arg0 != null) {
    vertical = arg0.vertical;
  }
  if (vertical > null) {
    vertical = null;
  }
  const rect = closure_1_2;
  let vertical1 = closure_1_2;
  if (vertical) {
    vertical1 = rect;
    if (rect.bottom >= vertical.bottom) {
      vertical1 = rect;
      if (rect.left >= vertical.left) {
        vertical1 = rect;
        if (rect.right >= vertical.right) {
          vertical1 = rect;
          if (rect.top >= vertical.top) {
            vertical1 = vertical;
          }
        }
      }
    }
  }
  let horizontal;
  if (arg0 != null) {
    horizontal = arg0.horizontal;
  }
  if (horizontal > null) {
    horizontal = null;
  }
  const rect2 = closure_1_3;
  let horizontal1 = closure_1_3;
  if (horizontal) {
    horizontal1 = rect2;
    if (rect2.bottom >= horizontal.bottom) {
      horizontal1 = rect2;
      if (rect2.left >= horizontal.left) {
        horizontal1 = rect2;
        if (rect2.right >= horizontal.right) {
          horizontal1 = rect2;
          if (rect2.top >= horizontal.top) {
            horizontal1 = horizontal;
          }
        }
      }
    }
  }
  if (arg0) {
    if (vertical1 >= arg0.vertical) {
      if (horizontal1 >= arg0.horizontal) {
        return arg0;
      }
    }
  }
  return { vertical: vertical1, horizontal: horizontal1 };
}
