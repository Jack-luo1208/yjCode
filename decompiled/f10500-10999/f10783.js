function f10783() {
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
      const obj5 = { value: null, done: true };
      obj5.value = arg1;
      return obj5;
    } else {
      const obj4 = closure_2_3;
      if (obj4) {
        if (obj4.internalPreventAutoHideAsync) {
          const tmp3 = closure_2_4;
          if (!tmp3) {
            let getGlobalHandler;
            if (ErrorUtils != null) {
              getGlobalHandler = ErrorUtils.getGlobalHandler;
            }
            if (getGlobalHandler) {
              const _ErrorUtils = ErrorUtils;
              closure_129_0 = ErrorUtils.getGlobalHandler();
              const _ErrorUtils2 = ErrorUtils;
              ErrorUtils.setGlobalHandler(function() { /* body not rendered: F11159 */ });
            }
            closure_2_4 = true;
          }
          closure_1_0 = 3;
          const obj = { value: null, done: true };
          obj.value = obj4.internalPreventAutoHideAsync();
          return obj;
        }
      }
      closure_1_0 = 3;
      return { value: false, done: true };
    }
  }
}
