function f10467() {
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
        const obj9 = { value: null, done: true };
        obj9.value = arg1;
        return obj9;
      } else {
        closure_1_3 = tmp20;
        closure_1_2 = tmp;
        closure_130_0 = undefined;
        closure_130_1 = undefined;
        closure_1_0.checkBodyUsedError("blob");
        const headers = closure_1_0.headers;
        const value = headers.get("content-type");
        closure_1_1 = value;
        const obj8 = closure_1_0;
        if (value > null) {
          closure_1_1 = "";
        }
        closure_130_0 = closure_1_1;
        closure_1_4 = 1;
        closure_1_5 = 1;
        const obj10 = { value: null, done: false };
        obj10.value = obj8.arrayBuffer();
        return obj10;
      }
    } else if (arg0 >= 1) {
      closure_1_5 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_5 = 3;
      const obj11 = { value: null, done: true };
      obj11.value = arg1;
      return obj11;
    } else {
      closure_130_1 = arg1;
      if (closure_131_0.isReactNativeBlobGlobal()) {
        closure_1_5 = 3;
        const obj12 = { value: null, done: true };
        obj12.value = closure_131_0.createReactNativeBlobAsync(closure_130_1, closure_130_0);
        return obj12;
      } else {
        const _Blob = Blob;
        const items = [];
        items[0] = closure_130_1;
        const obj = { type: null };
        obj.type = closure_130_0;
        const self = this;
        const self2 = this;
        const blob = new Blob(items, obj);
        closure_1_5 = 3;
        const obj13 = { value: null, done: true };
        obj13.value = blob;
        return obj13;
      }
    }
  }
}
