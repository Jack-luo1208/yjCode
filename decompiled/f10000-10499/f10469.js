function f10469() {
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
        closure_1_0.checkBodyUsedError("json");
        closure_1_2 = 1;
        closure_1_3 = 1;
        const obj7 = { value: null, done: false };
        obj7.value = closure_1_0.text();
        return obj7;
      }
    } else if (arg0 >= 1) {
      closure_1_3 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_3 = 3;
      const obj8 = { value: null, done: true };
      obj8.value = arg1;
      return obj8;
    } else {
      closure_129_0 = arg1;
      const _JSON = JSON;
      closure_1_3 = 3;
      const obj = { value: null, done: true };
      obj.value = JSON.parse(closure_129_0);
      return obj;
    }
  }
}
