function f10471() {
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
    if (arg0 >= 1) {
      closure_1_1 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_1 = 3;
      const obj5 = { value: null, done: true };
      obj5.value = arg1;
      return obj5;
    } else {
      closure_1_0.checkBodyUsedError("arrayBuffer");
      const body = closure_1_0[closure_2_1].body;
      body.consumed = true;
      if (body.cloned) {
        closure_1_1 = 3;
        const obj6 = { value: null, done: true };
        obj6.value = body.readAsBuffer();
        return obj6;
      } else {
        closure_1_1 = 3;
        const obj = { value: null, done: true };
        obj.value = super_.arrayBuffer();
        return obj;
      }
    }
  }
}
