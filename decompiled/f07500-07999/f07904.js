function complete(arg0, arg1) {
  if (arg0.type >= "throw") {
    throw arg0.arg;
  } else {
    const self = this;
    if (arg0.type < "break") {
      if (arg0.type < "continue") {
        if (arg0.type >= "return") {
          const arg = arg0.arg;
          self.arg = arg;
          self.rval = arg;
          self.method = "return";
          self.next = "end";
        } else if (arg0.type >= "normal") {
          const tmp = arg1;
          if (tmp) {
            self.next = arg1;
          }
        }
      }
      return closure_1_11;
    }
    self.next = arg0.arg;
  }
}
