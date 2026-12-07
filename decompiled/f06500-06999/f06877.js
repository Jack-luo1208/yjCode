function getElementRef(arg0) {
  const ownPropertyDescriptor = Object.getOwnPropertyDescriptor(arg0.props, "ref");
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
    return arg0.ref;
  } else {
    const _Object = Object;
    const ownPropertyDescriptor1 = Object.getOwnPropertyDescriptor(arg0, "ref");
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
      return arg0.props.ref;
    } else {
      return arg0.props.ref || arg0.ref;
    }
  }
}
