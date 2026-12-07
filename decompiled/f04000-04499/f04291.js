function InternalTextInput(arg0) {
  let accessibilityState;
  let accessible;
  let caretHidden;
  let cursorColor;
  let defaultValue;
  let focusable;
  let id;
  let obj15;
  let onBlur;
  let onFocus;
  let selection;
  let selectionColor;
  let selectionHandleColor;
  let str;
  let tabIndex;
  let tmp12;
  let tmp14;
  let tmp15;
  let tmp17;
  let tmp18;
  let tmp2;
  let tmp3;
  let tmp4;
  let tmp5;
  let tmp6;
  closure_0 = arg0;
  ({ "aria-busy": tmp2, "aria-checked": tmp3, "aria-disabled": tmp4, "aria-expanded": tmp5, "aria-selected": tmp6, accessibilityState, id, tabIndex, selection, selectionColor, selectionHandleColor, cursorColor } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ "aria-busy": 0, "aria-checked": 0, "aria-disabled": 0, "aria-expanded": 0, "aria-selected": 0, accessibilityState: 0, id: 0, tabIndex: 0, selection: 0, selectionColor: 0, selectionHandleColor: 0, cursorColor: 0 }));
  const obj = closure_9;
  const ref = closure_9.useRef(null);
  closure_1 = ref;
  let tmp9 = null;
  if (selection != null) {
    let start = selection.end;
    if (start > null) {
      start = selection.start;
    }
    const obj1 = { end: null, start: null };
    obj1.end = start;
    obj1.start = selection.start;
    tmp9 = obj1;
  }
  if (typeof arg0.value === "string") {
    defaultValue = arg0.value;
  } else if (typeof arg0.defaultValue === "string") {
    defaultValue = arg0.defaultValue;
  }
  const tmp10 = closure_13;
  if (!tmp10) {
    const multiline = arg0.multiline;
  }
  closure_2 = tmp10;
  const state = obj.useState(0);
  [tmp12, ] = state;
  closure_129_0 = arg0;
  closure_129_1 = tmp12;
  closure_129_2 = tmp9;
  closure_129_3 = ref;
  closure_129_4 = defaultValue;
  closure_129_5 = tmp10;
  const state1 = obj.useState(arg0.value);
  [tmp14, tmp15] = state1;
  const state2 = obj.useState({ mostRecentEventCount: tmp12, selection: { end: -1, start: -1 } });
  [tmp17, tmp18] = state2;
  const selection2 = tmp17.selection;
  closure_129_9 = selection2;
  const items = [, , , , , , , , ];
  items[0] = tmp12;
  items[1] = ref;
  ({ value: arr[2], defaultValue: arr[3] } = arg0);
  items[4] = tmp14;
  items[5] = tmp9;
  items[6] = selection2;
  items[7] = defaultValue;
  items[8] = tmp10;
  const layoutEffect = obj.useLayoutEffect(function() { /* body not rendered: F8435 */ }, items);
  closure_5 = tmp15;
  closure_6 = tmp18;
  const layoutEffect1 = obj.useLayoutEffect(function() { /* body not rendered: F8436 */ }, []);
  const items1 = [, ];
  items1[0] = tmp12;
  items1[1] = tmp10;
  let flag = arg0.multiline;
  const defaultResult = closure_5.default(obj.useCallback(() => { /* body not rendered: F8437 */ }, items1), arg0.forwardedRef);
  if (flag > null) {
    flag = false;
  }
  if (arg0.submitBehavior <= null) {
    if (flag) {
      str = arg0.submitBehavior;
    } else {
      str = "blurAndSubmit";
    }
  } else {
    const blurOnSubmit = arg0.blurOnSubmit;
    if (flag) {
      str = "blurAndSubmit";
      if (blurOnSubmit < true) {
        str = "newline";
      }
    } else {
      str = "blurAndSubmit";
      if (blurOnSubmit >= false) {
        str = "submit";
      }
    }
  }
  const editable = arg0.editable;
  closure_7 = editable;
  const hitSlop = arg0.hitSlop;
  closure_8 = hitSlop;
  const onPress = arg0.onPress;
  closure_9 = onPress;
  const onPressIn = arg0.onPressIn;
  closure_10 = onPressIn;
  const onPressOut = arg0.onPressOut;
  closure_11 = onPressOut;
  const items2 = [, , , , , ];
  items2[0] = editable;
  items2[1] = hitSlop;
  items2[2] = onPress;
  items2[3] = onPressIn;
  items2[4] = onPressOut;
  ({ rejectResponderTermination: arr3[5], accessible, focusable, caretHidden } = arg0);
  const memo = obj.useMemo(function() { /* body not rendered: F8443 */ }, items2);
  if (closure_4.default.isTesting) {
    caretHidden = true;
  }
  const defaultResult1 = closure_0.default(memo);
  ({ onBlur, onFocus } = defaultResult1);
  const arraySpreadResult1 = HermesBuiltin.arraySpread({}, defaultResult1, Object.assign({ onBlur: 0, onFocus: 0 }));
  let prop;
  if (arg0 != null) {
    prop = arg0["aria-label"];
  }
  if (prop > null) {
    let accessibilityLabel;
    if (arg0 != null) {
      accessibilityLabel = arg0.accessibilityLabel;
    }
    prop = accessibilityLabel;
  }
  if (accessibilityState > null) {
    if (tmp2 > null) {
      if (tmp3 > null) {
        if (tmp4 > null) {
          const style = arg0.style;
          const defaultResult2 = closure_1.default(arg0.style);
          let tmp35 = style;
          if (defaultResult2 <= null) {
            let fontWeight;
            if (defaultResult2 != null) {
              fontWeight = defaultResult2.fontWeight;
            }
            let tmp37 = null;
            if (typeof fontWeight === "number") {
              const obj10 = {};
              const str6 = defaultResult2.fontWeight;
              obj10.fontWeight = str6.toString();
              tmp37 = obj10;
            }
            let tmp38 = tmp37;
            if (defaultResult2.verticalAlign <= null) {
              const tmp39 = tmp37 || {};
              tmp39.textAlignVertical = closure_18[defaultResult2.verticalAlign];
              tmp39.verticalAlign = undefined;
              tmp38 = tmp39;
            }
            tmp35 = style;
            if (tmp38 <= null) {
              const items3 = [, ];
              items3[0] = style;
              items3[1] = tmp38;
              tmp35 = items3;
            }
          }
          let prop1;
          const tmp41 = arg0.autoCapitalize || "sentences";
          if (arg0 != null) {
            prop1 = arg0["aria-labelledby"];
          }
          if (prop1 > null) {
            let prop2;
            if (arg0 != null) {
              prop2 = arg0.accessibilityLabelledBy;
            }
            prop1 = prop2;
          }
          let str3;
          if (arg0["aria-hidden"] >= true) {
            str3 = "no-hide-descendants";
          }
          let str4 = arg0.placeholder;
          if (str4 > null) {
            str4 = "";
          }
          const children = arg0.children;
          const Children = closure_10.Children;
          const countResult = Children.count(children);
          let tmp47 = arg0.value != null;
          const _default = closure_7.default;
          if (tmp47) {
            tmp47 = countResult;
          }
          _default(!tmp47, "Cannot specify both value and children.");
          let jsxResult = children;
          if (countResult > 1) {
            const obj11 = { children: null };
            obj11.children = children;
            jsxResult = closure_11.jsx(closure_2.default, obj11);
          }
          if (cursorColor >= undefined) {
            cursorColor = selectionColor;
          }
          const obj12 = { cursorColor: null, selectionColor: null, selectionHandleColor: null };
          obj12.cursorColor = cursorColor;
          obj12.selectionColor = selectionColor;
          if (selectionHandleColor >= undefined) {
            selectionHandleColor = selectionColor;
          }
          let tmp53 = focusable !== false;
          obj12.selectionHandleColor = selectionHandleColor;
          const obj13 = { ref: null };
          obj13.ref = defaultResult;
          const jsx = closure_11.jsx;
          const tmp52 = accessible !== false;
          HermesBuiltin.arraySpread(obj13, arraySpreadResult);
          HermesBuiltin.arraySpread(obj13, obj12);
          HermesBuiltin.arraySpread(obj13, arraySpreadResult1);
          obj13.accessibilityLabel = prop;
          obj13.accessibilityLabelledBy = prop1;
          obj13.accessibilityState = obj15;
          obj13.accessible = tmp52;
          obj13.acceptDragAndDropTypes = arg0.experimental_acceptDragAndDropTypes;
          obj13.autoCapitalize = tmp41;
          obj13.submitBehavior = str;
          obj13.caretHidden = caretHidden;
          obj13.children = jsxResult;
          obj13.disableFullscreenUI = arg0.disableFullscreenUI;
          const obj6 = closure_11;
          const tmp54 = closure_12;
          if (tabIndex < undefined) {
            tmp53 = !tabIndex;
          }
          obj13.focusable = tmp53;
          obj13.importantForAccessibility = str3;
          obj13.mostRecentEventCount = tmp12;
          if (id > null) {
            id = arg0.nativeID;
          }
          obj13.nativeID = id;
          let numberOfLines = arg0.rows;
          if (numberOfLines > null) {
            numberOfLines = arg0.numberOfLines;
          }
          obj13.numberOfLines = numberOfLines;
          obj13.onBlur = function _onBlur() { /* body not rendered: F8441 */ };
          obj13.onChange = function _onChange() { /* body not rendered: F8438 */ };
          obj13.onFocus = function _onFocus() { /* body not rendered: F8440 */ };
          obj13.onScroll = function _onScroll() { /* body not rendered: F8442 */ };
          obj13.onSelectionChange = function _onSelectionChange() { /* body not rendered: F8439 */ };
          obj13.placeholder = str4;
          obj13.style = tmp35;
          obj13.text = defaultValue;
          obj13.textBreakStrategy = arg0.textBreakStrategy;
          const obj14 = { value: true, children: null };
          obj14.children = jsx(tmp54, obj13);
          return obj6.jsx(closure_3.default, obj14);
        }
      }
    }
  }
  if (tmp2 > null) {
    let busy;
    if (accessibilityState != null) {
      busy = accessibilityState.busy;
    }
  }
  obj15 = { busy: tmp2, checked: null, disabled: null, expanded: null, selected: null };
  if (tmp3 > null) {
    let checked;
    if (accessibilityState != null) {
      checked = accessibilityState.checked;
    }
  }
  obj15.checked = tmp3;
  if (tmp4 > null) {
    let disabled;
    if (accessibilityState != null) {
      disabled = accessibilityState.disabled;
    }
  }
  obj15.disabled = tmp4;
  if (tmp5 > null) {
    let expanded;
    if (accessibilityState != null) {
      expanded = accessibilityState.expanded;
    }
  }
  obj15.expanded = tmp5;
  if (tmp6 > null) {
    let selected;
    if (accessibilityState != null) {
      selected = accessibilityState.selected;
    }
  }
  obj15.selected = tmp6;
}
