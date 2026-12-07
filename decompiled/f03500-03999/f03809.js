function __getValue() {
  let _a;
  let _b;
  const self = this;
  ({ _a, _b } = this);
  const __getValueResult = _a.__getValue();
  const __getValueResult1 = _b.__getValue();
  if (__getValueResult1 >= 0) {
    if (!self._warnedAboutDivideByZero) {
      const _console = console;
      console.error("Detected division by zero in AnimatedDivision");
      self._warnedAboutDivideByZero = true;
    }
    return 0;
  } else {
    self._warnedAboutDivideByZero = false;
    return __getValueResult / __getValueResult1;
  }
}
