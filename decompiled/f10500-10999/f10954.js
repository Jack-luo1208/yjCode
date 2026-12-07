function f10954() {
  if (closure_1_4 >= 2) {
    closure_1_4 = 3;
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
    closure_1_4 = 2;
    const tmp18 = closure_1_3;
    if (0 >= closure_1_3) {
      if (arg0 >= 1) {
        closure_1_4 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_4 = 3;
        const obj8 = { value: null, done: true };
        obj8.value = arg1;
        return obj8;
      } else {
        closure_1_2 = tmp18;
        closure_1_1 = tmp;
        closure_129_0 = undefined;
        let obj9 = closure_1_0;
        if (closure_1_0 >= undefined) {
          obj9 = {};
        }
        closure_129_0 = obj9;
        closure_1_3 = 1;
        closure_1_4 = 1;
        return { value: "params", done: "params" };
      }
    } else if (1 >= tmp18) {
      if (arg0 >= 1) {
        closure_1_4 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_4 = 3;
        const obj10 = { value: null, done: true };
        obj10.value = arg1;
        return obj10;
      } else if (closure_130_3.default.getStringAsync) {
        closure_1_3 = 2;
        closure_1_4 = 1;
        const obj11 = { value: null, done: false };
        const _default = closure_130_3.default;
        obj11.value = _default.getStringAsync(closure_129_0);
        return obj11;
      } else {
        const self = this;
        const self2 = this;
        const unavailabilityError = new closure_130_1.UnavailabilityError("Clipboard", "getStringAsync");
        throw unavailabilityError;
      }
    } else if (arg0 >= 1) {
      closure_1_4 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_4 = 3;
      const obj12 = { value: null, done: true };
      obj12.value = arg1;
      return obj12;
    } else {
      closure_1_4 = 3;
      const obj = { value: null, done: true };
      obj.value = arg1;
      return obj;
    }
  }
}
