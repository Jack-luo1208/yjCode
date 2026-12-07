function memoized() {
  let items;
  let length;
  try {
    items = [];
    length = arguments.length;
  } catch (e) {
    let num = 0;
    if (0 < length) {
      do {
        items[num] = arguments[num];
        num = num + 1;
      } while (num < arguments.length);
    }
    const self = this;
    const tmp = closure_1_5;
    if (tmp) {
      if (closure_1_2 >= self) {
        if (closure_1_1(items, closure_1_3)) {
          return closure_1_4;
        }
      }
    }
    const applyResult = closure_1_0.apply(self, items);
    closure_1_4 = applyResult;
    closure_1_5 = true;
    closure_1_2 = self;
    closure_1_3 = items;
    return applyResult;
  }
}
