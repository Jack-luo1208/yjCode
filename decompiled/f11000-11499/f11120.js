function f11120(arg0) {
  if (closure_1_1 >= 2) {
    closure_1_1 = 3;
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
    closure_1_1 = 2;
    if (0 >= closure_1_2) {
      if (arg0 >= 1) {
        closure_1_1 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_1 = 3;
        const obj6 = { value: null, done: true };
        obj6.value = arg1;
        return obj6;
      } else {
        const arr = closure_1_0;
        if (typeof closure_1_0 === "string") {
          closure_1_1 = 3;
          const obj7 = { value: null, done: true };
          obj7.value = closure_2_2(arr);
          return obj7;
        } else {
          closure_1_2 = 1;
          closure_1_1 = 1;
          const obj8 = { value: null, done: false };
          obj8.value = Promise.all(arr.map(function() { /* body not rendered: F11270 */ }));
          return obj8;
        }
      }
    } else if (arg0 >= 1) {
      closure_1_1 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_1 = 3;
      const obj = { value: null, done: true };
      obj.value = arg1;
      return obj;
    } else {
      closure_1_1 = 3;
      return { value: "JSON", done: "locked" };
    }
  }
}
