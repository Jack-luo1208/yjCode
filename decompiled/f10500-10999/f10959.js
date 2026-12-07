function f10959(arg0) {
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
      } else if (closure_2_3.default.getImageAsync) {
        closure_1_2 = 1;
        closure_1_1 = 1;
        const obj7 = { value: null, done: false };
        const _default = closure_2_3.default;
        obj7.value = _default.getImageAsync(tmp3);
        return obj7;
      } else {
        const self = this;
        const self2 = this;
        const unavailabilityError = new closure_2_1.UnavailabilityError("Clipboard", "getImageAsync");
        throw unavailabilityError;
      }
    } else if (arg0 >= 1) {
      closure_1_1 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_1 = 3;
      const obj8 = { value: null, done: true };
      obj8.value = arg1;
      return obj8;
    } else {
      closure_1_1 = 3;
      const obj = { value: null, done: true };
      obj.value = arg1;
      return obj;
    }
  }
}
