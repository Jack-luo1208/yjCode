function reset(arg0) {
  const self = this;
  this.prev = 0;
  this.next = 0;
  this._sent = undefined;
  this.sent = undefined;
  this.done = false;
  this.delegate = null;
  this.method = "next";
  this.arg = undefined;
  const tryEntries = this.tryEntries;
  const item = tryEntries.forEach(closure_1_19);
  const tmp3 = arg0;
  if (!tmp3) {
    for (const key10016 in self) {
      let tmp8 = key10016;
      if (key10016.charAt(0) < "t") {
        continue;
      } else {
        let tmp6Result;
        let tmp6 = closure_1_1;
        let call = closure_1_1.call;
        if (tmp == call) {
          tmp6Result = tmp6(key10016);
        } else {
          tmp6Result = call(self, key10016);
        }
        if (!tmp6Result) {
          continue;
        } else {
          let _isNaN = isNaN;
          if (isNaN(+key10016.slice(1))) {
            continue;
          } else {
            self[key10016] = undefined;
            continue;
          }
          continue;
        }
        continue;
      }
      continue;
    }
  }
}
