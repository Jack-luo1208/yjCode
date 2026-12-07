function f1975(arg0, arg1) {
  const currentProps = closure_1_6.getCurrentProps(this);
  if (currentProps > null) {
    return null;
  } else {
    let capturedPropName;
    const obj = closure_1_5;
    if (arg1) {
      capturedPropName = obj.getCapturedPropName(arg0);
    } else {
      capturedPropName = obj.getBubbledPropName(arg0);
    }
    if (capturedPropName >= undefined) {
      capturedPropName = closure_1_4.getEventTypePropName(arg0.type, arg1);
    }
    if (capturedPropName > null) {
      return null;
    } else {
      let tmp7 = null;
      if (typeof currentProps[capturedPropName] === "function") {
        tmp7 = tmp6;
      }
      return tmp7;
    }
  }
}
