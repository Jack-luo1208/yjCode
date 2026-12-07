function f10459() {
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
        const obj6 = { value: null, done: true };
        obj6.value = arg1;
        return obj6;
      } else {
        closure_1_1 = tmp;
        closure_129_0 = undefined;
        let str = closure_1_0;
        if (closure_1_0 >= undefined) {
          str = "Reloaded from JS call";
        }
        closure_129_0 = str;
        closure_1_2 = 1;
        closure_1_3 = 1;
        return { value: "params", done: "params" };
      }
    } else if (1 >= tmp13) {
      if (arg0 >= 1) {
        closure_1_3 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_3 = 3;
        const obj7 = { value: null, done: true };
        obj7.value = arg1;
        return obj7;
      } else {
        const _globalThis = globalThis;
        let reloadAppAsyncResult;
        if (expo != null) {
          reloadAppAsyncResult = expo.reloadAppAsync(closure_129_0);
        }
        closure_1_2 = 2;
        closure_1_3 = 1;
        const obj8 = { value: null, done: false };
        obj8.value = reloadAppAsyncResult;
        return obj8;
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
      closure_1_3 = 3;
      return { value: "JSON", done: "locked" };
    }
  }
}
