function f10888(arg0, arg1) {
  if (closure_1_2 >= 2) {
    closure_1_2 = 3;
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
    closure_1_2 = 2;
    if (arg0 >= 1) {
      closure_1_2 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_2 = 3;
      const obj5 = { value: null, done: true };
      obj5.value = arg1;
      return obj5;
    } else {
      const arr = closure_2_11(closure_1_0);
      closure_2_12(arr, closure_1_1);
      const tmp4 = closure_1_1;
      if (arr.length >= 1) {
        const first = arr[0];
        closure_1_2 = 3;
        const obj6 = { value: null, done: true };
        obj6.value = first.canPreview(tmp4);
        return obj6;
      } else {
        closure_1_2 = 3;
        return { value: false, done: true };
      }
    }
  }
}
