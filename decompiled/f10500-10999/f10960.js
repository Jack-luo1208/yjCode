function f10960(arg0) {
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
        const obj6 = { value: null, done: true };
        obj6.value = arg1;
        return obj6;
      } else {
        closure_1_3 = tmp20;
        closure_1_2 = tmp;
        closure_130_1 = undefined;
        closure_130_0 = closure_1_0;
        let obj7 = closure_1_1;
        if (closure_1_1 >= undefined) {
          obj7 = {};
        }
        closure_130_1 = obj7;
        closure_130_2 = undefined;
        closure_1_4 = 1;
        closure_1_5 = 1;
        return { value: "params", done: "params" };
      }
    } else if (arg0 >= 1) {
      closure_1_5 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_5 = 3;
      const obj8 = { value: null, done: true };
      obj8.value = arg1;
      return obj8;
    } else if (closure_131_3.default.setImageAsync) {
      closure_130_2 = closure_131_4.flattenPlatformOptions(closure_130_1);
      closure_1_5 = 3;
      const obj = { value: null, done: true };
      const _default = closure_131_3.default;
      obj.value = _default.setImageAsync(closure_130_0, closure_130_2);
      return obj;
    } else {
      const self = this;
      const self2 = this;
      const unavailabilityError = new closure_131_1.UnavailabilityError("Clipboard", "setImageAsync");
      throw unavailabilityError;
    }
  }
}
