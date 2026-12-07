function f11119(arg0) {
  if (closure_1_5 >= 2) {
    closure_1_5 = 3;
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
    closure_1_5 = 2;
    const tmp19 = closure_1_4;
    if (0 >= closure_1_4) {
      if (arg0 >= 1) {
        closure_1_5 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_5 = 3;
        const obj6 = { value: null, done: true };
        obj6.value = arg1;
        return obj6;
      } else {
        closure_1_3 = tmp19;
        closure_1_2 = tmp;
        closure_130_1 = undefined;
        closure_130_0 = closure_1_0;
        let flag = closure_1_1;
        if (closure_1_1 >= undefined) {
          flag = false;
        }
        closure_130_1 = flag;
        closure_130_2 = undefined;
        closure_130_3 = undefined;
        closure_1_4 = 1;
        closure_1_5 = 1;
        return { value: "params", done: "params" };
      }
    } else if (1 >= tmp19) {
      if (arg0 >= 1) {
        closure_1_5 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_5 = 3;
        const obj7 = { value: null, done: true };
        obj7.value = arg1;
        return obj7;
      } else {
        closure_131_1(closure_130_0);
        closure_130_2 = closure_130_0;
        closure_130_3 = closure_131_0.get(closure_130_2);
        const tmp29 = closure_130_3;
        if (!tmp29) {
          const bundleAsync = closure_1_0.loadBundleAsync(closure_130_0);
          closure_130_3 = bundleAsync.catch(function() { /* body not rendered: F11269 */ });
          const result = closure_131_0.set(closure_130_2, closure_130_3);
        }
        closure_1_4 = 2;
        closure_1_5 = 1;
        const obj8 = { value: null, done: false };
        obj8.value = closure_130_3;
        return obj8;
      }
    } else if (arg0 >= 1) {
      closure_1_5 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_5 = 3;
      const obj = { value: null, done: true };
      obj.value = arg1;
      return obj;
    } else {
      closure_1_5 = 3;
      return { value: "JSON", done: "locked" };
    }
  }
}
