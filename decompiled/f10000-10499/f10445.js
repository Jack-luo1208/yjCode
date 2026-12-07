function f10445(arg0, arg1) {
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
    if (0 >= closure_1_5) {
      if (arg0 >= 1) {
        closure_1_6 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_6 = 3;
        const obj6 = { value: null, done: true };
        obj6.value = arg1;
        return obj6;
      } else {
        closure_1_4 = closure_1_0;
        closure_1_3 = tmp;
        closure_131_0 = undefined;
        const _console = console;
        console.warn("\"PermissionsAndroid.requestPermission\" is deprecated. Use \"PermissionsAndroid.request\" instead");
        closure_1_5 = 1;
        closure_1_6 = 1;
        const obj7 = { value: null, done: false };
        obj7.value = closure_1_0.request(closure_1_1, closure_1_2);
        return obj7;
      }
    } else if (arg0 >= 1) {
      closure_1_6 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_6 = 3;
      const obj8 = { value: null, done: true };
      obj8.value = arg1;
      return obj8;
    } else {
      closure_131_0 = arg1;
      closure_1_6 = 3;
      const obj = { value: null, done: true };
      obj.value = closure_131_0 === closure_1_4.RESULTS.GRANTED;
      return obj;
    }
  }
}
