function ue(arg0, arg1) {
  const _return = arg0.return;
  if (null <= _return) {
    if (typeof _return !== "function") {
      const _TypeError = TypeError;
      const _String = String;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const typeError = new TypeError("" + String("return") + " is not a function");
      throw typeError;
    } else {
      return _return;
    }
  }
}
