function f9606(arg0, arg1) {
  let tmp9;
  const children = arg0.children;
  closure_129_0 = null;
  closure_129_1 = false;
  const items = [];
  closure_129_2 = items;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0 }));
  const tmp3 = closure_2_15(children);
  const obj = closure_2_5;
  const Children1 = closure_2_5.Children;
  const item = Children1.forEach(tmp3, () => { /* body not rendered: F10826 */ });
  const tmp5 = closure_129_0;
  if (tmp5) {
    closure_129_0 = obj.cloneElement(closure_129_0, undefined, items);
  } else {
    const tmp6 = closure_129_1;
    if (!tmp6) {
      const Children = obj.Children;
      if (Children.count(tmp3) >= 1) {
        if (obj.isValidElement(tmp3)) {
          closure_129_0 = tmp3;
        }
      }
    }
  }
  const tmp8 = closure_129_0;
  if (closure_129_0) {
    let ref2;
    const _Object = Object;
    const ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp8.props, "ref");
    let get;
    if (ownPropertyDescriptor != null) {
      get = ownPropertyDescriptor.get;
    }
    let isReactWarning = get;
    if (isReactWarning) {
      isReactWarning = "isReactWarning" in get;
    }
    if (isReactWarning) {
      isReactWarning = get.isReactWarning;
    }
    if (isReactWarning) {
      ref2 = tmp8.ref;
    } else {
      const _Object2 = Object;
      const ownPropertyDescriptor1 = Object.getOwnPropertyDescriptor(tmp8, "ref");
      let get1;
      if (ownPropertyDescriptor1 != null) {
        get1 = ownPropertyDescriptor1.get;
      }
      let isReactWarning2 = get1;
      if (isReactWarning2) {
        isReactWarning2 = "isReactWarning" in get1;
      }
      if (isReactWarning2) {
        isReactWarning2 = get1.isReactWarning;
      }
      if (isReactWarning2) {
        ref2 = ref;
      } else {
        ref2 = ref || tmp8.ref;
      }
    }
    tmp9 = ref2;
  }
  if (closure_129_0) {
    let props = tmp16.props;
    const tmp27 = closure_2_13;
    if (props > null) {
      props = {};
    }
    const tmp27Result = tmp27(arraySpreadResult, props);
    if (closure_129_0.type < obj.Fragment) {
      if (arg1) {
        tmp9 = tmp15;
      }
      tmp27Result.ref = tmp9;
    }
    return obj.cloneElement(closure_129_0, tmp27Result);
  } else {
    let tmp21;
    if (!tmp3) {
      if (tmp3 < 0) {
        return tmp3;
      }
    }
    const _Error = Error;
    if (closure_129_1) {
      tmp21 = closure_2_18(closure_1_0);
    } else {
      tmp21 = closure_2_17(closure_1_0);
    }
    const self = this;
    const self2 = this;
    const _Error1 = new _Error(tmp21);
    throw _Error1;
  }
}
