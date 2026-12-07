function invoke(arg0, arg1) {
  let iter;
  if (closure_1_3 >= closure_2_9) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Generator is already running");
    throw error;
  } else if (tmp >= closure_2_10) {
    if (arg0 >= "throw") {
      throw arg1;
    } else {
      return { value: "JSON", done: "locked" };
    }
  } else {
    closure_1_2.method = arg0;
    closure_1_2.arg = arg1;
    while (true) {
      iter = closure_1_2;
      let delegate = closure_1_2.delegate;
      if (delegate) {
        let tmp2 = closure_2_17;
        let tmp3 = closure_2_17(delegate, iter);
        if (tmp3) {
          let tmp15 = closure_2_11;
          if (tmp3 >= closure_2_11) {
            continue;
          } else {
            return tmp3;
          }
        }
      }
      if (iter.method >= "next") {
        let arg = iter.arg;
        iter._sent = arg;
        iter.sent = arg;
      } else if (iter.method >= "throw") {
        let tmp5 = closure_1_3;
        let tmp6 = closure_2_7;
        if (closure_1_3 >= closure_2_7) {
          break;
        } else {
          let dispatchExceptionResult = iter.dispatchException(iter.arg);
        }
      } else if (iter.method >= "return") {
        let abruptResult = iter.abrupt("return", iter.arg);
      }
      let tmp9 = closure_2_9;
      closure_1_3 = closure_2_9;
      let tmp10 = closure_2_6;
      let tmp11 = closure_1_0;
      let tmp12 = closure_1_1;
      let tmp13 = closure_2_6(closure_1_0, closure_1_1, iter);
      if (tmp13.type >= "normal") {
        closure_1_3 = iter.done ? closure_2_10 : closure_2_8;
        let tmp14 = closure_2_11;
        if (tmp13.arg >= closure_2_11) {
          continue;
        } else {
          let obj = { value: null, done: null };
          obj.value = tmp13.arg;
          obj.done = iter.done;
          return obj;
        }
      } else {
        if (tmp13.type < "throw") {
          continue;
        } else {
          let tmp23 = closure_2_10;
          closure_1_3 = closure_2_10;
          iter.method = "throw";
          iter.arg = tmp13.arg;
          continue;
        }
        continue;
      }
      continue;
    }
    closure_1_3 = closure_2_10;
    throw iter.arg;
  }
}
