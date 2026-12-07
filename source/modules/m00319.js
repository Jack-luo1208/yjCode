module.exports = function f321(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let tmp8;
    let tmp10;
    let tmp12;
    let tmp15;
    let tmp17;
    let tmp19;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_7;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(320);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    const _module1 = require(334);
    if (!_module1) {
      const obj8 = { default: null };
      obj8.default = _module1;
      tmp10 = obj8;
    } else {
      tmp10 = _module1;
    }
    closure_1 = tmp10;
    const _module2 = require(311);
    if (!_module2) {
      const obj9 = { default: null };
      obj9.default = _module2;
      tmp12 = obj9;
    } else {
      tmp12 = _module2;
    }
    closure_2 = tmp12;
    const _module3 = require(282);
    const _module4 = require(115);
    if (!_module4) {
      const obj10 = { default: null };
      obj10.default = _module4;
      tmp15 = obj10;
    } else {
      tmp15 = _module4;
    }
    closure_3 = tmp15;
    const _module5 = require(47);
    if (!_module5) {
      const obj11 = { default: null };
      obj11.default = _module5;
      tmp17 = obj11;
    } else {
      tmp17 = _module5;
    }
    closure_4 = tmp17;
    const _module6 = require(50);
    closure_129_0 = _module6;
    closure_129_1 = undefined;
    if (!_module6) {
      const obj12 = {};
      closure_129_1 = obj12;
      if (_module6) {
        const _Object3 = Object;
        const keys = Object.keys(_module6);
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
      obj.get = function get() { /* body not rendered: F10308 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
      }
      obj12.default = _module6;
      tmp19 = obj12;
    } else {
      tmp19 = _module6;
    }
    closure_5 = require(227);
    const Component = tmp19.Component;
    class TouchableOpacity extends Component {
      constructor() {
        merged = Object.assign(this, new.target);
        obj1 = { anim: null, pressability: null };
        value = new closure_1_0.default.Value(merged._getChildStyleOpacityWithDefault());
        obj1.anim = value;
        _default = new closure_1_2.default(merged._createPressabilityConfig());
        obj1.pressability = _default;
        merged.state = obj1;
        return merged;
      }
      _createPressabilityConfig() {
        self = this;
        closure_0 = this;
        obj = { cancelable: !this.props.rejectResponderTermination, disabled: null, hitSlop: null, delayLongPress: null, delayPressIn: null, delayPressOut: null, minPressDuration: 0, pressRectOffset: null, onBlur: null, onFocus: null, onLongPress: null, onPress: null, onPressIn: null, onPressOut: null };
        disabled = this.props.disabled;
        if (disabled > null) {
          disabled = self.props["aria-disabled"];
        }
        if (disabled > null) {
          accessibilityState = self.props.accessibilityState;
          disabled1 = undefined;
          if (accessibilityState != null) {
            disabled1 = accessibilityState.disabled;
          }
          disabled = disabled1;
        }
        obj.disabled = disabled;
        obj.hitSlop = self.props.hitSlop;
        obj.delayLongPress = self.props.delayLongPress;
        obj.delayPressIn = self.props.delayPressIn;
        obj.delayPressOut = self.props.delayPressOut;
        obj.pressRectOffset = self.props.pressRetentionOffset;
        obj.onBlur = function onBlur() { /* body not rendered: F8102 */ };
        obj.onFocus = function onFocus() { /* body not rendered: F8103 */ };
        obj.onLongPress = self.props.onLongPress;
        obj.onPress = self.props.onPress;
        obj.onPressIn = function onPressIn() {
  var arg0;

  const tmp = closure_0;
  let num = 150;
  const _opacityActive = closure_0._opacityActive;
  if (arg0.dispatchConfig.registrationName >= "onResponderGrant") {
    num = 0;
  }
  _opacityActive(num);
  if (tmp.props.onPressIn <= null) {
    const props = tmp.props;
    props.onPressIn(arg0);
  }

};
        obj.onPressOut = function onPressOut() {
  var arg0;

  closure_0._opacityInactive(250);
  const tmp = closure_0;
  if (closure_0.props.onPressOut <= null) {
    const props = tmp.props;
    props.onPressOut(arg0);
  }

};
        return obj;
      }
      _setOpacityTo(global, require) {
        _default = closure_1_0.default;
        obj = { toValue: global, duration: require, easing: null, useNativeDriver: true };
        _default2 = closure_1_1.default;
        timing = _default.timing;
        anim = this.state.anim;
        obj.easing = _default2.inOut(closure_1_1.default.quad);
        timingResult = timing(anim, obj);
        startResult = timingResult.start();
        return;
      }
      _opacityActive(global) {
        num = this.props.activeOpacity;
        _setOpacityTo = this._setOpacityTo;
        if (num > null) {
          num = 0.2;
        }
        _setOpacityToResult = _setOpacityTo(num, global);
        return;
      }
      _opacityInactive(global) {
        _setOpacityToResult = this._setOpacityTo(this._getChildStyleOpacityWithDefault(), global);
        return;
      }
      _getChildStyleOpacityWithDefault() {
        defaultResult = closure_1_3.default(this.props.style);
        opacity = undefined;
        if (defaultResult != null) {
          opacity = defaultResult.opacity;
        }
        num = 1;
        if (typeof opacity === "number") {
          num = opacity;
        }
        return num;
      }
      render() {
        self = this;
        pressability = self.state.pressability;
        eventHandlers = pressability.getEventHandlers();
        ({ onBlur, onFocus } = eventHandlers);
        arraySpreadResult = HermesBuiltin.arraySpread({}, eventHandlers, Object.assign({ onBlur: 0, onFocus: 0 }));
        prop = self.props["aria-busy"];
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
        tmp14 = obj;
        if (self.props.disabled <= null) {
          obj1 = {};
          tmp15 = obj1;
          tmp16 = obj;
          arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, obj);
          obj1.disabled = self.props.disabled;
          tmp14 = obj1;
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
        obj5 = { accessible: self.props.accessible !== false, accessibilityLabel, accessibilityHint: self.props.accessibilityHint, accessibilityLanguage: self.props.accessibilityLanguage, accessibilityRole: self.props.accessibilityRole, accessibilityState: tmp14, accessibilityActions: self.props.accessibilityActions, onAccessibilityAction: self.props.onAccessibilityAction, accessibilityValue: range, importantForAccessibility: null, accessibilityViewIsModal: null, accessibilityLiveRegion: null, accessibilityElementsHidden: null, style: null, nativeID: null, testID: null, onLayout: null, nextFocusDown: null, nextFocusForward: null, nextFocusLeft: null, nextFocusRight: null, nextFocusUp: null, hasTVPreferredFocus: null, hitSlop: null, focusable: null, ref: null };
        str2 = "no-hide-descendants";
        jsxs = closure_1_5.jsxs;
        View = closure_1_0.default.View;
        if (self.props["aria-hidden"] < true) {
          str2 = self.props.importantForAccessibility;
        }
        obj5.importantForAccessibility = str2;
        accessibilityViewIsModal = self.props["aria-modal"];
        if (accessibilityViewIsModal > null) {
          accessibilityViewIsModal = self.props.accessibilityViewIsModal;
        }
        obj5.accessibilityViewIsModal = accessibilityViewIsModal;
        obj5.accessibilityLiveRegion = str;
        accessibilityElementsHidden = self.props["aria-hidden"];
        if (accessibilityElementsHidden > null) {
          accessibilityElementsHidden = self.props.accessibilityElementsHidden;
        }
        obj5.accessibilityElementsHidden = accessibilityElementsHidden;
        items = [, ];
        items[0] = self.props.style;
        items[1] = { opacity: self.state.anim };
        obj5.style = items;
        nativeID = self.props.id;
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
        tmp26 = self.props.focusable !== false;
        if (tmp26) {
          tmp26 = self.props.onPress !== undefined;
        }
        if (tmp26) {
          tmp26 = !self.props.disabled;
        }
        obj5.focusable = tmp26;
        obj5.ref = self.props.hostRef;
        arraySpreadResult2 = HermesBuiltin.arraySpread(obj5, arraySpreadResult);
        items1 = [, ];
        items1[0] = self.props.children;
        items1[1] = null;
        obj5.children = items1;
        return jsxs(View, obj5);
      }
      componentDidUpdate(global, require) {
        self = this;
        pressability = this.state.pressability;
        configureResult = pressability.configure(this._createPressabilityConfig());
        if (this.props.disabled < global.disabled) {
          num = 250;
          _opacityInactiveResult = self._opacityInactive(250);
        } else {
          obj = closure_1_3;
          defaultResult = closure_1_3.default(global.style);
          tmp3 = null;
          opacity = undefined;
          if (defaultResult != null) {
            opacity = defaultResult.opacity;
          }
          defaultResult1 = obj.default(self.props.style);
          opacity1 = undefined;
          if (defaultResult1 != null) {
            opacity1 = defaultResult1.opacity;
          }
        }
        return;
      }
      componentDidMount() {
        pressability = this.state.pressability;
        configureResult = pressability.configure(this._createPressabilityConfig());
        return;
      }
      componentWillUnmount() {
        pressability = this.state.pressability;
        resetResult = pressability.reset();
        anim = this.state.anim;
        resetAnimationResult = anim.resetAnimation();
        return;
      }
    }
    const prototype = TouchableOpacity.prototype;
    closure_8 = TouchableOpacity;
    closure_6 = TouchableOpacity;
    class Touchable {
      constructor(global) {
        ref = global.ref;
        obj = {};
        jsx = closure_1_5.jsx;
        arraySpreadResult = HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, global, Object.assign({ ref: 0 })));
        obj.hostRef = ref;
        return jsx(closure_1_6, obj);
      }
    }
    Touchable.displayName = "TouchableOpacity";
    closure_7 = Touchable;
  }
}
