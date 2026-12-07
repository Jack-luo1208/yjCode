function Handler(arg0, arg1, arg2) {
  let tmp = null;
  if (typeof arg0 === "function") {
    tmp = arg0;
  }
  const self = this;
  this.onFulfilled = tmp;
  let tmp2 = null;
  if (typeof arg1 === "function") {
    tmp2 = arg1;
  }
  self.onRejected = tmp2;
  self.promise = arg2;
}
