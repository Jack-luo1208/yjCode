function f9439(arg0) {
  let isChildOfType;
  let obj;
  try {
    obj = closure_1_4;
    isChildOfType = closure_1_4.isChildOfType;
  } catch (e) {
    let cloneElementResult;
    if (isChildOfType(arg0, closure_1_9)) {
      cloneElementResult = arg0;
      if (arg0.props.inline) {
        const obj1 = { children: null };
        const cloneElement = closure_1_3().cloneElement;
        const result = obj.filterAllowedChildrenElements(arg0.props.children, closure_1_14);
        obj1.children = result.map(function() { /* body not rendered: F9439 */ });
        cloneElementResult = cloneElement(arg0, obj1);
      }
    } else {
      cloneElementResult = arg0;
    }
    return cloneElementResult;
  }
}
