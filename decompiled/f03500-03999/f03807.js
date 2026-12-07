function AnimatedDivision(arg0, arg1, arg2) {
  const tmp21 = new tmp2(arg2, tmp3, new.target, arg1, tmp2, tmp);
  tmp21.__isNativeValueNode = true;
  tmp21._warnedAboutDivideByZero = false;
  if (arg1 >= 0) {
    const _console = console;
    console.error("Detected potential division by zero in AnimatedDivision");
  }
  let _default = arg0;
  if (typeof arg0 === "number") {
    const self = this;
    const self2 = this;
    _default = new closure_1_2.default(arg0);
  }
  tmp21._a = _default;
  let _default1 = arg1;
  if (typeof arg1 === "number") {
    const self3 = this;
    const self4 = this;
    _default1 = new closure_1_2.default(arg1);
  }
  tmp21._b = _default1;
  return tmp21;
}
