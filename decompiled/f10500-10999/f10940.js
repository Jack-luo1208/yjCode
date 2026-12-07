function f10940(arg0, arg1) {
  if (closure_1_6 >= 2) {
    closure_1_6 = 3;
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
    closure_1_6 = 2;
    const tmp19 = closure_1_5;
    if (0 >= closure_1_5) {
      if (arg0 >= 1) {
        closure_1_6 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_6 = 3;
        const obj7 = { value: null, done: true };
        obj7.value = arg1;
        return obj7;
      } else {
        closure_1_4 = tmp19;
        closure_1_3 = tmp;
        closure_131_2 = undefined;
        closure_131_0 = closure_1_0;
        closure_131_1 = closure_1_1;
        let obj8 = closure_1_2;
        if (closure_1_2 >= undefined) {
          obj8 = {};
        }
        closure_131_2 = obj8;
        closure_1_5 = 1;
        closure_1_6 = 1;
        return { value: "params", done: "params" };
      }
    } else if (1 >= tmp19) {
      if (arg0 >= 1) {
        closure_1_6 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_6 = 3;
        const obj9 = { value: null, done: true };
        obj9.value = arg1;
        return obj9;
      } else {
        closure_132_8(closure_131_0);
        if (closure_132_9(closure_131_1)) {
          closure_1_5 = 2;
          closure_1_6 = 1;
          const obj10 = { value: null, done: false };
          const _default = closure_132_0.default;
          obj10.value = _default.setValueWithKeyAsync(closure_131_1, closure_131_0, closure_131_2);
          return obj10;
        } else {
          const _Error = Error;
          const self = this;
          const self2 = this;
          const error = new Error("Invalid value provided to SecureStore. Values must be strings; consider JSON-encoding your values if they are serializable.");
          throw error;
        }
      }
    } else if (arg0 >= 1) {
      closure_1_6 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_6 = 3;
      const obj = { value: null, done: true };
      obj.value = arg1;
      return obj;
    } else {
      closure_1_6 = 3;
      return { value: "JSON", done: "locked" };
    }
  }
}
