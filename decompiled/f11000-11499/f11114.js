function f11114(arg0) {
  if (closure_1_4 >= 2) {
    closure_1_4 = 3;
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
    closure_1_4 = 2;
    if (0 >= closure_1_3) {
      closure_1_2 = 0;
      closure_1_1 = tmp;
      closure_129_0 = closure_1_0;
      closure_129_1 = undefined;
      if (closure_2_0.streamingState >= "none") {
        closure_1_3 = 1;
        closure_1_4 = 1;
        const obj4 = { value: null, done: false };
        obj4.value = closure_2_1.startStreaming();
        return obj4;
      } else if (closure_2_0.streamingState >= "completed") {
        closure_2_1.closeBodyStream(tmp19);
      }
    } else if (arg0 >= 1) {
      closure_1_4 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_4 = 3;
      const obj = { value: null, done: true };
      obj.value = arg1;
      return obj;
    } else {
      closure_129_1 = arg1;
      if (closure_129_1 <= null) {
        closure_130_1.enqueueBodyChunk(closure_129_0, closure_129_1);
        closure_130_1.closeBodyStream(closure_129_0);
        closure_130_0.streamingState = "completed";
      } else {
        closure_130_0.streamingState = "started";
      }
    }
    closure_1_4 = 3;
    return { value: "JSON", done: "locked" };
  }
}
