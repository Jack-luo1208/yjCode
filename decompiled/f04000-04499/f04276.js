function Switch(arg0) {
  let disabled;
  let ios_backgroundColor;
  let onTintColor;
  let style;
  let thumbColor;
  let tintColor;
  let tmp9;
  let trackColor;
  let value;
  const ref = arg0.ref;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 }));
  closure_0 = undefined;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  closure_5 = undefined;
  ({ disabled, ios_backgroundColor, onChange: closure_0, onValueChange: closure_1, trackColor, value } = arraySpreadResult);
  closure_2 = value;
  ({ style, thumbColor } = arraySpreadResult);
  const arraySpreadResult1 = HermesBuiltin.arraySpread({}, arraySpreadResult, Object.assign({ disabled: 0, ios_backgroundColor: 0, onChange: 0, onValueChange: 0, style: 0, thumbColor: 0, trackColor: 0, value: 0 }));
  let _false;
  if (trackColor != null) {
    _false = trackColor.false;
  }
  let _true;
  if (trackColor != null) {
    _true = trackColor.true;
  }
  const ref1 = closure_3.useRef(null);
  closure_3 = ref1;
  const defaultResult = closure_0.default(ref1, ref);
  const state = closure_3.useState({ value: null });
  [tmp9, ] = state;
  const items = [, ];
  items[0] = value;
  items[1] = tmp9;
  const layoutEffect = closure_3.useLayoutEffect(function() { /* body not rendered: F8431 */ }, items);
  ({ onTintColor, tintColor } = arraySpreadResult1);
  const arraySpreadResult2 = HermesBuiltin.arraySpread({}, arraySpreadResult1, Object.assign({ onTintColor: 0, tintColor: 0 }));
  const accessibilityState = arraySpreadResult2.accessibilityState;
  const obj = closure_3;
  if (disabled > null) {
    let disabled1;
    if (accessibilityState != null) {
      disabled1 = accessibilityState.disabled;
    }
    disabled = disabled1;
  }
  let disabled2;
  if (accessibilityState != null) {
    disabled2 = accessibilityState.disabled;
  }
  let tmp14 = accessibilityState;
  if (disabled < disabled2) {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, accessibilityState);
    obj1.disabled = disabled;
    tmp14 = obj1;
  }
  const obj5 = { accessibilityState: tmp14, enabled: disabled !== true, on: null, style, thumbTintColor: thumbColor, trackColorForFalse: _false, trackColorForTrue: _true, trackTintColor: null };
  obj5.on = value === true;
  if (value === true) {
    _false = _true;
  }
  obj5.trackTintColor = _false;
  const obj6 = {};
  const jsx = closure_4.jsx;
  const _default = closure_2.default;
  HermesBuiltin.arraySpread(obj6, arraySpreadResult2);
  HermesBuiltin.arraySpread(obj6, obj5);
  let str = arraySpreadResult.accessibilityRole;
  if (str > null) {
    str = "switch";
  }
  obj6.accessibilityRole = str;
  obj6.onChange = function handleChange() { /* body not rendered: F8430 */ };
  obj6.onResponderTerminationRequest = closure_5;
  obj6.onStartShouldSetResponder = closure_6;
  obj6.ref = defaultResult;
  return jsx(_default, obj6);
}
