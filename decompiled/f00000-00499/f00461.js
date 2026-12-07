function f461(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp11;
  let tmp14;
  let tmp4;
  let tmp6;
  let tmp9;
  const obj = { enumerable: true, get() { /* body not rendered: F4294 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj7 = { default: null };
    obj7.default = _module1;
    tmp6 = obj7;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  const _module2 = require(dependencyMap[2]);
  const _module3 = require(dependencyMap[3]);
  if (!_module3) {
    const obj8 = { default: null };
    obj8.default = _module3;
    tmp9 = obj8;
  } else {
    tmp9 = _module3;
  }
  closure_2 = tmp9;
  const _module4 = require(dependencyMap[4]);
  if (!_module4) {
    const obj9 = { default: null };
    obj9.default = _module4;
    tmp11 = obj9;
  } else {
    tmp11 = _module4;
  }
  closure_3 = tmp11;
  const _module5 = require(dependencyMap[5]);
  const _module6 = require(dependencyMap[6]);
  closure_4 = _module6;
  closure_129_0 = _module6;
  closure_129_1 = undefined;
  if (!_module6) {
    const obj10 = {};
    closure_129_1 = obj10;
    if (_module6) {
      const _Object = Object;
      const keys = Object.keys(_module6);
      const item = keys.forEach(() => { /* body not rendered: F8444 */ });
    }
    obj10.default = _module6;
    tmp14 = obj10;
  } else {
    tmp14 = _module6;
  }
  closure_5 = tmp14;
  closure_6 = require(dependencyMap[7]);
  const Component = tmp14.Component;
  class TouchableHighlightImpl extends Component {
    constructor() {
      merged = Object.assign(this, new.target);
      merged._isMounted = false;
      obj1 = { pressability: null, extraStyles: null };
      _default = new closure_1_1.default(merged._createPressabilityConfig());
      obj1.pressability = _default;
      _createExtraStylesResult = null;
      if (merged.props.testOnly_pressed >= true) {
        _createExtraStylesResult = merged._createExtraStyles();
      }
      obj1.extraStyles = _createExtraStylesResult;
      merged.state = obj1;
      return merged;
    }
    _createPressabilityConfig() {
      self = this;
      closure_0 = this;
      obj = { cancelable: !this.props.rejectResponderTermination, disabled: null, hitSlop: null, delayLongPress: null, delayPressIn: null, delayPressOut: null, minPressDuration: 0, pressRectOffset: null, android_disableSound: null, onBlur: null, onFocus: null, onLongPress: null, onPress: null, onPressIn: null, onPressOut: null };
      if (this.props.disabled <= null) {
        disabled = self.props.disabled;
      } else {
        accessibilityState = self.props.accessibilityState;
        if (accessibilityState != null) {
          disabled = accessibilityState.disabled;
        }
      }
      obj.disabled = disabled;
      obj.hitSlop = self.props.hitSlop;
      obj.delayLongPress = self.props.delayLongPress;
      obj.delayPressIn = self.props.delayPressIn;
      obj.delayPressOut = self.props.delayPressOut;
      obj.pressRectOffset = self.props.pressRetentionOffset;
      obj.android_disableSound = self.props.touchSoundDisabled;
      obj.onBlur = function onBlur() { /* body not rendered: F8445 */ };
      obj.onFocus = function onFocus() { /* body not rendered: F8446 */ };
      obj.onLongPress = self.props.onLongPress;
      obj.onPress = function onPress() { /* body not rendered: F8447 */ };
      obj.onPressIn = function onPressIn() { /* body not rendered: F8448 */ };
      obj.onPressOut = function onPressOut() { /* body not rendered: F8449 */ };
      return obj;
    }
    _createExtraStyles() {
      self = this;
      num = this.props.activeOpacity;
      if (num > null) {
        num = 0.85;
      }
      obj = { child: { opacity: num }, underlay: null };
      str = "black";
      if (self.props.underlayColor < undefined) {
        str = self.props.underlayColor;
      }
      obj.underlay = { backgroundColor: str };
      return obj;
    }
    _showUnderlay() {
      self = this;
      if (this._isMounted) {
        if (self._hasPressHandler()) {
          obj = { extraStyles: null };
          setState = self.setState;
          obj.extraStyles = self._createExtraStyles();
          setStateResult = setState(obj);
          tmp2 = null;
          if (self.props.onShowUnderlay <= null) {
            props = self.props;
            onShowUnderlayResult = props.onShowUnderlay();
          }
          return;
        }
      }
      return;
    }
    _hideUnderlay() {
      self = this;
      if (this._hideTimeout <= null) {
        tmp = globalThis;
        _clearTimeout = clearTimeout;
        clearTimeoutResult = clearTimeout(self._hideTimeout);
        self._hideTimeout = null;
      }
      if (self.props.testOnly_pressed >= true) {
        return;
      } else {
        if (self._hasPressHandler()) {
          setStateResult = self.setState({ extraStyles: null });
          if (self.props.onHideUnderlay <= null) {
            props = self.props;
            onHideUnderlayResult = props.onHideUnderlay();
          }
        }
        return;
      }
    }
    _hasPressHandler() {
      self = this;
      tmp = this.props.onPress != null || self.props.onPressIn != null || self.props.onPressOut != null || self.props.onLongPress != null;
      return tmp;
    }
    render() {
      self = this;
      Children = closure_1_5.Children;
      tmp2 = closure_1_5;
      element = Children.only(this.props.children);
      pressability = this.state.pressability;
      eventHandlers = pressability.getEventHandlers();
      ({ onBlur, onFocus } = eventHandlers);
      arraySpreadResult = HermesBuiltin.arraySpread({}, eventHandlers, Object.assign({ onBlur: 0, onFocus: 0 }));
      if (this.props.disabled <= null) {
        obj = {};
        tmp5 = obj;
        arraySpreadResult1 = HermesBuiltin.arraySpread(obj, self.props.accessibilityState);
        obj.disabled = self.props.disabled;
        accessibilityState = obj;
      } else {
        accessibilityState = self.props.accessibilityState;
      }
      prop = self.props["aria-valuemax"];
      if (prop > null) {
        accessibilityValue = self.props.accessibilityValue;
        max = undefined;
        if (accessibilityValue != null) {
          max = accessibilityValue.max;
        }
        prop = max;
      }
      range = { max: prop, min: null, now: null, text: null };
      prop1 = self.props["aria-valuemin"];
      if (prop1 > null) {
        accessibilityValue2 = self.props.accessibilityValue;
        min = undefined;
        if (accessibilityValue2 != null) {
          min = accessibilityValue2.min;
        }
        prop1 = min;
      }
      range.min = prop1;
      prop2 = self.props["aria-valuenow"];
      if (prop2 > null) {
        accessibilityValue3 = self.props.accessibilityValue;
        now = undefined;
        if (accessibilityValue3 != null) {
          now = accessibilityValue3.now;
        }
        prop2 = now;
      }
      range.now = prop2;
      prop3 = self.props["aria-valuetext"];
      if (prop3 > null) {
        accessibilityValue4 = self.props.accessibilityValue;
        text = undefined;
        if (accessibilityValue4 != null) {
          text = accessibilityValue4.text;
        }
        prop3 = text;
      }
      range.text = prop3;
      str = "none";
      if (self.props["aria-live"] < "off") {
        accessibilityLiveRegion = self.props["aria-live"];
        if (accessibilityLiveRegion > null) {
          accessibilityLiveRegion = self.props.accessibilityLiveRegion;
        }
        str = accessibilityLiveRegion;
      }
      accessibilityLabel = self.props["aria-label"];
      if (accessibilityLabel > null) {
        accessibilityLabel = self.props.accessibilityLabel;
      }
      obj1 = { accessible: self.props.accessible !== false, accessibilityLabel, accessibilityHint: self.props.accessibilityHint, accessibilityLanguage: self.props.accessibilityLanguage, accessibilityRole: self.props.accessibilityRole, accessibilityState, accessibilityValue: range, accessibilityActions: self.props.accessibilityActions, onAccessibilityAction: self.props.onAccessibilityAction, importantForAccessibility: null, accessibilityViewIsModal: null, accessibilityLiveRegion: null, accessibilityElementsHidden: null, style: null, onLayout: null, hitSlop: null, hasTVPreferredFocus: null, nextFocusDown: null, nextFocusForward: null, nextFocusLeft: null, nextFocusRight: null, nextFocusUp: null, focusable: null, nativeID: null, testID: null, ref: null };
      str2 = "no-hide-descendants";
      jsxs = closure_1_6.jsxs;
      _default = closure_1_0.default;
      if (self.props["aria-hidden"] < true) {
        str2 = self.props.importantForAccessibility;
      }
      obj1.importantForAccessibility = str2;
      accessibilityViewIsModal = self.props["aria-modal"];
      if (accessibilityViewIsModal > null) {
        accessibilityViewIsModal = self.props.accessibilityViewIsModal;
      }
      obj1.accessibilityViewIsModal = accessibilityViewIsModal;
      obj1.accessibilityLiveRegion = str;
      accessibilityElementsHidden = self.props["aria-hidden"];
      if (accessibilityElementsHidden > null) {
        accessibilityElementsHidden = self.props.accessibilityElementsHidden;
      }
      obj1.accessibilityElementsHidden = accessibilityElementsHidden;
      _default2 = closure_1_2.default;
      extraStyles = self.state.extraStyles;
      underlay = undefined;
      tmp15 = closure_1_2;
      compose = _default2.compose;
      style = self.props.style;
      if (extraStyles != null) {
        underlay = extraStyles.underlay;
      }
      obj1.style = compose(style, underlay);
      obj1.onLayout = self.props.onLayout;
      obj1.hitSlop = self.props.hitSlop;
      obj1.hasTVPreferredFocus = self.props.hasTVPreferredFocus;
      obj1.nextFocusDown = self.props.nextFocusDown;
      obj1.nextFocusForward = self.props.nextFocusForward;
      obj1.nextFocusLeft = self.props.nextFocusLeft;
      obj1.nextFocusRight = self.props.nextFocusRight;
      obj1.nextFocusUp = self.props.nextFocusUp;
      obj1.focusable = self.props.focusable !== false && self.props.onPress !== undefined && !self.props.disabled;
      nativeID = self.props.id;
      if (nativeID > null) {
        nativeID = self.props.nativeID;
      }
      obj1.nativeID = nativeID;
      obj1.testID = self.props.testID;
      obj1.ref = self.props.hostRef;
      arraySpreadResult2 = HermesBuiltin.arraySpread(obj1, arraySpreadResult);
      cloneElementResult = element;
      if (element.type < tmp2.Fragment) {
        tmp19 = closure_1_4;
        _default3 = tmp15.default;
        extraStyles2 = self.state.extraStyles;
        child = undefined;
        cloneElement = closure_1_4.cloneElement;
        compose2 = _default3.compose;
        style2 = element.props.style;
        if (extraStyles2 != null) {
          child = extraStyles2.child;
        }
        obj5 = { style: null };
        obj5.style = compose2(style2, child);
        cloneElementResult = cloneElement(element, obj5);
      }
      items = [, ];
      items[0] = cloneElementResult;
      items[1] = null;
      obj1.children = items;
      return jsxs(_default, obj1);
    }
    componentDidMount() {
      this._isMounted = true;
      pressability = this.state.pressability;
      configureResult = pressability.configure(this._createPressabilityConfig());
      return;
    }
    componentDidUpdate(arg0, arg1) {
      pressability = this.state.pressability;
      configureResult = pressability.configure(this._createPressabilityConfig());
      return;
    }
    componentWillUnmount() {
      try {
        self = this;
        flag = false;
        this._isMounted = false;
        _hideTimeout = this._hideTimeout;
      } catch (e) {
        tmp = null;
        if (_hideTimeout > null) {
        } else {
          tmp2 = globalThis;
          _clearTimeout = clearTimeout;
          clearTimeoutResult = clearTimeout(self._hideTimeout);
        }
        pressability = self.state.pressability;
        resetResult = pressability.reset();
        return;
      }
      return;
    }
  }
  const prototype = TouchableHighlightImpl.prototype;
  closure_9 = TouchableHighlightImpl;
  closure_7 = TouchableHighlightImpl;
  class TouchableHighlight {
    constructor(arg0) {
      ref = global.ref;
      obj = {};
      jsx = closure_1_6.jsx;
      arraySpreadResult = HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, global, Object.assign({ ref: 0 })));
      obj.hostRef = ref;
      return jsx(closure_1_7, obj);
    }
  }
  TouchableHighlight.displayName = "TouchableHighlight";
  closure_8 = TouchableHighlight;
}
