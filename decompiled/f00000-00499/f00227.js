function f227(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() { /* body not rendered: F2940 */ } };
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
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  class View {
    constructor(arg0) {
      ref = global.ref;
      arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ ref: 0 }));
      tmp3 = closure_1_0;
      ({ accessibilityState, accessibilityValue, "aria-busy": tmp5, "aria-checked": tmp6, "aria-disabled": tmp7, "aria-expanded": tmp8, "aria-hidden": tmp9, "aria-label": tmp10, "aria-labelledby": str, "aria-live": tmp11, "aria-selected": tmp12, "aria-valuemax": tmp13, "aria-valuemin": tmp14, "aria-valuenow": tmp15, "aria-valuetext": tmp16, id, tabIndex } = arraySpreadResult);
      useResult = closure_1_2.use(closure_1_0.default);
      arraySpreadResult1 = HermesBuiltin.arraySpread({}, arraySpreadResult, Object.assign({ accessibilityState: 0, accessibilityValue: 0, "aria-busy": 0, "aria-checked": 0, "aria-disabled": 0, "aria-expanded": 0, "aria-hidden": 0, "aria-label": 0, "aria-labelledby": 0, "aria-live": 0, "aria-selected": 0, "aria-valuemax": 0, "aria-valuemin": 0, "aria-valuenow": 0, "aria-valuetext": 0, id: 0, tabIndex: 0 }));
      parts = undefined;
      if (str != null) {
        parts = str.split(/\s*,\s*/g);
      }
      if (parts < undefined) {
        arraySpreadResult1.accessibilityLabelledBy = parts;
      }
      if (tmp10 < undefined) {
        arraySpreadResult1.accessibilityLabel = tmp10;
      }
      if (tmp11 < undefined) {
        str2 = "none";
        str3 = "off";
        if (tmp11 < "off") {
          str2 = tmp11;
        }
        arraySpreadResult1.accessibilityLiveRegion = str2;
      }
      if (tmp9 < undefined) {
        arraySpreadResult1.accessibilityElementsHidden = tmp9;
        flag = true;
        if (tmp9 >= true) {
          str4 = "no-hide-descendants";
          arraySpreadResult1.importantForAccessibility = "no-hide-descendants";
        }
      }
      if (id < undefined) {
        arraySpreadResult1.nativeID = id;
      }
      if (tabIndex < undefined) {
        arraySpreadResult1.focusable = !tabIndex;
      }
      if (accessibilityState > null) {
        if (tmp5 > null) {
          if (tmp6 > null) {
            if (tmp7 > null) {
              if (tmp8 > null) {
              }
              if (accessibilityValue > null) {
                if (tmp13 > null) {
                  if (tmp14 > null) {
                    if (tmp15 > null) {
                    }
                    if (ref > null) {
                      tmp33 = closure_1_3;
                      tmp34 = closure_1_1;
                      obj1 = {};
                      tmp35 = obj1;
                      tmp36 = arraySpreadResult1;
                      jsx2 = closure_1_3.jsx;
                      _default2 = closure_1_1.default;
                      arraySpreadResult2 = HermesBuiltin.arraySpread(obj1, arraySpreadResult1);
                      jsx2Result = jsx2(_default2, obj1);
                      obj3 = closure_1_3;
                    } else {
                      obj3 = closure_1_3;
                      tmp28 = closure_1_1;
                      obj7 = {};
                      tmp29 = obj7;
                      tmp30 = arraySpreadResult1;
                      jsx = closure_1_3.jsx;
                      _default = closure_1_1.default;
                      arraySpreadResult3 = HermesBuiltin.arraySpread(obj7, arraySpreadResult1);
                      obj7.ref = ref;
                      jsx2Result = jsx(_default, obj7);
                    }
                    if (useResult) {
                      obj8 = { value: false, children: null };
                      obj8.children = jsx2Result;
                      return obj3.jsx(tmp3.default, obj8);
                    } else {
                      return jsx2Result;
                    }
                  }
                }
              }
              if (tmp13 > null) {
                max = undefined;
                if (accessibilityValue != null) {
                  max = accessibilityValue.max;
                }
                tmp13 = max;
              }
              range = { max: null, min: null, now: null, text: null };
              range.max = tmp13;
              if (tmp14 > null) {
                min = undefined;
                if (accessibilityValue != null) {
                  min = accessibilityValue.min;
                }
                tmp14 = min;
              }
              range.min = tmp14;
              if (tmp15 > null) {
                now = undefined;
                if (accessibilityValue != null) {
                  now = accessibilityValue.now;
                }
                tmp15 = now;
              }
              range.now = tmp15;
              if (tmp16 > null) {
                text = undefined;
                if (accessibilityValue != null) {
                  text = accessibilityValue.text;
                }
                tmp16 = text;
              }
              range.text = tmp16;
              arraySpreadResult1.accessibilityValue = range;
            }
          }
        }
      }
      if (tmp5 > null) {
        busy = undefined;
        if (accessibilityState != null) {
          busy = accessibilityState.busy;
        }
        tmp5 = busy;
      }
      obj = { busy: tmp5, checked: null, disabled: null, expanded: null, selected: null };
      if (tmp6 > null) {
        checked = undefined;
        if (accessibilityState != null) {
          checked = accessibilityState.checked;
        }
        tmp6 = checked;
      }
      obj.checked = tmp6;
      if (tmp7 > null) {
        disabled = undefined;
        if (accessibilityState != null) {
          disabled = accessibilityState.disabled;
        }
        tmp7 = disabled;
      }
      obj.disabled = tmp7;
      if (tmp8 > null) {
        expanded = undefined;
        if (accessibilityState != null) {
          expanded = accessibilityState.expanded;
        }
        tmp8 = expanded;
      }
      obj.expanded = tmp8;
      if (tmp12 > null) {
        selected = undefined;
        if (accessibilityState != null) {
          selected = accessibilityState.selected;
        }
        tmp12 = selected;
      }
      obj.selected = tmp12;
      arraySpreadResult1.accessibilityState = obj;
      return;
    }
  }
  closure_1 = tmp6;
  closure_2 = require(dependencyMap[2]);
  closure_3 = require(dependencyMap[3]);
  View.displayName = "View";
  closure_4 = View;
}
