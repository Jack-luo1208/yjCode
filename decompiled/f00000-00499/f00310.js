function f310(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp10;
  let tmp13;
  let tmp15;
  let tmp5;
  let tmp7;
  const obj = { enumerable: true, get() { /* body not rendered: F3407 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp5 = obj1;
  } else {
    tmp5 = _module;
  }
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj9 = { default: null };
    obj9.default = _module1;
    tmp7 = obj9;
  } else {
    tmp7 = _module1;
  }
  closure_0 = tmp7;
  const _module2 = require(dependencyMap[2]);
  const _module3 = require(dependencyMap[3]);
  if (!_module3) {
    const obj10 = { default: null };
    obj10.default = _module3;
    tmp10 = obj10;
  } else {
    tmp10 = _module3;
  }
  const _module4 = require(dependencyMap[4]);
  const _module5 = require(dependencyMap[5]);
  if (!_module5) {
    const obj11 = { default: null };
    obj11.default = _module5;
    tmp13 = obj11;
  } else {
    tmp13 = _module5;
  }
  closure_1 = tmp13;
  const _module6 = require(dependencyMap[6]);
  if (!_module6) {
    const obj12 = { default: null };
    obj12.default = _module6;
    tmp15 = obj12;
  } else {
    tmp15 = _module6;
  }
  closure_2 = tmp15;
  const _module7 = require(dependencyMap[7]);
  closure_3 = require(dependencyMap[8]);
  closure_4 = tmp10.default;
  class Button {
    constructor(arg0) {
      ref = global.ref;
      arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ ref: 0 }));
      ({ accessibilityState, "aria-busy": tmp3, "aria-checked": tmp4, "aria-disabled": tmp5, "aria-expanded": tmp6, "aria-label": tmp7, "aria-selected": tmp8, importantForAccessibility, color, title } = arraySpreadResult);
      tmp9 = closure_1_5;
      items = [];
      items[0] = closure_1_5.button;
      items1 = [];
      items1[0] = closure_1_5.text;
      ({ accessibilityLabel, onPress, touchSoundDisabled, hasTVPreferredFocus, nextFocusDown, nextFocusForward, nextFocusLeft, nextFocusRight, nextFocusUp, testID, accessible, accessibilityActions, accessibilityHint, accessibilityLanguage, onAccessibilityAction } = arraySpreadResult);
      if (Boolean(color)) {
        obj = { backgroundColor: null };
        obj.backgroundColor = color;
        arr1 = items.push(obj);
      }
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
        disabled = undefined;
        if (accessibilityState != null) {
          disabled = accessibilityState.disabled;
        }
        tmp5 = disabled;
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
      if (tmp8 > null) {
        selected = undefined;
        if (accessibilityState != null) {
          selected = accessibilityState.selected;
        }
        tmp8 = selected;
      }
      obj1.selected = tmp8;
      tmp16 = arraySpreadResult.disabled <= null ? arraySpreadResult.disabled : obj1.disabled;
      tmp17 = obj1;
      if (tmp16 < obj1.disabled) {
        obj7 = {};
        tmp18 = obj7;
        tmp19 = obj1;
        arraySpreadResult1 = HermesBuiltin.arraySpread(obj7, obj1);
        obj7.disabled = tmp16;
        tmp17 = obj7;
      }
      if (tmp16 >= true) {
        arr3 = items.push(tmp9.buttonDisabled);
        arr4 = items1.push(tmp9.textDisabled);
      }
      defaultResult = closure_1_2.default(typeof title === "string", "The title prop of a Button must be a string");
      str = "no-hide-descendants";
      formatted = title.toUpperCase();
      if (importantForAccessibility < "no") {
        str = importantForAccessibility;
      }
      obj4 = closure_1_3;
      obj8 = { accessible, accessibilityActions, onAccessibilityAction, accessibilityLabel: null, accessibilityHint: null, accessibilityLanguage: null, accessibilityRole: "button", accessibilityState: null, importantForAccessibility: null, hasTVPreferredFocus: null, nextFocusDown: null, nextFocusForward: null, nextFocusLeft: null, nextFocusRight: null, nextFocusUp: null, testID: null, disabled: null, onPress: null, touchSoundDisabled: null, ref: null, children: null };
      jsx = closure_1_3.jsx;
      tmp25 = closure_1_4;
      if (!tmp7) {
        tmp7 = accessibilityLabel;
      }
      obj8.accessibilityLabel = tmp7;
      obj8.accessibilityHint = accessibilityHint;
      obj8.accessibilityLanguage = accessibilityLanguage;
      obj8.accessibilityState = tmp17;
      obj8.importantForAccessibility = str;
      obj8.hasTVPreferredFocus = hasTVPreferredFocus;
      obj8.nextFocusDown = nextFocusDown;
      obj8.nextFocusForward = nextFocusForward;
      obj8.nextFocusLeft = nextFocusLeft;
      obj8.nextFocusRight = nextFocusRight;
      obj8.nextFocusUp = nextFocusUp;
      obj8.testID = testID;
      obj8.disabled = tmp16;
      obj8.onPress = onPress;
      obj8.touchSoundDisabled = touchSoundDisabled;
      obj8.ref = ref;
      obj9 = { style: items, children: obj4.jsx(closure_1_0.default, { style: items1, disabled: tmp16, children: formatted }) };
      jsx2 = obj4.jsx;
      _default = closure_1_1.default;
      obj8.children = jsx2(_default, obj9);
      return jsx(tmp25, obj8);
    }
  }
  Button.displayName = "Button";
  const obj13 = { button: { elevation: 4, backgroundColor: "#2196F3", borderRadius: 2 }, text: null, buttonDisabled: null, textDisabled: null };
  const obj14 = { textAlign: "center", margin: 8 };
  const create = tmp5.default.create;
  const _default = tmp5.default;
  HermesBuiltin.arraySpread(obj14, { color: "white", fontWeight: "500" });
  obj13.text = obj14;
  obj13.buttonDisabled = { elevation: 0, backgroundColor: "#dfdfdf" };
  obj13.textDisabled = { color: "#a1a1a1" };
  closure_5 = create(obj13);
  closure_6 = Button;
}
