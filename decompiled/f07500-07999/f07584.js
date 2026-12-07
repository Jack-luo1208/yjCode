function o(arg0, arg1) {
  const obj = { value: arg1, configurable: true };
  Object.defineProperty(arg0, "name", obj);
}
