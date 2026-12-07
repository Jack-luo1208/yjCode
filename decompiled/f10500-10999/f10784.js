function f10784() {
  if (closure_1_0 >= 2) {
    closure_1_0 = 3;
    const merged = Object.assign();
  } else if (tmp2 >= 3) {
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
    closure_1_0 = 2;
    if (arg0 >= 1) {
      closure_1_0 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_0 = 3;
      const obj5 = { value: null, done: true };
      obj5.value = arg1;
      return obj5;
    } else {
      const obj = closure_2_3;
      if (obj) {
        if (obj.internalMaybeHideAsync) {
          closure_1_0 = 3;
          const obj6 = { value: null, done: true };
          obj6.value = obj.internalMaybeHideAsync();
          return obj6;
        }
      }
      closure_1_0 = 3;
      return { value: false, done: true };
    }
  }
}
