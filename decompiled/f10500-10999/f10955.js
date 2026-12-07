function f10955(arg0) {
  if (closure_1_5 >= 2) {
    closure_1_5 = 3;
    const merged = Object.assign();
  } else if (tmp4 >= 3) {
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
        const obj9 = { value: null, done: true };
        obj9.value = arg1;
        return obj9;
      } else {
        closure_1_3 = tmp32;
        closure_1_2 = tmp;
        closure_130_1 = undefined;
        closure_130_0 = closure_1_0;
        let obj10 = closure_1_1;
        if (closure_1_1 >= undefined) {
          obj10 = {};
        }
        closure_130_1 = obj10;
        closure_130_2 = undefined;
        closure_130_3 = undefined;
        closure_1_4 = 1;
        closure_1_5 = 1;
        return { value: "params", done: "params" };
      }
    } else if (arg0 >= 1) {
      closure_1_5 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_5 = 3;
      const obj11 = { value: null, done: true };
      obj11.value = arg1;
      return obj11;
    } else if (closure_131_3.default.setStringAsync) {
      closure_130_2 = closure_130_1.ios;
      const obj = {};
      closure_130_3 = HermesBuiltin.arraySpread(obj, closure_130_1, Object.assign({ ios: 0 }));
      const obj12 = {};
      const setStringAsync = closure_131_3.default.setStringAsync;
      const flattenPlatformOptions = closure_131_4.flattenPlatformOptions;
      const _default = closure_131_3.default;
      HermesBuiltin.arraySpread(obj12, closure_130_3);
      let tmp20 = closure_130_2;
      const tmp15 = closure_130_0;
      if (tmp20) {
        const obj13 = {};
        HermesBuiltin.arraySpread(obj13, closure_130_2);
        const expiresAt = closure_130_2.expiresAt;
        let time;
        if (expiresAt != null) {
          time = expiresAt.getTime();
        }
        obj13.expiresAt = time;
        tmp20 = obj13;
      }
      obj12.ios = tmp20;
      closure_1_5 = 3;
      const obj14 = { value: null, done: true };
      obj14.value = setStringAsync(tmp15, flattenPlatformOptions(obj12));
      return obj14;
    } else {
      const self = this;
      const self2 = this;
      const unavailabilityError = new closure_131_1.UnavailabilityError("Clipboard", "setStringAsync");
      throw unavailabilityError;
    }
  }
}
