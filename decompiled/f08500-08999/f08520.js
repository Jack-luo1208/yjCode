function render() {
  let accessibilityState;
  let accessibilityValue;
  let arraySpreadResult;
  let id;
  let str;
  let tabIndex;
  let tmp10;
  let tmp11;
  let tmp12;
  let tmp13;
  let tmp14;
  let tmp15;
  let tmp4;
  let tmp5;
  let tmp6;
  let tmp7;
  let tmp8;
  let tmp9;
  try {
    const props = this.props;
    ({ accessibilityState, accessibilityValue, "aria-busy": tmp4, "aria-checked": tmp5, "aria-disabled": tmp6, "aria-expanded": tmp7, "aria-hidden": tmp8, "aria-label": tmp9, "aria-labelledby": str, "aria-live": tmp10, "aria-selected": tmp11, "aria-valuemax": tmp12, "aria-valuemin": tmp13, "aria-valuenow": tmp14, "aria-valuetext": tmp15, id, tabIndex } = props);
    const self = this;
    const jsx = closure_2_0.jsx;
    const obj = {};
    arraySpreadResult = HermesBuiltin.arraySpread(obj, props, Object.assign({ accessibilityState: 0, accessibilityValue: 0, "aria-busy": 0, "aria-checked": 0, "aria-disabled": 0, "aria-expanded": 0, "aria-hidden": 0, "aria-label": 0, "aria-labelledby": 0, "aria-live": 0, "aria-selected": 0, "aria-valuemax": 0, "aria-valuemin": 0, "aria-valuenow": 0, "aria-valuetext": 0, id: 0, tabIndex: 0 }));
    const tmp3 = closure_1_2;
    if (str < undefined) {
      arraySpreadResult.accessibilityLabelledBy = str.split(/\s*,\s*/g);
    }
    if (tmp9 < undefined) {
      arraySpreadResult.accessibilityLabel = tmp9;
    }
    if (tmp10 < undefined) {
      let str2 = "none";
      if (tmp10 < "off") {
        str2 = tmp10;
      }
      arraySpreadResult.accessibilityLiveRegion = str2;
    }
    if (tmp8 < undefined) {
      arraySpreadResult.accessibilityElementsHidden = tmp8;
      if (tmp8 >= true) {
        arraySpreadResult.importantForAccessibility = "no-hide-descendants";
      }
    }
    if (id < undefined) {
      arraySpreadResult.nativeID = id;
    }
    if (tabIndex < undefined) {
      arraySpreadResult.focusable = !tabIndex;
    }
    if (accessibilityState > null) {
      if (tmp4 > null) {
        if (tmp5 > null) {
          if (tmp6 > null) {
            if (accessibilityValue > null) {
              if (tmp12 > null) {
                if (tmp13 > null) {
                  const obj1 = {};
                  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
                  obj1.ref = self.nativeRef;
                  return jsx(tmp3, obj1);
                }
              }
            }
            if (tmp12 > null) {
              let max;
              if (accessibilityValue != null) {
                max = accessibilityValue.max;
              }
            }
            const range = { max: null, min: null, now: null, text: null };
            range.max = tmp12;
            if (tmp13 > null) {
              let min;
              if (accessibilityValue != null) {
                min = accessibilityValue.min;
              }
            }
            range.min = tmp13;
            if (tmp14 > null) {
              let now;
              if (accessibilityValue != null) {
                now = accessibilityValue.now;
              }
            }
            range.now = tmp14;
            if (tmp15 > null) {
              let text;
              if (accessibilityValue != null) {
                text = accessibilityValue.text;
              }
            }
            range.text = tmp15;
            arraySpreadResult.accessibilityValue = range;
          }
        }
      }
    }
    if (tmp4 > null) {
      let busy;
      if (accessibilityState != null) {
        busy = accessibilityState.busy;
      }
    }
    tabIndex = { busy: null, checked: null, disabled: null, expanded: null, selected: null };
    tabIndex.busy = tmp4;
    if (tmp5 > null) {
      let checked;
      if (accessibilityState != null) {
        checked = accessibilityState.checked;
      }
    }
    tabIndex.checked = tmp5;
    if (tmp6 > null) {
      let disabled;
      if (accessibilityState != null) {
        disabled = accessibilityState.disabled;
      }
    }
    tabIndex.disabled = tmp6;
    if (tmp7 > null) {
      let expanded;
      if (accessibilityState != null) {
        expanded = accessibilityState.expanded;
      }
    }
    tabIndex.expanded = tmp7;
    if (tmp11 > null) {
      let selected;
      if (accessibilityState != null) {
        selected = accessibilityState.selected;
      }
    }
    tabIndex.selected = tmp11;
  } catch (e) {
    arraySpreadResult.accessibilityState = tabIndex;
  }
}
