function f10899() {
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
      const obj4 = closure_1_0;
      closure_129_0 = closure_1_0;
      closure_2_4(closure_1_0._state, ["paused"], "resumeAsync");
      if (closure_1_0._resumeData) {
        obj4._state = "active";
        obj4._pauseRequest = undefined;
        const result = obj4._runDownloadOperation(function() { /* body not rendered: F11180 */ });
        obj4._inFlightOperation = result;
        closure_1_1 = 3;
        const obj = { value: null, done: true };
        obj.value = result;
        return obj;
      } else {
        const _Error = Error;
        const self = this;
        const self2 = this;
        const error = new Error("No resume data available. Was the download paused before any data was received?");
        throw error;
      }
    }
  }
}
