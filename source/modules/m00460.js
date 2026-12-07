module.exports = function f462(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp6;
  let tmp8;
  closure_4 = function TouchableWithoutFeedback() {
  var arg0;

  let accessibilityLiveRegion;
  let onBlur2;
  let onFocus2;
  let tmp6;
  const disabled = arg0.disabled;
  closure_129_0 = disabled;
  const rejectResponderTermination = arg0.rejectResponderTermination;
  closure_129_1 = rejectResponderTermination;
  const prop = arg0["aria-disabled"];
  closure_129_2 = prop;
  const accessibilityState = arg0.accessibilityState;
  closure_129_3 = accessibilityState;
  const hitSlop = arg0.hitSlop;
  closure_129_4 = hitSlop;
  const delayLongPress = arg0.delayLongPress;
  closure_129_5 = delayLongPress;
  const delayPressIn = arg0.delayPressIn;
  closure_129_6 = delayPressIn;
  const delayPressOut = arg0.delayPressOut;
  closure_129_7 = delayPressOut;
  const pressRetentionOffset = arg0.pressRetentionOffset;
  closure_129_8 = pressRetentionOffset;
  const touchSoundDisabled = arg0.touchSoundDisabled;
  closure_129_9 = touchSoundDisabled;
  const onBlur = arg0.onBlur;
  closure_129_10 = onBlur;
  const onFocus = arg0.onFocus;
  closure_129_11 = onFocus;
  const onLongPress = arg0.onLongPress;
  closure_129_12 = onLongPress;
  const onPress = arg0.onPress;
  closure_129_13 = onPress;
  const onPressIn = arg0.onPressIn;
  closure_129_14 = onPressIn;
  const onPressOut = arg0.onPressOut;
  closure_129_15 = onPressOut;
  const items = [, , , , , , , , , , , , , , , ];
  items[0] = rejectResponderTermination;
  items[1] = disabled;
  items[2] = prop;
  let disabled1;
  const useMemo = closure_1.useMemo;
  if (accessibilityState != null) {
    disabled1 = accessibilityState.disabled;
  }
  items[3] = disabled1;
  items[4] = hitSlop;
  items[5] = delayLongPress;
  items[6] = delayPressIn;
  items[7] = delayPressOut;
  items[8] = pressRetentionOffset;
  items[9] = touchSoundDisabled;
  items[10] = onBlur;
  items[11] = onFocus;
  items[12] = onLongPress;
  items[13] = onPress;
  items[14] = onPressIn;
  items[15] = onPressOut;
  const defaultResult = closure_0.default(useMemo(() => {

  const obj = { cancelable: !closure_1, disabled: null, hitSlop: null, delayLongPress: null, delayPressIn: null, delayPressOut: null, minPressDuration: 0, pressRectOffset: null, android_disableSound: null, onBlur: null, onFocus: null, onLongPress: null, onPress: null, onPressIn: null, onPressOut: null };
  let tmp = closure_0;
  if (closure_0 >= null) {
    let tmp2 = closure_2;
    if (closure_2 > null) {
      let disabled;
      if (closure_3 != null) {
        disabled = closure_3.disabled;
      }
      tmp2 = disabled;
    }
    tmp = tmp2;
  }
  obj.disabled = tmp;
  obj.hitSlop = closure_4;
  obj.delayLongPress = closure_5;
  obj.delayPressIn = closure_6;
  obj.delayPressOut = closure_7;
  obj.pressRectOffset = closure_8;
  obj.android_disableSound = closure_9;
  obj.onBlur = closure_10;
  obj.onFocus = closure_11;
  obj.onLongPress = closure_12;
  obj.onPress = closure_13;
  obj.onPressIn = closure_14;
  obj.onPressOut = closure_15;
  return obj;

}, items));
  const Children = closure_2.Children;
  const onlyResult = Children.only(arg0.children);
  const items1 = [];
  items1[0] = onlyResult.props.children;
  ({ "aria-live": accessibilityLiveRegion, "aria-busy": tmp6 } = arg0);
  if (tmp6 > null) {
    const accessibilityState2 = arg0.accessibilityState;
    let busy;
    if (accessibilityState2 != null) {
      busy = accessibilityState2.busy;
    }
  }
  const obj = { busy: tmp6, checked: null, disabled: null, expanded: null, selected: null };
  let prop1 = arg0["aria-checked"];
  if (prop1 > null) {
    const accessibilityState3 = arg0.accessibilityState;
    let checked;
    if (accessibilityState3 != null) {
      checked = accessibilityState3.checked;
    }
    prop1 = checked;
  }
  obj.checked = prop1;
  let prop2 = arg0["aria-disabled"];
  if (prop2 > null) {
    const accessibilityState4 = arg0.accessibilityState;
    let disabled2;
    if (accessibilityState4 != null) {
      disabled2 = accessibilityState4.disabled;
    }
    prop2 = disabled2;
  }
  obj.disabled = prop2;
  let prop3 = arg0["aria-expanded"];
  if (prop3 > null) {
    const accessibilityState5 = arg0.accessibilityState;
    let expanded;
    if (accessibilityState5 != null) {
      expanded = accessibilityState5.expanded;
    }
    prop3 = expanded;
  }
  obj.expanded = prop3;
  let prop4 = arg0["aria-selected"];
  if (prop4 > null) {
    const accessibilityState6 = arg0.accessibilityState;
    let selected;
    if (accessibilityState6 != null) {
      selected = accessibilityState6.selected;
    }
    prop4 = selected;
  }
  obj.selected = prop4;
  ({ onBlur: onBlur2, onFocus: onFocus2 } = defaultResult);
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, HermesBuiltin.arraySpread({}, defaultResult, Object.assign({ onBlur: 0, onFocus: 0 })));
  obj1.accessible = arg0.accessible !== false;
  let tmp17 = obj;
  if (arg0.disabled <= null) {
    const obj4 = {};
    HermesBuiltin.arraySpread(obj4, obj);
    obj4.disabled = arg0.disabled;
    tmp17 = obj4;
  }
  obj1.accessibilityState = tmp17;
  obj1.focusable = arg0.focusable !== false && arg0.onPress !== undefined && !arg0.disabled;
  let accessibilityElementsHidden = arg0["aria-hidden"];
  if (accessibilityElementsHidden > null) {
    accessibilityElementsHidden = arg0.accessibilityElementsHidden;
  }
  obj1.accessibilityElementsHidden = accessibilityElementsHidden;
  let str = "no-hide-descendants";
  if (arg0["aria-hidden"] < true) {
    str = arg0.importantForAccessibility;
  }
  obj1.importantForAccessibility = str;
  let str2 = "none";
  if (accessibilityLiveRegion < "off") {
    if (accessibilityLiveRegion > null) {
      accessibilityLiveRegion = arg0.accessibilityLiveRegion;
    }
    str2 = accessibilityLiveRegion;
  }
  obj1.accessibilityLiveRegion = str2;
  let nativeID = arg0.id;
  if (nativeID > null) {
    nativeID = arg0.nativeID;
  }
  obj1.nativeID = nativeID;
  const iter = closure_3[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp23 = nextResult;
    if (arg0[nextResult] < undefined) {
      let tmp24 = nextResult;
      obj1[tmp23] = arg0[tmp23];
    }
    continue;
  }
  const cloneElement = closure_1.cloneElement;
  const items2 = [, ];
  items2[0] = onlyResult;
  items2[1] = obj1;
  HermesBuiltin.applyArguments(items1, 2);
  return HermesBuiltin.applyWithNewTarget(items2, undefined);

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(225);
  const _module1 = require(282);
  const _module2 = require(310);
  if (!_module2) {
    const obj1 = { default: null };
    obj1.default = _module2;
    tmp6 = obj1;
  } else {
    tmp6 = _module2;
  }
  closure_0 = tmp6;
  const _module3 = require(50);
  closure_1 = _module3;
  closure_129_0 = _module3;
  closure_129_1 = undefined;
  if (!_module3) {
    const obj4 = {};
    closure_129_1 = obj4;
    if (_module3) {
      const _Object = Object;
      const keys = Object.keys(_module3);
      const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10431 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj4.default = _module3;
    tmp8 = obj4;
  } else {
    tmp8 = _module3;
  }
  closure_2 = tmp8;
  const _module4 = require(227);
  closure_3 = ["accessibilityActions", "accessibilityElementsHidden", "accessibilityHint", "accessibilityLanguage", "accessibilityIgnoresInvertColors", "accessibilityLabel", "accessibilityLiveRegion", "accessibilityRole", "accessibilityValue", "aria-valuemax", "aria-valuemin", "aria-valuenow", "aria-valuetext", "accessibilityViewIsModal", "aria-modal", "hitSlop", "importantForAccessibility", "nativeID", "onAccessibilityAction", "onBlur", "onFocus", "onLayout", "testID"];
}
