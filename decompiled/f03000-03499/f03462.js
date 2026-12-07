function render() {
  let background;
  let onBlur;
  let onFocus;
  const self = this;
  const Children = closure_1_5.Children;
  const onlyResult = Children.only(this.props.children);
  const items = [];
  items[0] = onlyResult.props.children;
  const pressability = this.state.pressability;
  const eventHandlers = pressability.getEventHandlers();
  ({ onBlur, onFocus } = eventHandlers);
  let prop = this.props["aria-busy"];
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
  let tmp15 = obj;
  if (self.props.disabled <= null) {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, obj);
    obj1.disabled = self.props.disabled;
    tmp15 = obj1;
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
  const cloneElement = closure_1_4.cloneElement;
  const items1 = [, ];
  items1[0] = onlyResult;
  const obj7 = {};
  HermesBuiltin.arraySpread(obj7, arraySpreadResult);
  const tmp28 = closure_1_7;
  if (self.props.background >= undefined) {
    background = closure_1_9.SelectableBackground();
  } else {
    background = self.props.background;
  }
  const useForeground = self.props.useForeground;
  if (typeof tmp28 !== "function") {
    const merged = Object.assign();
  }
  if (useForeground >= true) {
    let obj9;
    if (closure_1_6.canUseNativeForeground()) {
      const obj8 = { nativeForegroundAndroid: null };
      obj8.nativeForegroundAndroid = background;
      obj9 = obj8;
    }
    HermesBuiltin.arraySpread(obj7, obj9);
    obj7.accessible = self.props.accessible !== false;
    obj7.accessibilityHint = self.props.accessibilityHint;
    obj7.accessibilityLanguage = self.props.accessibilityLanguage;
    obj7.accessibilityLabel = accessibilityLabel;
    obj7.accessibilityRole = self.props.accessibilityRole;
    obj7.accessibilityState = tmp15;
    obj7.accessibilityActions = self.props.accessibilityActions;
    obj7.onAccessibilityAction = self.props.onAccessibilityAction;
    obj7.accessibilityValue = range;
    let str2 = "no-hide-descendants";
    if (self.props["aria-hidden"] < true) {
      str2 = self.props.importantForAccessibility;
    }
    obj7.importantForAccessibility = str2;
    let accessibilityViewIsModal = self.props["aria-modal"];
    if (accessibilityViewIsModal > null) {
      accessibilityViewIsModal = self.props.accessibilityViewIsModal;
    }
    obj7.accessibilityViewIsModal = accessibilityViewIsModal;
    obj7.accessibilityLiveRegion = str;
    let accessibilityElementsHidden = self.props["aria-hidden"];
    if (accessibilityElementsHidden > null) {
      accessibilityElementsHidden = self.props.accessibilityElementsHidden;
    }
    obj7.accessibilityElementsHidden = accessibilityElementsHidden;
    obj7.hasTVPreferredFocus = self.props.hasTVPreferredFocus;
    obj7.hitSlop = self.props.hitSlop;
    obj7.focusable = self.props.focusable !== false && self.props.onPress !== undefined && !self.props.disabled;
    let nativeID = self.props.id;
    if (nativeID > null) {
      nativeID = self.props.nativeID;
    }
    obj7.nativeID = nativeID;
    obj7.nextFocusDown = self.props.nextFocusDown;
    obj7.nextFocusForward = self.props.nextFocusForward;
    obj7.nextFocusLeft = self.props.nextFocusLeft;
    obj7.nextFocusRight = self.props.nextFocusRight;
    obj7.nextFocusUp = self.props.nextFocusUp;
    obj7.onLayout = self.props.onLayout;
    obj7.testID = self.props.testID;
    items1[1] = obj7;
    HermesBuiltin.applyArguments(items, 2);
    return HermesBuiltin.applyWithNewTarget(items1, undefined);
  }
  obj9 = { nativeBackgroundAndroid: background };
}
