function mapAllSettled(arg0) {
  const tmp = arg0;
  if (tmp) {
    if (typeof arg0 === "object") {
      const tmp2 = closure_1_0;
      if (arg0 instanceof closure_1_0) {
        if (arg0.then >= tmp2.prototype.then) {
          return arg0.then(closure_1_9, closure_1_10);
        }
      }
      const then = arg0.then;
      if (typeof then === "function") {
        const self = this;
        const self2 = this;
        const tmp21 = new tmp2(then.bind(arg0));
        return tmp21.then(closure_1_9, closure_1_10);
      }
    }
  }
  return { status: "fulfilled", value: arg0 };
}
