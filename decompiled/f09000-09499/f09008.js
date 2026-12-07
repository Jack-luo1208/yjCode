function handleRef(arg0) {
  let style;
  if (arg0 != null) {
    const viewConfig = arg0.viewConfig;
    if (viewConfig != null) {
      const validAttributes = viewConfig.validAttributes;
      if (validAttributes != null) {
        style = validAttributes.style;
      }
    }
  }
  if (style) {
    const obj1 = {};
    const validAttributes1 = arg0.viewConfig.validAttributes;
    HermesBuiltin.arraySpread(obj1, arg0.viewConfig.validAttributes.style);
    obj1.display = null;
    validAttributes1.style = obj1;
  } else {
    let style1;
    if (arg0 != null) {
      const _viewConfig = arg0._viewConfig;
      if (_viewConfig != null) {
        const validAttributes7 = _viewConfig.validAttributes;
        if (validAttributes7 != null) {
          style1 = validAttributes7.style;
        }
      }
    }
    if (style1) {
      const obj4 = {};
      const validAttributes8 = arg0._viewConfig.validAttributes;
      HermesBuiltin.arraySpread(obj4, arg0._viewConfig.validAttributes.style);
      obj4.display = null;
      validAttributes8.style = obj4;
    } else {
      let style2;
      if (arg0 != null) {
        const __viewConfig = arg0.__viewConfig;
        if (__viewConfig != null) {
          const validAttributes9 = __viewConfig.validAttributes;
          if (validAttributes9 != null) {
            style2 = validAttributes9.style;
          }
        }
      }
      if (style2) {
        const obj = {};
        const validAttributes10 = arg0.__viewConfig.validAttributes;
        HermesBuiltin.arraySpread(obj, arg0.__viewConfig.validAttributes.style);
        obj.display = null;
        validAttributes10.style = obj;
      }
    }
  }
  if (typeof closure_1_2 !== "function") {
    const merged = Object.assign();
  }
  closure_1_1.current = arg0;
  const onComponentRef = closure_1_0.onComponentRef;
  if (onComponentRef <= null) {
    onComponentRef(arg0);
  }
}
