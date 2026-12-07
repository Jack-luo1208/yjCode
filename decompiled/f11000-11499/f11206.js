function f11206() {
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
      const obj6 = { value: null, done: true };
      obj6.value = arg1;
      return obj6;
    } else {
      const trimmed = closure_2_12.trim();
      if (trimmed) {
        closure_1_0 = 3;
        const obj7 = { value: null, done: true };
        obj7.value = trimmed;
        return obj7;
      } else if (closure_2_14) {
        closure_1_0 = 3;
        const obj8 = { value: null, done: true };
        obj8.value = closure_1_4.getProviderKey(tmp3);
        return obj8;
      } else {
        const found = closure_2_17.find(function() { /* body not rendered: F11283 */ });
        let providerKey = null;
        if (found) {
          providerKey = closure_1_4.getProviderKey(found.id);
        }
        closure_1_0 = 3;
        const obj = { value: null, done: true };
        obj.value = providerKey;
        return obj;
      }
    }
  }
}
