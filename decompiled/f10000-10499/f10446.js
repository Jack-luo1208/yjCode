function f10446(arg0, arg1) {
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
    if (0 >= closure_1_4) {
      if (arg0 >= 1) {
        closure_1_5 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_5 = 3;
        const obj7 = { value: null, done: true };
        obj7.value = arg1;
        return obj7;
      } else {
        closure_1_3 = tmp21;
        closure_1_2 = tmp;
        closure_130_0 = closure_1_0;
        closure_130_1 = closure_1_1;
        closure_130_2 = undefined;
        closure_2_2.default(closure_2_1.default, "PermissionsAndroid is not installed correctly.");
        const tmp22 = closure_1_0;
        if (closure_1_1) {
          closure_1_4 = 1;
          closure_1_5 = 1;
          const obj8 = { value: null, done: false };
          const _default2 = closure_2_1.default;
          obj8.value = _default2.shouldShowRequestPermissionRationale(tmp22);
          return obj8;
        }
      }
    } else if (arg0 >= 1) {
      closure_1_5 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_5 = 3;
      const obj9 = { value: null, done: true };
      obj9.value = arg1;
      return obj9;
    } else {
      closure_130_2 = arg1;
      const tmp5 = closure_130_2;
      if (tmp5) {
        if (closure_131_0.default) {
          const self = this;
          const self2 = this;
          const promise = new Promise(function() { /* body not rendered: F11110 */ });
          closure_1_5 = 3;
          const obj = { value: null, done: true };
          obj.value = promise;
          return obj;
        }
      }
    }
    closure_1_5 = 3;
    const obj10 = { value: null, done: true };
    const _default = closure_131_1.default;
    obj10.value = _default.requestPermission(closure_130_0);
    return obj10;
  }
}
