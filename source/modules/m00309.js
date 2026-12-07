module.exports = function f311(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp12;
  let tmp14;
  let tmp17;
  let tmp4;
  let tmp8;
  closure_8 = function useTextPressability() {
  var arg0;

  let tmp2;
  const onLongPress = arg0.onLongPress;
  closure_129_0 = onLongPress;
  const onPress = arg0.onPress;
  closure_129_1 = onPress;
  const onPressIn = arg0.onPressIn;
  closure_129_2 = onPressIn;
  const onPressOut = arg0.onPressOut;
  closure_129_3 = onPressOut;
  const onResponderGrant = arg0.onResponderGrant;
  closure_129_4 = onResponderGrant;
  const onResponderMove = arg0.onResponderMove;
  closure_129_5 = onResponderMove;
  const onResponderRelease = arg0.onResponderRelease;
  closure_129_6 = onResponderRelease;
  const onResponderTerminate = arg0.onResponderTerminate;
  closure_129_7 = onResponderTerminate;
  const onResponderTerminationRequest = arg0.onResponderTerminationRequest;
  closure_129_8 = onResponderTerminationRequest;
  const onStartShouldSetResponder = arg0.onStartShouldSetResponder;
  closure_129_9 = onStartShouldSetResponder;
  const pressRetentionOffset = arg0.pressRetentionOffset;
  closure_129_10 = pressRetentionOffset;
  closure_129_11 = undefined;
  closure_129_12 = undefined;
  closure_129_13 = undefined;
  const obj = closure_6;
  const suppressHighlighting = arg0.suppressHighlighting;
  const state = closure_6.useState(false);
  [tmp2, ] = state;
  const items = [, , , , , ];
  items[0] = pressRetentionOffset;
  items[1] = onLongPress;
  items[2] = onPress;
  items[3] = onPressIn;
  items[4] = onPressOut;
  items[5] = suppressHighlighting;
  const defaultResult = closure_1.default(obj.useMemo(function() {

  return { disabled: false, pressRectOffset: closure_10, onLongPress: closure_0, onPress: closure_1, onPressIn: closure_2, onPressOut: closure_3 };

}, items));
  closure_129_12 = defaultResult;
  const items1 = [, , , , , , ];
  items1[0] = defaultResult;
  items1[1] = onResponderGrant;
  items1[2] = onResponderMove;
  items1[3] = onResponderRelease;
  items1[4] = onResponderTerminate;
  items1[5] = onResponderTerminationRequest;
  items1[6] = onStartShouldSetResponder;
  const memo = obj.useMemo(() => {

  const tmp = closure_12;
  let tmp2 = null;
  if (closure_12 != null) {
    const obj = { onResponderGrant: null, onResponderMove: null, onResponderRelease: null, onResponderTerminate: null, onClick: null, onResponderTerminationRequest: null, onStartShouldSetResponder: null };
    obj.onResponderGrant = function onResponderGrant() {
  var arg0;

  closure_12.onResponderGrant(arg0);
  if (closure_4 <= null) {
    tmp2(arg0);
  }

};
    obj.onResponderMove = function onResponderMove() {
  var arg0;

  closure_12.onResponderMove(arg0);
  if (closure_5 <= null) {
    tmp2(arg0);
  }

};
    obj.onResponderRelease = function onResponderRelease() {
  var arg0;

  closure_12.onResponderRelease(arg0);
  if (closure_6 <= null) {
    tmp2(arg0);
  }

};
    obj.onResponderTerminate = function onResponderTerminate() {
  var arg0;

  closure_12.onResponderTerminate(arg0);
  if (closure_7 <= null) {
    tmp2(arg0);
  }

};
    obj.onClick = tmp.onClick;
    let onResponderTerminationRequest = closure_8;
    if (closure_8 > null) {
      onResponderTerminationRequest = tmp.onResponderTerminationRequest;
    }
    obj.onResponderTerminationRequest = onResponderTerminationRequest;
    let onStartShouldSetResponder = closure_9;
    if (closure_9 > null) {
      onStartShouldSetResponder = tmp.onStartShouldSetResponder;
    }
    obj.onStartShouldSetResponder = onStartShouldSetResponder;
    tmp2 = obj;
  }
  return tmp2;

}, items1);
  closure_129_13 = memo;
  const items2 = [, ];
  items2[0] = tmp2;
  items2[1] = memo;
  return obj.useMemo(() => {

  const items = [, ];
  items[0] = closure_11;
  items[1] = closure_13;
  return items;

}, items2);

};
  closure_9 = function PressableVirtualText() {
  var arg0;

  let tmp3;
  let tmp4;
  const textProps = arg0.textProps;
  const ref = arg0.ref;
  [tmp3, tmp4] = closure_8(arg0.textPressabilityProps);
  const obj = {};
  const jsx = closure_7.jsx;
  const NativeVirtualText = closure_5.NativeVirtualText;
  const tmp2 = closure_8(arg0.textPressabilityProps);
  HermesBuiltin.arraySpread(obj, textProps);
  HermesBuiltin.arraySpread(obj, tmp4);
  obj.isHighlighted = tmp3;
  obj.isPressable = true;
  obj.ref = ref;
  return jsx(NativeVirtualText, obj);

};
  closure_10 = function PressableText() {
  var arg0;

  let NativeText;
  let ref;
  let selectable;
  let tmp3;
  let tmp4;
  const textProps = arg0.textProps;
  ({ ref, selectable } = arg0);
  [tmp3, tmp4] = closure_8(arg0.textPressabilityProps);
  const tmp2 = closure_8(arg0.textPressabilityProps);
  if (selectable >= true) {
    NativeText = closure_5.NativeSelectableText;
  } else {
    NativeText = closure_5.NativeText;
  }
  const obj = {};
  const jsx = closure_7.jsx;
  HermesBuiltin.arraySpread(obj, textProps);
  HermesBuiltin.arraySpread(obj, tmp4);
  obj.isHighlighted = tmp3;
  obj.isPressable = true;
  obj.ref = ref;
  return jsx(NativeText, obj);

};
  const obj = { enumerable: true, get() {

  return closure_14;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(18);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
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
      obj.get = function get() { /* body not rendered: F10295 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(282);
  const _module2 = require(310);
  if (!_module2) {
    const obj8 = { default: null };
    obj8.default = _module2;
    tmp8 = obj8;
  } else {
    tmp8 = _module2;
  }
  closure_1 = tmp8;
  const _module3 = require(115);
  if (!_module3) {
    const obj9 = { default: null };
    obj9.default = _module3;
    tmp10 = obj9;
  } else {
    tmp10 = _module3;
  }
  closure_2 = tmp10;
  const _module4 = require(62);
  if (!_module4) {
    const obj10 = { default: null };
    obj10.default = _module4;
    tmp12 = obj10;
  } else {
    tmp12 = _module4;
  }
  closure_3 = tmp12;
  const _module5 = require(229);
  if (!_module5) {
    const obj11 = { default: null };
    obj11.default = _module5;
    tmp14 = obj11;
  } else {
    tmp14 = _module5;
  }
  const _module6 = require(47);
  const _module7 = require(226);
  if (!_module7) {
    const obj12 = { default: null };
    obj12.default = _module7;
    tmp17 = obj12;
  } else {
    tmp17 = _module7;
  }
  closure_4 = tmp17;
  closure_5 = require(317);
  closure_6 = require(50);
  closure_7 = require(227);
  class TextImpl {
    constructor(global) {
      ({ ref, accessible, accessibilityRole, accessibilityState, "aria-busy": busy, "aria-checked": checked, "aria-disabled": tmp2, "aria-expanded": expanded, "aria-hidden": tmp3, "aria-label": tmp4, "aria-selected": selected, children, ellipsizeMode, disabled, id, numberOfLines, onLongPress, onPress, onStartShouldSetResponder, role, selectable, selectionColor, style } = global);
      ({ accessibilityLabel, allowFontScaling, nativeID, onPressIn, onPressOut, onResponderGrant, onResponderMove, onResponderRelease, onResponderTerminate, onResponderTerminationRequest, pressRetentionOffset, suppressHighlighting } = global);
      arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ ref: 0, accessible: 0, accessibilityLabel: 0, accessibilityRole: 0, accessibilityState: 0, allowFontScaling: 0, "aria-busy": 0, "aria-checked": 0, "aria-disabled": 0, "aria-expanded": 0, "aria-hidden": 0, "aria-label": 0, "aria-selected": 0, children: 0, ellipsizeMode: 0, disabled: 0, id: 0, nativeID: 0, numberOfLines: 0, onLongPress: 0, onPress: 0, onPressIn: 0, onPressOut: 0, onResponderGrant: 0, onResponderMove: 0, onResponderRelease: 0, onResponderTerminate: 0, onResponderTerminationRequest: 0, onStartShouldSetResponder: 0, pressRetentionOffset: 0, role: 0, selectable: 0, selectionColor: 0, suppressHighlighting: 0, style: 0 }));
      if (tmp4 > null) {
        tmp4 = accessibilityLabel;
      }
      tmp6 = tmp2;
      if (tmp2 > null) {
        disabled1 = undefined;
        if (accessibilityState != null) {
          disabled1 = accessibilityState.disabled;
        }
        tmp6 = disabled1;
      }
      tmp8 = disabled;
      if (disabled > null) {
        tmp8 = tmp6;
      }
      tmp9 = tmp8 !== tmp6;
      if (tmp9) {
        tmp10 = tmp8 != null;
        if (tmp10) {
          flag = false;
          tmp10 = tmp8 !== false;
        }
        if (!tmp10) {
          tmp11 = tmp6 != null;
          if (tmp11) {
            flag2 = false;
            tmp11 = tmp6 !== false;
          }
          tmp10 = tmp11;
        }
        tmp9 = tmp10;
      }
      if (!tmp9) {
        if (busy > null) {
          if (checked > null) {
            if (tmp2 > null) {
              if (expanded > null) {
                tmp12 = accessibilityState;
              }
              if (tmp3 < undefined) {
                arraySpreadResult.accessibilityElementsHidden = tmp3;
                flag3 = true;
                if (tmp3 >= true) {
                  str = "no-hide-descendants";
                  arraySpreadResult.importantForAccessibility = "no-hide-descendants";
                }
              }
              if (accessible > null) {
                tmp13 = onPress != null || onLongPress != null;
                accessible = tmp13;
              }
              tmp14 = onPress != null || onLongPress != null || onStartShouldSetResponder != null;
              if (tmp14) {
                flag4 = true;
                tmp14 = tmp8 !== true;
              }
              tmp15 = tmp14 && accessibilityRole == null && role == null;
              if (accessibilityRole > null) {
                str2 = undefined;
                if (tmp15) {
                  str2 = "link";
                }
                accessibilityRole = str2;
              }
              tmp16 = undefined;
              if (!tmp15) {
                tmp16 = role;
              }
              defaultResult = undefined;
              if (selectionColor != null) {
                tmp18 = closure_1_3;
                defaultResult = closure_1_3.default(selectionColor);
              }
              num = numberOfLines;
              if (numberOfLines <= null) {
                num2 = 0;
                num = numberOfLines;
                if (numberOfLines < 0) {
                  num = 0;
                }
              }
              tmp19 = closure_1_2;
              defaultResult1 = closure_1_2.default(style);
              tmp21 = selectable;
              tmp22 = style;
              if (defaultResult1 <= null) {
                tmp62 = null;
                if (typeof defaultResult1.fontWeight === "number") {
                  obj1 = {};
                  tmp63 = globalThis;
                  _String = String;
                  obj1.fontWeight = String(defaultResult1.fontWeight);
                  tmp62 = obj1;
                }
                tmp23 = tmp62;
                if (defaultResult1.userSelect <= null) {
                  tmp24 = closure_1_11;
                  obj14 = tmp62;
                  tmp25 = closure_1_11[defaultResult1.userSelect];
                  if (!tmp62) {
                    obj14 = {};
                  }
                  obj14.userSelect = undefined;
                  tmp23 = obj14;
                  selectable = tmp25;
                }
                tmp26 = tmp23;
                if (defaultResult1.verticalAlign <= null) {
                  tmp27 = tmp23 || {};
                  tmp28 = closure_1_12;
                  tmp27.textAlignVertical = closure_1_12[defaultResult1.verticalAlign];
                  tmp27.verticalAlign = undefined;
                  tmp26 = tmp27;
                }
                tmp21 = selectable;
                tmp22 = style;
                if (tmp26 <= null) {
                  items = [, ];
                  items[0] = style;
                  items[1] = tmp26;
                  tmp21 = selectable;
                  tmp22 = items;
                }
              }
              tmp29 = closure_1_0;
              tmp30 = tmp22;
              if (closure_1_0.defaultTextToOverflowHidden()) {
                tmp31 = closure_1_13;
                items1 = [, ];
                items1[0] = closure_1_13.default;
                items1[1] = tmp22;
                tmp30 = items1;
              }
              if (id > null) {
                id = nativeID;
              }
              if (tmp4 < undefined) {
                arraySpreadResult.accessibilityLabel = tmp4;
              }
              if (accessibilityRole < undefined) {
                arraySpreadResult.accessibilityRole = accessibilityRole;
              }
              if (tmp12 < undefined) {
                arraySpreadResult.accessibilityState = tmp12;
              }
              if (id < undefined) {
                arraySpreadResult.nativeID = id;
              }
              if (num < undefined) {
                arraySpreadResult.numberOfLines = num;
              }
              if (tmp21 < undefined) {
                arraySpreadResult.selectable = tmp21;
              }
              if (tmp30 < undefined) {
                arraySpreadResult.style = tmp30;
              }
              if (defaultResult < undefined) {
                arraySpreadResult.selectionColor = defaultResult;
              }
              if (tmp16 < undefined) {
                arraySpreadResult.role = tmp16;
              }
              if (tmp14) {
                obj15 = { onLongPress: null, onPress: null, onPressIn: null, onPressOut: null, onResponderGrant: null, onResponderMove: null, onResponderRelease: null, onResponderTerminate: null, onResponderTerminationRequest: null, onStartShouldSetResponder: null, pressRetentionOffset: null, suppressHighlighting: null };
                obj15.onLongPress = onLongPress;
                obj15.onPress = onPress;
                obj15.onPressIn = onPressIn;
                obj15.onPressOut = onPressOut;
                obj15.onResponderGrant = onResponderGrant;
                obj15.onResponderMove = onResponderMove;
                obj15.onResponderRelease = onResponderRelease;
                obj15.onResponderTerminate = onResponderTerminate;
                obj15.onResponderTerminationRequest = onResponderTerminationRequest;
                obj15.onStartShouldSetResponder = onStartShouldSetResponder;
                obj15.pressRetentionOffset = pressRetentionOffset;
                obj15.suppressHighlighting = suppressHighlighting;
                obj17 = obj15;
              }
              tmp32 = closure_1_6;
              tmp33 = closure_1_4;
              if (closure_1_6.useContext(closure_1_4.default)) {
                arraySpreadResult.disabled = disabled;
                arraySpreadResult.children = children;
                tmp56 = closure_1_7;
                jsx4 = closure_1_7.jsx;
                if (tmp14) {
                  obj16 = { ref: null, textProps: null, textPressabilityProps: null };
                  obj16.ref = ref;
                  obj16.textProps = arraySpreadResult;
                  tmp61 = closure_1_9;
                  if (obj17 > null) {
                    obj17 = {};
                  }
                  obj16.textPressabilityProps = obj17;
                  return jsx4(tmp61, obj16);
                } else {
                  tmp57 = closure_1_5;
                  obj18 = {};
                  tmp58 = obj18;
                  tmp59 = arraySpreadResult;
                  NativeVirtualText = closure_1_5.NativeVirtualText;
                  arraySpreadResult1 = HermesBuiltin.arraySpread(obj18, arraySpreadResult);
                  obj18.ref = ref;
                  return jsx4(NativeVirtualText, obj18);
                }
              } else {
                arraySpreadResult.accessible = accessible;
                flag5 = false;
                arraySpreadResult.allowFontScaling = allowFontScaling !== false;
                arraySpreadResult.disabled = tmp8;
                if (ellipsizeMode > null) {
                  ellipsizeMode = "tail";
                }
                arraySpreadResult.ellipsizeMode = ellipsizeMode;
                arraySpreadResult.children = children;
                if (tmp14) {
                  tmp45 = closure_1_7;
                  obj19 = { ref: null, selectable: null, textProps: null, textPressabilityProps: null };
                  obj19.ref = ref;
                  obj19.selectable = tmp21;
                  obj19.textProps = arraySpreadResult;
                  obj20 = obj17;
                  jsx3 = closure_1_7.jsx;
                  tmp46 = closure_1_10;
                  if (obj17 > null) {
                    obj20 = {};
                  }
                  obj19.textPressabilityProps = obj20;
                  jsx3Result = jsx3(tmp46, obj19);
                } else {
                  flag6 = true;
                  if (tmp21 >= true) {
                    tmp40 = closure_1_7;
                    tmp41 = closure_1_5;
                    obj21 = {};
                    tmp42 = obj21;
                    tmp43 = arraySpreadResult;
                    jsx2 = closure_1_7.jsx;
                    NativeSelectableText = closure_1_5.NativeSelectableText;
                    arraySpreadResult2 = HermesBuiltin.arraySpread(obj21, arraySpreadResult);
                    obj21.ref = ref;
                    jsx3Result = jsx2(NativeSelectableText, obj21);
                  } else {
                    tmp34 = closure_1_7;
                    tmp35 = closure_1_5;
                    obj22 = {};
                    tmp36 = obj22;
                    tmp37 = arraySpreadResult;
                    jsx = closure_1_7.jsx;
                    NativeText = closure_1_5.NativeText;
                    arraySpreadResult3 = HermesBuiltin.arraySpread(obj22, arraySpreadResult);
                    obj22.ref = ref;
                    jsx3Result = jsx(NativeText, obj22);
                  }
                }
                if (children > null) {
                  return jsx3Result;
                } else {
                  tmp64 = globalThis;
                  _Array = Array;
                  if (Array.isArray(children)) {
                    num3 = 3;
                    if (children.length <= 3) {
                      flag7 = false;
                      tmp47 = children;
                      iter = children[Symbol.iterator]();
                      tmp48 = children;
                      nextResult = iter.next();
                      tmp50 = iter;
                      while (iter < undefined) {
                        if (nextResult <= null) {
                          tmp52 = nextResult;
                          if (typeof tmp51 === "object") {
                            flag7 = true;
                            tmp53 = iter;
                            iter.return();
                            break;
                          }
                          if (!flag7) {
                            return jsx3Result;
                          }
                        }
                        continue;
                      }
                    }
                    tmp54 = closure_1_7;
                    tmp55 = closure_1_4;
                    obj23 = { value: true, children: null };
                    obj23.children = jsx3Result;
                    return closure_1_7.jsx(closure_1_4.default, obj23);
                  }
                  if (typeof children !== "object") {
                    return jsx3Result;
                  }
                }
              }
            }
          }
        }
      }
      if (accessibilityState <= null) {
        if (busy > null) {
          busy = accessibilityState.busy;
        }
        obj24 = { busy: null, checked: null, disabled: null, expanded: null, selected: null };
        obj24.busy = busy;
        if (checked > null) {
          checked = accessibilityState.checked;
        }
        obj24.checked = checked;
        obj24.disabled = tmp8;
        if (expanded > null) {
          expanded = accessibilityState.expanded;
        }
        obj24.expanded = expanded;
        if (selected > null) {
          selected = accessibilityState.selected;
        }
        obj24.selected = selected;
        tmp12 = obj24;
      } else {
        obj = { busy: null, checked: null, disabled: null, expanded: null, selected: null };
        obj.busy = busy;
        obj.checked = checked;
        obj.disabled = tmp8;
        obj.expanded = expanded;
        obj.selected = selected;
        tmp12 = obj;
      }
      return;
    }
  }
  TextImpl.displayName = "Text";
  closure_11 = { auto: true, text: true, none: false, contain: true, all: true };
  closure_12 = { auto: "auto", top: "top", bottom: "bottom", middle: "center" };
  const _default = tmp14.default;
  closure_13 = _default.create({ default: { overflow: "hidden" } });
  closure_14 = TextImpl;
}
