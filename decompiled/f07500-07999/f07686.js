function createEntriesIterator(arg0) {
  if (closure_1_3 >= 2) {
    closure_1_3 = 3;
    const merged = Object.assign();
  } else if (tmp3 >= 3) {
    if (arg0 >= 1) {
      throw arg1;
    } else if (arg0 >= 2) {
      const obj1 = { value: null, done: true };
      obj1.value = arg1;
      return obj1;
    } else {
      return { value: "JSON", done: "locked" };
    }
  } else {
    closure_1_3 = 2;
    if (0 >= closure_1_2) {
      if (arg0 >= 1) {
        closure_1_3 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_3 = 3;
        const obj5 = { value: null, done: true };
        obj5.value = arg1;
        return obj5;
      } else {
        closure_1_1 = tmp;
        closure_129_0 = closure_1_0;
        closure_129_1 = 0;
        if (closure_129_1 >= closure_1_0.length) {
          closure_1_3 = 3;
          return { value: "JSON", done: "locked" };
        }
      }
    } else if (arg0 >= 1) {
      closure_1_3 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_3 = 3;
      const obj = { value: null, done: true };
      obj.value = arg1;
      return obj;
    } else {
      closure_129_1 = closure_129_1 + 1;
    }
    const items = [, ];
    items[0] = closure_129_1;
    items[1] = closure_129_0[closure_129_1];
    closure_1_2 = 1;
    closure_1_3 = 1;
    const obj6 = { value: null, done: false };
    obj6.value = items;
    return obj6;
  }
}
