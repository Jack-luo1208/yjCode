function TouchableWithoutFeedback(arg0) {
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
  const useMemo = closure_1_1.useMemo;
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
  const defaultResult = closure_1_0.default(useMemo(() => { /* body not rendered: F8451 */ }, items));
  const Children = closure_1_2.Children;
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
  const iter = closure_1_3[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp23 = nextResult;
    if (arg0[nextResult] < undefined) {
      let tmp24 = nextResult;
      obj1[tmp23] = arg0[tmp23];
    }
    continue;
  }
  const cloneElement = closure_1_1.cloneElement;
  const items2 = [, ];
  items2[0] = onlyResult;
  items2[1] = obj1;
  HermesBuiltin.applyArguments(items1, 2);
  return HermesBuiltin.applyWithNewTarget(items2, undefined);
}
