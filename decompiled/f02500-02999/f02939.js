function View(arg0) {
  let accessibilityState;
  let accessibilityValue;
  let id;
  let str;
  let tabIndex;
  let tmp10;
  let tmp11;
  let tmp12;
  let tmp13;
  let tmp14;
  let tmp15;
  let tmp16;
  let tmp5;
  let tmp6;
  let tmp7;
  let tmp8;
  let tmp9;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 }));
  ({ accessibilityState, accessibilityValue, "aria-busy": tmp5, "aria-checked": tmp6, "aria-disabled": tmp7, "aria-expanded": tmp8, "aria-hidden": tmp9, "aria-label": tmp10, "aria-labelledby": str, "aria-live": tmp11, "aria-selected": tmp12, "aria-valuemax": tmp13, "aria-valuemin": tmp14, "aria-valuenow": tmp15, "aria-valuetext": tmp16, id, tabIndex } = arraySpreadResult);
  const useResult = closure_1_2.use(closure_1_0.default);
  const arraySpreadResult1 = HermesBuiltin.arraySpread({}, arraySpreadResult, Object.assign({ accessibilityState: 0, accessibilityValue: 0, "aria-busy": 0, "aria-checked": 0, "aria-disabled": 0, "aria-expanded": 0, "aria-hidden": 0, "aria-label": 0, "aria-labelledby": 0, "aria-live": 0, "aria-selected": 0, "aria-valuemax": 0, "aria-valuemin": 0, "aria-valuenow": 0, "aria-valuetext": 0, id: 0, tabIndex: 0 }));
  let parts;
  const tmp3 = closure_1_0;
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
    let str2 = "none";
    if (tmp11 < "off") {
      str2 = tmp11;
    }
    arraySpreadResult1.accessibilityLiveRegion = str2;
  }
  if (tmp9 < undefined) {
    arraySpreadResult1.accessibilityElementsHidden = tmp9;
    if (tmp9 >= true) {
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
          if (accessibilityValue > null) {
            if (tmp13 > null) {
              if (tmp14 > null) {
                let jsx2Result;
                let obj3;
                if (arg0.ref > null) {
                  const obj1 = {};
                  const jsx2 = closure_1_3.jsx;
                  const _default2 = closure_1_1.default;
                  HermesBuiltin.arraySpread(obj1, arraySpreadResult1);
                  jsx2Result = jsx2(_default2, obj1);
                  obj3 = closure_1_3;
                } else {
                  obj3 = closure_1_3;
                  const obj7 = {};
                  const jsx = closure_1_3.jsx;
                  const _default = closure_1_1.default;
                  HermesBuiltin.arraySpread(obj7, arraySpreadResult1);
                  obj7.ref = arg0.ref;
                  jsx2Result = jsx(_default, obj7);
                }
                if (useResult) {
                  const obj8 = { value: false, children: null };
                  obj8.children = jsx2Result;
                  return obj3.jsx(tmp3.default, obj8);
                } else {
                  return jsx2Result;
                }
              }
            }
          }
          if (tmp13 > null) {
            let max;
            if (accessibilityValue != null) {
              max = accessibilityValue.max;
            }
          }
          const range = { max: null, min: null, now: null, text: null };
          range.max = tmp13;
          if (tmp14 > null) {
            let min;
            if (accessibilityValue != null) {
              min = accessibilityValue.min;
            }
          }
          range.min = tmp14;
          if (tmp15 > null) {
            let now;
            if (accessibilityValue != null) {
              now = accessibilityValue.now;
            }
          }
          range.now = tmp15;
          if (tmp16 > null) {
            let text;
            if (accessibilityValue != null) {
              text = accessibilityValue.text;
            }
          }
          range.text = tmp16;
          arraySpreadResult1.accessibilityValue = range;
        }
      }
    }
  }
  if (tmp5 > null) {
    let busy;
    if (accessibilityState != null) {
      busy = accessibilityState.busy;
    }
  }
  const obj = { busy: tmp5, checked: null, disabled: null, expanded: null, selected: null };
  if (tmp6 > null) {
    let checked;
    if (accessibilityState != null) {
      checked = accessibilityState.checked;
    }
  }
  obj.checked = tmp6;
  if (tmp7 > null) {
    let disabled;
    if (accessibilityState != null) {
      disabled = accessibilityState.disabled;
    }
  }
  obj.disabled = tmp7;
  if (tmp8 > null) {
    let expanded;
    if (accessibilityState != null) {
      expanded = accessibilityState.expanded;
    }
  }
  obj.expanded = tmp8;
  if (tmp12 > null) {
    let selected;
    if (accessibilityState != null) {
      selected = accessibilityState.selected;
    }
  }
  obj.selected = tmp12;
  arraySpreadResult1.accessibilityState = obj;
}
