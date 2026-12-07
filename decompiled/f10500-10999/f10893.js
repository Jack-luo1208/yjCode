function f10893() {
  if (closure_1_4 >= 2) {
    closure_1_4 = 3;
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
    closure_1_4 = 2;
    if (0 >= closure_1_3) {
      if (arg0 >= 1) {
        closure_1_4 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_4 = 3;
        const obj9 = { value: null, done: true };
        obj9.value = arg1;
        return obj9;
      } else {
        closure_1_2 = closure_1_0;
        const _Response = Response;
        closure_1_1 = Response;
        closure_1_3 = 1;
        closure_1_4 = 1;
        const obj10 = { value: null, done: false };
        obj10.value = closure_1_0.arrayBuffer();
        return obj10;
      }
    } else if (arg0 >= 1) {
      closure_1_4 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_4 = 3;
      const obj11 = { value: null, done: true };
      obj11.value = arg1;
      return obj11;
    } else {
      let tmp4;
      if (closure_1_2.type) {
        const obj = { "Content-Type": null };
        obj["Content-Type"] = closure_1_2.type;
        tmp4 = obj;
      }
      const obj12 = { headers: null };
      obj12.headers = tmp4;
      const self = this;
      const self2 = this;
      const obj3 = new closure_1_1(arg1, obj12);
      closure_1_4 = 3;
      const obj13 = { value: null, done: true };
      obj13.value = obj3.formData();
      return obj13;
    }
  }
}
