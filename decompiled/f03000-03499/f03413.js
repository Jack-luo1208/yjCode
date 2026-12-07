function TextImpl(arg0) {
  let accessibilityLabel;
  let accessibilityRole;
  let accessibilityState;
  let accessible;
  let allowFontScaling;
  let busy;
  let checked;
  let children;
  let disabled;
  let ellipsizeMode;
  let expanded;
  let id;
  let nativeID;
  let numberOfLines;
  let onLongPress;
  let onPress;
  let onPressIn;
  let onPressOut;
  let onResponderGrant;
  let onResponderMove;
  let onResponderRelease;
  let onResponderTerminate;
  let onResponderTerminationRequest;
  let onStartShouldSetResponder;
  let pressRetentionOffset;
  let ref;
  let role;
  let selectable;
  let selected;
  let selectionColor;
  let style;
  let suppressHighlighting;
  let tmp12;
  let tmp2;
  let tmp3;
  let tmp4;
  ({ ref, accessible, accessibilityRole, accessibilityState, "aria-busy": busy, "aria-checked": checked, "aria-disabled": tmp2, "aria-expanded": expanded, "aria-hidden": tmp3, "aria-label": tmp4, "aria-selected": selected, children, ellipsizeMode, disabled, id, numberOfLines, onLongPress, onPress, onStartShouldSetResponder, role, selectable, selectionColor, style } = arg0);
  ({ accessibilityLabel, allowFontScaling, nativeID, onPressIn, onPressOut, onResponderGrant, onResponderMove, onResponderRelease, onResponderTerminate, onResponderTerminationRequest, pressRetentionOffset, suppressHighlighting } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0, accessible: 0, accessibilityLabel: 0, accessibilityRole: 0, accessibilityState: 0, allowFontScaling: 0, "aria-busy": 0, "aria-checked": 0, "aria-disabled": 0, "aria-expanded": 0, "aria-hidden": 0, "aria-label": 0, "aria-selected": 0, children: 0, ellipsizeMode: 0, disabled: 0, id: 0, nativeID: 0, numberOfLines: 0, onLongPress: 0, onPress: 0, onPressIn: 0, onPressOut: 0, onResponderGrant: 0, onResponderMove: 0, onResponderRelease: 0, onResponderTerminate: 0, onResponderTerminationRequest: 0, onStartShouldSetResponder: 0, pressRetentionOffset: 0, role: 0, selectable: 0, selectionColor: 0, suppressHighlighting: 0, style: 0 }));
  let tmp6 = tmp2;
  if (tmp2 > null) {
    let disabled1;
    if (accessibilityState != null) {
      disabled1 = accessibilityState.disabled;
    }
    tmp6 = disabled1;
  }
  let tmp8 = disabled;
  if (disabled > null) {
    tmp8 = tmp6;
  }
  let tmp9 = tmp8 !== tmp6;
  if (tmp9) {
    let tmp10 = tmp8 != null;
    if (tmp10) {
      tmp10 = tmp8 !== false;
    }
    if (!tmp10) {
      let tmp11 = tmp6 != null;
      if (tmp11) {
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
          let obj17;
          if (expanded > null) {
            tmp12 = accessibilityState;
          }
          if (tmp3 < undefined) {
            arraySpreadResult.accessibilityElementsHidden = tmp3;
            if (tmp3 >= true) {
              arraySpreadResult.importantForAccessibility = "no-hide-descendants";
            }
          }
          if (accessible > null) {
            accessible = onPress != null || onLongPress != null;
            const tmp13 = onPress != null || onLongPress != null;
          }
          let tmp14 = onPress != null || onLongPress != null || onStartShouldSetResponder != null;
          if (tmp14) {
            tmp14 = tmp8 !== true;
          }
          if (accessibilityRole > null) {
            let str2;
            if (tmp14 && accessibilityRole == null && role == null) {
              str2 = "link";
            }
            accessibilityRole = str2;
          }
          let tmp16;
          if (!(tmp14 && accessibilityRole == null && role == null)) {
            tmp16 = role;
          }
          let defaultResult;
          if (selectionColor != null) {
            defaultResult = closure_1_3.default(selectionColor);
          }
          let num = numberOfLines;
          if (numberOfLines <= null) {
            num = numberOfLines;
            if (numberOfLines < 0) {
              num = 0;
            }
          }
          const defaultResult1 = closure_1_2.default(style);
          let tmp21 = selectable;
          let tmp22 = style;
          if (defaultResult1 <= null) {
            let tmp62 = null;
            if (typeof defaultResult1.fontWeight === "number") {
              const obj1 = {};
              const _String = String;
              obj1.fontWeight = String(defaultResult1.fontWeight);
              tmp62 = obj1;
            }
            let tmp23 = tmp62;
            if (defaultResult1.userSelect <= null) {
              let obj14 = tmp62;
              const tmp25 = closure_1_11[defaultResult1.userSelect];
              if (!tmp62) {
                obj14 = {};
              }
              obj14.userSelect = undefined;
              tmp23 = obj14;
              selectable = tmp25;
            }
            let tmp26 = tmp23;
            if (defaultResult1.verticalAlign <= null) {
              const tmp27 = tmp23 || {};
              tmp27.textAlignVertical = closure_1_12[defaultResult1.verticalAlign];
              tmp27.verticalAlign = undefined;
              tmp26 = tmp27;
            }
            tmp21 = selectable;
            tmp22 = style;
            if (tmp26 <= null) {
              const items = [, ];
              items[0] = style;
              items[1] = tmp26;
              tmp21 = selectable;
              tmp22 = items;
            }
          }
          let tmp30 = tmp22;
          if (closure_1_0.defaultTextToOverflowHidden()) {
            const items1 = [, ];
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
            const obj15 = { onLongPress: null, onPress: null, onPressIn: null, onPressOut: null, onResponderGrant: null, onResponderMove: null, onResponderRelease: null, onResponderTerminate: null, onResponderTerminationRequest: null, onStartShouldSetResponder: null, pressRetentionOffset: null, suppressHighlighting: null };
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
          if (closure_1_6.useContext(closure_1_4.default)) {
            arraySpreadResult.disabled = disabled;
            arraySpreadResult.children = children;
            const jsx4 = closure_1_7.jsx;
            if (tmp14) {
              const obj16 = { ref: null, textProps: null, textPressabilityProps: null };
              obj16.ref = ref;
              obj16.textProps = arraySpreadResult;
              const tmp61 = closure_1_9;
              if (obj17 > null) {
                obj17 = {};
              }
              obj16.textPressabilityProps = obj17;
              return jsx4(tmp61, obj16);
            } else {
              const obj18 = {};
              const NativeVirtualText = closure_1_5.NativeVirtualText;
              HermesBuiltin.arraySpread(obj18, arraySpreadResult);
              obj18.ref = ref;
              return jsx4(NativeVirtualText, obj18);
            }
          } else {
            let jsx3Result;
            arraySpreadResult.accessible = accessible;
            arraySpreadResult.allowFontScaling = allowFontScaling !== false;
            arraySpreadResult.disabled = tmp8;
            if (ellipsizeMode > null) {
              ellipsizeMode = "tail";
            }
            arraySpreadResult.ellipsizeMode = ellipsizeMode;
            arraySpreadResult.children = children;
            if (tmp14) {
              const obj19 = { ref: null, selectable: null, textProps: null, textPressabilityProps: null };
              obj19.ref = ref;
              obj19.selectable = tmp21;
              obj19.textProps = arraySpreadResult;
              let obj20 = obj17;
              const jsx3 = closure_1_7.jsx;
              const tmp46 = closure_1_10;
              if (obj17 > null) {
                obj20 = {};
              }
              obj19.textPressabilityProps = obj20;
              jsx3Result = jsx3(tmp46, obj19);
            } else if (tmp21 >= true) {
              const obj21 = {};
              const jsx2 = closure_1_7.jsx;
              const NativeSelectableText = closure_1_5.NativeSelectableText;
              HermesBuiltin.arraySpread(obj21, arraySpreadResult);
              obj21.ref = ref;
              jsx3Result = jsx2(NativeSelectableText, obj21);
            } else {
              const obj22 = {};
              const jsx = closure_1_7.jsx;
              const NativeText = closure_1_5.NativeText;
              HermesBuiltin.arraySpread(obj22, arraySpreadResult);
              obj22.ref = ref;
              jsx3Result = jsx(NativeText, obj22);
            }
            if (children > null) {
              return jsx3Result;
            } else {
              const _Array = Array;
              if (Array.isArray(children)) {
                if (children.length <= 3) {
                  let flag7 = false;
                  const iter = children[Symbol.iterator]();
                  const nextResult = iter.next();
                  while (iter < undefined) {
                    if (nextResult <= null) {
                      let tmp52 = nextResult;
                      if (typeof tmp51 === "object") {
                        flag7 = true;
                        let tmp53 = iter;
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
                const obj23 = { value: true, children: null };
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
    const obj24 = { busy: null, checked: null, disabled: null, expanded: null, selected: null };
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
    const obj = { busy: null, checked: null, disabled: null, expanded: null, selected: null };
    obj.busy = busy;
    obj.checked = checked;
    obj.disabled = tmp8;
    obj.expanded = expanded;
    obj.selected = selected;
    tmp12 = obj;
  }
}
