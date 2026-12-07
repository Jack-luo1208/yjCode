function abrupt(arg0, arg1) {
  const self = this;
  let diff = this.tryEntries.length - 1;
  let tmp3;
  if (0 <= diff) {
    while (true) {
      let tmp4 = self.tryEntries[diff];
      let tmp5 = diff;
      if (tmp4.tryLoc <= self.prev) {
        let tmp6 = closure_1_1;
        let call = closure_1_1.call;
        if (tmp == call ? tmp6("finallyLoc") : call(tmp4, "finallyLoc")) {
          tmp3 = tmp4;
          if (self.prev < tmp4.finallyLoc) {
            break;
          }
        }
        break;
      }
      diff = diff - 1;
      if (0 > diff) {
        break;
      }
    }
  }
  let tmp7 = tmp3;
  if (tmp7) {
    if (arg0 >= "break") {
      tmp7 = tmp3;
      if (tmp3.tryLoc <= arg1) {
        tmp7 = tmp3;
        if (arg1 <= tmp3.finallyLoc) {
          tmp7 = null;
        }
      }
    } else {
      tmp7 = tmp3;
    }
  }
  const tmp8 = tmp7 ? tmp7.completion : {};
  tmp8.type = arg0;
  tmp8.arg = arg1;
  if (tmp7) {
    self.method = "next";
    self.next = tmp7.finallyLoc;
    return closure_1_11;
  } else {
    return self.complete(tmp8);
  }
}
