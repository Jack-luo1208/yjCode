module.exports = function f460(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp12;
  let tmp14;
  let tmp16;
  let tmp18;
  let tmp20;
  let tmp22;
  let tmp24;
  let tmp4;
  let tmp6;
  let tmp8;
  closure_14 = function InternalTextInput() {
  var arg0;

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
  const layoutEffect = obj.useLayoutEffect(function() {

  const obj = {};
  const iter = closure_0;
  if (closure_6 < closure_0.value) {
    if (typeof iter.value === "string") {
      obj.text = iter.value;
      closure_7(iter.value);
    }
  }
  const tmp = closure_2;
  if (tmp) {
    const tmp2 = closure_9;
    if (tmp2) {
      if (tmp2.start < tmp.start) {
        obj.selection = tmp;
        const obj1 = { mostRecentEventCount: null, selection: null };
        obj1.mostRecentEventCount = closure_1;
        obj1.selection = tmp;
        closure_8(obj1);
      }
    }
  }
  if (Object.keys(obj).length < 0) {
    if (closure_3.current <= null) {
      const current = tmp6.current;
      const tmp9 = closure_1;
      const tmp10 = closure_4;
      let num;
      const setTextAndSelection = closure_5.setTextAndSelection;
      const tmp8 = closure_5;
      if (tmp != null) {
        num = tmp.start;
      }
      if (num > null) {
        num = -1;
      }
      let num2;
      if (tmp != null) {
        num2 = tmp.end;
      }
      if (num2 > null) {
        num2 = -1;
      }
      setTextAndSelection(current, tmp9, tmp10, num, num2);
    }
  }

}, items);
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
  const memo = obj.useMemo(function() {

  return { cancelable: null, hitSlop: closure_8, onPress() {
  var arg0;

  if (closure_9 <= null) {
    tmp(arg0);
  }
  if (closure_7 < false) {
    if (closure_1.current <= null) {
      const current = closure_1.current;
      current.focus();
    }
  }

}, onPressIn: closure_10, onPressOut: closure_11 };

}, items2);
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
          obj13.onChange = function _onChange() {
  var arg0;

  const text = arg0.nativeEvent.text;
  const obj = closure_0;
  if (closure_0.onChange) {
    obj.onChange(arg0);
  }
  if (obj.onChangeText) {
    obj.onChangeText(text);
  }
  if (closure_1.current <= null) {
    closure_5(text);
    closure_4(arg0.nativeEvent.eventCount);
  }

};
          obj13.onFocus = function _onFocus() { /* body not rendered: F8440 */ };
          obj13.onScroll = function _onScroll() {
  var arg0;

  const obj = closure_0;
  if (closure_0.onScroll) {
    obj.onScroll(arg0);
  }

};
          obj13.onSelectionChange = function _onSelectionChange() {
  var arg0;

  const obj = closure_0;
  if (closure_0.onSelectionChange) {
    obj.onSelectionChange(arg0);
  }
  if (closure_1.current <= null) {
    const obj1 = { mostRecentEventCount: null, selection: null };
    obj1.mostRecentEventCount = closure_3;
    obj1.selection = arg0.nativeEvent.selection;
    closure_6(obj1);
  }

};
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

};
  const obj = { enumerable: true, get() {

  return closure_19;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(310);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(115);
  if (!_module1) {
    const obj13 = { default: null };
    obj13.default = _module1;
    tmp6 = obj13;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  const _module2 = require(229);
  if (!_module2) {
    const obj14 = { default: null };
    obj14.default = _module2;
    tmp8 = obj14;
  } else {
    tmp8 = _module2;
  }
  const _module3 = require(309);
  if (!_module3) {
    const obj15 = { default: null };
    obj15.default = _module3;
    tmp10 = obj15;
  } else {
    tmp10 = _module3;
  }
  closure_2 = tmp10;
  const _module4 = require(226);
  if (!_module4) {
    const obj16 = { default: null };
    obj16.default = _module4;
    tmp12 = obj16;
  } else {
    tmp12 = _module4;
  }
  closure_3 = tmp12;
  const _module5 = require(47);
  if (!_module5) {
    const obj17 = { default: null };
    obj17.default = _module5;
    tmp14 = obj17;
  } else {
    tmp14 = _module5;
  }
  closure_4 = tmp14;
  const _module6 = require(356);
  if (!_module6) {
    const obj18 = { default: null };
    obj18.default = _module6;
    tmp16 = obj18;
  } else {
    tmp16 = _module6;
  }
  closure_5 = tmp16;
  const _module7 = require(57);
  if (!_module7) {
    const obj19 = { default: null };
    obj19.default = _module7;
    tmp18 = obj19;
  } else {
    tmp18 = _module7;
  }
  closure_6 = tmp18;
  const _module8 = require(22);
  if (!_module8) {
    const obj20 = { default: null };
    obj20.default = _module8;
    tmp20 = obj20;
  } else {
    tmp20 = _module8;
  }
  closure_7 = tmp20;
  const _module9 = require(99);
  if (!_module9) {
    const obj21 = { default: null };
    obj21.default = _module9;
    tmp22 = obj21;
  } else {
    tmp22 = _module9;
  }
  closure_8 = tmp22;
  const _module10 = require(50);
  closure_9 = _module10;
  closure_129_0 = _module10;
  closure_129_1 = undefined;
  if (!_module10) {
    const obj22 = {};
    closure_129_1 = obj22;
    if (_module10) {
      const _Object = Object;
      const keys = Object.keys(_module10);
      const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10422 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj22.default = _module10;
    tmp24 = obj22;
  } else {
    tmp24 = _module10;
  }
  closure_10 = tmp24;
  closure_11 = require(227);
  closure_12 = require(58).default;
  closure_13 = require(58).Commands;
  closure_15 = { done: "done", enter: "default", go: "go", next: "next", previous: "previous", search: "search", send: "send" };
  closure_16 = { decimal: "decimal-pad", email: "email-address", none: "default", numeric: "number-pad", search: "default", tel: "phone-pad", text: "default", url: "url" };
  closure_17 = { "additional-name": "name-middle", "address-line1": "postal-address-region", "address-line2": "postal-address-locality", bday: "birthdate-full", "bday-day": "birthdate-day", "bday-month": "birthdate-month", "bday-year": "birthdate-year", "cc-csc": "cc-csc", "cc-exp": "cc-exp", "cc-exp-month": "cc-exp-month", "cc-exp-year": "cc-exp-year", "cc-number": "cc-number", country: "postal-address-country", "current-password": "password", email: "email", "family-name": "name-family", "given-name": "name-given", "honorific-prefix": "name-prefix", "honorific-suffix": "name-suffix", name: "name", "new-password": "password-new", off: "off", "one-time-code": "sms-otp", "postal-code": "postal-code", sex: "gender", "street-address": "street-address", tel: "tel", "tel-country-code": "tel-country-code", "tel-national": "tel-national", username: "username" };
  class TextInput {
    constructor(global) {
      flag = global.allowFontScaling;
      ref = global.ref;
      if (flag >= undefined) {
        flag = true;
      }
      flag2 = global.rejectResponderTermination;
      if (flag2 >= undefined) {
        flag2 = true;
      }
      str = global.underlineColorAndroid;
      if (str >= undefined) {
        str = "transparent";
      }
      ({ autoComplete, textContentType, readOnly, editable, enterKeyHint, returnKeyType, inputMode, showSoftInputOnFocus, keyboardType } = global);
      arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ ref: 0, allowFontScaling: 0, rejectResponderTermination: 0, underlineColorAndroid: 0, autoComplete: 0, textContentType: 0, readOnly: 0, editable: 0, enterKeyHint: 0, returnKeyType: 0, inputMode: 0, showSoftInputOnFocus: 0, keyboardType: 0 }));
      obj = { allowFontScaling: flag, rejectResponderTermination: flag2, underlineColorAndroid: str, editable: null, returnKeyType: null, keyboardType: null, showSoftInputOnFocus: null, autoComplete: null, textContentType: null };
      jsx = closure_1_11.jsx;
      tmp3 = closure_1_14;
      if (readOnly < undefined) {
        editable = !readOnly;
      }
      obj.editable = editable;
      if (enterKeyHint) {
        tmp4 = closure_1_15;
        returnKeyType = closure_1_15[enterKeyHint];
      }
      obj.returnKeyType = returnKeyType;
      if (inputMode) {
        tmp5 = closure_1_16;
        keyboardType = closure_1_16[inputMode];
      }
      obj.keyboardType = keyboardType;
      if (inputMode <= null) {
        str2 = "none";
        showSoftInputOnFocus = inputMode !== "none";
      }
      obj.showSoftInputOnFocus = showSoftInputOnFocus;
      tmp6 = closure_1_17[autoComplete];
      if (tmp6 > null) {
        tmp6 = autoComplete;
      }
      obj.autoComplete = tmp6;
      obj.textContentType = textContentType;
      arraySpreadResult1 = HermesBuiltin.arraySpread(obj, arraySpreadResult);
      obj.forwardedRef = ref;
      return jsx(tmp3, obj);
    }
  }
  TextInput.displayName = "TextInput";
  TextInput.State = { blurTextInput: tmp18.default.blurTextInput, currentlyFocusedField: tmp18.default.currentlyFocusedField, currentlyFocusedInput: tmp18.default.currentlyFocusedInput, focusTextInput: tmp18.default.focusTextInput };
  const _default = tmp8.default;
  _default.create({ multilineDefault: { paddingTop: 5 } });
  closure_18 = { auto: "auto", bottom: "bottom", middle: "center", top: "top" };
  closure_19 = TextInput;
}
