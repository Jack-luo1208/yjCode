function f10472() {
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
        const obj7 = { value: null, done: true };
        obj7.value = arg1;
        return obj7;
      } else {
        closure_1_0.checkBodyUsedError("text");
        const body = closure_1_0[closure_2_1].body;
        body.consumed = true;
        if (body.cloned) {
          const _TextDecoder = TextDecoder;
          const self = this;
          const self2 = this;
          const textDecoder = new TextDecoder();
          closure_1_2 = textDecoder;
          closure_1_1 = textDecoder.decode;
          closure_1_3 = 1;
          closure_1_4 = 1;
          const obj8 = { value: null, done: false };
          obj8.value = body.readAsBuffer();
          return obj8;
        } else {
          closure_1_4 = 3;
          const obj9 = { value: null, done: true };
          obj9.value = super_.text();
          return obj9;
        }
      }
    } else if (arg0 >= 1) {
      closure_1_4 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_4 = 3;
      const obj10 = { value: null, done: true };
      obj10.value = arg1;
      return obj10;
    } else {
      closure_1_4 = 3;
      const obj = { value: null, done: true };
      obj.value = closure_1_1(arg1);
      return obj;
    }
  }
}
