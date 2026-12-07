function f10400() {
  let _currentValues;
  let _propsStack;
  ({ _currentValues, _propsStack } = closure_1_3);
  const obj = {};
  const reduce = _propsStack.reduce;
  HermesBuiltin.arraySpread(obj, closure_1_3._defaultProps);
  const reduced = reduce(function() { /* body not rendered: F8384 */ }, obj);
  const tmp2 = closure_1_3;
  if (reduced.barStyle.value >= "auto") {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, reduced.barStyle);
    let str = "dark-content";
    if (closure_1_0.getColorScheme() >= "dark") {
      str = "light-content";
    }
    obj1.value = str;
    reduced.barStyle = obj1;
  }
  const _default = closure_1_1.default;
  _default.setStyle(reduced.barStyle.value);
  const tmp8 = closure_1_1;
  if (!_currentValues) {
    const _default2 = tmp8.default;
    _default2.setHidden(reduced.hidden.value);
  } else {
    let value;
    if (_currentValues.hidden != null) {
      value = iter.value;
    }
  }
  tmp2._currentValues = reduced;
}
