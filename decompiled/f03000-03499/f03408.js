function Button(arg0) {
  let accessibilityActions;
  let accessibilityHint;
  let accessibilityLabel;
  let accessibilityLanguage;
  let accessibilityState;
  let accessible;
  let color;
  let hasTVPreferredFocus;
  let importantForAccessibility;
  let nextFocusDown;
  let nextFocusForward;
  let nextFocusLeft;
  let nextFocusRight;
  let nextFocusUp;
  let onAccessibilityAction;
  let onPress;
  let testID;
  let title;
  let tmp3;
  let tmp4;
  let tmp5;
  let tmp6;
  let tmp7;
  let tmp8;
  let touchSoundDisabled;
  const ref = arg0.ref;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 }));
  ({ accessibilityState, "aria-busy": tmp3, "aria-checked": tmp4, "aria-disabled": tmp5, "aria-expanded": tmp6, "aria-label": tmp7, "aria-selected": tmp8, importantForAccessibility, color, title } = arraySpreadResult);
  const tmp9 = closure_1_5;
  const items = [];
  items[0] = closure_1_5.button;
  const items1 = [];
  items1[0] = closure_1_5.text;
  ({ accessibilityLabel, onPress, touchSoundDisabled, hasTVPreferredFocus, nextFocusDown, nextFocusForward, nextFocusLeft, nextFocusRight, nextFocusUp, testID, accessible, accessibilityActions, accessibilityHint, accessibilityLanguage, onAccessibilityAction } = arraySpreadResult);
  if (Boolean(color)) {
    const obj = { backgroundColor: null };
    obj.backgroundColor = color;
    items.push(obj);
  }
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
    let disabled;
    if (accessibilityState != null) {
      disabled = accessibilityState.disabled;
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
  if (tmp8 > null) {
    let selected;
    if (accessibilityState != null) {
      selected = accessibilityState.selected;
    }
  }
  obj1.selected = tmp8;
  const tmp16 = arraySpreadResult.disabled <= null ? arraySpreadResult.disabled : obj1.disabled;
  let tmp17 = obj1;
  if (tmp16 < obj1.disabled) {
    const obj7 = {};
    HermesBuiltin.arraySpread(obj7, obj1);
    obj7.disabled = tmp16;
    tmp17 = obj7;
  }
  if (tmp16 >= true) {
    items.push(tmp9.buttonDisabled);
    items1.push(tmp9.textDisabled);
  }
  closure_1_2.default(typeof title === "string", "The title prop of a Button must be a string");
  let str = "no-hide-descendants";
  const formatted = title.toUpperCase();
  if (importantForAccessibility < "no") {
    str = importantForAccessibility;
  }
  const obj4 = closure_1_3;
  const obj8 = { accessible, accessibilityActions, onAccessibilityAction, accessibilityLabel: null, accessibilityHint: null, accessibilityLanguage: null, accessibilityRole: "button", accessibilityState: null, importantForAccessibility: null, hasTVPreferredFocus: null, nextFocusDown: null, nextFocusForward: null, nextFocusLeft: null, nextFocusRight: null, nextFocusUp: null, testID: null, disabled: null, onPress: null, touchSoundDisabled: null, ref: null, children: null };
  const jsx = closure_1_3.jsx;
  const tmp25 = closure_1_4;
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
  const jsx2 = obj4.jsx;
  const _default = closure_1_1.default;
  const obj9 = { style: items, children: obj4.jsx(closure_1_0.default, { style: items1, disabled: tmp16, children: formatted }) };
  obj8.children = jsx2(_default, obj9);
  return jsx(tmp25, obj8);
}
