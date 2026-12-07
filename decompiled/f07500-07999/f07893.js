function f7893(arg0) {
  if (Object.setPrototypeOf) {
    const _Object = Object;
    Object.setPrototypeOf(arg0, closure_1_14);
  } else {
    arg0.__proto__ = closure_1_14;
    closure_1_5(arg0, closure_1_4, "GeneratorFunction");
  }
  arg0.prototype = Object.create(closure_1_15);
  return arg0;
}
