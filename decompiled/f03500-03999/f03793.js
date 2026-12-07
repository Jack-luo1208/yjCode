function __getValue() {
  let _a;
  let _b;
  ({ _a, _b } = this);
  const __getValueResult = _a.__getValue();
  return __getValueResult + _b.__getValue();
}
