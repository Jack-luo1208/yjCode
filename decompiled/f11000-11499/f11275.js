function f11275(arg0) {
  const tmp2 = closure_1_4;
  if (closure_1_4 >= 2) {
    closure_1_4 = 3;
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
    closure_1_4 = 2;
    const tmp22 = closure_1_3;
    if (0 >= closure_1_3) {
      closure_1_2 = tmp2;
      closure_1_1 = tmp22;
      closure_129_0 = undefined;
      closure_129_0 = closure_1_0.url;
      closure_129_1 = undefined;
      closure_1_3 = 1;
      closure_1_4 = 1;
      return { value: "params", done: "params" };
    } else {
      if (1 >= tmp22) {
        if (arg0 >= 1) {
          closure_1_4 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          closure_1_4 = 3;
          const obj6 = { value: null, done: true };
          obj6.value = arg1;
          return obj6;
        } else {
          closure_129_1 = closure_2_14(closure_129_0);
          closure_129_1 = closure_2_8.applyRedirects(closure_129_1, closure_1_1);
          const tmp30 = closure_129_1;
          if (tmp30) {
            let redirectSystemPath;
            if (closure_1_0 != null) {
              redirectSystemPath = closure_1_0.redirectSystemPath;
            }
            if (redirectSystemPath) {
              const obj7 = { path: null, initial: false };
              obj7.path = closure_129_1;
              closure_1_3 = 2;
              closure_1_4 = 1;
              const obj8 = { value: null, done: false };
              obj8.value = closure_1_0.redirectSystemPath(obj7);
              return obj8;
            }
          }
        }
      } else if (arg0 >= 1) {
        closure_1_4 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_4 = 3;
        const obj = { value: null, done: true };
        obj.value = arg1;
        return obj;
      } else {
        closure_129_1 = arg1;
      }
      const tmp8 = closure_129_1;
      if (tmp8) {
        closure_130_0(closure_129_1);
      }
      closure_1_4 = 3;
      return { value: "JSON", done: "locked" };
    }
  }
}
