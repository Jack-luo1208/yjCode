module.exports = function f320(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp5;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(225);
  const _module1 = require(311);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_0 = tmp5;
  const _module2 = require(282);
  closure_1 = require(38);
  const _module3 = require(62);
  if (!_module3) {
    const obj5 = { default: null };
    obj5.default = _module3;
    tmp8 = obj5;
  } else {
    tmp8 = _module3;
  }
  closure_2 = tmp8;
  const _module4 = require(47);
  closure_3 = require(124);
  const _module5 = require(50);
  closure_4 = _module5;
  closure_129_0 = _module5;
  closure_129_1 = undefined;
  if (!_module5) {
    const obj6 = {};
    closure_129_1 = obj6;
    if (_module5) {
      const _Object = Object;
      const keys = Object.keys(_module5);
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
      obj.get = function get() { /* body not rendered: F10307 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj6.default = _module5;
    tmp11 = obj6;
  } else {
    tmp11 = _module5;
  }
  closure_5 = tmp11;
  const _module6 = require(227);
  closure_9 = undefined;
  const Component = tmp11.Component;
  class TouchableNativeFeedback extends Component {
    constructor() {
      merged = Object.assign(this, new.target);
      obj1 = { pressability: null };
      _default = new closure_1_0.default(merged._createPressabilityConfig());
      obj1.pressability = _default;
      merged.state = obj1;
      return merged;
    }
    _createPressabilityConfig() {
      self = this;
      closure_0 = this;
      disabled = this.props["aria-disabled"];
      if (disabled > null) {
        accessibilityState = self.props.accessibilityState;
        disabled1 = undefined;
        if (accessibilityState != null) {
          disabled1 = accessibilityState.disabled;
        }
        disabled = disabled1;
      }
      obj = { cancelable: !self.props.rejectResponderTermination, disabled: null, hitSlop: null, delayLongPress: null, delayPressIn: null, delayPressOut: null, minPressDuration: 0, pressRectOffset: null, android_disableSound: null, onLongPress: null, onPress: null, onPressIn: null, onPressMove: null, onPressOut: null };
      if (self.props.disabled <= null) {
        disabled = self.props.disabled;
      }
      obj.disabled = disabled;
      obj.hitSlop = self.props.hitSlop;
      obj.delayLongPress = self.props.delayLongPress;
      obj.delayPressIn = self.props.delayPressIn;
      obj.delayPressOut = self.props.delayPressOut;
      obj.pressRectOffset = self.props.pressRetentionOffset;
      obj.android_disableSound = self.props.touchSoundDisabled;
      obj.onLongPress = self.props.onLongPress;
      obj.onPress = self.props.onPress;
      obj.onPressIn = function onPressIn() {
  var arg0;

  const result = closure_0._dispatchHotspotUpdate(arg0);
  const result1 = closure_0._dispatchPressedStateChange(true);
  const tmp = closure_0;
  if (closure_0.props.onPressIn <= null) {
    const props = tmp.props;
    props.onPressIn(arg0);
  }

};
      obj.onPressMove = function onPressMove() {
  var arg0;

  let _dispatchHotspotUpdate;
  try {
    _dispatchHotspotUpdate = closure_0._dispatchHotspotUpdate;
  } catch (e) {
    const result = _dispatchHotspotUpdate(arg0);
  }

};
      obj.onPressOut = function onPressOut() {
  var arg0;

  const tmp = closure_0;
  const result = closure_0._dispatchPressedStateChange(false);
  if (tmp.props.onPressOut <= null) {
    const props = tmp.props;
    props.onPressOut(arg0);
  }

};
      return obj;
    }
    _dispatchPressedStateChange(global) {
      result = closure_1_1.findHostInstance_DEPRECATED(this);
      if (result > null) {
        tmp5 = globalThis;
        _console = console;
        str = "Touchable: Unable to find HostComponent instance. Has your Touchable component been unmounted?";
        warnResult = console.warn("Touchable: Unable to find HostComponent instance. Has your Touchable component been unmounted?");
      } else {
        tmp2 = global;
        tmp3 = closure_1_3;
        Commands = closure_1_3.Commands;
        setPressedResult = Commands.setPressed(result, global);
      }
      return;
    }
    _dispatchHotspotUpdate(global) {
      ({ locationX, locationY } = global.nativeEvent);
      result = closure_1_1.findHostInstance_DEPRECATED(this);
      if (result > null) {
        tmp4 = globalThis;
        _console = console;
        str = "Touchable: Unable to find HostComponent instance. Has your Touchable component been unmounted?";
        warnResult = console.warn("Touchable: Unable to find HostComponent instance. Has your Touchable component been unmounted?");
      } else {
        tmp2 = closure_1_3;
        Commands = closure_1_3.Commands;
        hotspotUpdate = Commands.hotspotUpdate;
        if (locationX > null) {
          locationX = 0;
        }
        if (locationY > null) {
          locationY = 0;
        }
        hotspotUpdateResult = hotspotUpdate(result, locationX, locationY);
      }
      return;
    }
    render() {
      self = this;
      Children = closure_1_5.Children;
      onlyResult = Children.only(this.props.children);
      items = [];
      items[0] = onlyResult.props.children;
      pressability = this.state.pressability;
      eventHandlers = pressability.getEventHandlers();
      ({ onBlur, onFocus } = eventHandlers);
      arraySpreadResult = HermesBuiltin.arraySpread({}, eventHandlers, Object.assign({ onBlur: 0, onFocus: 0 }));
      prop = this.props["aria-busy"];
      if (prop > null) {
        accessibilityState = self.props.accessibilityState;
        busy = undefined;
        if (accessibilityState != null) {
          busy = accessibilityState.busy;
        }
        prop = busy;
      }
      obj = { busy: prop, checked: null, disabled: null, expanded: null, selected: null };
      prop1 = self.props["aria-checked"];
      if (prop1 > null) {
        accessibilityState2 = self.props.accessibilityState;
        checked = undefined;
        if (accessibilityState2 != null) {
          checked = accessibilityState2.checked;
        }
        prop1 = checked;
      }
      obj.checked = prop1;
      prop2 = self.props["aria-disabled"];
      if (prop2 > null) {
        accessibilityState3 = self.props.accessibilityState;
        disabled = undefined;
        if (accessibilityState3 != null) {
          disabled = accessibilityState3.disabled;
        }
        prop2 = disabled;
      }
      obj.disabled = prop2;
      prop3 = self.props["aria-expanded"];
      if (prop3 > null) {
        accessibilityState4 = self.props.accessibilityState;
        expanded = undefined;
        if (accessibilityState4 != null) {
          expanded = accessibilityState4.expanded;
        }
        prop3 = expanded;
      }
      obj.expanded = prop3;
      prop4 = self.props["aria-selected"];
      if (prop4 > null) {
        accessibilityState5 = self.props.accessibilityState;
        selected = undefined;
        if (accessibilityState5 != null) {
          selected = accessibilityState5.selected;
        }
        prop4 = selected;
      }
      obj.selected = prop4;
      tmp15 = obj;
      if (self.props.disabled <= null) {
        obj1 = {};
        tmp16 = obj1;
        tmp17 = obj;
        arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, obj);
        obj1.disabled = self.props.disabled;
        tmp15 = obj1;
      }
      prop5 = self.props["aria-valuemax"];
      if (prop5 > null) {
        accessibilityValue = self.props.accessibilityValue;
        max = undefined;
        if (accessibilityValue != null) {
          max = accessibilityValue.max;
        }
        prop5 = max;
      }
      range = { max: prop5, min: null, now: null, text: null };
      prop6 = self.props["aria-valuemin"];
      if (prop6 > null) {
        accessibilityValue2 = self.props.accessibilityValue;
        min = undefined;
        if (accessibilityValue2 != null) {
          min = accessibilityValue2.min;
        }
        prop6 = min;
      }
      range.min = prop6;
      prop7 = self.props["aria-valuenow"];
      if (prop7 > null) {
        accessibilityValue3 = self.props.accessibilityValue;
        now = undefined;
        if (accessibilityValue3 != null) {
          now = accessibilityValue3.now;
        }
        prop7 = now;
      }
      range.now = prop7;
      prop8 = self.props["aria-valuetext"];
      if (prop8 > null) {
        accessibilityValue4 = self.props.accessibilityValue;
        text = undefined;
        if (accessibilityValue4 != null) {
          text = accessibilityValue4.text;
        }
        prop8 = text;
      }
      range.text = prop8;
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
      cloneElement = closure_1_4.cloneElement;
      items1 = [, ];
      items1[0] = onlyResult;
      obj7 = {};
      arraySpreadResult2 = HermesBuiltin.arraySpread(obj7, arraySpreadResult);
      tmp28 = closure_1_7;
      if (self.props.background >= undefined) {
        tmp29 = closure_1_9;
        background = closure_1_9.SelectableBackground();
      } else {
        background = self.props.background;
      }
      useForeground = self.props.useForeground;
      if (typeof tmp28 !== "function") {
        str3 = "Trying to call a non-function";
        merged = Object.assign();
      }
      if (useForeground >= true) {
        tmp30 = closure_1_6;
        if (closure_1_6.canUseNativeForeground()) {
          obj8 = { nativeForegroundAndroid: null };
          obj8.nativeForegroundAndroid = background;
          obj9 = obj8;
        }
        tmp31 = obj7;
        tmp32 = obj9;
        arraySpreadResult3 = HermesBuiltin.arraySpread(obj7, obj9);
        flag = false;
        obj7.accessible = self.props.accessible !== false;
        obj7.accessibilityHint = self.props.accessibilityHint;
        obj7.accessibilityLanguage = self.props.accessibilityLanguage;
        obj7.accessibilityLabel = accessibilityLabel;
        obj7.accessibilityRole = self.props.accessibilityRole;
        obj7.accessibilityState = tmp15;
        obj7.accessibilityActions = self.props.accessibilityActions;
        obj7.onAccessibilityAction = self.props.onAccessibilityAction;
        obj7.accessibilityValue = range;
        str2 = "no-hide-descendants";
        if (self.props["aria-hidden"] < true) {
          str2 = self.props.importantForAccessibility;
        }
        obj7.importantForAccessibility = str2;
        accessibilityViewIsModal = self.props["aria-modal"];
        if (accessibilityViewIsModal > null) {
          accessibilityViewIsModal = self.props.accessibilityViewIsModal;
        }
        obj7.accessibilityViewIsModal = accessibilityViewIsModal;
        obj7.accessibilityLiveRegion = str;
        accessibilityElementsHidden = self.props["aria-hidden"];
        if (accessibilityElementsHidden > null) {
          accessibilityElementsHidden = self.props.accessibilityElementsHidden;
        }
        obj7.accessibilityElementsHidden = accessibilityElementsHidden;
        obj7.hasTVPreferredFocus = self.props.hasTVPreferredFocus;
        obj7.hitSlop = self.props.hitSlop;
        obj7.focusable = self.props.focusable !== false && self.props.onPress !== undefined && !self.props.disabled;
        nativeID = self.props.id;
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
        num = 2;
        tmp34 = items1;
        tmp35 = items;
        applyArgumentsResult = HermesBuiltin.applyArguments(items, 2);
        tmp37 = cloneElement;
        tmp38 = items1;
        return HermesBuiltin.applyWithNewTarget(items1, undefined);
      }
      obj9 = { nativeBackgroundAndroid: background };
      return;
    }
    componentDidUpdate(global, require) {
      pressability = this.state.pressability;
      configureResult = pressability.configure(this._createPressabilityConfig());
      return;
    }
    componentDidMount() {
      pressability = this.state.pressability;
      configureResult = pressability.configure(this._createPressabilityConfig());
      return;
    }
    componentWillUnmount() {
      try {
      } catch (e) {
        self = this;
        pressability = this.state.pressability;
        resetResult = pressability.reset();
        return;
      }
      return;
    }
    static SelectableBackground(global) {
      obj = { type: "ThemeAttrAndroid", attribute: "selectableItemBackground", rippleRadius: global };
      return obj;
    }
    static SelectableBackgroundBorderless(global) {
      obj = { type: "ThemeAttrAndroid", attribute: "selectableItemBackgroundBorderless", rippleRadius: global };
      return obj;
    }
    static Ripple(global, require, importDefault) {
      obj = { type: "RippleAndroid", color: closure_1_2.default(global), borderless: require, rippleRadius: importDefault };
      return obj;
    }
    static canUseNativeForeground() {
      return true;
    }
  }
  const prototype = TouchableNativeFeedback.prototype;
  closure_9 = TouchableNativeFeedback;
  closure_10 = TouchableNativeFeedback;
  closure_6 = TouchableNativeFeedback;
  closure_7 = function getBackgroundProp() { /* body not rendered: F3466 */ };
  TouchableNativeFeedback.displayName = "TouchableNativeFeedback";
  closure_8 = TouchableNativeFeedback;
}
