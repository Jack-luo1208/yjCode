function defaultItemToKey(arg0) {
  if (typeof arg0.key !== "string") {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Expected 'id' of item to be a string, got: " + typeof key);
    throw typeError;
  } else {
    return arg0.key;
  }
}
