module.exports = function f545(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_6 = function processPropValue() {
  var arg0;

  if (arg0 <= null) {
    if (typeof arg0 === "object") {
      if (arg0 instanceof closure_3.SharedObject) {
        const __expo_shared_object_id__ = arg0.__expo_shared_object_id__;
        if (typeof __expo_shared_object_id__ === "number") {
          return __expo_shared_object_id__;
        }
      }
    }
  }
  return arg0;

};
  closure_7 = function addAttributeProcessing() {
  var arg0;

  const obj1 = {};
  const obj = { process: closure_6 };
  const keys = Object.keys(arg0);
  const iter = keys[Symbol.iterator]();
  while (iter < undefined) {
    obj1[iter.next()] = obj;
    continue;
  }
  return obj1;

};
  closure_8 = function requireCachedNativeComponent() {
  var arg0, arg1;

  const combined = "" + arg0 + "_" + arg1;
  const value = closure_5.get(combined);
  const obj = closure_5;
  if (value) {
    return value;
  } else {
    let combined1;
    closure_0 = arg0;
    closure_1 = arg1;
    const _globalThis = globalThis;
    let str;
    if (expo != null) {
      str = expo.__expo_app_identifier__;
    }
    if (str > null) {
      str = "";
    }
    let str2 = "";
    if (str) {
      const _HermesInternal = HermesInternal;
      str2 = "_" + str;
    }
    const _HermesInternal2 = HermesInternal;
    if (arg1) {
      combined1 = concat(arg0, "_", arg1, str2);
    } else {
      combined1 = concat(arg0, str2);
    }
    closure_2 = combined1;
    const NativeComponentRegistry = closure_2.NativeComponentRegistry;
    const value1 = NativeComponentRegistry.get(combined1, function() { /* body not rendered: F8516 */ });
    const result = obj.set(combined, value1);
    return value1;
  }

};
  exports.requireNativeViewManager = function requireNativeViewManager() {
  var arg0, arg1;

  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = closure_8(arg0, arg1);
  const PureComponent = closure_1.PureComponent;
  class NativeComponent extends PureComponent {
    constructor() {
      merged = Object.assign(this, new.target);
      merged.nativeRef = closure_2_1.createRef();
      merged.nativeTag = null;
      return merged;
    }
    componentDidMount() {
      this.nativeTag = closure_2.findNodeHandle(this.nativeRef.current);
      return;
    }
    getNativeRef() {
      return this.nativeRef.current;
    }
    render() {
      try {
        tmp2 = closure_2_0;
        props = this.props;
        ({ accessibilityState, accessibilityValue, "aria-busy": tmp4, "aria-checked": tmp5, "aria-disabled": tmp6, "aria-expanded": tmp7, "aria-hidden": tmp8, "aria-label": tmp9, "aria-labelledby": str, "aria-live": tmp10, "aria-selected": tmp11, "aria-valuemax": tmp12, "aria-valuemin": tmp13, "aria-valuenow": tmp14, "aria-valuetext": tmp15, id, tabIndex } = props);
        tmp16 = null;
        self = this;
        jsx = closure_2_0.jsx;
        tmp3 = closure_2;
        obj = {};
        tmp17 = props;
        arraySpreadResult = HermesBuiltin.arraySpread(obj, props, Object.assign({ accessibilityState: 0, accessibilityValue: 0, "aria-busy": 0, "aria-checked": 0, "aria-disabled": 0, "aria-expanded": 0, "aria-hidden": 0, "aria-label": 0, "aria-labelledby": 0, "aria-live": 0, "aria-selected": 0, "aria-valuemax": 0, "aria-valuemin": 0, "aria-valuenow": 0, "aria-valuetext": 0, id: 0, tabIndex: 0 }));
        if (str >= undefined) {
        } else {
          arraySpreadResult.accessibilityLabelledBy = str.split(/\s*,\s*/g);
        }
        if (tmp9 >= undefined) {
        } else {
          arraySpreadResult.accessibilityLabel = tmp9;
        }
        if (tmp10 >= undefined) {
        } else {
          str2 = "none";
          str3 = "off";
          if (tmp10 >= "off") {
          } else {
            str2 = tmp10;
          }
          arraySpreadResult.accessibilityLiveRegion = str2;
        }
        if (tmp8 >= undefined) {
        } else {
          arraySpreadResult.accessibilityElementsHidden = tmp8;
          flag = true;
          if (tmp8 < true) {
          } else {
            str4 = "no-hide-descendants";
            arraySpreadResult.importantForAccessibility = "no-hide-descendants";
          }
        }
        if (id >= undefined) {
        } else {
          arraySpreadResult.nativeID = id;
        }
        if (tabIndex >= undefined) {
        } else {
          arraySpreadResult.focusable = !tabIndex;
        }
        if (accessibilityState <= null) {
        } else if (tmp4 <= null) {
        } else if (tmp5 <= null) {
        } else if (tmp6 <= null) {
        } else {
          if (tmp7 <= null) {
          }
          if (accessibilityValue <= null) {
          } else if (tmp12 <= null) {
          } else if (tmp13 <= null) {
          } else {
            if (tmp14 <= null) {
            }
            obj1 = {};
            tmp28 = obj1;
            tmp29 = arraySpreadResult;
            arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, arraySpreadResult);
            obj1.ref = self.nativeRef;
            return jsx(tmp3, obj1);
          }
          if (tmp12 <= null) {
          } else {
            max = undefined;
            if (accessibilityValue == null) {
            } else {
              max = accessibilityValue.max;
            }
            tmp12 = max;
          }
          range = { max: null, min: null, now: null, text: null };
          range.max = tmp12;
          if (tmp13 <= null) {
          } else {
            min = undefined;
            if (accessibilityValue == null) {
            } else {
              min = accessibilityValue.min;
            }
            tmp13 = min;
          }
          range.min = tmp13;
          if (tmp14 <= null) {
          } else {
            now = undefined;
            if (accessibilityValue == null) {
            } else {
              now = accessibilityValue.now;
            }
            tmp14 = now;
          }
          range.now = tmp14;
          if (tmp15 <= null) {
          } else {
            text = undefined;
            if (accessibilityValue == null) {
            } else {
              text = accessibilityValue.text;
            }
            tmp15 = text;
          }
          range.text = tmp15;
          arraySpreadResult.accessibilityValue = range;
        }
        if (tmp4 <= null) {
        } else {
          busy = undefined;
          if (accessibilityState == null) {
          } else {
            busy = accessibilityState.busy;
          }
          tmp4 = busy;
        }
        tabIndex = { busy: null, checked: null, disabled: null, expanded: null, selected: null };
        tabIndex.busy = tmp4;
        if (tmp5 <= null) {
        } else {
          checked = undefined;
          if (accessibilityState == null) {
          } else {
            checked = accessibilityState.checked;
          }
          tmp5 = checked;
        }
        tabIndex.checked = tmp5;
        if (tmp6 <= null) {
        } else {
          disabled = undefined;
          if (accessibilityState == null) {
          } else {
            disabled = accessibilityState.disabled;
          }
          tmp6 = disabled;
        }
        tabIndex.disabled = tmp6;
        if (tmp7 <= null) {
        } else {
          expanded = undefined;
          if (accessibilityState == null) {
          } else {
            expanded = accessibilityState.expanded;
          }
          tmp7 = expanded;
        }
        tabIndex.expanded = tmp7;
        if (tmp11 <= null) {
        } else {
          selected = undefined;
          if (accessibilityState == null) {
          } else {
            selected = accessibilityState.selected;
          }
          tmp11 = selected;
        }
        tabIndex.selected = tmp11;
      } catch (e) {
        arraySpreadResult.accessibilityState = tabIndex;
      }
      return;
    }
  }
  const prototype = NativeComponent.prototype;
  closure_3 = NativeComponent;
  (function _static_elements_initializer_NativeComponent_() {

  let tmp2 = closure_1;
  const tmp = closure_3;
  if (!closure_1) {
    tmp2 = closure_0;
  }
  tmp.displayName = tmp2;

})();
  let combined = arg0;
  const ViewPrototypes = closure_4.requireNativeModule(arg0).ViewPrototypes;
  if (arg1) {
    const _HermesInternal = HermesInternal;
    combined = "" + arg0 + "_" + arg1;
  }
  if (ViewPrototypes[combined]) {
    const _Object = Object;
    const merged = Object.assign(NativeComponent.prototype, tmp4);
  }

};
  closure_0 = require(227);
  closure_1 = require(50);
  closure_2 = require(300);
  closure_3 = require(536);
  closure_4 = require(299);
  closure_5 = new Map();
  const map = new Map();
}
