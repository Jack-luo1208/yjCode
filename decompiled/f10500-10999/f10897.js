function f10897() {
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
      const obj4 = { value: null, done: true };
      obj4.value = arg1;
      return obj4;
    } else {
      closure_129_0 = closure_1_0;
      closure_2_4(closure_1_0._state, ["idle"], "downloadAsync");
      closure_1_0._state = "active";
      closure_1_0._pauseRequest = undefined;
      const result = closure_1_0._runDownloadOperation(function() { /* body not rendered: F11179 */ });
      closure_1_0._inFlightOperation = result;
      closure_1_1 = 3;
      const obj = { value: null, done: true };
      obj.value = result;
      return obj;
    }
  }
}
