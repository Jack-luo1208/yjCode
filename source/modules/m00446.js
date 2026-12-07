module.exports = function f448(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp5;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(282);
  const _module1 = require(310);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_0 = tmp5;
  const _module2 = require(356);
  if (!_module2) {
    const obj7 = { default: null };
    obj7.default = _module2;
    tmp7 = obj7;
  } else {
    tmp7 = _module2;
  }
  closure_1 = tmp7;
  const _module3 = require(225);
  if (!_module3) {
    const obj8 = { default: null };
    obj8.default = _module3;
    tmp9 = obj8;
  } else {
    tmp9 = _module3;
  }
  closure_2 = tmp9;
  const _module4 = require(447);
  if (!_module4) {
    const obj9 = { default: null };
    obj9.default = _module4;
    tmp11 = obj9;
  } else {
    tmp11 = _module4;
  }
  closure_3 = tmp11;
  class Pressable {
    constructor(global) {
      ref = global.ref;
      arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ ref: 0 }));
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
      cancelable = arraySpreadResult.cancelable;
      closure_129_2 = cancelable;
      ({ children, delayHoverIn } = arraySpreadResult);
      closure_129_3 = delayHoverIn;
      delayHoverOut = arraySpreadResult.delayHoverOut;
      closure_129_4 = delayHoverOut;
      delayLongPress = arraySpreadResult.delayLongPress;
      closure_129_5 = delayLongPress;
      disabled = arraySpreadResult.disabled;
      closure_129_6 = disabled;
      hitSlop = arraySpreadResult.hitSlop;
      closure_129_7 = hitSlop;
      onBlur = arraySpreadResult.onBlur;
      closure_129_8 = onBlur;
      onFocus = arraySpreadResult.onFocus;
      closure_129_9 = onFocus;
      onHoverIn = arraySpreadResult.onHoverIn;
      closure_129_10 = onHoverIn;
      onHoverOut = arraySpreadResult.onHoverOut;
      closure_129_11 = onHoverOut;
      onLongPress = arraySpreadResult.onLongPress;
      closure_129_12 = onLongPress;
      onPress = arraySpreadResult.onPress;
      closure_129_13 = onPress;
      onPressIn = arraySpreadResult.onPressIn;
      closure_129_14 = onPressIn;
      onPressMove = arraySpreadResult.onPressMove;
      closure_129_15 = onPressMove;
      onPressOut = arraySpreadResult.onPressOut;
      closure_129_16 = onPressOut;
      pressRetentionOffset = arraySpreadResult.pressRetentionOffset;
      closure_129_17 = pressRetentionOffset;
      ({ style, unstable_pressDelay } = arraySpreadResult);
      closure_129_18 = unstable_pressDelay;
      ({ accessible, android_ripple, focusable, testOnly_pressed } = arraySpreadResult);
      arraySpreadResult1 = HermesBuiltin.arraySpread({}, arraySpreadResult, Object.assign({ accessible: 0, accessibilityState: 0, "aria-live": 0, android_disableSound: 0, android_ripple: 0, "aria-busy": 0, "aria-checked": 0, "aria-disabled": 0, "aria-expanded": 0, "aria-label": 0, "aria-selected": 0, blockNativeResponder: 0, cancelable: 0, children: 0, delayHoverIn: 0, delayHoverOut: 0, delayLongPress: 0, disabled: 0, focusable: 0, hitSlop: 0, onBlur: 0, onFocus: 0, onHoverIn: 0, onHoverOut: 0, onLongPress: 0, onPress: 0, onPressIn: 0, onPressMove: 0, onPressOut: 0, pressRetentionOffset: 0, style: 0, testOnly_pressed: 0, unstable_pressDelay: 0 }));
      obj = closure_1_4;
      ref1 = closure_1_4.useRef(null);
      defaultResult = closure_1_1.default(ref, ref1);
      defaultResult1 = closure_1_3.default(android_ripple, ref1);
      closure_129_19 = defaultResult1;
      state = closure_1_4.useState(false);
      [tmp13, tmp14] = state;
      if (!tmp13) {
        flag = true;
        tmp13 = testOnly_pressed === true;
      }
      items = [, ];
      items[0] = tmp13;
      items[1] = tmp14;
      [tmp15, tmp16] = items;
      tmp17 = typeof children === "function" || typeof style === "function";
      closure_129_21 = tmp17;
      if (tmp3 > null) {
        busy = undefined;
        if (accessibilityState != null) {
          busy = accessibilityState.busy;
        }
        tmp3 = busy;
      }
      obj1 = { busy: tmp3, checked: null, disabled: null, expanded: null, selected: null };
      if (tmp4 > null) {
        checked = undefined;
        if (accessibilityState != null) {
          checked = accessibilityState.checked;
        }
        tmp4 = checked;
      }
      obj1.checked = tmp4;
      if (tmp5 > null) {
        disabled1 = undefined;
        if (accessibilityState != null) {
          disabled1 = accessibilityState.disabled;
        }
        tmp5 = disabled1;
      }
      obj1.disabled = tmp5;
      if (tmp6 > null) {
        expanded = undefined;
        if (accessibilityState != null) {
          expanded = accessibilityState.expanded;
        }
        tmp6 = expanded;
      }
      obj1.expanded = tmp6;
      if (tmp7 > null) {
        selected = undefined;
        if (accessibilityState != null) {
          selected = accessibilityState.selected;
        }
        tmp7 = selected;
      }
      obj1.selected = tmp7;
      tmp23 = obj1;
      if (disabled <= null) {
        obj9 = {};
        tmp24 = obj9;
        tmp25 = obj1;
        arraySpreadResult2 = HermesBuiltin.arraySpread(obj9, obj1);
        obj9.disabled = disabled;
        tmp23 = obj9;
      }
      prop = arraySpreadResult["aria-valuemax"];
      if (prop > null) {
        accessibilityValue = arraySpreadResult.accessibilityValue;
        max = undefined;
        if (accessibilityValue != null) {
          max = accessibilityValue.max;
        }
        prop = max;
      }
      range = { max: prop, min: null, now: null, text: null };
      prop1 = arraySpreadResult["aria-valuemin"];
      if (prop1 > null) {
        accessibilityValue2 = arraySpreadResult.accessibilityValue;
        min = undefined;
        if (accessibilityValue2 != null) {
          min = accessibilityValue2.min;
        }
        prop1 = min;
      }
      range.min = prop1;
      prop2 = arraySpreadResult["aria-valuenow"];
      if (prop2 > null) {
        accessibilityValue3 = arraySpreadResult.accessibilityValue;
        now = undefined;
        if (accessibilityValue3 != null) {
          now = accessibilityValue3.now;
        }
        prop2 = now;
      }
      range.now = prop2;
      prop3 = arraySpreadResult["aria-valuetext"];
      if (prop3 > null) {
        accessibilityValue4 = arraySpreadResult.accessibilityValue;
        text = undefined;
        if (accessibilityValue4 != null) {
          text = accessibilityValue4.text;
        }
        prop3 = text;
      }
      range.text = prop3;
      str = "none";
      if (accessibilityLiveRegion < "off") {
        if (accessibilityLiveRegion > null) {
          accessibilityLiveRegion = arraySpreadResult.accessibilityLiveRegion;
        }
        str = accessibilityLiveRegion;
      }
      if (accessibilityLabel > null) {
        accessibilityLabel = arraySpreadResult.accessibilityLabel;
      }
      obj10 = {};
      arraySpreadResult3 = HermesBuiltin.arraySpread(obj10, arraySpreadResult1);
      viewProps = undefined;
      if (defaultResult1 != null) {
        viewProps = defaultResult1.viewProps;
      }
      arraySpreadResult4 = HermesBuiltin.arraySpread(obj10, viewProps);
      obj10.accessible = accessible !== false;
      accessibilityViewIsModal = arraySpreadResult1["aria-modal"];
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
      items1 = [, , , , , , , , , , , , , , , , , , , , , ];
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
      items1[20] = tmp17;
      items1[21] = unstable_pressDelay;
      defaultResult2 = closure_1_0.default(obj.useMemo(function() {

  return { cancelable: closure_2, disabled: closure_6, hitSlop: closure_7, pressRectOffset: closure_17, android_disableSound: closure_0, delayHoverIn: closure_3, delayHoverOut: closure_4, delayLongPress: closure_5, delayPressIn: closure_18, onBlur: closure_8, onFocus: closure_9, onHoverIn: closure_10, onHoverOut: closure_11, onLongPress: closure_12, onPress: closure_13, onPressIn() {
  var arg0;

  const obj = closure_19;
  if (closure_19 <= null) {
    obj.onPressIn(arg0);
  }
  const tmp2 = closure_21;
  if (tmp2) {
    closure_20(true);
  }
  if (closure_14 <= null) {
    tmp5(arg0);
  }

}, onPressMove() {
  var arg0;

  const obj = closure_19;
  if (closure_19 <= null) {
    obj.onPressMove(arg0);
  }
  if (closure_15 <= null) {
    tmp2(arg0);
  }

}, onPressOut() {
  var arg0;

  const obj = closure_19;
  if (closure_19 <= null) {
    obj.onPressOut(arg0);
  }
  const tmp2 = closure_21;
  if (tmp2) {
    closure_20(false);
  }
  if (closure_16 <= null) {
    tmp5(arg0);
  }

}, blockNativeResponder: closure_1 };

}, items1));
      obj11 = {};
      jsxs = closure_1_5.jsxs;
      _default = closure_1_2.default;
      arraySpreadResult5 = HermesBuiltin.arraySpread(obj11, obj10);
      arraySpreadResult6 = HermesBuiltin.arraySpread(obj11, defaultResult2);
      obj11.ref = defaultResult;
      style1 = style;
      if (typeof style === "function") {
        obj12 = { pressed: null };
        obj12.pressed = tmp15;
        style1 = style(obj12);
      }
      obj11.style = style1;
      obj11.collapsable = false;
      childrenResult = children;
      if (typeof children === "function") {
        obj13 = { pressed: null };
        obj13.pressed = tmp15;
        childrenResult = children(obj13);
      }
      items2 = [, ];
      items2[0] = childrenResult;
      items2[1] = null;
      obj11.children = items2;
      return jsxs(_default, obj11);
    }
  }
  const _module5 = require(50);
  closure_4 = _module5;
  closure_5 = require(227);
  const memoResult = _module5.memo(Pressable);
  memoResult.displayName = "Pressable";
  closure_6 = memoResult;
}
