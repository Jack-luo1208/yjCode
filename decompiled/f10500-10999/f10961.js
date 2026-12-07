function f10961() {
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
      const obj4 = { value: null, done: true };
      obj4.value = arg1;
      return obj4;
    } else if (closure_2_3.default.hasImageAsync) {
      closure_1_0 = 3;
      const obj = { value: null, done: true };
      const _default = closure_2_3.default;
      obj.value = _default.hasImageAsync();
      return obj;
    } else {
      const self = this;
      const self2 = this;
      const unavailabilityError = new closure_2_1.UnavailabilityError("Clipboard", "hasImageAsync");
      throw unavailabilityError;
    }
  }
}
