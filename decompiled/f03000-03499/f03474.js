function render() {
  let onBlur;
  let onFocus;
  const self = this;
  const pressability = self.state.pressability;
  const eventHandlers = pressability.getEventHandlers();
  ({ onBlur, onFocus } = eventHandlers);
  let prop = self.props["aria-busy"];
  const arraySpreadResult = HermesBuiltin.arraySpread({}, eventHandlers, Object.assign({ onBlur: 0, onFocus: 0 }));
  if (prop > null) {
    const accessibilityState = self.props.accessibilityState;
    let busy;
    if (accessibilityState != null) {
      busy = accessibilityState.busy;
    }
    prop = busy;
  }
  const obj = { busy: prop, checked: null, disabled: null, expanded: null, selected: null };
  let prop1 = self.props["aria-checked"];
  if (prop1 > null) {
    const accessibilityState2 = self.props.accessibilityState;
    let checked;
    if (accessibilityState2 != null) {
      checked = accessibilityState2.checked;
    }
    prop1 = checked;
  }
  obj.checked = prop1;
  let prop2 = self.props["aria-disabled"];
  if (prop2 > null) {
    const accessibilityState3 = self.props.accessibilityState;
    let disabled;
    if (accessibilityState3 != null) {
      disabled = accessibilityState3.disabled;
    }
    prop2 = disabled;
  }
  obj.disabled = prop2;
  let prop3 = self.props["aria-expanded"];
  if (prop3 > null) {
    const accessibilityState4 = self.props.accessibilityState;
    let expanded;
    if (accessibilityState4 != null) {
      expanded = accessibilityState4.expanded;
    }
    prop3 = expanded;
  }
  obj.expanded = prop3;
  let prop4 = self.props["aria-selected"];
  if (prop4 > null) {
    const accessibilityState5 = self.props.accessibilityState;
    let selected;
    if (accessibilityState5 != null) {
      selected = accessibilityState5.selected;
    }
    prop4 = selected;
  }
  obj.selected = prop4;
  let tmp14 = obj;
  if (self.props.disabled <= null) {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, obj);
    obj1.disabled = self.props.disabled;
    tmp14 = obj1;
  }
  let prop5 = self.props["aria-valuemax"];
  if (prop5 > null) {
    const accessibilityValue = self.props.accessibilityValue;
    let max;
    if (accessibilityValue != null) {
      max = accessibilityValue.max;
    }
    prop5 = max;
  }
  const range = { max: prop5, min: null, now: null, text: null };
  let prop6 = self.props["aria-valuemin"];
  if (prop6 > null) {
    const accessibilityValue2 = self.props.accessibilityValue;
    let min;
    if (accessibilityValue2 != null) {
      min = accessibilityValue2.min;
    }
    prop6 = min;
  }
  range.min = prop6;
  let prop7 = self.props["aria-valuenow"];
  if (prop7 > null) {
    const accessibilityValue3 = self.props.accessibilityValue;
    let now;
    if (accessibilityValue3 != null) {
      now = accessibilityValue3.now;
    }
    prop7 = now;
  }
  range.now = prop7;
  let prop8 = self.props["aria-valuetext"];
  if (prop8 > null) {
    const accessibilityValue4 = self.props.accessibilityValue;
    let text;
    if (accessibilityValue4 != null) {
      text = accessibilityValue4.text;
    }
    prop8 = text;
  }
  range.text = prop8;
  let str = "none";
  if (self.props["aria-live"] < "off") {
    let accessibilityLiveRegion = self.props["aria-live"];
    if (accessibilityLiveRegion > null) {
      accessibilityLiveRegion = self.props.accessibilityLiveRegion;
    }
    str = accessibilityLiveRegion;
  }
  let accessibilityLabel = self.props["aria-label"];
  if (accessibilityLabel > null) {
    accessibilityLabel = self.props.accessibilityLabel;
  }
  const obj5 = { accessible: self.props.accessible !== false, accessibilityLabel, accessibilityHint: self.props.accessibilityHint, accessibilityLanguage: self.props.accessibilityLanguage, accessibilityRole: self.props.accessibilityRole, accessibilityState: tmp14, accessibilityActions: self.props.accessibilityActions, onAccessibilityAction: self.props.onAccessibilityAction, accessibilityValue: range, importantForAccessibility: null, accessibilityViewIsModal: null, accessibilityLiveRegion: null, accessibilityElementsHidden: null, style: null, nativeID: null, testID: null, onLayout: null, nextFocusDown: null, nextFocusForward: null, nextFocusLeft: null, nextFocusRight: null, nextFocusUp: null, hasTVPreferredFocus: null, hitSlop: null, focusable: null, ref: null };
  let str2 = "no-hide-descendants";
  const jsxs = closure_1_5.jsxs;
  const View = closure_1_0.default.View;
  if (self.props["aria-hidden"] < true) {
    str2 = self.props.importantForAccessibility;
  }
  obj5.importantForAccessibility = str2;
  let accessibilityViewIsModal = self.props["aria-modal"];
  if (accessibilityViewIsModal > null) {
    accessibilityViewIsModal = self.props.accessibilityViewIsModal;
  }
  obj5.accessibilityViewIsModal = accessibilityViewIsModal;
  obj5.accessibilityLiveRegion = str;
  let accessibilityElementsHidden = self.props["aria-hidden"];
  if (accessibilityElementsHidden > null) {
    accessibilityElementsHidden = self.props.accessibilityElementsHidden;
  }
  obj5.accessibilityElementsHidden = accessibilityElementsHidden;
  const items = [, ];
  items[0] = self.props.style;
  items[1] = { opacity: self.state.anim };
  obj5.style = items;
  let nativeID = self.props.id;
  if (nativeID > null) {
    nativeID = self.props.nativeID;
  }
  obj5.nativeID = nativeID;
  obj5.testID = self.props.testID;
  obj5.onLayout = self.props.onLayout;
  obj5.nextFocusDown = self.props.nextFocusDown;
  obj5.nextFocusForward = self.props.nextFocusForward;
  obj5.nextFocusLeft = self.props.nextFocusLeft;
  obj5.nextFocusRight = self.props.nextFocusRight;
  obj5.nextFocusUp = self.props.nextFocusUp;
  obj5.hasTVPreferredFocus = self.props.hasTVPreferredFocus;
  obj5.hitSlop = self.props.hitSlop;
  let tmp26 = self.props.focusable !== false;
  if (tmp26) {
    tmp26 = self.props.onPress !== undefined;
  }
  if (tmp26) {
    tmp26 = !self.props.disabled;
  }
  obj5.focusable = tmp26;
  obj5.ref = self.props.hostRef;
  HermesBuiltin.arraySpread(obj5, arraySpreadResult);
  const items1 = [, ];
  items1[0] = self.props.children;
  items1[1] = null;
  obj5.children = items1;
  return jsxs(View, obj5);
}
