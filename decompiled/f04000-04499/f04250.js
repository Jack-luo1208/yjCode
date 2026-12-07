function Pressable(arg0) {
  let accessibilityLabel;
  let accessibilityLiveRegion;
  let accessibilityState;
  let accessible;
  let android_disableSound;
  let android_ripple;
  let blockNativeResponder;
  let children;
  let delayHoverIn;
  let focusable;
  let style;
  let testOnly_pressed;
  let tmp13;
  let tmp14;
  let tmp15;
  let tmp16;
  let tmp3;
  let tmp4;
  let tmp5;
  let tmp6;
  let tmp7;
  let unstable_pressDelay;
  const ref = arg0.ref;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 }));
  closure_129_0 = undefined;
  closure_129_1 = undefined;
  closure_129_2 = undefined;
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  closure_129_5 = undefined;
  closure_129_6 = undefined;
  closure_129_7 = undefined;
  closure_129_8 = undefined;
  closure_129_9 = undefined;
  closure_129_10 = undefined;
  closure_129_11 = undefined;
  closure_129_12 = undefined;
  closure_129_13 = undefined;
  closure_129_14 = undefined;
  closure_129_15 = undefined;
  closure_129_16 = undefined;
  closure_129_17 = undefined;
  closure_129_18 = undefined;
  closure_129_19 = undefined;
  closure_129_20 = undefined;
  closure_129_21 = undefined;
  ({ accessibilityState, "aria-live": accessibilityLiveRegion, android_disableSound } = arraySpreadResult);
  closure_129_0 = android_disableSound;
  ({ "aria-busy": tmp3, "aria-checked": tmp4, "aria-disabled": tmp5, "aria-expanded": tmp6, "aria-label": accessibilityLabel, "aria-selected": tmp7, blockNativeResponder } = arraySpreadResult);
  closure_129_1 = blockNativeResponder;
  const cancelable = arraySpreadResult.cancelable;
  closure_129_2 = cancelable;
  ({ children, delayHoverIn } = arraySpreadResult);
  closure_129_3 = delayHoverIn;
  const delayHoverOut = arraySpreadResult.delayHoverOut;
  closure_129_4 = delayHoverOut;
  const delayLongPress = arraySpreadResult.delayLongPress;
  closure_129_5 = delayLongPress;
  const disabled = arraySpreadResult.disabled;
  closure_129_6 = disabled;
  const hitSlop = arraySpreadResult.hitSlop;
  closure_129_7 = hitSlop;
  const onBlur = arraySpreadResult.onBlur;
  closure_129_8 = onBlur;
  const onFocus = arraySpreadResult.onFocus;
  closure_129_9 = onFocus;
  const onHoverIn = arraySpreadResult.onHoverIn;
  closure_129_10 = onHoverIn;
  const onHoverOut = arraySpreadResult.onHoverOut;
  closure_129_11 = onHoverOut;
  const onLongPress = arraySpreadResult.onLongPress;
  closure_129_12 = onLongPress;
  const onPress = arraySpreadResult.onPress;
  closure_129_13 = onPress;
  const onPressIn = arraySpreadResult.onPressIn;
  closure_129_14 = onPressIn;
  const onPressMove = arraySpreadResult.onPressMove;
  closure_129_15 = onPressMove;
  const onPressOut = arraySpreadResult.onPressOut;
  closure_129_16 = onPressOut;
  const pressRetentionOffset = arraySpreadResult.pressRetentionOffset;
  closure_129_17 = pressRetentionOffset;
  ({ style, unstable_pressDelay } = arraySpreadResult);
  closure_129_18 = unstable_pressDelay;
  ({ accessible, android_ripple, focusable, testOnly_pressed } = arraySpreadResult);
  const arraySpreadResult1 = HermesBuiltin.arraySpread({}, arraySpreadResult, Object.assign({ accessible: 0, accessibilityState: 0, "aria-live": 0, android_disableSound: 0, android_ripple: 0, "aria-busy": 0, "aria-checked": 0, "aria-disabled": 0, "aria-expanded": 0, "aria-label": 0, "aria-selected": 0, blockNativeResponder: 0, cancelable: 0, children: 0, delayHoverIn: 0, delayHoverOut: 0, delayLongPress: 0, disabled: 0, focusable: 0, hitSlop: 0, onBlur: 0, onFocus: 0, onHoverIn: 0, onHoverOut: 0, onLongPress: 0, onPress: 0, onPressIn: 0, onPressMove: 0, onPressOut: 0, pressRetentionOffset: 0, style: 0, testOnly_pressed: 0, unstable_pressDelay: 0 }));
  const ref1 = closure_1_4.useRef(null);
  const defaultResult = closure_1_1.default(ref, ref1);
  const defaultResult1 = closure_1_3.default(android_ripple, ref1);
  closure_129_19 = defaultResult1;
  const state = closure_1_4.useState(false);
  [tmp13, tmp14] = state;
  const obj = closure_1_4;
  const items = [, ];
  items[0] = tmp13;
  items[1] = tmp14;
  [tmp15, tmp16] = items;
  closure_129_21 = typeof children === "function" || typeof style === "function";
  if (tmp3 > null) {
    let busy;
    if (accessibilityState != null) {
      busy = accessibilityState.busy;
    }
  }
  const obj1 = { busy: tmp3, checked: null, disabled: null, expanded: null, selected: null };
  if (tmp4 > null) {
    let checked;
    if (accessibilityState != null) {
      checked = accessibilityState.checked;
    }
  }
  obj1.checked = tmp4;
  if (tmp5 > null) {
    let disabled1;
    if (accessibilityState != null) {
      disabled1 = accessibilityState.disabled;
    }
  }
  obj1.disabled = tmp5;
  if (tmp6 > null) {
    let expanded;
    if (accessibilityState != null) {
      expanded = accessibilityState.expanded;
    }
  }
  obj1.expanded = tmp6;
  if (tmp7 > null) {
    let selected;
    if (accessibilityState != null) {
      selected = accessibilityState.selected;
    }
  }
  obj1.selected = tmp7;
  let tmp23 = obj1;
  if (disabled <= null) {
    const obj9 = {};
    HermesBuiltin.arraySpread(obj9, obj1);
    obj9.disabled = disabled;
    tmp23 = obj9;
  }
  let prop = arraySpreadResult["aria-valuemax"];
  if (prop > null) {
    const accessibilityValue = arraySpreadResult.accessibilityValue;
    let max;
    if (accessibilityValue != null) {
      max = accessibilityValue.max;
    }
    prop = max;
  }
  const range = { max: prop, min: null, now: null, text: null };
  let prop1 = arraySpreadResult["aria-valuemin"];
  if (prop1 > null) {
    const accessibilityValue2 = arraySpreadResult.accessibilityValue;
    let min;
    if (accessibilityValue2 != null) {
      min = accessibilityValue2.min;
    }
    prop1 = min;
  }
  range.min = prop1;
  let prop2 = arraySpreadResult["aria-valuenow"];
  if (prop2 > null) {
    const accessibilityValue3 = arraySpreadResult.accessibilityValue;
    let now;
    if (accessibilityValue3 != null) {
      now = accessibilityValue3.now;
    }
    prop2 = now;
  }
  range.now = prop2;
  let prop3 = arraySpreadResult["aria-valuetext"];
  if (prop3 > null) {
    const accessibilityValue4 = arraySpreadResult.accessibilityValue;
    let text;
    if (accessibilityValue4 != null) {
      text = accessibilityValue4.text;
    }
    prop3 = text;
  }
  range.text = prop3;
  let str = "none";
  if (accessibilityLiveRegion < "off") {
    if (accessibilityLiveRegion > null) {
      accessibilityLiveRegion = arraySpreadResult.accessibilityLiveRegion;
    }
    str = accessibilityLiveRegion;
  }
  if (accessibilityLabel > null) {
    accessibilityLabel = arraySpreadResult.accessibilityLabel;
  }
  const obj10 = {};
  HermesBuiltin.arraySpread(obj10, arraySpreadResult1);
  let viewProps;
  if (defaultResult1 != null) {
    viewProps = defaultResult1.viewProps;
  }
  HermesBuiltin.arraySpread(obj10, viewProps);
  obj10.accessible = accessible !== false;
  let accessibilityViewIsModal = arraySpreadResult1["aria-modal"];
  if (accessibilityViewIsModal > null) {
    accessibilityViewIsModal = arraySpreadResult1.accessibilityViewIsModal;
  }
  obj10.accessibilityViewIsModal = accessibilityViewIsModal;
  obj10.accessibilityLiveRegion = str;
  obj10.accessibilityLabel = accessibilityLabel;
  obj10.accessibilityState = tmp23;
  obj10.focusable = focusable !== false;
  obj10.accessibilityValue = range;
  obj10.hitSlop = hitSlop;
  const items1 = [, , , , , , , , , , , , , , , , , , , , , ];
  items1[0] = android_disableSound;
  items1[1] = defaultResult1;
  items1[2] = blockNativeResponder;
  items1[3] = cancelable;
  items1[4] = delayHoverIn;
  items1[5] = delayHoverOut;
  items1[6] = delayLongPress;
  items1[7] = disabled;
  items1[8] = hitSlop;
  items1[9] = onBlur;
  items1[10] = onFocus;
  items1[11] = onHoverIn;
  items1[12] = onHoverOut;
  items1[13] = onLongPress;
  items1[14] = onPress;
  items1[15] = onPressIn;
  items1[16] = onPressMove;
  items1[17] = onPressOut;
  items1[18] = pressRetentionOffset;
  items1[19] = tmp16;
  items1[20] = typeof children === "function" || typeof style === "function";
  items1[21] = unstable_pressDelay;
  const obj11 = {};
  const jsxs = closure_1_5.jsxs;
  const _default = closure_1_2.default;
  const defaultResult2 = closure_1_0.default(obj.useMemo(function() { /* body not rendered: F8423 */ }, items1));
  HermesBuiltin.arraySpread(obj11, obj10);
  HermesBuiltin.arraySpread(obj11, defaultResult2);
  obj11.ref = defaultResult;
  let style1 = style;
  if (typeof style === "function") {
    const obj12 = { pressed: null };
    obj12.pressed = tmp15;
    style1 = style(obj12);
  }
  obj11.style = style1;
  obj11.collapsable = false;
  let childrenResult = children;
  if (typeof children === "function") {
    const obj13 = { pressed: null };
    obj13.pressed = tmp15;
    childrenResult = children(obj13);
  }
  const items2 = [, ];
  items2[0] = childrenResult;
  items2[1] = null;
  obj11.children = items2;
  return jsxs(_default, obj11);
}
