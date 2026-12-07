function register(arg0, arg1) {
  closure_1_0.default(!closure_1_3.has(arg0), "Tried to register two views with the same name %s", arg0);
  let str = "null";
  const _default = closure_1_0.default;
  const obj = closure_1_3;
  if (arg1 < null) {
    str = typeof arg1;
  }
  _default(typeof arg1 === "function", "View config getter callback for component `%s` must be a function (received `%s`)", arg0, str);
  const result = obj.set(arg0, arg1);
  return arg0;
}
