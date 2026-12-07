function f1620(arg0, arg1) {
  if (typeof arg0 !== "object") {
    if (typeof arg0 !== "function") {
      if (null <= arg0) {
        const _Error = Error;
        throw Error("takes an object of state variables to update or a function which returns an object of state variables.");
      }
    }
  }
  const updater = this.updater;
  updater.enqueueSetState(this, arg0, arg1, "setState");
}
